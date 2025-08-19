package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.0IUw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471670IUw {

    @SerializedName("input")
    public final Map<String, Object> LIZ;

    @SerializedName("used_state_params")
    public final Map<String, Object> LIZIZ;

    @SerializedName("output")
    public C471650IUu LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C471670IUw) {
            return CheckNpe.checkEqual(((C471670IUw) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EngineData:%s,%s,%s", LIZ());
    }

    public final C471650IUu LIZIZ() {
        return this.LIZJ;
    }

    public final void LIZJ(C471650IUu c471650IUu) {
        this.LIZJ = c471650IUu;
    }

    public C471670IUw(Map<String, Object> map, Map<String, Object> map2, C471650IUu c471650IUu) {
        this.LIZ = map;
        this.LIZIZ = map2;
        this.LIZJ = c471650IUu;
    }
}
