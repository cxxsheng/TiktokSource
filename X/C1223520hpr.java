package X;

import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.floatview.FloatViewVideoPlayer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hpr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1223520hpr {
    public final String LIZ;
    public final FloatViewVideoPlayer LIZIZ;
    public final Fragment LIZJ;
    public final VideoItemParams LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1223520hpr)) {
            return false;
        }
        C1223520hpr c1223520hpr = (C1223520hpr) obj;
        return Intrinsics.areEqual(this.LIZ, c1223520hpr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1223520hpr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1223520hpr.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1223520hpr.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        FloatViewVideoPlayer floatViewVideoPlayer = this.LIZIZ;
        return ((((iHashCode + (floatViewVideoPlayer == null ? 0 : floatViewVideoPlayer.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ViewPagerParams(eventType=");
        sb.append(this.LIZ);
        sb.append(", floatViewVideoPlayer=");
        sb.append(this.LIZIZ);
        sb.append(", fragment=");
        sb.append(this.LIZJ);
        sb.append(", videoItemParams=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1223520hpr(String eventType, FloatViewVideoPlayer floatViewVideoPlayer, Fragment fragment, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        this.LIZ = eventType;
        this.LIZIZ = floatViewVideoPlayer;
        this.LIZJ = fragment;
        this.LIZLLL = videoItemParams;
    }
}
