package X;

import O.O;
import Y.AObjectS127S0000000_35;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.content.FileProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.io.File;
import java.io.IOException;

/* renamed from: X.0wLY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1781330wLY {
    public static String LIZ = "com.ss.android.uri.key";
    public static final String[] LIZIZ = {"com.google.android.packageinstaller", "com.android.hwcamera", "com.android.gallery3d"};
    public static final InterfaceC1781310wLW LIZJ;

    static {
        if (Build.VERSION.SDK_INT < 24) {
            LIZJ = new InterfaceC1781310wLW() { // from class: X.0wLX
                @Override // X.InterfaceC1781310wLW
                public final Uri LIZ(Context context, File file) {
                    if (file == null) {
                        return null;
                    }
                    return Uri.fromFile(file);
                }
            };
        } else {
            LIZJ = new InterfaceC1781310wLW() { // from class: X.0wLV
                @Override // X.InterfaceC1781310wLW
                public final Uri LIZ(Context context, File file) throws IOException {
                    Uri uriForFile = null;
                    if (context != null && file != null) {
                        if (!file.exists()) {
                            try {
                                file.createNewFile();
                            } catch (IOException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.ut.com136", "gfiuri", "java/io/IOException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                throw new IllegalStateException(O.C("UriParser parse error, the file can't create", file.toString()));
                            }
                        }
                        try {
                            uriForFile = FileProvider.getUriForFile(context, C1781330wLY.LIZ(), file);
                            if (uriForFile != null) {
                                for (String str : C1781330wLY.LIZIZ) {
                                    context.getApplicationContext().grantUriPermission(str, uriForFile, 1);
                                    context.getApplicationContext().grantUriPermission(str, uriForFile, 2);
                                }
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.li.ut.com136", "gfiuri", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                    return uriForFile;
                }
            };
        }
    }

    public static String LIZ() {
        boolean zIsDouyinPreInstall;
        if (ServiceManager.getService(IHostBusiness.class) != null) {
            zIsDouyinPreInstall = ((IHostBusiness) ServiceManager.getService(IHostBusiness.class)).isDouyinPreInstall();
        } else {
            zIsDouyinPreInstall = false;
        }
        String str = (String) AwemePaasTargetUtilsKt.call(new AObjectS127S0000000_35(0));
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String str2 = LIZ;
        if (LiveFlavorUtils.isDylite) {
            return "com.ss.android.ugc.aweme.lite.fileprovider";
        }
        if (!zIsDouyinPreInstall) {
            return str2;
        }
        return "com.ss.android.ugc.aweme.fileprovider";
    }
}
