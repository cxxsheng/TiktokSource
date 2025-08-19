package X;

import com.bytedance.keva.Keva;

/* renamed from: X.0W1N, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W1N {
    public static final C0W1N LIZIZ = new C0W1N();
    public final Keva LIZ = Keva.getRepo("privacy_user_setting_status_save");

    public final Boolean LIZIZ() {
        boolean z = true;
        if (this.LIZ.getInt("enable_nearby_visible", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public final int LIZ(int i, String str) {
        return this.LIZ.getInt(str, i);
    }

    public final void LIZJ(int i, String str) {
        this.LIZ.storeInt(str, i);
    }
}
