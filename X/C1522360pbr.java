package X;

import com.bytedance.ies.argus.aspect.eventCenter.FeAuthConfigSource;
import com.bytedance.sdk.xbridge.cn.auth.bean.AuthBridgeAccess;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pbr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1522360pbr {
    public AuthBridgeAccess LIZ;
    public Set<String> LIZIZ;
    public Set<String> LIZJ;
    public int LIZLLL;
    public Map<String, C320100CZx> LJ;
    public String LJFF;
    public FeAuthConfigSource LJI;

    public C1522360pbr() {
        this(null);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL), this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1522360pbr) {
            return CheckNpe.checkEqual(((C1522360pbr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeAuthConfig:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1522360pbr(Object obj) {
        AuthBridgeAccess access = AuthBridgeAccess.PUBLIC;
        Set<String> includedMethods = SetsKt__SetsKt.emptySet();
        Set<String> excludedMethods = SetsKt__SetsKt.emptySet();
        Map<String, C320100CZx> methodCallLimits = MapsKt__MapsKt.emptyMap();
        FeAuthConfigSource source = FeAuthConfigSource.UN_KNOWN;
        Intrinsics.checkNotNullParameter(access, "access");
        Intrinsics.checkNotNullParameter(includedMethods, "includedMethods");
        Intrinsics.checkNotNullParameter(excludedMethods, "excludedMethods");
        Intrinsics.checkNotNullParameter(methodCallLimits, "methodCallLimits");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = access;
        this.LIZIZ = includedMethods;
        this.LIZJ = excludedMethods;
        this.LIZLLL = 0;
        this.LJ = methodCallLimits;
        this.LJFF = "0";
        this.LJI = source;
    }
}
