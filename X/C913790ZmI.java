package X;

import Y.ACallableS117S0200000_22;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ai.api.engine.AlgorithmPackageInfo;
import com.bytedance.android.live.ai.impl.recognition.vision.task.DetectTaskException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.RGBLuminanceSource;
import com.google.zxing.Result;
import com.google.zxing.common.HybridBinarizer;
import com.google.zxing.multi.qrcode.QRCodeMultiReader;
import com.google.zxing.qrcode.QRCodeReader;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ZmI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C913790ZmI extends AbstractC913640Zm3 {

    /* renamed from: m, reason: collision with root package name */
    public static int[] f2688m;
    public static BinaryBitmap n;
    public CallbackRunnable _d_p;
    public final boolean f;
    public final long g;
    public final int h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final long l;

    @Override // X.AbstractC913640Zm3, java.lang.Runnable
    public final void run() throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.e.LIZIZ = jCurrentTimeMillis - this.l;
        this.d.LIZJ(this);
        if (this.c != null) {
            try {
                System.currentTimeMillis();
                Pair<Boolean, List<String>> pairLIZJ = LIZJ(this.c);
                this.e.LIZJ = System.currentTimeMillis() - jCurrentTimeMillis;
                JSONObject jSONObjectPutOpt = new JSONObject().putOpt("detect_results", pairLIZJ.getSecond()).putOpt("is_timeout", pairLIZJ.getFirst());
                InterfaceC913690Zm8 interfaceC913690Zm8 = this.d;
                Intrinsics.checkNotNull(jSONObjectPutOpt);
                interfaceC913690Zm8.LIZIZ(this, jSONObjectPutOpt, new AlgorithmPackageInfo((String) null, (String) null, 7));
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.rec4.vis.qrc", "ru", "java/lang/Exception", ProfileManager.VERSION);
                InterfaceC913690Zm8 interfaceC913690Zm82 = this.d;
                String message = e.getMessage();
                if (message == null) {
                    message = "Unknown error";
                }
                interfaceC913690Zm82.LIZ(this, new DetectTaskException(message), new AlgorithmPackageInfo((String) null, (String) null, 7));
                return;
            }
        }
        this.d.LIZ(this, new DetectTaskException("bitmap is null"), new AlgorithmPackageInfo((String) null, (String) null, 7));
    }

    public final List<String> LIZ(Bitmap bitmap) {
        int i = this.h;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return null;
                }
                return LIZLLL(bitmap, true);
            }
            return LIZIZ(bitmap);
        }
        return LIZLLL(bitmap, false);
    }

    public final List<String> LIZIZ(Bitmap bitmap) {
        return C1606010rmm.LIZIZ.action().scanQrCode(bitmap, this.i, this.j, this.k);
    }

    public final Pair<Boolean, List<String>> LIZJ(Bitmap bitmap) {
        List<String> listLIZ;
        List list = null;
        if (bitmap == null) {
            return TuplesKt.to(Boolean.FALSE, null);
        }
        boolean zBooleanValue = false;
        if (this.f) {
            Future futureSubmit = TTExecutors.getSerialThreadPool().submit(new ACallableS117S0200000_22(this, bitmap, 0));
            try {
                try {
                    List list2 = (List) futureSubmit.get(this.g, TimeUnit.MILLISECONDS);
                    futureSubmit.cancel(true);
                    list = list2;
                } catch (TimeoutException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.rec4.vis.qrc", "scaimwtim2", "java/util/concurrent/TimeoutException", ProfileManager.VERSION);
                    futureSubmit.cancel(true);
                    zBooleanValue = true;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.l.ai.im.rec4.vis.qrc", "scaimwtim2", "java/lang/Exception", ProfileManager.VERSION);
                    futureSubmit.cancel(true);
                }
                Pair pair = TuplesKt.to(Boolean.valueOf(zBooleanValue), list);
                zBooleanValue = ((Boolean) pair.getFirst()).booleanValue();
                listLIZ = (List) pair.getSecond();
            } catch (Throwable th) {
                futureSubmit.cancel(true);
                throw th;
            }
        } else {
            listLIZ = LIZ(bitmap);
        }
        ArrayList arrayList = new ArrayList();
        if (listLIZ != null) {
            for (String str : listLIZ) {
                if (!StringsKt__StringsKt.isBlank(str)) {
                    arrayList.add(str);
                }
            }
        }
        return TuplesKt.to(Boolean.valueOf(zBooleanValue), arrayList);
    }

    public final List<String> LIZLLL(Bitmap bitmap, boolean z) {
        List<String> list;
        String text;
        int[] iArr = new int[bitmap.getWidth() * bitmap.getHeight()];
        f2688m = iArr;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixels(bitmap, iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr2 = f2688m;
        List<String> mutableList = null;
        if (iArr2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pixels");
            iArr2 = null;
        }
        n = new BinaryBitmap(new HybridBinarizer(new RGBLuminanceSource(width, height, iArr2)));
        HashMap map = new HashMap();
        map.put(DecodeHintType.POSSIBLE_FORMATS, CollectionsKt__CollectionsJVMKt.listOf(BarcodeFormat.QR_CODE));
        map.put(DecodeHintType.CHARACTER_SET, "UTF-8");
        ArrayList arrayList = new ArrayList();
        if (this.i) {
            QRCodeMultiReader qRCodeMultiReader = new QRCodeMultiReader();
            try {
                try {
                    try {
                        BinaryBitmap binaryBitmap = n;
                        if (binaryBitmap == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binaryBitmap");
                            binaryBitmap = null;
                        }
                        Iterator it = ArrayIteratorKt.iterator(qRCodeMultiReader.decodeMultiple(binaryBitmap, map));
                        while (it.hasNext()) {
                            Result result = (Result) it.next();
                            if (result != null && (text = result.getText()) != null) {
                                arrayList.add(text);
                            }
                        }
                    } catch (NotFoundException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.rec4.vis.qrc", "scawzx", "com/google/zxing/NotFoundException", ProfileManager.VERSION);
                        if (z) {
                            List<String> listLIZIZ = LIZIZ(bitmap);
                            if (listLIZIZ != null) {
                                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZIZ);
                            }
                        }
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.l.ai.im.rec4.vis.qrc", "scawzx", "java/lang/Exception", ProfileManager.VERSION);
                }
                mutableList = arrayList;
                return mutableList;
            } finally {
                qRCodeMultiReader.reset();
            }
        }
        QRCodeReader qRCodeReader = new QRCodeReader();
        try {
            try {
                BinaryBitmap binaryBitmap2 = n;
                if (binaryBitmap2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binaryBitmap");
                    binaryBitmap2 = null;
                }
                Result resultDecode = qRCodeReader.decode(binaryBitmap2, map);
                list = arrayList;
                if (resultDecode != null) {
                    String text2 = resultDecode.getText();
                    list = arrayList;
                    if (text2 != null) {
                        arrayList.add(text2);
                        list = arrayList;
                    }
                }
            } finally {
                qRCodeReader.reset();
            }
        } catch (NotFoundException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.ai.im.rec4.vis.qrc", "scawzx", "com/google/zxing/NotFoundException", ProfileManager.VERSION);
            if (z) {
                List<String> listLIZIZ2 = LIZIZ(bitmap);
                if (listLIZIZ2 != null) {
                    mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZIZ2);
                }
            } else {
                mutableList = arrayList;
            }
            list = mutableList;
        } catch (Exception e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.l.ai.im.rec4.vis.qrc", "scawzx", "java/lang/Exception", ProfileManager.VERSION);
            list = arrayList;
        }
        return list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C913790ZmI(int i, Bitmap bitmap, C913630Zm2 callback, byte[] bArr) {
        super(i, bitmap, callback, bArr);
        Intrinsics.checkNotNullParameter(callback, "callback");
        C913510Zlq value = C911940ZjJ.LIZ.getValue();
        this.f = value.LJIIJ();
        this.g = value.LJJI();
        this.h = value.LJJ();
        this.i = value.LJI();
        this.j = value.LJIIL();
        this.k = value.LJJIFFI();
        this.l = System.currentTimeMillis();
    }
}
