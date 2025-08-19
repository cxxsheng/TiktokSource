package X;

import android.graphics.BitmapFactory;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.io.File;
import java.io.FileInputStream;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oXC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1481030oXC {
    public static boolean LIZ(String path) throws Throwable {
        Intrinsics.checkNotNullParameter(path, "path");
        try {
            FileInputStream fileInputStream = new FileInputStream(path);
            Throwable th = null;
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(fileInputStream, null, options);
                if (307 <= options.outWidth && 512 <= options.outHeight) {
                    if (new File(path).length() > C1481040oXD.LIZ.getValue().intValue() * 1024) {
                        ToastUtil.centerToast(R.string.__res_0x7f11aa36);
                        CloseableKt.closeFinally(fileInputStream, null);
                        return false;
                    }
                    CloseableKt.closeFinally(fileInputStream, null);
                    return true;
                }
                ToastUtil.centerToast(R.string.__res_0x7f11aa37);
                CloseableKt.closeFinally(fileInputStream, null);
                return false;
            } catch (Throwable th2) {
                try {
                    CatcherTrace.reportThrowable(th2, "c.b.a.li.w.cro2.cus11", "isvalim", "java/lang/Throwable", ProfileManager.VERSION);
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th2;
                        CloseableKt.closeFinally(fileInputStream, th);
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.w.cro2.cus11", "isvalim", "java/lang/Exception", ProfileManager.VERSION);
            return true;
        }
    }
}
