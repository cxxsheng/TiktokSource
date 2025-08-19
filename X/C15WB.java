package X;

import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.shopping.api.video.ECVideoPlayerView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15WB, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15WB extends RecyclerView.ViewHolder implements ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int a = 0;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestory();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onDestory() {
        C15W8 c15w8;
        ECVideoPlayerView videoPlayerView;
        View view = this.itemView;
        if ((view instanceof C15W8) && (c15w8 = (C15W8) view) != null && (videoPlayerView = c15w8.getVideoPlayerView()) != null) {
            videoPlayerView.release();
        }
    }

    public final void h2() {
        C15W8 c15w8;
        ImageView videoPauseIcon;
        View view = this.itemView;
        if ((view instanceof C15W8) && (c15w8 = (C15W8) view) != null && (videoPauseIcon = c15w8.getVideoPauseIcon()) != null) {
            videoPauseIcon.setVisibility(8);
        }
    }

    public final void i2(boolean z) {
        C15W8 c15w8;
        ImageView videoPauseIcon;
        C15W8 c15w82;
        ECVideoPlayerView videoPlayerView;
        C15W8 c15w83;
        ECVideoPlayerView videoPlayerView2;
        if (z) {
            View view = this.itemView;
            if ((view instanceof C15W8) && (c15w83 = (C15W8) view) != null && (videoPlayerView2 = c15w83.getVideoPlayerView()) != null) {
                videoPlayerView2.play();
                return;
            }
            return;
        }
        View view2 = this.itemView;
        if ((view2 instanceof C15W8) && (c15w82 = (C15W8) view2) != null && (videoPlayerView = c15w82.getVideoPlayerView()) != null) {
            videoPlayerView.stop();
        }
        View view3 = this.itemView;
        if (!(view3 instanceof C15W8) || (c15w8 = (C15W8) view3) == null || (videoPauseIcon = c15w8.getVideoPauseIcon()) == null) {
            return;
        }
        videoPauseIcon.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15WB(C15W8 itemView, LifecycleOwner owner) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(owner, "owner");
        owner.getLifecycle().addObserver(this);
    }
}
