package X;

import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.util.SparseArray;
import androidx.exifinterface.media.ExifInterface;
import bytedance.io.BdFileSystem;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.content.settings.PoiContentSetting;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS116S0101000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KOf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C520900KOf {
    public SparseArray<AvatarUri> LIZJ;
    public List<WeakHandler.IHandler> LJ;
    public Function2<? super Integer, ? super Integer, Unit> LIZ = null;
    public List<String> LIZIZ = CollectionsKt__CollectionsKt.emptyList();
    public AtomicInteger LIZLLL = new AtomicInteger(0);

    public static double[] LIZ(ExifInterface exifInterface) {
        if (HeliosOptimize.shouldSkip(100053, exifInterface)) {
            return exifInterface.getLatLong();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100053, exifInterface, objArr)) {
            return exifInterface.getLatLong();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()[D");
        extraInfo.setHashTokenValue(-1578670901);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100053, "androidx/exifinterface/media/ExifInterface", "getLatLong", exifInterface, objArr, "double[]", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100053, "androidx/exifinterface/media/ExifInterface", "getLatLong", exifInterface, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (double[]) resultPreInvoke.getReturnValue();
        }
        double[] latLong = exifInterface.getLatLong();
        heliosApiHook.postInvoke(100053, "androidx/exifinterface/media/ExifInterface", "getLatLong", exifInterface, objArr, latLong, extraInfo, true);
        return latLong;
    }

    public static String LIZJ() {
        String path;
        StringBuilder sb = StringBuilderCache.get();
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContextManager.INSTANCE.getApplicationContext());
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir != null) {
            path = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getPath();
        } else {
            path = null;
        }
        sb.append(path);
        String str = File.separator;
        sb.append(str);
        sb.append("poi");
        sb.append(str);
        sb.append("comment_temp_image");
        sb.append(str);
        sb.append(UUID.randomUUID());
        sb.append(".jpg");
        return StringBuilderCache.release(sb);
    }

    public C520900KOf(int i) {
    }

    public final void LIZLLL(List<String> list) {
        WeakHandler.IHandler iHandler;
        if (list != null && !list.isEmpty()) {
            this.LIZIZ = list;
            this.LIZLLL = new AtomicInteger(0);
            this.LIZJ = new SparseArray<>();
            int size = this.LIZIZ.size();
            this.LJ = new ArrayList();
            for (int i = 0; i < size; i++) {
                final ALambdaS116S0101000_12 aLambdaS116S0101000_12 = new ALambdaS116S0101000_12(this, i, 19);
                List<WeakHandler.IHandler> list2 = this.LJ;
                if (list2 != null) {
                    ((ArrayList) list2).add(new WeakHandler.IHandler(aLambdaS116S0101000_12) { // from class: X.0KOi
                        public final /* synthetic */ Function1 a;

                        {
                            Intrinsics.checkNotNullParameter(aLambdaS116S0101000_12, "function");
                            this.a = aLambdaS116S0101000_12;
                        }

                        @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
                        public final /* synthetic */ void handleMsg(Message message) {
                            this.a.invoke(message);
                        }
                    });
                }
            }
            int size2 = list.size();
            for (int i2 = 0; i2 < size2; i2++) {
                String str = list.get(i2);
                List<WeakHandler.IHandler> list3 = this.LJ;
                if (list3 != null) {
                    iHandler = (WeakHandler.IHandler) ((ArrayList) list3).get(i2);
                } else {
                    iHandler = null;
                }
                if (StringUtils.isEmpty(str)) {
                    SparseArray<AvatarUri> sparseArray = this.LIZJ;
                    if (sparseArray != null) {
                        sparseArray.put(i2, new AvatarUri());
                    }
                    if (iHandler != null) {
                        iHandler.handleMsg(new Message());
                    }
                } else {
                    try {
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ut.ima17", "mulupima", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.logException(e);
                    }
                    if (BdFileSystem.getInputStream(AppContextManager.INSTANCE.getApplicationContext(), Uri.parse(str)) == null) {
                        SparseArray<AvatarUri> sparseArray2 = this.LIZJ;
                        if (sparseArray2 != null) {
                            sparseArray2.put(i2, new AvatarUri());
                        }
                        if (iHandler != null) {
                            iHandler.handleMsg(new Message());
                        }
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(C531060KlR.LIZJ(""));
                        sb.append("?uid=");
                        sb.append(AccountProxyService.userService().getCurUserId());
                        LJ(str, StringBuilderCache.release(sb), iHandler, 0);
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static bolts.Task LIZIZ(final java.lang.String r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C520900KOf.LIZIZ(java.lang.String, boolean):bolts.Task");
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0KOg] */
    public final void LJ(final String str, final String str2, final WeakHandler.IHandler iHandler, final int i) {
        final ?? r2 = new InterfaceC520940KOj() { // from class: X.0KOg
            @Override // X.InterfaceC520940KOj
            public final void LIZ(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                WeakHandler.IHandler iHandler2 = iHandler;
                if (iHandler2 != null) {
                    iHandler2.handleMsg(msg);
                }
            }

            @Override // X.InterfaceC520940KOj
            public final void LIZIZ(Message msg) {
                int iLJIILIIL;
                Intrinsics.checkNotNullParameter(msg, "msg");
                int i2 = i;
                PoiContentSetting.LIZ.getClass();
                C0KNV c0knv = (C0KNV) SettingsManager.getInstance().getValueSafely("poi_content_setting", C0KNV.class, null);
                if (c0knv != null) {
                    iLJIILIIL = c0knv.LJIILIIL();
                } else {
                    iLJIILIIL = 1;
                }
                if (i2 < iLJIILIIL) {
                    this.LJ(str, str2, iHandler, i + 1);
                    return;
                }
                WeakHandler.IHandler iHandler2 = iHandler;
                if (iHandler2 == null) {
                    return;
                }
                iHandler2.handleMsg(msg);
            }
        };
        try {
            TransmitHandler transmitHandler = new TransmitHandler(new Handler.Callback() { // from class: X.0KOh
                @Override // android.os.Handler.Callback
                public final boolean handleMessage(Message msg) {
                    try {
                        StackCarrier.replay(msg);
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        Object obj = msg.obj;
                        if ((obj instanceof AvatarUri) && C619602Nb.LIZIZ(((AvatarUri) obj).getUrlList())) {
                            r2.LIZ(msg);
                        } else {
                            r2.LIZIZ(msg);
                        }
                        StackCarrier.restore();
                        return true;
                    } catch (Throwable th) {
                        StackCarrier.restore();
                        throw th;
                    }
                }
            });
            QmiHandler.setName2(transmitHandler, "ImageUploadHandler_uploadSingleImage");
            C531060KlR.LJ(4194304, transmitHandler, str2, str);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ut.ima17", "upsinim", "java/io/IOException", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
    }
}
