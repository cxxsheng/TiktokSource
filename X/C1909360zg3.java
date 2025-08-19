package X;

import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

/* renamed from: X.0zg3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1909360zg3 {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;

    public final boolean LIZ() {
        if (this.LIZIZ == 1) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ() {
        if (this.LIZ == 1) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ() {
        if (!LIZJ() && !LIZ()) {
            return false;
        }
        return true;
    }

    public final void LIZLLL(C1910320zhb c1910320zhb) {
        DitoNode ditoNode;
        C1279410jI0 data;
        JsonObject jsonObject;
        JsonObject asJsonObject;
        Integer numValueOf;
        int asInt;
        if (c1910320zhb != null && (ditoNode = c1910320zhb.LIZ) != null && (data = ditoNode.getData()) != null && (jsonObject = data.LIZ) != null && (asJsonObject = jsonObject.getAsJsonObject("ab_params")) != null) {
            JsonElement jsonElement = asJsonObject.get("read_page_optimize");
            Integer numValueOf2 = null;
            if (jsonElement != null) {
                numValueOf = Integer.valueOf(jsonElement.getAsInt());
            } else {
                numValueOf = null;
            }
            JsonElement jsonElement2 = asJsonObject.get("read_user_avatar_align");
            if (jsonElement2 != null) {
                numValueOf2 = Integer.valueOf(jsonElement2.getAsInt());
            }
            if (numValueOf != null) {
                this.LIZ = numValueOf.intValue();
            }
            if (numValueOf2 != null) {
                this.LIZIZ = numValueOf2.intValue();
            }
            JsonElement jsonElement3 = asJsonObject.get("life_video_rate_complete");
            if (jsonElement3 != null) {
                asInt = jsonElement3.getAsInt();
            } else {
                asInt = 0;
            }
            this.LIZJ = asInt;
        }
    }
}
