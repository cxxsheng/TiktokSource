package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.aweme.creative.NleCoverEditDraftModel;

/* renamed from: X.0U0S, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U0S {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final NleCoverEditDraftModel LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DraftStatusLiveDataModel(hasDraft=");
        sb.append(this.LIZ);
        sb.append(", isSuccess=");
        sb.append(this.LIZIZ);
        sb.append(", nleCoverEditDraftModel=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0U0S(boolean z, boolean z2, NleCoverEditDraftModel nleCoverEditDraftModel) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = nleCoverEditDraftModel;
    }
}
