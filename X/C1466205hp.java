package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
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
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.05hp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1466205hp extends FrameLayout implements InterfaceC984090bbg {
    public final View a;
    public SmartImageView b;
    public DuxTextView c;
    public LifeMallTopToolsBubbleTagListView d;
    public DuxImageView e;
    public DuxTextView f;
    public View g;
    public View h;
    public final C1468205i9 i;
    public Function0<Unit> j;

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
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.dia.ui.DiamondGuideTipRichTextButtonView", "com_bytedance_locallife_aweme_groupon_bizmodule_diamond_ui_DiamondGuideTipRichTextButtonView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1466205hp(Context context, View view) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = view;
        this.i = new C1468205i9();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2691, this, true);
        this.b = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mom);
        this.c = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1tj_res_0x7f0ab4d4);
        this.d = (LifeMallTopToolsBubbleTagListView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.crr);
        this.e = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iv_bubble_close);
        this.f = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_action_btn);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cq7);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.content);
    }

    @Override // X.InterfaceC984090bbg
    public final void LIZJ(C05CK callback, final ElementGuideBubbleStruct data) {
        final boolean z;
        View view;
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
        DuxTextView duxTextView2 = this.c;
        if (duxTextView2 != null) {
            UIUtils.setViewVisibility(duxTextView2, 4);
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
            LifeMallTopToolsBubbleTagListView lifeMallTopToolsBubbleTagListView3 = this.d;
            if (lifeMallTopToolsBubbleTagListView3 != null) {
                lifeMallTopToolsBubbleTagListView3.setCountDownEndCallback(new ALambdaS833S0100000_2(this, 164));
            }
        }
        DuxImageView duxImageView = this.e;
        if (duxImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS16S0200000_2(callback, data, 233));
        }
        if (data.getButton() != null && C1009520cGh.LIZ(data.getButton().getText())) {
            z = true;
        } else {
            z = false;
        }
        DuxTextView duxTextView3 = this.f;
        if (duxTextView3 != null) {
            BubbleButton button = data.getButton();
            if (button != null) {
                text = button.getText();
            }
            duxTextView3.setText(text);
        }
        DuxTextView duxTextView4 = this.f;
        if (duxTextView4 != null) {
            if (z) {
                i = 4;
            } else {
                i = 8;
            }
            duxTextView4.setVisibility(i);
        }
        DuxTextView duxTextView5 = this.f;
        if (duxTextView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView5, new ACListenerS16S0200000_2(callback, data, 234));
        }
        View view2 = this.g;
        if (view2 != null && (view = this.a) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, new int[2]);
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMarginEnd((int) (((UIUtils.getScreenWidth(view.getContext()) - r2[0]) - DuxUnitExtensionKt.dp2px(6.0f)) - ((view.getRight() - view.getLeft()) / 2)));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams);
        }
        LifeMallTopToolsBubbleTagListView lifeMallTopToolsBubbleTagListView4 = this.d;
        if (lifeMallTopToolsBubbleTagListView4 != null) {
            UIUtils.setViewVisibility(lifeMallTopToolsBubbleTagListView4, 4);
        }
        LifeMallTopToolsBubbleTagListView lifeMallTopToolsBubbleTagListView5 = this.d;
        if (lifeMallTopToolsBubbleTagListView5 != null) {
            TimonTransmit.android_view_View_post(lifeMallTopToolsBubbleTagListView5, new Runnable() { // from class: X.05hq
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:72:0x00fb  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        Method dump skipped, instructions count: 268
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1466305hq.run():void");
                }
            });
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS16S0200000_2(callback, data, 235));
    }
}
