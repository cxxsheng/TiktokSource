package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Xaq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C855730Xaq {
    public static final C855730Xaq LIZJ = new C855730Xaq();
    public final Keva LIZ = Keva.getRepo("general_setting_status_save");
    public String LIZIZ = null;

    public final String LIZJ() {
        if (this.LIZIZ == null) {
            String strRelease = "_has_fav_folder";
            if (C10W6.LIZJ() != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C10W6.LIZJ().getSecUid());
                sb.append("_has_fav_folder");
                strRelease = StringBuilderCache.release(sb);
            }
            this.LIZIZ = strRelease;
        }
        return this.LIZIZ;
    }

    public final void LJFF(Boolean bool) {
        if (bool == null) {
            this.LIZ.erase(LIZJ());
        } else {
            this.LIZ.storeBoolean(LIZJ(), bool.booleanValue());
        }
    }

    public final int LIZ(int i, String str) {
        return this.LIZ.getInt(str, i);
    }

    public final String LIZIZ(String str, String str2) {
        return this.LIZ.getString(str, str2);
    }

    public final void LIZLLL(int i, String str) {
        this.LIZ.storeInt(str, i);
    }

    public final void LJ(String str, String str2) {
        this.LIZ.storeString(str, str2);
    }
}
