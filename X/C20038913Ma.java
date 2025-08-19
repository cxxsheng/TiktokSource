package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Ma, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20038913Ma {
    public final String LIZ;
    public final List<SimBitRate> LIZIZ;
    public final SimVideoUrlModel LIZJ;
    public final C13OM LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20038913Ma)) {
            return false;
        }
        C20038913Ma c20038913Ma = (C20038913Ma) obj;
        return Intrinsics.areEqual(this.LIZ, c20038913Ma.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20038913Ma.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20038913Ma.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20038913Ma.LIZLLL) && this.LJ == c20038913Ma.LJ;
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        C13OM c13om = this.LIZLLL;
        return ((iHashCode + (c13om == null ? 0 : c13om.hashCode())) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnhanceRequest(sourceId=");
        sb.append(this.LIZ);
        sb.append(", brList=");
        sb.append(this.LIZIZ);
        sb.append(", vm=");
        sb.append(this.LIZJ);
        sb.append(", dashVideoModel=");
        sb.append(this.LIZLLL);
        sb.append(", isDash=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C20038913Ma(String sourceId, List<? extends SimBitRate> brList, SimVideoUrlModel vm, C13OM c13om, boolean z) {
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        Intrinsics.checkNotNullParameter(brList, "brList");
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.LIZ = sourceId;
        this.LIZIZ = brList;
        this.LIZJ = vm;
        this.LIZLLL = c13om;
        this.LJ = z;
    }
}
