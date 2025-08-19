package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.google.gson.annotations.SerializedName;

@ABKey("jato_act_leak_repair_config")
/* renamed from: X.0jCG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1275850jCG {
    public static final boolean LIZ;
    public static final String[] LIZIZ;
    public static final long LIZJ;
    public static final long LIZLLL;
    public static final int LJ;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Object obj = new Object() { // from class: X.0jCH

            @SerializedName("isLeakFixEnabled")
            public final boolean LIZ;

            @SerializedName("leakCheckInterval")
            public final long LIZIZ;

            @SerializedName("leakObjDuration")
            public final long LIZJ;

            @SerializedName("enableConfigFlags")
            public final int LIZLLL;

            @SerializedName("actWhiteList")
            public final String[] LJ = new String[0];

            public final String[] LIZ() {
                return this.LJ;
            }

            public final int LIZIZ() {
                return this.LIZLLL;
            }

            public final long LIZJ() {
                return this.LIZIZ;
            }

            public final long LIZLLL() {
                return this.LIZJ;
            }

            public final boolean LJ() {
                return this.LIZ;
            }
        };
        C1275860jCH c1275860jCH = (C1275860jCH) ABManager.getInstance().getValueSafely(true, "jato_act_leak_repair_config", 31744, C1275860jCH.class, obj);
        C1275860jCH c1275860jCH2 = obj;
        if (c1275860jCH != null) {
            c1275860jCH2 = c1275860jCH;
        }
        LIZ = c1275860jCH2.LJ();
        LIZIZ = c1275860jCH2.LIZ();
        LIZJ = c1275860jCH2.LIZJ();
        LIZLLL = c1275860jCH2.LIZLLL();
        LJ = c1275860jCH2.LIZIZ();
    }
}
