package X;

import com.bytedance.sdk.xbridge.cn.auth.bean.AuthBridgeAccess;
import com.bytedance.sdk.xbridge.cn.auth.bean.FeAuthConfigSource;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pbk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1522290pbk {
    public AuthBridgeAccess LIZ;
    public Set<String> LIZIZ;
    public Set<String> LIZJ;
    public int LIZLLL;
    public Map<String, C320100CZx> LJ;
    public String LJFF;
    public FeAuthConfigSource LJI;

    public C1522290pbk() {
        this(null, null, NitaOptAB.OPEN_ALL);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL), this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1522290pbk) {
            return CheckNpe.checkEqual(((C1522290pbk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeAuthConfig:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final void LIZIZ(String authFeId, C1522300pbl c1522300pbl, FeAuthConfigSource updateSource) {
        Intrinsics.checkNotNullParameter(authFeId, "authFeId");
        Intrinsics.checkNotNullParameter(updateSource, "updateSource");
        this.LJFF = authFeId;
        this.LIZ = c1522300pbl.LIZLLL;
        this.LIZIZ = CollectionsKt___CollectionsKt.toSet(c1522300pbl.LJ);
        this.LIZJ = CollectionsKt___CollectionsKt.toSet(c1522300pbl.LJFF);
        this.LIZLLL = c1522300pbl.LJII;
        Map<String, C320100CZx> mapEmptyMap = c1522300pbl.LJI;
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        this.LJ = mapEmptyMap;
        this.LJI = updateSource;
    }

    public C1522290pbk(AuthBridgeAccess access, FeAuthConfigSource source, int i) {
        Set<String> includedMethods;
        Set<String> excludedMethods;
        Map<String, C320100CZx> methodCallLimits;
        access = (i & 1) != 0 ? AuthBridgeAccess.PUBLIC : access;
        if ((i & 2) != 0) {
            includedMethods = SetsKt__SetsKt.emptySet();
        } else {
            includedMethods = null;
        }
        if ((i & 4) != 0) {
            excludedMethods = SetsKt__SetsKt.emptySet();
        } else {
            excludedMethods = null;
        }
        if ((i & 16) != 0) {
            methodCallLimits = MapsKt__MapsKt.emptyMap();
        } else {
            methodCallLimits = null;
        }
        String feId = (i & 32) != 0 ? "0" : null;
        source = (i & 64) != 0 ? FeAuthConfigSource.UN_KNOWN : source;
        Intrinsics.checkNotNullParameter(access, "access");
        Intrinsics.checkNotNullParameter(includedMethods, "includedMethods");
        Intrinsics.checkNotNullParameter(excludedMethods, "excludedMethods");
        Intrinsics.checkNotNullParameter(methodCallLimits, "methodCallLimits");
        Intrinsics.checkNotNullParameter(feId, "feId");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = access;
        this.LIZIZ = includedMethods;
        this.LIZJ = excludedMethods;
        this.LIZLLL = 0;
        this.LJ = methodCallLimits;
        this.LJFF = feId;
        this.LJI = source;
    }
}
