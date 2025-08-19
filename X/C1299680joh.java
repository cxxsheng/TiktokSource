package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.ml.video.panel.model.EpisodePanelEnterParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0joh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1299680joh extends C21629419e5 {
    public final EpisodePanelEnterParams LJJIJIL;
    public final VideoItemParams LJJIJL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1299680joh)) {
            return false;
        }
        C1299680joh c1299680joh = (C1299680joh) obj;
        return Intrinsics.areEqual(this.LJJIJIL, c1299680joh.LJJIJIL) && Intrinsics.areEqual(this.LJJIJL, c1299680joh.LJJIJL);
    }

    public final int hashCode() {
        EpisodePanelEnterParams episodePanelEnterParams = this.LJJIJIL;
        int iHashCode = (episodePanelEnterParams == null ? 0 : episodePanelEnterParams.hashCode()) * 31;
        VideoItemParams videoItemParams = this.LJJIJL;
        return iHashCode + (videoItemParams != null ? videoItemParams.hashCode() : 0);
    }

    @Override // X.C21629419e5
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClickEpisodeEvent(params=");
        sb.append(this.LJJIJIL);
        sb.append(", videoParams=");
        sb.append(this.LJJIJL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1299680joh(EpisodePanelEnterParams episodePanelEnterParams, VideoItemParams videoItemParams) {
        super(996);
        this.LJJIJIL = episodePanelEnterParams;
        this.LJJIJL = videoItemParams;
    }
}
