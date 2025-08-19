package X;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ckl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1028160ckl {
    public static final C1028160ckl LIZ = new C1028160ckl();

    public static String LIZ(String str) {
        if (str == null) {
            return "";
        }
        return LIZIZ(LIZIZ(str, "show_more_button", ProfileManager.VERSION), "copy_link_action", ProfileManager.VERSION);
    }

    public static String LIZIZ(String url, String key, String value) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        C1440650nU4 c1440650nU4 = new C1440650nU4(url);
        c1440650nU4.LIZLLL(key, value);
        String strLJ = c1440650nU4.LJ();
        Intrinsics.checkNotNullExpressionValue(strLJ, "build(...)");
        return strLJ;
    }
}
