package X;

import android.app.Activity;
import android.app.Application;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import java.io.File;

/* renamed from: X.0HCn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C441420HCn {
    public final Application LIZ;
    public C441540HCz LIZIZ;
    public final File LIZJ;

    public C441420HCn(Application application, boolean z) {
        this.LIZ = application;
        this.LIZJ = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(application), "process_activity.lock");
    }

    public static boolean LIZ(Activity activity, String str) {
        if (!TextUtils.isEmpty(str) && !TextUtils.equals(str, activity.getPackageName())) {
            return true;
        }
        return false;
    }
}
