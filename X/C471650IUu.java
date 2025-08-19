package X;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* renamed from: X.0IUu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471650IUu {

    @SerializedName(Scene.SCENE_SERVICE)
    public final String LIZ;

    @SerializedName("code")
    public final int LIZIZ;

    @SerializedName("strategies")
    public final List<String> LIZJ;

    @SerializedName("hit_rules")
    public List<C471660IUv> LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C471650IUu) {
            return CheckNpe.checkEqual(((C471650IUu) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EngineOutputData:%s,%s,%s,%s", LIZIZ());
    }

    public final List<C471660IUv> LIZ() {
        return this.LIZLLL;
    }

    public final List<String> LIZJ() {
        return this.LIZJ;
    }

    public C471650IUu(String str, int i, List<String> list, List<C471660IUv> list2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = list;
        this.LIZLLL = list2;
    }
}
