package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.google.gson.annotations.SerializedName;

@ABKey("follow_skylight_update_config")
/* renamed from: X.141t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202410141t {
    public static final boolean LIZ;
    public static final int LIZIZ;
    public static final C202391141a LIZJ;
    public static final int LIZLLL;
    public static final String LJ;
    public static final boolean LJFF;
    public static final boolean LJI;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        boolean z;
        Object obj = new Object() { // from class: X.141u

            @SerializedName("enable")
            public int LIZ;

            @SerializedName("update_cell_style")
            public int LIZIZ;

            @SerializedName("update_cell_insert_strategy")
            public int LIZJ;

            @SerializedName("update_cell_insert_config")
            public C202391141a LIZLLL;

            @SerializedName("capsule_all_watched_text")
            public String LJ = "更新已看完";

            @SerializedName("avoid_live")
            public boolean LJFF;

            @SerializedName("avoid_live_active_user")
            public final boolean LJI;

            public final boolean LIZ() {
                return this.LJFF;
            }

            public final boolean LIZIZ() {
                return this.LJI;
            }

            public final int LIZJ() {
                return this.LIZIZ;
            }

            public final C202391141a LIZLLL() {
                return this.LIZLLL;
            }

            public final int LJ() {
                return this.LIZJ;
            }

            public final String LJFF() {
                return this.LJ;
            }

            public final int LJI() {
                return this.LIZ;
            }
        };
        C202411141u c202411141u = (C202411141u) ABManager.getInstance().getValueSafely(true, "follow_skylight_update_config", 31744, C202411141u.class, obj);
        C202411141u c202411141u2 = obj;
        if (c202411141u != null) {
            c202411141u2 = c202411141u;
        }
        if (c202411141u2.LJI() > 0) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        LIZIZ = c202411141u2.LIZJ();
        LIZJ = c202411141u2.LIZLLL();
        LIZLLL = c202411141u2.LJ();
        LJ = c202411141u2.LJFF();
        LJFF = c202411141u2.LIZ();
        LJI = c202411141u2.LIZIZ();
    }
}
