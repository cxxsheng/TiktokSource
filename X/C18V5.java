package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18V5, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18V5 implements C18UI {
    public final View LIZ;
    public final IFeedViewHolder LIZIZ;
    public final String LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C18V5() {
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18V5)) {
            return false;
        }
        C18V5 c18v5 = (C18V5) obj;
        return Intrinsics.areEqual(this.LIZ, c18v5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c18v5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c18v5.LIZJ);
    }

    public final int hashCode() {
        View view = this.LIZ;
        int iHashCode = (view == null ? 0 : view.hashCode()) * 31;
        IFeedViewHolder iFeedViewHolder = this.LIZIZ;
        return ((iHashCode + (iFeedViewHolder != null ? iFeedViewHolder.hashCode() : 0)) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShowBundle(rootView=");
        sb.append(this.LIZ);
        sb.append(", viewHolder=");
        sb.append(this.LIZIZ);
        sb.append(", showType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C18V5(View view, IFeedViewHolder iFeedViewHolder, String showType) {
        Intrinsics.checkNotNullParameter(showType, "showType");
        this.LIZ = view;
        this.LIZIZ = iFeedViewHolder;
        this.LIZJ = showType;
    }

    public /* synthetic */ C18V5(View view, IFeedViewHolder iFeedViewHolder, String str, int i) {
        this((i & 1) != 0 ? null : view, (i & 2) != 0 ? null : iFeedViewHolder, (i & 4) != 0 ? LiveAudienceAvatarConfig.DEFAULT : str);
    }
}
