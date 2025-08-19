package X;

import Y.ACListenerS56S0100000_19;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0biM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C988230biM extends C09CB {
    public static final /* synthetic */ int g = 0;
    public final View d;
    public final View e;
    public final InterfaceC973680bKt f;

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final int layoutId() {
        return R.layout.__res_0x7f0d2698;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final boolean isMeetCondition(C2Model c2Model) {
        return c2Model instanceof C985100bdJ;
    }

    public final void LIZLLL(View view) {
        int height;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int height2 = this.d.getHeight();
        View view2 = this.e;
        boolean z = false;
        if (view2 != null) {
            height = view2.getHeight();
        } else {
            height = 0;
        }
        int iDip2Px = (int) UIUtils.dip2Px(view.getContext(), 174.0f);
        int iMax = Math.max(height2 - height, iDip2Px);
        layoutParams.height = iMax;
        C2Feed c2Feed = getC2Feed();
        if (c2Feed != null) {
            if (iMax == iDip2Px) {
                z = true;
            }
            c2Feed.f11458t = z;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public final void onCreateCard(final View itemView) {
        NearbyPageType pageType;
        int i;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ck9), new ACListenerS56S0100000_19(this, 91));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2q9_res_0x7f0abac1);
        InterfaceC973680bKt interfaceC973680bKt = this.f;
        if (interfaceC973680bKt != null) {
            pageType = interfaceC973680bKt.getPageType();
        } else {
            pageType = null;
        }
        if (pageType == NearbyPageType.TAB_NEARBY) {
            i = R.string.__res_0x7f11616a;
        } else {
            i = R.string.__res_0x7f11616f;
        }
        textView.setText(i);
        View view = this.e;
        if (view != null) {
            view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0biN
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view2, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                    if (i9 - i7 != i5 - i3) {
                        this.a.LIZLLL(itemView);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) {
        if (c2ItemViewHolder == null) {
            return;
        }
        View itemView = c2ItemViewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        LIZLLL(itemView);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardDisplay(CardContextState contextState, C09HB cardCallback) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(cardCallback, "cardCallback");
        super.onCardDisplay(contextState, cardCallback);
    }

    public C988230biM(View rootView, View view, InterfaceC973680bKt c2Context) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        this.d = rootView;
        this.e = view;
        this.f = c2Context;
    }
}
