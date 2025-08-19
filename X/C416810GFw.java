package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aigc.LocalAigcProcessResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GFw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C416810GFw {
    public int LIZ;
    public String LIZIZ;
    public AICreationTaskInfo LIZJ;
    public C0GG2 LIZLLL;
    public AigcProcessTaskInfoResponse LJ;
    public final LocalAigcProcessResponse LJFF;
    public Effect LJI;
    public C416530GEu LJII;
    public final int LJIIIIZZ;

    public C416810GFw() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C416810GFw)) {
            return false;
        }
        C416810GFw c416810GFw = (C416810GFw) obj;
        return this.LIZ == c416810GFw.LIZ && Intrinsics.areEqual(this.LIZIZ, c416810GFw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c416810GFw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c416810GFw.LIZLLL) && Intrinsics.areEqual(this.LJ, c416810GFw.LJ) && Intrinsics.areEqual(this.LJFF, c416810GFw.LJFF) && Intrinsics.areEqual(this.LJI, c416810GFw.LJI) && Intrinsics.areEqual(this.LJII, c416810GFw.LJII) && this.LJIIIIZZ == c416810GFw.LJIIIIZZ;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        AICreationTaskInfo aICreationTaskInfo = this.LIZJ;
        int iHashCode2 = (((iHashCode + (aICreationTaskInfo == null ? 0 : aICreationTaskInfo.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31;
        AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse = this.LJ;
        int iHashCode3 = (((iHashCode2 + (aigcProcessTaskInfoResponse == null ? 0 : aigcProcessTaskInfoResponse.hashCode())) * 31) + this.LJFF.hashCode()) * 31;
        Effect effect = this.LJI;
        return ((((iHashCode3 + (effect != null ? effect.hashCode() : 0)) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AigcTaskShareData(scene=");
        sb.append(this.LIZ);
        sb.append(", querySource=");
        sb.append(this.LIZIZ);
        sb.append(", taskInfo=");
        sb.append(this.LIZJ);
        sb.append(", startTag=");
        sb.append(this.LIZLLL);
        sb.append(", queryResponse=");
        sb.append(this.LJ);
        sb.append(", taskResult=");
        sb.append(this.LJFF);
        sb.append(", taskEffect=");
        sb.append(this.LJI);
        sb.append(", updateConfig=");
        sb.append(this.LJII);
        sb.append(", statusCode=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C416810GFw(int i) {
        C0GG0 startTag = C0GG0.LIZ;
        LocalAigcProcessResponse localAigcProcessResponse = new LocalAigcProcessResponse(null, null, MapsKt__MapsKt.emptyMap(), null, null, null, null, null);
        C416530GEu c416530GEu = new C416530GEu(false, false, false, 15);
        Intrinsics.checkNotNullParameter(startTag, "startTag");
        this.LIZ = -1;
        this.LIZIZ = "";
        this.LIZJ = null;
        this.LIZLLL = startTag;
        this.LJ = null;
        this.LJFF = localAigcProcessResponse;
        this.LJI = null;
        this.LJII = c416530GEu;
        this.LJIIIIZZ = 0;
    }
}
