package X;

import com.bytedance.android.livesdk.link.model.ISurvivalInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16vw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20975716vw {
    public final InterfaceC20910516lQ LIZ;
    public final ISurvivalInfo LIZIZ;
    public final AbstractC20930516oe LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20975716vw)) {
            return false;
        }
        C20975716vw c20975716vw = (C20975716vw) obj;
        return Intrinsics.areEqual(this.LIZ, c20975716vw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20975716vw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20975716vw.LIZJ) && this.LIZLLL == c20975716vw.LIZLLL;
    }

    public final int hashCode() {
        InterfaceC20910516lQ interfaceC20910516lQ = this.LIZ;
        int iHashCode = (interfaceC20910516lQ == null ? 0 : interfaceC20910516lQ.hashCode()) * 31;
        ISurvivalInfo iSurvivalInfo = this.LIZIZ;
        return ((((iHashCode + (iSurvivalInfo != null ? iSurvivalInfo.hashCode() : 0)) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        String strLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StageInfo(survivalInfo=");
        ISurvivalInfo iSurvivalInfo = this.LIZIZ;
        if (iSurvivalInfo != null) {
            strLIZ = C0PH7.LIZ(iSurvivalInfo);
        } else {
            strLIZ = null;
        }
        sb.append(strLIZ);
        sb.append(", toPKStage=");
        sb.append(this.LIZJ);
        sb.append(", isOnceMore=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static C20975716vw LIZ(C20975716vw c20975716vw, ISurvivalInfo iSurvivalInfo) {
        InterfaceC20910516lQ interfaceC20910516lQ = c20975716vw.LIZ;
        AbstractC20930516oe toPKStage = c20975716vw.LIZJ;
        boolean z = c20975716vw.LIZLLL;
        Intrinsics.checkNotNullParameter(toPKStage, "toPKStage");
        return new C20975716vw(interfaceC20910516lQ, iSurvivalInfo, toPKStage, z);
    }

    public C20975716vw(InterfaceC20910516lQ interfaceC20910516lQ, ISurvivalInfo iSurvivalInfo, AbstractC20930516oe toPKStage, boolean z) {
        Intrinsics.checkNotNullParameter(toPKStage, "toPKStage");
        this.LIZ = interfaceC20910516lQ;
        this.LIZIZ = iSurvivalInfo;
        this.LIZJ = toPKStage;
        this.LIZLLL = z;
    }
}
