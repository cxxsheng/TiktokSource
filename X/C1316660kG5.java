package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kG5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1316660kG5 {
    public static final String LIZ(String str, String def) {
        Intrinsics.checkNotNullParameter(def, "def");
        if (str != null && str.length() > 0) {
            return str;
        }
        return def;
    }

    public static final C1316670kG6 LIZIZ(C1316640kG3 c1316640kG3, String defMainTitle, String defSubTitle, String defLaterRemindText) {
        Intrinsics.checkNotNullParameter(defMainTitle, "defMainTitle");
        Intrinsics.checkNotNullParameter(defSubTitle, "defSubTitle");
        Intrinsics.checkNotNullParameter(defLaterRemindText, "defLaterRemindText");
        if (c1316640kG3 != null) {
            return new C1316670kG6(LIZ(c1316640kG3.LIZLLL(), defMainTitle), LIZ(c1316640kG3.LJ(), defSubTitle), LIZ(c1316640kG3.LIZ(), "更多设置"), LIZ(c1316640kG3.LIZIZ(), "忽略本次"), LIZ(c1316640kG3.LIZJ(), defLaterRemindText));
        }
        return new C1316670kG6(defMainTitle, defSubTitle, "更多设置", "忽略本次", defLaterRemindText);
    }
}
