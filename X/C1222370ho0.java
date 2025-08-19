package X;

import android.widget.FrameLayout;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import org.json.JSONObject;

/* renamed from: X.0ho0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1222370ho0 {
    public final FrameLayout LIZ;
    public final JSONObject LIZIZ;
    public final String LIZJ;

    public C1222370ho0() {
        this(null, null, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1222370ho0) {
            return CheckNpe.checkEqual(((C1222370ho0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LuckySceneExtra:%s,%s,%s", LIZ());
    }

    public C1222370ho0(FrameLayout frameLayout, JSONObject jSONObject, int i) {
        frameLayout = (i & 1) != 0 ? null : frameLayout;
        jSONObject = (i & 2) != 0 ? null : jSONObject;
        this.LIZ = frameLayout;
        this.LIZIZ = jSONObject;
        this.LIZJ = null;
    }
}
