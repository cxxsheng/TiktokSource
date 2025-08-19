package X;

import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zWn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1903620zWn {
    public static final /* synthetic */ int LJI = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final Set<String> LJ;
    public final Function2<SsResponse<?>, String, Unit> LJFF;

    public C1903620zWn() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ), this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1903620zWn) {
            return CheckNpe.checkEqual(((C1903620zWn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PoiPreRequestParams:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1903620zWn(String scene, String method, long j, Function2 getDataCallBack) {
        Set<String> matchRule = SetsKt__SetsKt.emptySet();
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(matchRule, "matchRule");
        Intrinsics.checkNotNullParameter(getDataCallBack, "getDataCallBack");
        this.LIZ = scene;
        this.LIZIZ = method;
        this.LIZJ = j;
        this.LIZLLL = "PERFECT_MATCH";
        this.LJ = matchRule;
        this.LJFF = getDataCallBack;
    }
}
