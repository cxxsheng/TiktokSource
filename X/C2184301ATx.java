package X;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.interaction.clonex.compose.AvatarComposeLayoutManager;
import com.ss.android.ugc.aweme.interaction.clonex.compose.CloneXAvatarComposeLayout;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1ATx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2184301ATx extends RecyclerView.OnScrollListener implements C1AU1 {
    public int a = -1;
    public final /* synthetic */ CloneXAvatarComposeLayout b;

    public C2184301ATx(CloneXAvatarComposeLayout cloneXAvatarComposeLayout) {
        this.b = cloneXAvatarComposeLayout;
    }

    @Override // X.C1AU1
    public final void LLJJIJI(int i) {
        C1AU0 c1au0;
        if (this.a != -1) {
            Context context = this.b.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C21566319Lm.LIZ(context, false);
        }
        CloneXAvatarComposeLayout cloneXAvatarComposeLayout = this.b;
        if (i != cloneXAvatarComposeLayout.g) {
            cloneXAvatarComposeLayout.g = i;
            cloneXAvatarComposeLayout.e = cloneXAvatarComposeLayout.getCurrentCenterViewLock();
            CloneXAvatarComposeLayout cloneXAvatarComposeLayout2 = this.b;
            cloneXAvatarComposeLayout2.f = cloneXAvatarComposeLayout2.getCurrentCenterModelLock();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCenter currentPosition = ");
            sb.append(i);
            C1783520wP5.LIZ("CloneXAvatarComposeLayout", StringBuilderCache.release(sb));
            CloneXAvatarComposeLayout cloneXAvatarComposeLayout3 = this.b;
            Object obj = cloneXAvatarComposeLayout3.f;
            if (obj != null && (c1au0 = cloneXAvatarComposeLayout3.i) != null) {
                c1au0.LIZ(obj);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onScrollStateChanged newState=");
        sb.append(i);
        C1783520wP5.LIZ("CloneXAvatarComposeLayout", StringBuilderCache.release(sb));
        if (this.a == 0 && (i == 1 || i == 2)) {
            TrackerAttributionWrapper.LIZLLL("friends_avatar_aggregate_slide", "com.ss.android.ugc.aweme.interaction.api.clonex.CloneXVirtualAppearanceUtils", "com.ss.android.ugc.aweme.interaction.api.clonex.CloneXVirtualAppearanceUtils", "mobFriendsAvatarAggregateSlide", "()V", "0");
        }
        if (i == 1 || (this.a != 1 && i == 2)) {
            CloneXAvatarComposeLayout cloneXAvatarComposeLayout = this.b;
            TimonTransmit.android_view_View_removeCallbacks(cloneXAvatarComposeLayout, cloneXAvatarComposeLayout.l);
            this.b.b.animate().cancel();
            this.b.b.setAlpha(0.0f);
            C1AU0 onCenterChangeListener = this.b.getOnCenterChangeListener();
            if (onCenterChangeListener != null) {
                onCenterChangeListener.LJI();
            }
        }
        if (this.a != i && i == 0) {
            C2183651ARk c2183651ARk = (C2183651ARk) recyclerView;
            int itemCount = this.b.d.getItemCount();
            View view = null;
            float f = Float.MAX_VALUE;
            for (int i2 = 0; i2 < itemCount; i2++) {
                View viewFindViewByPosition = this.b.getAvatarComposeLayoutManager().findViewByPosition(i2);
                if (viewFindViewByPosition != null) {
                    Point pointLIZ = C2184331AUa.LIZ(viewFindViewByPosition);
                    AvatarComposeLayoutManager avatarComposeLayoutManager = this.b.getAvatarComposeLayoutManager();
                    float fLJIIZILJ = AvatarComposeLayoutManager.LJIIZILJ(pointLIZ.x - avatarComposeLayoutManager.e, pointLIZ.y - avatarComposeLayoutManager.f);
                    if (fLJIIZILJ < f) {
                        view = viewFindViewByPosition;
                        f = fLJIIZILJ;
                    }
                }
            }
            if (view != null && f != 0.0f) {
                int iLJJ = c2183651ARk.LJJ(view);
                CloneXAvatarComposeLayout cloneXAvatarComposeLayout2 = this.b;
                TimonTransmit.android_view_View_removeCallbacks(cloneXAvatarComposeLayout2, cloneXAvatarComposeLayout2.l);
                CloneXAvatarComposeLayout cloneXAvatarComposeLayout3 = this.b;
                TimonTransmit.android_view_View_postDelayed(cloneXAvatarComposeLayout3, cloneXAvatarComposeLayout3.l, iLJJ / 2);
            } else {
                this.b.l.run();
            }
        }
        this.a = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
    }
}
