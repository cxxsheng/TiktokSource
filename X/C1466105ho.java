package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.BubbleButton;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.BubbleContent;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.ElementGuideBubbleStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.TagDesc;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.tagview.LifeMallTopToolsBubbleTagListView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.05ho, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1466105ho extends FrameLayout implements InterfaceC984090bbg {
    public final View a;
    public SmartImageView b;
    public DuxTextView c;
    public LifeMallTopToolsBubbleTagListView d;
    public DuxImageView e;
    public DuxTextView f;
    public View g;
    public View h;
    public final C1468205i9 i;

    @Override // X.InterfaceC984090bbg
    public final boolean LIZ() {
        return false;
    }

    @Override // X.InterfaceC984090bbg
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC984090bbg
    public View getView() {
        return this;
    }

    public final View getTargetView() {
        return this.a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1468205i9 c1468205i9 = this.i;
        c1468205i9.LIZJ();
        ((ArrayList) c1468205i9.LIZ).clear();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.com.bub.GrouponBubbleRichTextButtonView", "com_bytedance_locallife_aweme_groupon_bizmodule_common_bubble_GrouponBubbleRichTextButtonView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1466105ho(Context context, View view) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = view;
        this.i = new C1468205i9();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2695, this, true);
        this.b = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mom);
        this.c = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1tj_res_0x7f0ab4d4);
        this.d = (LifeMallTopToolsBubbleTagListView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.crr);
        this.e = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iv_bubble_close);
        this.f = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_action_btn);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cq7);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.root);
    }

    @Override // X.InterfaceC984090bbg
    public final void LIZJ(C05CK callback, final ElementGuideBubbleStruct data) {
        final boolean z;
        int iDp2px;
        View view;
        ViewGroup.LayoutParams layoutParams;
        int i;
        List<TagDesc> desc;
        String title;
        UrlModel imageUrl;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BubbleContent content = data.getContent();
        if (content != null && (imageUrl = content.getImageUrl()) != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(imageUrl));
            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
            builderNewBuilder.cornersRadius(DuxUnitExtensionKt.dp2px(6.0f));
            lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
            lightenImageRequestBuilderLoad.into(this.b);
            lightenImageRequestBuilderLoad.display();
        }
        DuxTextView duxTextView = this.c;
        String text = null;
        if (duxTextView != null) {
            BubbleContent content2 = data.getContent();
            if (content2 != null) {
                title = content2.getTitle();
            } else {
                title = null;
            }
            duxTextView.setText(title);
        }
        BubbleContent content3 = data.getContent();
        if (content3 != null && (desc = content3.getDesc()) != null) {
            LifeMallTopToolsBubbleTagListView lifeMallTopToolsBubbleTagListView = this.d;
            if (lifeMallTopToolsBubbleTagListView != null) {
                lifeMallTopToolsBubbleTagListView.setCountDownProvider(this.i);
            }
            LifeMallTopToolsBubbleTagListView lifeMallTopToolsBubbleTagListView2 = this.d;
            if (lifeMallTopToolsBubbleTagListView2 != null) {
                lifeMallTopToolsBubbleTagListView2.LIZIZ(desc);
            }
        }
        DuxImageView duxImageView = this.e;
        if (duxImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS16S0200000_2(callback, data, 1243));
        }
        if (data.getButton() != null && C1009520cGh.LIZ(data.getButton().getText())) {
            z = true;
        } else {
            z = false;
        }
        DuxTextView duxTextView2 = this.f;
        if (duxTextView2 != null) {
            BubbleButton button = data.getButton();
            if (button != null) {
                text = button.getText();
            }
            duxTextView2.setText(text);
        }
        DuxTextView duxTextView3 = this.f;
        if (duxTextView3 != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            duxTextView3.setVisibility(i);
        }
        DuxTextView duxTextView4 = this.f;
        if (duxTextView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView4, new ACListenerS16S0200000_2(callback, data, 1244));
        }
        if (z) {
            iDp2px = DuxUnitExtensionKt.dp2px(8);
        } else {
            iDp2px = DuxUnitExtensionKt.dp2px(2);
        }
        DuxTextView duxTextView5 = this.c;
        if (duxTextView5 != null && (layoutParams = duxTextView5.getLayoutParams()) != null && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            ((ViewGroup.MarginLayoutParams) layoutParams).setMarginEnd(iDp2px);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView5, layoutParams);
        }
        View view2 = this.g;
        if (view2 != null && (view = this.a) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, new int[2]);
            ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams.setMarginEnd((int) (((UIUtils.getScreenWidth(view.getContext()) - r2[0]) - DuxUnitExtensionKt.dp2px(6.0f)) - ((view.getRight() - view.getLeft()) / 2)));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams);
        }
        LifeMallTopToolsBubbleTagListView lifeMallTopToolsBubbleTagListView3 = this.d;
        if (lifeMallTopToolsBubbleTagListView3 != null) {
            TimonTransmit.android_view_View_post(lifeMallTopToolsBubbleTagListView3, new Runnable() { // from class: X.05hr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int width;
                    int iDp2px2;
                    ViewGroup.LayoutParams layoutParams3;
                    ViewGroup.LayoutParams layoutParams4;
                    ViewGroup.LayoutParams layoutParams5;
                    TextPaint paint;
                    String title2;
                    DuxTextView duxTextView6;
                    C1466105ho c1466105ho = this.a;
                    LifeMallTopToolsBubbleTagListView lifeMallTopToolsBubbleTagListView4 = c1466105ho.d;
                    if (lifeMallTopToolsBubbleTagListView4 == null) {
                        return;
                    }
                    ElementGuideBubbleStruct elementGuideBubbleStruct = data;
                    boolean z2 = z;
                    int width2 = lifeMallTopToolsBubbleTagListView4.getWidth();
                    int iMeasureText = 0;
                    if (z2 && (duxTextView6 = c1466105ho.f) != null) {
                        width = duxTextView6.getWidth();
                    } else {
                        width = 0;
                    }
                    if (z2) {
                        iDp2px2 = Math.max(DuxUnitExtensionKt.dp2px(82), (DuxUnitExtensionKt.dp2px(138) - width) - DuxUnitExtensionKt.dp2px(2));
                    } else {
                        iDp2px2 = DuxUnitExtensionKt.dp2px(138);
                    }
                    int screenWidth = UIUtils.getScreenWidth(lifeMallTopToolsBubbleTagListView4.getContext()) - DuxUnitExtensionKt.dp2px(114);
                    if (z2) {
                        screenWidth = (screenWidth - width) - DuxUnitExtensionKt.dp2px(2);
                    }
                    BubbleContent content4 = elementGuideBubbleStruct.getContent();
                    if (content4 != null && content4.isTitleWrapContent()) {
                        DuxTextView duxTextView7 = c1466105ho.c;
                        if (duxTextView7 != null && (paint = duxTextView7.getPaint()) != null) {
                            BubbleContent content5 = elementGuideBubbleStruct.getContent();
                            if (content5 == null || (title2 = content5.getTitle()) == null) {
                                title2 = "";
                            }
                            iMeasureText = (int) paint.measureText(title2);
                        }
                        iDp2px2 = Math.min(Math.max(iDp2px2, iMeasureText), screenWidth);
                    }
                    if (width2 > screenWidth) {
                        LifeMallTopToolsBubbleTagListView lifeMallTopToolsBubbleTagListView5 = c1466105ho.d;
                        if (lifeMallTopToolsBubbleTagListView5 != null && (layoutParams5 = lifeMallTopToolsBubbleTagListView5.getLayoutParams()) != null) {
                            layoutParams5.width = screenWidth;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(lifeMallTopToolsBubbleTagListView5, layoutParams5);
                        }
                        if (screenWidth <= iDp2px2) {
                            screenWidth = iDp2px2;
                        }
                        DuxTextView duxTextView8 = c1466105ho.c;
                        if (duxTextView8 != null && (layoutParams4 = duxTextView8.getLayoutParams()) != null) {
                            layoutParams4.width = screenWidth;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView8, layoutParams4);
                            return;
                        }
                        return;
                    }
                    if (width2 <= iDp2px2) {
                        width2 = iDp2px2;
                    }
                    DuxTextView duxTextView9 = c1466105ho.c;
                    if (duxTextView9 == null || (layoutParams3 = duxTextView9.getLayoutParams()) == null) {
                        return;
                    }
                    layoutParams3.width = width2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView9, layoutParams3);
                }
            });
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS16S0200000_2(callback, data, 1245));
    }
}
