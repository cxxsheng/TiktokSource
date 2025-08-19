package X;

import com.GlobalProxyLancet;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.vesdk.VERecorder;
import com.ss.android.vesdk.filterparam.VEEffectFilterParam;
import com.xiaomi.push.BuildConfig;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vvx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1765460vvx {
    public static final C1765460vvx LIZ = new C1765460vvx();
    public static final String LIZIZ;
    public static final AtomicBoolean LIZJ;
    public static String LIZLLL;
    public static C1764010vtc LJ;
    public static VERecorder LJFF;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath());
        sb.append("/img_cj_face_virtual/");
        LIZIZ = StringBuilderCache.release(sb);
        LIZJ = new AtomicBoolean(false);
    }

    public static void LIZIZ() {
        AtomicBoolean atomicBoolean = LIZJ;
        if (!atomicBoolean.get()) {
            CJHelper.LIZJ().i("CJVEManager", "initVESDK");
            atomicBoolean.set(true);
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).initService().init(6, null);
        }
    }

    public static void LIZJ() {
        CJHelper.LIZJ().i("CJVEManager", BuildConfig.BUILD_TYPE);
        C1764010vtc c1764010vtc = LJ;
        if (c1764010vtc != null) {
            c1764010vtc.LJIL();
        }
        VERecorder vERecorder = LJFF;
        if (vERecorder != null) {
            vERecorder.stopPreviewAsync(null);
        }
        VERecorder vERecorder2 = LJFF;
        if (vERecorder2 != null) {
            vERecorder2.onDestroy();
        }
        LIZLLL = null;
        LJ = null;
        LJFF = null;
        LIZ(new File(LIZIZ));
    }

    public static void LIZ(File file) {
        File[] fileArrListFiles;
        if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isFile()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
            } else if (file2.isDirectory()) {
                Intrinsics.checkNotNull(file2);
                LIZ(file2);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
    }

    public static boolean LIZLLL(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        ALogService aLogServiceLIZJ = CJHelper.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setStickerPath: path：");
        sb.append(path);
        aLogServiceLIZJ.i("CJVEManager", StringBuilderCache.release(sb));
        VERecorder vERecorder = LJFF;
        if (vERecorder == null) {
            return false;
        }
        VEEffectFilterParam vEEffectFilterParam = new VEEffectFilterParam();
        vEEffectFilterParam.effectPath = path;
        vEEffectFilterParam.stickerId = 0;
        vEEffectFilterParam.reqId = 0;
        vEEffectFilterParam.stickerTag = "";
        vERecorder.LIZIZ.switchEffect(vEEffectFilterParam);
        return true;
    }
}
