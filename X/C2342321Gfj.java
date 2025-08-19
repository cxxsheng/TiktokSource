package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.ss.android.ugc.aweme.R;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gfj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2342321Gfj {
    public final Context LIZ;
    public C1GSS LIZIZ;
    public final LiveGoodsShelvesViewModel LIZJ;
    public final String LIZLLL;
    public ViewGroup LJ;
    public BulletCardView LJFF;
    public int LJI;
    public final Animation LJII;
    public final Animation LJIIIIZZ;
    public String LJIIIZ;
    public final C2294621Ekz LJIIJ;

    public final void LIZ() {
        C2342221GfZ c2342221GfZ;
        C2321541FnJ c2321541FnJ;
        BulletCardView bulletCardView = this.LJFF;
        if (bulletCardView != null) {
            bulletCardView.release();
        }
        this.LJFF = null;
        String str = this.LJIIIZ;
        if (str != null) {
            C2340451Gci.LIZLLL(str);
            LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = this.LIZJ;
            if (liveGoodsShelvesViewModel != null && (c2342221GfZ = liveGoodsShelvesViewModel.B) != null && (c2321541FnJ = c2342221GfZ.LIZ) != null) {
                c2321541FnJ.onEvent("remove_bottom_bar_session_id", CollectionsKt__CollectionsKt.emptyList());
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1Ekz] */
    public C2342321Gfj(Context context, C1GSS c1gss, LiveGoodsShelvesViewModel liveGoodsShelvesViewModel, String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.LIZ = context;
        this.LIZIZ = c1gss;
        this.LIZJ = liveGoodsShelvesViewModel;
        this.LIZLLL = uniqueKey;
        this.LJI = 1;
        this.LJIIJ = new RecyclerView.ItemDecoration() { // from class: X.1Ekz
            public int a;

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                int measuredHeight;
                int measuredHeight2;
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent, state);
                int itemCount = state.getItemCount();
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                if (itemCount > 0 && itemCount - 1 == childAdapterPosition) {
                    ViewGroup viewGroup = this.b.LJ;
                    if (viewGroup != null) {
                        measuredHeight = viewGroup.getMeasuredHeight();
                    } else {
                        measuredHeight = 0;
                    }
                    if (measuredHeight < (C2343111Gh0.LJIILLIIL() >> 2)) {
                        ViewGroup viewGroup2 = this.b.LJ;
                        if (viewGroup2 != null) {
                            measuredHeight2 = viewGroup2.getMeasuredHeight();
                        } else {
                            measuredHeight2 = 0;
                        }
                        this.a = measuredHeight2;
                    }
                    outRect.set(0, 0, 0, this.a);
                    return;
                }
                outRect.set(0, 0, 0, 0);
            }
        };
        if (context != null) {
            this.LJII = AnimationUtils.loadAnimation(context, R.anim.__res_0x7f0102b3);
            this.LJIIIIZZ = AnimationUtils.loadAnimation(context, R.anim.__res_0x7f0102b4);
        }
    }
}
