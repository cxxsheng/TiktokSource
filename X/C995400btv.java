package X;

import Y.ACListenerS32S0200000_19;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizmodule.opt.NearbyFeedEmptyScene;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0btv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C995400btv extends C09CB {
    public final View d;
    public final View e;
    public final InterfaceC973680bKt f;

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final int layoutId() {
        return R.layout.__res_0x7f0d2678;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final boolean isMeetCondition(C2Model c2Model) {
        return c2Model instanceof C985080bdH;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public final void onCreateCard(final View itemView) {
        CharSequence text;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onCreateCard(itemView);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ck8);
        textView.setText(textView.getContext().getResources().getString(R.string.__res_0x7f116194, C1001400c3b.LIZIZ));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS32S0200000_19(textView, this, 57));
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2q3_res_0x7f0ababb);
        int i = C0GAE.LIZ[this.f.getPageType().ordinal()];
        if (i != 1 && i != 2) {
            text = textView2.getContext().getText(R.string.__res_0x7f116173);
        } else {
            text = textView2.getContext().getText(R.string.__res_0x7f11616d);
        }
        textView2.setText(text);
        View view = this.e;
        if (view != null) {
            view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0btw
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view2, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                    int height;
                    int i10 = i9 - i7;
                    int i11 = i5 - i3;
                    if (i10 != i11) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onLayoutChangeListener oldHeight: ");
                        sb.append(i10);
                        sb.append(" , newHeight: ");
                        sb.append(i11);
                        CrashlyticsWrapper.log("NearbyC2 NearbyC2EmptyCard", StringBuilderCache.release(sb));
                        C995400btv c995400btv = this.a;
                        View view3 = itemView;
                        c995400btv.getClass();
                        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
                        int height2 = c995400btv.d.getHeight();
                        View view4 = c995400btv.e;
                        if (view4 != null) {
                            height = view4.getHeight();
                        } else {
                            height = 0;
                        }
                        layoutParams.height = height2 - height;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener
    public final void onCardInvisiblePercent(float f, C2ItemViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCardVisiblePercent : invisible ");
        sb.append(f);
        CrashlyticsWrapper.log("NearbyC2 NearbyC2EmptyCard", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener
    public final void onCardVisiblePercent(float f, C2ItemViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCardVisiblePercent : visible ");
        sb.append(f);
        CrashlyticsWrapper.log("NearbyC2 NearbyC2EmptyCard", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) {
        int height;
        if (c2ItemViewHolder == null) {
            return;
        }
        View itemView = c2ItemViewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        ViewGroup.LayoutParams layoutParams = itemView.getLayoutParams();
        int height2 = this.d.getHeight();
        View view = this.e;
        if (view != null) {
            height = view.getHeight();
        } else {
            height = 0;
        }
        layoutParams.height = height2 - height;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemView, layoutParams);
        new C991900boH(this.f.getPageType()).LIZ(NearbyFeedEmptyScene.FULL_DISPLAY);
    }

    public C995400btv(View rootView, View view, InterfaceC973680bKt c2Context) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        this.d = rootView;
        this.e = view;
        this.f = c2Context;
    }
}
