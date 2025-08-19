package Y;

import O.O;
import X.C429360Gln;
import X.C540660L2f;
import X.C542850LAq;
import X.C567970M9g;
import X.C683010Qjw;
import android.graphics.Bitmap;
import android.os.Looper;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.ext.RetrofitFactoryExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.mime.TypedInput;
import com.example.ug.explore.api.widget.utils.gifview.WidgetUiUtils;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class ACallableS5S1100000_9 implements Callable {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS5S1100000_9 aCallableS5S1100000_9) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        try {
            try {
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(new File(aCallableS5S1100000_9.s0)));
                try {
                    ((Bitmap) aCallableS5S1100000_9.l1).compress(Bitmap.CompressFormat.PNG, 100, bufferedOutputStream);
                    bufferedOutputStream.flush();
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.multiedit.h.MultiEditVideoHelper$saveCoverImage$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    C540660L2f.LJFF(bufferedOutputStream);
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                C540660L2f.LJFF(bufferedOutputStream);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            bufferedOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            bufferedOutputStream = null;
            C540660L2f.LJFF(bufferedOutputStream);
            throw th;
        }
        C540660L2f.LJFF(bufferedOutputStream);
        return null;
    }

    public static final Object call$2(ACallableS5S1100000_9 aCallableS5S1100000_9) {
        ArrayList arrayList;
        List<MediaModel> list = (List) aCallableS5S1100000_9.l1;
        if (list != null) {
            String str = aCallableS5S1100000_9.s0;
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (MediaModel mediaModel : list) {
                C429360Gln.LIZ(mediaModel);
                arrayList.add(C429360Gln.LJ(mediaModel, str));
            }
        } else {
            arrayList = null;
        }
        ArrayList arrayListLIZ = C567970M9g.LIZ(arrayList);
        if (arrayListLIZ == null) {
            return new ArrayList();
        }
        return arrayListLIZ;
    }

    public static final Object call$0(ACallableS5S1100000_9 aCallableS5S1100000_9) {
        try {
            String baseUrl = aCallableS5S1100000_9.s0;
            Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
            Call<TypedInput> callDownloadGif = ((WidgetUiUtils.ApiService) RetrofitFactoryExtKt.LIZ().create(baseUrl).create(WidgetUiUtils.ApiService.class)).downloadGif(aCallableS5S1100000_9.s0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Initiating GIF download from ");
            sb.append(aCallableS5S1100000_9.s0);
            ALog.i("WidgetUiUtils", StringBuilderCache.release(sb));
            final Function1 function1 = (Function1) aCallableS5S1100000_9.l1;
            callDownloadGif.enqueue(new Callback<TypedInput>() { // from class: X.02SH
                @Override // com.bytedance.retrofit2.Callback
                public final void onFailure(Call<TypedInput> call, final Throwable t2) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(t2, "t");
                    final Function1<InputStream, Unit> function12 = function1;
                    Task.callInBackground(new Callable() { // from class: X.02SF
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("cur handler is ");
                            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                            QmiHandler.setName2(transmitHandler, "WidgetUiUtils$loadGifIntoRemoteViewAsync$1$1$onFailure$1_call");
                            sb2.append(Intrinsics.areEqual(transmitHandler.getLooper(), Looper.myLooper()));
                            ALog.i("WidgetUiUtils", StringBuilderCache.release(sb2));
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("Failed to download GIF: ");
                            sb3.append(t2.getMessage());
                            ALog.e("WidgetUiUtils", StringBuilderCache.release(sb3));
                            function12.invoke(null);
                            return Unit.INSTANCE;
                        }
                    });
                }

                @Override // com.bytedance.retrofit2.Callback
                public final void onResponse(Call<TypedInput> call, final SsResponse<TypedInput> response) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(response, "response");
                    final Function1<InputStream, Unit> function12 = function1;
                    Task.callInBackground(new Callable() { // from class: X.02SG
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("cur handler is ");
                            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                            QmiHandler.setName2(transmitHandler, "WidgetUiUtils$loadGifIntoRemoteViewAsync$1$1$onResponse$1_call");
                            sb2.append(Intrinsics.areEqual(transmitHandler.getLooper(), Looper.myLooper()));
                            ALog.d("WidgetUiUtils", StringBuilderCache.release(sb2));
                            InputStream inputStreamIn = null;
                            if (response.isSuccessful()) {
                                ALog.i("WidgetUiUtils", "GIF download successful");
                                Function1<InputStream, Unit> function13 = function12;
                                TypedInput typedInputBody = response.body();
                                if (typedInputBody != null) {
                                    inputStreamIn = typedInputBody.in();
                                }
                                function13.invoke(inputStreamIn);
                            } else {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("Failed to download GIF: ");
                                sb3.append(response.code());
                                ALog.e("WidgetUiUtils", StringBuilderCache.release(sb3));
                                function12.invoke(null);
                            }
                            return Unit.INSTANCE;
                        }
                    });
                }
            });
            return Unit.INSTANCE;
        } catch (Exception e) {
            final Function1 function12 = (Function1) aCallableS5S1100000_9.l1;
            return Task.callInBackground(new Callable() { // from class: X.02SE
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Failed to download GIF: ");
                    sb2.append(e.getMessage());
                    ALog.e("WidgetUiUtils", StringBuilderCache.release(sb2));
                    function12.invoke(null);
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static final Object call$3(ACallableS5S1100000_9 aCallableS5S1100000_9) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        List<MediaModel> list = (List) aCallableS5S1100000_9.l1;
        String str = aCallableS5S1100000_9.s0;
        for (MediaModel mediaModel : list) {
            if (mediaModel.isVideoType() && mediaModel.getDuration() < 1000) {
                z = true;
            } else {
                z = false;
            }
            if (z && FileUtils.LIZJ(mediaModel.getFileLocalUriPath())) {
                try {
                    String fileLocalUriPath = mediaModel.getFileLocalUriPath();
                    Intrinsics.checkNotNullExpressionValue(fileLocalUriPath, "getFileLocalUriPath(...)");
                    Bitmap bitmapLIZJ = C683010Qjw.LIZJ(fileLocalUriPath, true);
                    if (bitmapLIZJ == null) {
                        arrayList.add(mediaModel);
                    } else {
                        new StringBuilder();
                        String strC = O.C(str, C542850LAq.LJII(".png"));
                        File file = new File(strC);
                        if (C542850LAq.LJIIJ(100, Bitmap.CompressFormat.PNG, bitmapLIZJ, file)) {
                            arrayList.add(C683010Qjw.LIZIZ(mediaModel, strC, file, bitmapLIZJ));
                        } else {
                            arrayList.add(mediaModel);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.mv.cho2.ut.MediaModelTransFormUtilsKt$transFormMediaList$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    arrayList.add(mediaModel);
                }
            } else {
                arrayList.add(mediaModel);
            }
        }
        return arrayList;
    }

    public ACallableS5S1100000_9(Object obj, String str, int i) {
        this.$t = i;
        this.s0 = str;
        this.l1 = obj;
    }
}
