package X;

import android.media.ExifInterface;
import android.net.Uri;
import android.os.Build;
import bytedance.io.BdFileSystem;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.InputStream;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zGC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1893330zGC {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(ExifInterface exifInterface, String str) {
        if (HeliosOptimize.shouldSkip(100020, exifInterface)) {
            return exifInterface.getAttribute(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(100020, exifInterface, objArr)) {
            return exifInterface.getAttribute(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1473919259);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100020, "android/media/ExifInterface", "getAttribute", exifInterface, objArr, "java.lang.String", extraInfo);
        return resultPreInvoke.isIntercept() ? (String) resultPreInvoke.getReturnValue() : exifInterface.getAttribute(str);
    }

    public static void LIZJ(String str) {
        try {
            ExifInterface exifInterface = new ExifInterface(str);
            exifInterface.setAttribute("Model", null);
            exifInterface.setAttribute("Make", null);
            exifInterface.setAttribute("GPSLatitude", null);
            exifInterface.setAttribute("GPSLongitude", null);
            exifInterface.setAttribute("GPSAltitude", null);
            exifInterface.setAttribute("GPSAltitudeRef", null);
            exifInterface.setAttribute("GPSLatitudeRef", null);
            exifInterface.setAttribute("GPSLongitudeRef", null);
            exifInterface.saveAttributes();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.mediaselectpage.sender.ut.exi5", "removePrivacyFromFile", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static boolean LIZIZ(String pathOrUri) {
        InputStream inputStream;
        ExifInterface exifInterface;
        try {
            Intrinsics.checkNotNullParameter(pathOrUri, "pathOrUri");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.mediaselectpage.sender.ut.exi5", "needRemovePrivacy", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (!C526500Ke5.LIZ(pathOrUri, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"image/jpeg", "image/jpg"}))) {
            return false;
        }
        if (C1900090zR6.LJIILL(pathOrUri)) {
            exifInterface = new ExifInterface(pathOrUri);
        } else {
            try {
                inputStream = BdFileSystem.getInputStream(C1740710vI2.LIZJ(), Uri.parse(pathOrUri));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.sender.ut.exi5", "needRemovePrivacy", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                inputStream = null;
            }
            if (inputStream == null || Build.VERSION.SDK_INT < 24) {
                exifInterface = new ExifInterface(C1900090zR6.LJIIJ(C1740710vI2.LIZJ(), pathOrUri));
                if (inputStream != null) {
                }
            } else {
                exifInterface = new ExifInterface(inputStream);
            }
            inputStream.close();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            if (exifInterface.hasAttribute("GPSLatitude") || exifInterface.hasAttribute("GPSLongitude") || exifInterface.hasAttribute("GPSAltitude") || exifInterface.hasAttribute("GPSLatitudeRef") || exifInterface.hasAttribute("GPSLongitudeRef") || exifInterface.hasAttribute("GPSAltitudeRef") || exifInterface.hasAttribute("Make") || exifInterface.hasAttribute("Model")) {
                return true;
            }
        } else {
            String strLIZ = LIZ(exifInterface, "GPSLatitude");
            if (strLIZ != null && strLIZ.length() != 0) {
                return true;
            }
            String strLIZ2 = LIZ(exifInterface, "GPSLongitude");
            if (strLIZ2 != null && strLIZ2.length() != 0) {
                return true;
            }
            String strLIZ3 = LIZ(exifInterface, "GPSAltitude");
            if (strLIZ3 != null && strLIZ3.length() != 0) {
                return true;
            }
            String strLIZ4 = LIZ(exifInterface, "GPSLatitudeRef");
            if (strLIZ4 != null && strLIZ4.length() != 0) {
                return true;
            }
            String strLIZ5 = LIZ(exifInterface, "GPSLongitudeRef");
            if (strLIZ5 != null && strLIZ5.length() != 0) {
                return true;
            }
            String strLIZ6 = LIZ(exifInterface, "GPSAltitudeRef");
            if (strLIZ6 != null && strLIZ6.length() != 0) {
                return true;
            }
            String strLIZ7 = LIZ(exifInterface, "Make");
            if (strLIZ7 != null && strLIZ7.length() != 0) {
                return true;
            }
            String strLIZ8 = LIZ(exifInterface, "Model");
            if (strLIZ8 != null && strLIZ8.length() != 0) {
                return true;
            }
        }
        return false;
    }
}
