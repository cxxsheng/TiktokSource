package X;

import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.widget.RadiusLayout;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.locallife.dito.baseview.RoundFrameLayout;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08YO, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08YO extends BaseDitoView<C1908780zf7> {
    public DmtStatusView A;
    public View v;
    public View w;
    public RoundFrameLayout x;
    public RadiusLayout y;
    public SimpleDraweeView z;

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
        LinearLayout linearLayout = new LinearLayout(context) { // from class: X.0447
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
                        CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.com3.PoiDetailShelfStatusView$getDefaultPageStatusViewBuilder$errorViewContainer$1", "com_bytedance_locallife_poi_newdetail_component_PoiDetailShelfStatusView$getDefaultPageStatusViewBuilder$errorViewContainer$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
        ViewStub viewStub = new ViewStub(getContext());
        viewStub.setLayoutResource(R.layout.__res_0x7f0d2d18);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewStub, new FrameLayout.LayoutParams(-1, -1));
        viewStub.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: X.08Qx
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub2, View view) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x73);
                C08YO c08yo = this.LIZ;
                AppCompatTextView appCompatTextView = (AppCompatTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                appCompatTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
                appCompatTextView.setBackgroundResource(R.drawable.__res_0x7f084d02);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatTextView, new ACListenerS42S0100000_4(c08yo, 111));
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_desc)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"));
            }
        });
        setErrorView(viewStub);
        linearLayout.addView(getErrorView());
        final Context context2 = getContext();
        LinearLayout linearLayout2 = new LinearLayout(context2) { // from class: X.0446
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
                        CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.com3.PoiDetailShelfStatusView$getDefaultPageStatusViewBuilder$emptyViewContainer$1", "com_bytedance_locallife_poi_newdetail_component_PoiDetailShelfStatusView$getDefaultPageStatusViewBuilder$emptyViewContainer$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, new FrameLayout.LayoutParams(-1, UIUtils.getScreenHeight(linearLayout2.getContext())));
        linearLayout2.setGravity(80);
        linearLayout2.setOrientation(1);
        linearLayout2.setVisibility(8);
        ViewStub viewStub2 = new ViewStub(getContext());
        viewStub2.setLayoutResource(R.layout.__res_0x7f0d2d18);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewStub2, new FrameLayout.LayoutParams(-1, UIUtils.getScreenHeight(viewStub2.getContext())));
        viewStub2.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: X.08Qy
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub3, View view) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x73);
                C08YO c08yo = this.LIZ;
                AppCompatTextView appCompatTextView = (AppCompatTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                appCompatTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
                appCompatTextView.setBackgroundResource(R.drawable.__res_0x7f084d02);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatTextView, new ACListenerS42S0100000_4(c08yo, 112));
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_desc)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"));
            }
        });
        setEmptyView(viewStub2);
        linearLayout2.addView(getEmptyView());
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.setEmptyView(linearLayout2);
        builderCreateDefaultBuilder.setErrorView(linearLayout);
        return builderCreateDefaultBuilder;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0144 A[Catch: FileNotFoundException -> 0x0191, TryCatch #0 {FileNotFoundException -> 0x0191, blocks: (B:45:0x0138, B:50:0x0155, B:52:0x015d, B:53:0x0161, B:55:0x0167, B:56:0x0174, B:58:0x0178, B:59:0x017c, B:61:0x0183, B:62:0x0187, B:48:0x0144), top: B:69:0x0138 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0155 A[Catch: FileNotFoundException -> 0x0191, PHI: r0
      0x0155: PHI (r0v27 java.lang.Float) = (r0v25 java.lang.Float), (r0v42 java.lang.Float) binds: [B:46:0x0140, B:49:0x0153] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {FileNotFoundException -> 0x0191, blocks: (B:45:0x0138, B:50:0x0155, B:52:0x015d, B:53:0x0161, B:55:0x0167, B:56:0x0174, B:58:0x0178, B:59:0x017c, B:61:0x0183, B:62:0x0187, B:48:0x0144), top: B:69:0x0138 }] */
    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            Method dump skipped, instructions count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C08YO.onCreate():void");
    }

    public final void setEmptyView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.w = view;
    }

    public final void setErrorView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.v = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08YO(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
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
                CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.com3.poi231", "com_bytedance_locallife_poi_newdetail_component_PoiDetailShelfStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
