package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedConfig;
import com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt;

/* renamed from: X.1B7P, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B7P extends AbsCard {
    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final int layoutId() {
        return R.layout.__res_0x7f0d25ec;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final boolean isMeetCondition(C2Model c2Model) {
        return c2Model instanceof C1B7S;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) {
        float f;
        int i;
        int iLJ;
        View view;
        C2FeedConfig c2FeedConfig;
        C2FeedConfig c2FeedConfig2;
        C1B7S c1b7s;
        Context context = null;
        if ((c2Model instanceof C1B7S) && (c1b7s = (C1B7S) c2Model) != null) {
            f = c1b7s.a;
        } else {
            f = 0.75f;
        }
        C2Feed c2Feed = getC2Feed();
        if (c2Feed != null && (c2FeedConfig2 = c2Feed.b) != null) {
            i = c2FeedConfig2.LJJIJLIJ;
        } else {
            i = 2;
        }
        C2Feed c2Feed2 = getC2Feed();
        if (c2Feed2 != null && (c2FeedConfig = c2Feed2.b) != null) {
            iLJ = ExtKt.LJ(c2FeedConfig.LJJIJIIJI);
        } else {
            iLJ = 0;
        }
        if (c2ItemViewHolder != null && (view = c2ItemViewHolder.itemView) != null) {
            context = view.getContext();
        }
        float fFloor = (int) Math.floor(((C06SV.LIZJ(context) - (iLJ * (i + 1))) / i) * 1.0f);
        float f2 = f * fFloor;
        if (f2 > 0.0f && c2ItemViewHolder != null) {
            View view2 = c2ItemViewHolder.getView(R.id.bo0);
            if (view2 != null) {
                if (fFloor > f2) {
                    view2.setVisibility(0);
                } else {
                    view2.setVisibility(8);
                }
            }
            View view3 = c2ItemViewHolder.getView(R.id.bow);
            if (view3 != null) {
                ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
                layoutParams.height = (int) f2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams);
            }
        }
    }
}
