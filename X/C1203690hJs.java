package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.google.gson.annotations.SerializedName;

@ABKey("search_ai_inspiration_agent_config")
/* renamed from: X.0hJs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1203690hJs {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;
    public static final boolean LJ;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Object obj = new Object() { // from class: X.0hJt

            @SerializedName("search_ai_inspiration_agent_title")
            public final String LIZ = "灵感";

            @SerializedName("search_ai_inspiration_agent_icon")
            public final String LIZIZ = "https://p1-tt.byteimg.com/img/tos-cn-i-tt/f5549b0437f14300b4184af75821d5d6~tplv-obj.png";

            @SerializedName("search_ai_inspiration_agent_method")
            public final String LIZJ = "agent_inspiration";

            @SerializedName("search_ai_inspiration_agent_icon_dark")
            public final String LIZLLL = "https://p1-tt.byteimg.com/img/tos-cn-i-tt/f5549b0437f14300b4184af75821d5d6~tplv-obj.png";

            @SerializedName("should_highlight")
            public final boolean LJ;

            public final String LIZ() {
                return this.LIZIZ;
            }

            public final String LIZIZ() {
                return this.LIZLLL;
            }

            public final String LIZJ() {
                return this.LIZJ;
            }

            public final String LIZLLL() {
                return this.LIZ;
            }

            public final boolean LJ() {
                return this.LJ;
            }
        };
        C1203700hJt c1203700hJt = (C1203700hJt) ABManager.getInstance().getValueSafely(true, "search_ai_inspiration_agent_config", 31744, C1203700hJt.class, obj);
        C1203700hJt c1203700hJt2 = obj;
        if (c1203700hJt != null) {
            c1203700hJt2 = c1203700hJt;
        }
        LIZ = c1203700hJt2.LIZLLL();
        LIZIZ = c1203700hJt2.LIZ();
        LIZJ = c1203700hJt2.LIZIZ();
        LIZLLL = c1203700hJt2.LIZJ();
        LJ = c1203700hJt2.LJ();
    }
}
