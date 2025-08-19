package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tkc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1681550tkc {
    public final Aweme LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final IBaseListFragmentPanel LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1681550tkc)) {
            return false;
        }
        C1681550tkc c1681550tkc = (C1681550tkc) obj;
        return Intrinsics.areEqual(this.LIZ, c1681550tkc.LIZ) && this.LIZIZ == c1681550tkc.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1681550tkc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1681550tkc.LIZLLL);
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (((((aweme == null ? 0 : aweme.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31;
        IBaseListFragmentPanel iBaseListFragmentPanel = this.LIZLLL;
        return iHashCode + (iBaseListFragmentPanel != null ? iBaseListFragmentPanel.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FullFeedFragmentPanelPageStateChangeEvent(mAweme=");
        sb.append(this.LIZ);
        sb.append(", state=");
        sb.append(this.LIZIZ);
        sb.append(", eventType=");
        sb.append(this.LIZJ);
        sb.append(", mBaseListFragmentPanel=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1681550tkc(int i, Aweme aweme, BaseListFragmentPanel baseListFragmentPanel, String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ = aweme;
        this.LIZIZ = i;
        this.LIZJ = eventType;
        this.LIZLLL = baseListFragmentPanel;
    }
}
