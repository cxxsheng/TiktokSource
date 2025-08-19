package X;

import android.view.View;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.LiveAvatarCircleView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BP2, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BP2 {
    public final LiveAvatarCircleView LIZ;
    public final View LIZIZ;
    public final View LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0BP2)) {
            return false;
        }
        C0BP2 c0bp2 = (C0BP2) obj;
        return Intrinsics.areEqual(this.LIZ, c0bp2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0bp2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0bp2.LIZJ);
    }

    public final int hashCode() {
        LiveAvatarCircleView liveAvatarCircleView = this.LIZ;
        int iHashCode = (liveAvatarCircleView == null ? 0 : liveAvatarCircleView.hashCode()) * 31;
        View view = this.LIZIZ;
        int iHashCode2 = (iHashCode + (view == null ? 0 : view.hashCode())) * 31;
        View view2 = this.LIZJ;
        return iHashCode2 + (view2 != null ? view2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveAnimViews(circleView=");
        sb.append(this.LIZ);
        sb.append(", tagView=");
        sb.append(this.LIZIZ);
        sb.append(", avatarView=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0BP2(View view, View view2, LiveAvatarCircleView liveAvatarCircleView) {
        this.LIZ = liveAvatarCircleView;
        this.LIZIZ = view;
        this.LIZJ = view2;
    }
}
