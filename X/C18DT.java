package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18DT, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18DT {
    public final String LIZ;
    public final State LIZIZ;
    public final PublishModel LIZJ;
    public final Object LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18DT)) {
            return false;
        }
        C18DT c18dt = (C18DT) obj;
        return Intrinsics.areEqual(this.LIZ, c18dt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c18dt.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c18dt.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c18dt.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        Object obj = this.LIZLLL;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchTopicPublishStageUpdateEvent(stage=");
        sb.append(this.LIZ);
        sb.append(", state=");
        sb.append(this.LIZIZ);
        sb.append(", model=");
        sb.append(this.LIZJ);
        sb.append(", publishResult=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C18DT(String stage, State state, PublishModel model, Object obj) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = stage;
        this.LIZIZ = state;
        this.LIZJ = model;
        this.LIZLLL = obj;
    }
}
