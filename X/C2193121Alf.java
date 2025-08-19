package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.dsp.common.utils.DiversionFromAction;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Alf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2193121Alf {
    public final DiversionFromAction LIZ;
    public final DirectToLunaType LIZIZ;
    public final DirectToLunaClickArea LIZJ;
    public final C2193131Alg LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2193121Alf)) {
            return false;
        }
        C2193121Alf c2193121Alf = (C2193121Alf) obj;
        return this.LIZ == c2193121Alf.LIZ && this.LIZIZ == c2193121Alf.LIZIZ && this.LIZJ == c2193121Alf.LIZJ && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.LIZLLL, c2193121Alf.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        DirectToLunaClickArea directToLunaClickArea = this.LIZJ;
        int iHashCode2 = (iHashCode + (directToLunaClickArea == null ? 0 : directToLunaClickArea.hashCode())) * 31 * 31;
        C2193131Alg c2193131Alg = this.LIZLLL;
        return iHashCode2 + (c2193131Alg != null ? c2193131Alg.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniLunaDiversionParams(fromAction=");
        sb.append(this.LIZ);
        sb.append(", directType=");
        sb.append(this.LIZIZ);
        sb.append(", clickArea=");
        sb.append(this.LIZJ);
        sb.append(", popupData=");
        sb.append((Object) null);
        sb.append(", songData=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2193121Alf(DiversionFromAction fromAction, DirectToLunaType directType, DirectToLunaClickArea directToLunaClickArea, C2193131Alg c2193131Alg, int i) {
        directToLunaClickArea = (i & 4) != 0 ? null : directToLunaClickArea;
        c2193131Alg = (i & 16) != 0 ? null : c2193131Alg;
        Intrinsics.checkNotNullParameter(fromAction, "fromAction");
        Intrinsics.checkNotNullParameter(directType, "directType");
        this.LIZ = fromAction;
        this.LIZIZ = directType;
        this.LIZJ = directToLunaClickArea;
        this.LIZLLL = c2193131Alg;
    }
}
