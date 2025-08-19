package X;

import android.net.Uri;
import com.bytedance.android.anniex.lite.flow.base.dispatch.FlowTaskType;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.TemplateData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pkv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1527980pkv {
    public final FlowTaskType LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Uri LIZLLL;
    public final TemplateData LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1527980pkv)) {
            return false;
        }
        C1527980pkv c1527980pkv = (C1527980pkv) obj;
        return this.LIZ == c1527980pkv.LIZ && Intrinsics.areEqual(this.LIZIZ, c1527980pkv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1527980pkv.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1527980pkv.LIZLLL) && Intrinsics.areEqual(this.LJ, c1527980pkv.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        TemplateData templateData = this.LJ;
        return iHashCode + (templateData == null ? 0 : templateData.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoadFlowTask(taskType=");
        sb.append(this.LIZ);
        sb.append(", bid=");
        sb.append(this.LIZIZ);
        sb.append(", sessionId=");
        sb.append(this.LIZJ);
        sb.append(", uri=");
        sb.append(this.LIZLLL);
        sb.append(", initData=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1527980pkv(FlowTaskType flowTaskType, String str, String str2, Uri uri) {
        this(flowTaskType, str, str2, uri, null);
    }

    public C1527980pkv(FlowTaskType taskType, String bid, String sessionId, Uri uri, TemplateData templateData) {
        Intrinsics.checkNotNullParameter(taskType, "taskType");
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.LIZ = taskType;
        this.LIZIZ = bid;
        this.LIZJ = sessionId;
        this.LIZLLL = uri;
        this.LJ = templateData;
    }
}
