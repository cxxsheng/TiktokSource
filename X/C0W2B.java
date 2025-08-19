package X;

import com.bytedance.keva.Keva;

/* renamed from: X.0W2B, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W2B {
    public static final C0W2B LIZIZ = new C0W2B();
    public final Keva LIZ = Keva.getRepo("mutual_friend_comment_setting_status");

    public final Boolean LIZ() {
        boolean z = false;
        if (this.LIZ.getInt("show_mutual_friend_comment_button", 0) == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public final Boolean LIZIZ() {
        boolean z = false;
        if (this.LIZ.getInt("mutual_friend_comment", 0) == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
