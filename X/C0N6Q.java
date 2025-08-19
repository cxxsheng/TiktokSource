package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N6Q, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N6Q {
    public final boolean LIZ;
    public final MutableLiveData<Integer> LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final MutableLiveData<Map<String, String>> LJ;
    public final MutableLiveData<C583870MoQ> LJFF;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0N6Q) {
            return CheckNpe.checkEqual(((C0N6Q) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TabModel:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C0N6Q(boolean z, MutableLiveData<Integer> topOffset, int i, String ecomSceneId, MutableLiveData<Map<String, String>> schemaLandingParam, MutableLiveData<C583870MoQ> skinConfigModel) {
        Intrinsics.checkNotNullParameter(topOffset, "topOffset");
        Intrinsics.checkNotNullParameter(ecomSceneId, "ecomSceneId");
        Intrinsics.checkNotNullParameter(schemaLandingParam, "schemaLandingParam");
        Intrinsics.checkNotNullParameter(skinConfigModel, "skinConfigModel");
        this.LIZ = z;
        this.LIZIZ = topOffset;
        this.LIZJ = i;
        this.LIZLLL = ecomSceneId;
        this.LJ = schemaLandingParam;
        this.LJFF = skinConfigModel;
    }
}
