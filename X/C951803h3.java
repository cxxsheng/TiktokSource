package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.AniType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03h3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C951803h3 {
    public final String LIZ = "FeedPauseModeBottomTabModule";
    public final String LIZIZ = "homepage_hot";
    public final View LIZJ;
    public final AniType LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C951803h3)) {
            return false;
        }
        C951803h3 c951803h3 = (C951803h3) obj;
        return Intrinsics.areEqual(this.LIZ, c951803h3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c951803h3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c951803h3.LIZJ) && this.LIZLLL == c951803h3.LIZLLL;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        View view = this.LIZJ;
        int iHashCode2 = (iHashCode + (view == null ? 0 : view.hashCode())) * 31;
        AniType aniType = this.LIZLLL;
        return iHashCode2 + (aniType != null ? aniType.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomTabCoverViewConfig(callerId=");
        sb.append(this.LIZ);
        sb.append(", tabId=");
        sb.append(this.LIZIZ);
        sb.append(", coverView=");
        sb.append(this.LIZJ);
        sb.append(", aniType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C951803h3(View view, AniType aniType) {
        this.LIZJ = view;
        this.LIZLLL = aniType;
    }
}
