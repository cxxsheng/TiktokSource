package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.BubbleButton;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.BubbleContent;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.ElementGuideBubbleStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05i6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1467905i6 extends FrameLayout implements InterfaceC984090bbg {
    public final View a;
    public SmartImageView b;
    public DuxTextView c;
    public DuxTextView d;
    public View e;
    public LinearLayout f;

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
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.com.bub.GrouponBubblePlainView", "com_bytedance_locallife_aweme_groupon_bizmodule_common_bubble_GrouponBubblePlainView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1467905i6(Context context, View view) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = view;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d269d, this, true);
        this.b = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mom);
        this.c = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1tj_res_0x7f0ab4d4);
        this.d = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_action_btn);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cq7);
        this.f = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pd__res_0x7f0a66bc);
    }

    @Override // X.InterfaceC984090bbg
    public final void LIZJ(C05CK callback, ElementGuideBubbleStruct data) {
        View view;
        View view2;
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
        DuxTextView duxTextView2 = this.d;
        if (duxTextView2 != null) {
            BubbleButton button = data.getButton();
            if (button != null) {
                text = button.getText();
            }
            duxTextView2.setText(text);
        }
        View view3 = this.e;
        if (view3 != null && (view2 = this.a) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view2, new int[2]);
            ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMarginEnd((int) (((C840900Ws1.LIZJ() - r0[0]) - com.bytedance.dux.tool.DuxUnitExtensionKt.LIZ(view2.getContext(), 10.0f)) - ((view2.getRight() - view2.getLeft()) / 2)));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, marginLayoutParams);
        }
        LinearLayout linearLayout = this.f;
        if (linearLayout != null && (view = this.a) != null) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr);
            Log log = Log.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("targetView:");
            sb.append(iArr[0]);
            sb.append(',');
            sb.append(iArr[1]);
            sb.append(",width:");
            sb.append(view.getWidth());
            log.d("GrouponBubblePlainView", StringBuilderCache.release(sb));
            int width = iArr[0] + (view.getWidth() / 2);
            int iLIZJ = C840900Ws1.LIZJ();
            float fLIZ = com.bytedance.dux.tool.DuxUnitExtensionKt.LIZ(this.a.getContext(), 228.0f);
            int i = iLIZJ / 2;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("targetCenterMarginLeft:");
            sb2.append(width);
            sb2.append(",containerWidth:");
            sb2.append(fLIZ);
            sb2.append(",targetCenterMarginRight:");
            int i2 = iLIZJ - width;
            sb2.append(i2);
            log.d("GrouponBubblePlainView", StringBuilderCache.release(sb2));
            ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) layoutParams2;
            float f = width;
            float f2 = fLIZ / 2;
            if (f < f2) {
                layoutParams3.horizontalBias = 0.0f;
                linearLayout.setBackgroundResource(R.drawable.__res_0x7f0849f3);
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                int iLIZ = (int) C1468005i7.LIZ(context, 4.0f);
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                int iLIZ2 = (int) C1468005i7.LIZ(context2, 16.0f);
                Context context3 = getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                linearLayout.setPaddingRelative(iLIZ, iLIZ2, (int) C1468005i7.LIZ(context3, 20.0f), 0);
            } else if (i2 < f2) {
                layoutParams3.horizontalBias = 1.0f;
                linearLayout.setBackgroundResource(R.drawable.__res_0x7f0849f4);
                Context context4 = getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                int iLIZ3 = (int) C1468005i7.LIZ(context4, 20.0f);
                Context context5 = getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                int iLIZ4 = (int) C1468005i7.LIZ(context5, 16.0f);
                Context context6 = getContext();
                Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                linearLayout.setPaddingRelative(iLIZ3, iLIZ4, (int) C1468005i7.LIZ(context6, 4.0f), 0);
            } else {
                float f3 = iArr[0];
                float f4 = i;
                if (f3 >= f4 - f2 && f3 <= f4 + f2) {
                    layoutParams3.horizontalBias = 0.5f;
                    linearLayout.setBackgroundResource(R.drawable.__res_0x7f0849f2);
                    Context context7 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
                    int iLIZ5 = (int) C1468005i7.LIZ(context7, 20.0f);
                    Context context8 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
                    int iLIZ6 = (int) C1468005i7.LIZ(context8, 16.0f);
                    Context context9 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
                    linearLayout.setPaddingRelative(iLIZ5, iLIZ6, (int) C1468005i7.LIZ(context9, 20.0f), 0);
                } else {
                    layoutParams3.horizontalBias = 0.0f;
                    layoutParams3.setMarginStart((int) (f - f2));
                    linearLayout.setBackgroundResource(R.drawable.__res_0x7f0849f2);
                    Context context10 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context10, "getContext(...)");
                    int iLIZ7 = (int) C1468005i7.LIZ(context10, 20.0f);
                    Context context11 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context11, "getContext(...)");
                    int iLIZ8 = (int) C1468005i7.LIZ(context11, 16.0f);
                    Context context12 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context12, "getContext(...)");
                    linearLayout.setPaddingRelative(iLIZ7, iLIZ8, (int) C1468005i7.LIZ(context12, 20.0f), 0);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams3);
        }
        DuxTextView duxTextView3 = this.d;
        if (duxTextView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView3, new ACListenerS16S0200000_2(callback, data, 1242));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new View.OnClickListener() { // from class: X.04fV
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                ViewEventTracker.onViewClick(view4);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view4);
                } else {
                    OperateMonitor.onClick(view4, ViewOnClickListenerC1197004fV.class.getName());
                    LIZ(this, view4);
                }
            }

            public static void LIZ(ViewOnClickListenerC1197004fV viewOnClickListenerC1197004fV, View view4) {
                String simpleName;
                viewOnClickListenerC1197004fV.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(System.currentTimeMillis());
                        sb3.append(",2,");
                        sb3.append(viewOnClickListenerC1197004fV.toString());
                        sb3.append(',');
                        if (view4 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view4.getClass().getSimpleName();
                        }
                        sb3.append(simpleName);
                        sb3.append(',');
                        sb3.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb3.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.com.bub.GrouponBubblePlainView$bind$4", "com_bytedance_locallife_aweme_groupon_bizmodule_common_bubble_GrouponBubblePlainView$bind$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }
}
