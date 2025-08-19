package X;

import android.content.Context;
import android.util.Base64;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.MglStorageUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.tt.miniapphost.AppBrandLogger;
import java.io.File;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;

/* renamed from: X.0JTV, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JTV {
    public static volatile int LIZ = -1;

    public static boolean LIZIZ() {
        int i;
        if (LIZ == -1) {
            synchronized (C0JTV.class) {
                boolean zLJ = LJ(HostAppInfoUtil.getHostApplication());
                AppBrandLogger.setShowMoreLogInfo(zLJ);
                BdpManager.getInst().setDebugMode(zLJ);
                if (zLJ) {
                    i = 1;
                } else {
                    i = 0;
                }
                LIZ = i;
                BdpLogger.i("DebugUtil", "Debug:", Boolean.valueOf(zLJ));
            }
        }
        if (LIZ != 1) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(String str) {
        try {
            PrivateKey privateKeyGeneratePrivate = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(IOUtils.readBytes(str)));
            Signature signature = Signature.getInstance("MD5withRSA");
            signature.initSign(privateKeyGeneratePrivate);
            signature.update("hello bdp debug".getBytes());
            byte[] bArrSign = signature.sign();
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode("MFwwDQYJKoZIhvcNAQEBBQADSwAwSAJBAKUjAAuFnt+qL1wJkAffJRTrBSAnCf/n4aoLPgpq4BjyWaWzxeXVUwhKadPFjNePa6P5v7jmvZVejvLTq77HlqkCAwEAAQ==", 0)));
            Signature signature2 = Signature.getInstance("MD5withRSA");
            signature2.initVerify(publicKeyGeneratePublic);
            signature2.update("hello bdp debug".getBytes());
            return signature2.verify(bArrSign);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.min1.uti.DebugUtil", "checkDebugSign", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("DebugUtil", th.toString());
            return false;
        }
    }

    public static boolean LJ(Context context) {
        boolean zIsDebugMode = HostAppInfoUtil.getHostInfo().isDebugMode();
        BdpManager.getInst().setDebugMode(zIsDebugMode);
        if (zIsDebugMode) {
            return true;
        }
        try {
            File file = new File(MglStorageUtils.getExtCacheDir(context, null), "debug.flag");
            if (file.exists()) {
                BdpLogger.i("DebugUtil", "debug.flag exists");
                return LIZ(file.getAbsolutePath());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.min1.uti.DebugUtil", "shouldDebug", "java/lang/Throwable", ProfileManager.VERSION);
            AppBrandLogger.e("DebugUtil", "shouldDebug", th.getStackTrace());
        }
        if (C485420Iu1.LIZ(false, GameSettings.BDP_AGGRESSIVE_LOG_REPORT, GameSettings.BdpAggressivLogReport.ENABLE_ALOG_DEBUG)) {
            return true;
        }
        return false;
    }

    public static void LIZJ(String str, Object... objArr) {
        LIZIZ();
        AppBrandLogger.e(str, objArr);
    }

    public static void LIZLLL(String str, Object... objArr) {
        LIZIZ();
        AppBrandLogger.e(str, objArr);
    }
}
