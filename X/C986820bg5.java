package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.FeedLiveCardAutoRefreshTagExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedLiveOptExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2FeedbackPresent;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2LiveCommentProductPresenter;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2LiveCoverPresenter;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2NormalLivePresenter;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bg5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C986820bg5 extends AbstractC988190biI implements InterfaceC986930bgG {
    public static final /* synthetic */ int f = 0;
    public final C985910bec e;

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final int layoutId() {
        return R.layout.__res_0x7f0d2683;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    @Deprecated(message = " use presenter ")
    public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) {
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2ClickListener
    public final boolean onLongClick(C2Model c2Model, C2ItemViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C986820bg5(C985910bec vhContext) {
        super(vhContext.LIZJ, vhContext.LIZLLL);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.e = vhContext;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final boolean isMeetCondition(C2Model c2Model) {
        if ((c2Model instanceof NearbyC2CardData) && C986890bgC.LIZ((NearbyC2CardData) c2Model) == NearbyC2CardType.LIVE_CARD) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC986930bgG
    public final View LIZJ(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        C990190blW.LIZLLL.getClass();
        return C990190blW.LJIIIZ(context, R.layout.__res_0x7f0d2683, parent);
    }

    @Override // X.AbstractC988210biK
    public final C2ItemViewHolder LIZLLL(final View itemView, final AbsCard mDisplayListener) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mDisplayListener, "mDisplayListener");
        final C985910bec c985910bec = this.e;
        return new AbstractC996870bwI(itemView, c985910bec, mDisplayListener) { // from class: X.0bwH
            @Override // X.AbstractC988070bi6, com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder
            public final void bind() {
                NearbyC2LiveCoverPresenter nearbyC2LiveCoverPresenter;
                ViewGroup viewGroup;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                int iIndexOf;
                super.bind();
                if (NearbyC2FeedLiveOptExp.LIZ() && (nearbyC2LiveCoverPresenter = this.s) != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(nearbyC2LiveCoverPresenter.LJIIJ(), R.id.e5__res_0x7f0a257a)) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.pr2)) != null && (iIndexOf = ViewKt.getChildren(viewGroup).indexOf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById)) != -1) {
                    SmartImageView smartImageView = nearbyC2LiveCoverPresenter.o;
                    if (smartImageView != null) {
                        ViewExtensionsKt.LJIIIZ(smartImageView);
                    }
                    viewGroup.addView(nearbyC2LiveCoverPresenter.o, iIndexOf + 1);
                }
            }

            @Override // X.AbstractC996870bwI, X.AbstractC988070bi6
            public final void o2(C988080bi7 group) {
                Intrinsics.checkNotNullParameter(group, "group");
                super.o2(group);
                group.LIZLLL(new NearbyC2NormalLivePresenter(this));
                C997810bxo c997810bxo = new C997810bxo(this, this);
                this.r = c997810bxo;
                group.LIZLLL(c997810bxo);
                group.LIZLLL(new NearbyC2FeedbackPresent(this, this));
                if ((getPageType() == NearbyPageType.TAB_GROUP_BUY || getPageType() == NearbyPageType.PAGE_GROUP_BUY) && ((C780320UcV) FeedLiveCardAutoRefreshTagExp.LIZIZ.getValue()).LIZ() == 1) {
                    group.LIZLLL(new NearbyC2LiveCommentProductPresenter(this, this));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(itemView, c985910bec, mDisplayListener);
                Intrinsics.checkNotNullParameter(mDisplayListener, "displayListener");
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                Intrinsics.checkNotNullParameter(c985910bec, "vhContext");
            }
        };
    }
}
