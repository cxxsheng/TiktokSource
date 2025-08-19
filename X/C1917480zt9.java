package X;

import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.common.data.DitoPageStatusData;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zt9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1917480zt9 extends BaseDitoView<C1908790zf8> {
    public View v;
    public View w;
    public View x;
    public DmtStatusView y;
    public int z;

    public final View getEmptyView() {
        View view = this.w;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("emptyView");
        return null;
    }

    public final View getErrorView() {
        View view = this.v;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("errorView");
        return null;
    }

    private final DmtStatusView.Builder getDefaultPageStatusViewBuilder() {
        final Context context = getContext();
        LinearLayout linearLayout = new LinearLayout(context) { // from class: X.0445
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
                        CatcherTrace.reportThrowable(e, "c.b.lo.dit.com.v.DitoDefaultStatusView$getDefaultPageStatusViewBuilder$errorViewContainer$1", "com_bytedance_locallife_dito_common_view_DitoDefaultStatusView$getDefaultPageStatusViewBuilder$errorViewContainer$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // android.view.View
            public final void onVisibilityChanged(View changedView, int i) {
                Intrinsics.checkNotNullParameter(changedView, "changedView");
                super.onVisibilityChanged(changedView, i);
                if (i == 0) {
                    this.a.getErrorView().setVisibility(i);
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        linearLayout.setGravity(80);
        linearLayout.setOrientation(1);
        linearLayout.setVisibility(8);
        final ViewStub viewStub = new ViewStub(getContext());
        viewStub.setLayoutResource(R.layout.__res_0x7f0d0bc6);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewStub, new FrameLayout.LayoutParams(-1, -1));
        viewStub.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: X.0zoH
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub2, View view) {
                Drawable drawableLIZ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x73), new ACListenerS42S0100000_4(this, 91));
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x73)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_desc)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80161823"));
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_empty);
                Dito dito = Dito.LIZ;
                InterfaceC1007180cCv interfaceC1007180cCvLJIIL = C1912680zlP.LJIIL();
                if (interfaceC1007180cCvLJIIL != null) {
                    Context context2 = viewStub.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "context");
                    drawableLIZ = ((C1917500ztB) interfaceC1007180cCvLJIIL).LIZ(context2);
                } else {
                    drawableLIZ = null;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(drawableLIZ);
                view.setId(R.id.t0g);
                SceneContextHookUtil.setViewInvokePoint(view, "com.bytedance.locallife.dito.common.view.DitoDefaultStatusView$getDefaultPageStatusViewBuilder$1$1.onInflate()");
                this.LJJIL();
            }
        });
        setErrorView(viewStub);
        linearLayout.addView(getErrorView());
        final Context context2 = getContext();
        LinearLayout linearLayout2 = new LinearLayout(context2) { // from class: X.0444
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
                        CatcherTrace.reportThrowable(e, "c.b.lo.dit.com.v.DitoDefaultStatusView$getDefaultPageStatusViewBuilder$emptyViewContainer$1", "com_bytedance_locallife_dito_common_view_DitoDefaultStatusView$getDefaultPageStatusViewBuilder$emptyViewContainer$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // android.view.View
            public final void onVisibilityChanged(View changedView, int i) {
                Intrinsics.checkNotNullParameter(changedView, "changedView");
                super.onVisibilityChanged(changedView, i);
                if (i == 0) {
                    this.a.getEmptyView().setVisibility(i);
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, new FrameLayout.LayoutParams(-1, -1));
        linearLayout2.setGravity(80);
        linearLayout2.setOrientation(1);
        linearLayout2.setVisibility(8);
        final ViewStub viewStub2 = new ViewStub(getContext());
        viewStub2.setLayoutResource(R.layout.__res_0x7f0d0bc5);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewStub2, new FrameLayout.LayoutParams(-1, -1));
        viewStub2.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: X.0zoI
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub3, View view) {
                Drawable drawableLIZ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x73), new ACListenerS42S0100000_4(this, 92));
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x73)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_desc)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80161823"));
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_empty);
                Dito dito = Dito.LIZ;
                InterfaceC1007180cCv interfaceC1007180cCvLJIIL = C1912680zlP.LJIIL();
                if (interfaceC1007180cCvLJIIL != null) {
                    Context context3 = viewStub2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "context");
                    drawableLIZ = ((C1917500ztB) interfaceC1007180cCvLJIIL).LIZ(context3);
                } else {
                    drawableLIZ = null;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(drawableLIZ);
                view.setId(R.id.t0f);
                SceneContextHookUtil.setViewInvokePoint(view, "com.bytedance.locallife.dito.common.view.DitoDefaultStatusView$getDefaultPageStatusViewBuilder$2$1.onInflate()");
                this.LJJIL();
            }
        });
        setEmptyView(viewStub2);
        linearLayout2.addView(getEmptyView());
        DmtStatusView.Builder builder = new DmtStatusView.Builder(getContext());
        View view = this.x;
        if (view != null) {
            builder.LJIIIZ(view);
        }
        builder.setEmptyView(linearLayout2);
        builder.setErrorView(linearLayout);
        return builder;
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJIL() {
        DitoPageStatusData ditoPageStatusDataLIZJ;
        boolean z;
        boolean z2;
        boolean z3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        TextView textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        TextView textView3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        TextView textView4;
        super.LJJIL();
        DmtStatusView dmtStatusView = this.y;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status_view");
            dmtStatusView = null;
        }
        dmtStatusView.setBackgroundColor(0);
        C1908790zf8 model = getModel();
        if (model != null && (ditoPageStatusDataLIZJ = model.LIZJ()) != null) {
            if (ditoPageStatusDataLIZJ.getHasBackground()) {
                DmtStatusView dmtStatusView2 = this.y;
                if (dmtStatusView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("status_view");
                    dmtStatusView2 = null;
                }
                dmtStatusView2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f060177));
            }
            String errorTitle = ditoPageStatusDataLIZJ.getErrorTitle();
            if (errorTitle != null && errorTitle.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t0g)) != null && (textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, R.id.tv_title)) != null) {
                textView4.setText(ditoPageStatusDataLIZJ.getErrorTitle());
            }
            String errorSubTitle = ditoPageStatusDataLIZJ.getErrorSubTitle();
            if (errorSubTitle != null && errorSubTitle.length() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t0g)) != null && (textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, R.id.tv_desc)) != null) {
                textView3.setText(ditoPageStatusDataLIZJ.getErrorSubTitle());
            }
            String emptyTitle = ditoPageStatusDataLIZJ.getEmptyTitle();
            if (emptyTitle != null && emptyTitle.length() > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t0f)) != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id.tv_title)) != null) {
                textView2.setText(ditoPageStatusDataLIZJ.getEmptyTitle());
            }
            String emptySubTitle = ditoPageStatusDataLIZJ.getEmptySubTitle();
            if (emptySubTitle != null && emptySubTitle.length() > 0 && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t0f)) != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.tv_desc)) != null) {
                textView.setText(ditoPageStatusDataLIZJ.getEmptySubTitle());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0065  */
    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1917480zt9.onCreate():void");
    }

    public final void setEmptyView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.w = view;
    }

    public final void setErrorView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.v = view;
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.dit.com.v.DitoDefaultStatusView", "com_bytedance_locallife_dito_common_view_DitoDefaultStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1917480zt9(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.z = -1;
    }
}
