package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GFx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C416820GFx {
    public final int LIZ;
    public final String LIZIZ;
    public final AICreationTaskInfo LIZJ;
    public final C0GG2 LIZLLL;
    public final AigcProcessTaskInfoResponse LJ;
    public final C416530GEu LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C416820GFx)) {
            return false;
        }
        C416820GFx c416820GFx = (C416820GFx) obj;
        return this.LIZ == c416820GFx.LIZ && Intrinsics.areEqual(this.LIZIZ, c416820GFx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c416820GFx.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c416820GFx.LIZLLL) && Intrinsics.areEqual(this.LJ, c416820GFx.LJ) && Intrinsics.areEqual(this.LJFF, c416820GFx.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse = this.LJ;
        return ((iHashCode + (aigcProcessTaskInfoResponse == null ? 0 : aigcProcessTaskInfoResponse.hashCode())) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AigcTaskModel(scene=");
        sb.append(this.LIZ);
        sb.append(", querySource=");
        sb.append(this.LIZIZ);
        sb.append(", taskInfo=");
        sb.append(this.LIZJ);
        sb.append(", startTag=");
        sb.append(this.LIZLLL);
        sb.append(", queryResponse=");
        sb.append(this.LJ);
        sb.append(", updateConfig=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C416820GFx(int i, String querySource, AICreationTaskInfo taskInfo, C0GG2 startTag, AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse, C416530GEu updateConfig) {
        Intrinsics.checkNotNullParameter(querySource, "querySource");
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        Intrinsics.checkNotNullParameter(startTag, "startTag");
        Intrinsics.checkNotNullParameter(updateConfig, "updateConfig");
        this.LIZ = i;
        this.LIZIZ = querySource;
        this.LIZJ = taskInfo;
        this.LIZLLL = startTag;
        this.LJ = aigcProcessTaskInfoResponse;
        this.LJFF = updateConfig;
    }
}
