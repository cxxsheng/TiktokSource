package X;

import com.bytedance.gamecp.cloudgame_impl.hybrid.CGLynxContainerLevel;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CGLynxContainerOrientation;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CGLynxContainerType;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CGLynxFallBackType;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.126B, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C126B {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public Map<String, String> LIZLLL;
    public final CGLynxContainerLevel LJ;
    public final CGLynxContainerType LJFF;
    public final CGLynxContainerOrientation LJI;
    public final boolean LJII;
    public final CGLynxFallBackType LJIIIIZZ;
    public final boolean LJIIIZ;
    public final boolean LJIIJ;
    public final boolean LJIIJJI;
    public final AnonymousClass1290 LJIIL;

    public C126B() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C126B)) {
            return false;
        }
        C126B c126b = (C126B) obj;
        return Intrinsics.areEqual(this.LIZ, c126b.LIZ) && Intrinsics.areEqual(this.LIZIZ, c126b.LIZIZ) && this.LIZJ == c126b.LIZJ && Intrinsics.areEqual(this.LIZLLL, c126b.LIZLLL) && this.LJ == c126b.LJ && this.LJFF == c126b.LJFF && this.LJI == c126b.LJI && this.LJII == c126b.LJII && this.LJIIIIZZ == c126b.LJIIIIZZ && this.LJIIIZ == c126b.LJIIIZ && this.LJIIJ == c126b.LJIIJ && this.LJIIJJI == c126b.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c126b.LJIIL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (((((((((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + (this.LJII ? 1231 : 1237)) * 31) + this.LJIIIIZZ.hashCode()) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31;
        AnonymousClass1290 anonymousClass1290 = this.LJIIL;
        return iHashCode2 + (anonymousClass1290 != null ? anonymousClass1290.hashCode() : 0);
    }

    public final String toString() {
        return "CGLynxConfig(lynxSchema=" + this.LIZ + ", businessTag=" + this.LIZIZ + ", isTouchable=" + this.LIZJ + ", customSchemaParam=" + this.LIZLLL + ", containerLevel=" + this.LJ + ", containerType=" + this.LJFF + ", containerOrientation=" + this.LJI + ", enableCache=" + this.LJII + ", fallbackActionType=" + this.LJIIIIZZ + ", enablePerformanceData=" + this.LJIIIZ + ", isPreload=" + this.LJIIJ + ", forbidRightBack=" + this.LJIIJJI + ", dialogListener=" + this.LJIIL + ')';
    }

    public C126B(String lynxSchema, String str, boolean z, Map customSchemaParam, CGLynxContainerLevel containerLevel, CGLynxContainerType containerType, CGLynxContainerOrientation containerOrientation, boolean z2, CGLynxFallBackType fallbackActionType, boolean z3, boolean z4, boolean z5, C126K c126k, int i) {
        str = (i & 2) != 0 ? null : str;
        z = (i & 4) != 0 ? true : z;
        customSchemaParam = (i & 8) != 0 ? MapsKt__MapsKt.emptyMap() : customSchemaParam;
        containerLevel = (i & 16) != 0 ? CGLynxContainerLevel.UNKNOWN : containerLevel;
        containerType = (i & 32) != 0 ? CGLynxContainerType.CLOUD_CONTAINER : containerType;
        containerOrientation = (i & 64) != 0 ? CGLynxContainerOrientation.PORTRAIT : containerOrientation;
        z2 = (i & 128) != 0 ? false : z2;
        fallbackActionType = (i & 256) != 0 ? CGLynxFallBackType.NONE : fallbackActionType;
        z3 = (i & 512) != 0 ? false : z3;
        z4 = (i & 1024) != 0 ? false : z4;
        boolean z6 = (i & 2048) == 0 ? z5 : false;
        C126K c126k2 = (i & 4096) == 0 ? c126k : null;
        Intrinsics.checkNotNullParameter(lynxSchema, "lynxSchema");
        Intrinsics.checkNotNullParameter(customSchemaParam, "customSchemaParam");
        Intrinsics.checkNotNullParameter(containerLevel, "containerLevel");
        Intrinsics.checkNotNullParameter(containerType, "containerType");
        Intrinsics.checkNotNullParameter(containerOrientation, "containerOrientation");
        Intrinsics.checkNotNullParameter(fallbackActionType, "fallbackActionType");
        this.LIZ = lynxSchema;
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = customSchemaParam;
        this.LJ = containerLevel;
        this.LJFF = containerType;
        this.LJI = containerOrientation;
        this.LJII = z2;
        this.LJIIIIZZ = fallbackActionType;
        this.LJIIIZ = z3;
        this.LJIIJ = z4;
        this.LJIIJJI = z6;
        this.LJIIL = c126k2;
    }
}
