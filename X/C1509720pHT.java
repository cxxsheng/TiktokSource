package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0pHT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1509720pHT {
    public static final boolean LIZ(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        if (!StringsKt__StringsJVMKt.startsWith(str, "http://", true) && !StringsKt__StringsJVMKt.startsWith(str, "https://", true)) {
            return false;
        }
        return true;
    }

    public static final boolean LIZIZ(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        try {
            Uri.parse(str);
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ad.rif.ut.SchemaUtilKt", "isValidSchema", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }
}
