package X;

import Y.ACListenerS31S1100000_4;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09AS, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09AS extends FrameLayout {
    public final ViewGroup a;
    public final View b;
    public final Lazy c;
    public InterfaceC349280Dfv d;

    private final TextView getGroupTitleTextView() {
        return (TextView) this.c.getValue();
    }

    private final void setChartClickListener(String str) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.det);
        if (str.length() > 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS31S1100000_4(this, str, 0));
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C09AS(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(context, 18));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d34a2, this, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.a = viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.det);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.v.GroupTitleLayout", "com_bytedance_android_ec_common_impl_sku_view_GroupTitleLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(C09AV groupTitleVO) {
        LinearLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(groupTitleVO, "groupTitleVO");
        if (groupTitleVO.equals(null)) {
            return;
        }
        C09AU c09au = groupTitleVO.LIZ;
        getGroupTitleTextView().setTextColor(c09au.LIZ);
        getGroupTitleTextView().setTextSize(2, c09au.LIZIZ);
        getGroupTitleTextView().getPaint().setFakeBoldText(c09au.LIZJ);
        getGroupTitleTextView().setIncludeFontPadding(false);
        getGroupTitleTextView().setText(c09au.LIZLLL);
        if (c09au.LJ) {
            TextView groupTitleTextView = getGroupTitleTextView();
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.setMargins(0, (int) UIUtils.dip2Px(getContext().getApplicationContext(), 16.0f), 0, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(groupTitleTextView, layoutParams2);
        } else {
            TextView groupTitleTextView2 = getGroupTitleTextView();
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams3.setMargins(0, 0, 0, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(groupTitleTextView2, layoutParams3);
        }
        C09AT c09at = groupTitleVO.LIZIZ;
        if (c09at != null) {
            this.b.setVisibility(0);
            GenericDraweeView genericDraweeView = (GenericDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.kw__res_0x7f0a4a0f);
            ViewGroup.LayoutParams layoutParams4 = genericDraweeView.getLayoutParams();
            if ((layoutParams4 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams4) != null) {
                layoutParams.width = DimensUtilKt.getDp(Integer.valueOf(c09at.LIZLLL));
                layoutParams.height = DimensUtilKt.getDp(Integer.valueOf(c09at.LJ));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(genericDraweeView, layoutParams);
            }
            if (c09at.LIZJ == null) {
                Intrinsics.checkNotNull(genericDraweeView);
                genericDraweeView.setVisibility(8);
            } else {
                ECFrescoHelper.bindImage(genericDraweeView, c09at.LIZJ);
            }
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id._1w7_res_0x7f0ab566)).setText(c09at.LIZIZ);
            setChartClickListener(c09at.LJFF);
            return;
        }
        this.b.setVisibility(8);
    }

    public final void LIZ(C09AV groupTitleVO, InterfaceC349280Dfv interfaceC349280Dfv) {
        LinearLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(groupTitleVO, "groupTitleVO");
        if (groupTitleVO.equals(null)) {
            return;
        }
        C09AU c09au = groupTitleVO.LIZ;
        if (interfaceC349280Dfv != null) {
            this.d = interfaceC349280Dfv;
        }
        getGroupTitleTextView().setTextColor(c09au.LIZ);
        getGroupTitleTextView().setTextSize(2, c09au.LIZIZ);
        getGroupTitleTextView().getPaint().setFakeBoldText(c09au.LIZJ);
        getGroupTitleTextView().setIncludeFontPadding(false);
        getGroupTitleTextView().setText(c09au.LIZLLL);
        if (c09au.LJ) {
            TextView groupTitleTextView = getGroupTitleTextView();
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.setMargins(0, (int) UIUtils.dip2Px(getContext().getApplicationContext(), 16.0f), 0, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(groupTitleTextView, layoutParams2);
        }
        this.a.addView(getGroupTitleTextView(), 0);
        C09AT c09at = groupTitleVO.LIZIZ;
        if (c09at != null) {
            this.b.setVisibility(0);
            GenericDraweeView genericDraweeView = (GenericDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.kw__res_0x7f0a4a0f);
            ViewGroup.LayoutParams layoutParams3 = genericDraweeView.getLayoutParams();
            if ((layoutParams3 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams3) != null) {
                layoutParams.width = DimensUtilKt.getDp(Integer.valueOf(c09at.LIZLLL));
                layoutParams.height = DimensUtilKt.getDp(Integer.valueOf(c09at.LJ));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(genericDraweeView, layoutParams);
            }
            if (c09at.LIZJ == null) {
                Intrinsics.checkNotNull(genericDraweeView);
                genericDraweeView.setVisibility(8);
            } else {
                ECFrescoHelper.bindImage(genericDraweeView, c09at.LIZJ);
            }
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id._1w7_res_0x7f0ab566)).setText(c09at.LIZIZ);
            setChartClickListener(c09at.LJFF);
        } else {
            this.b.setVisibility(8);
        }
        addView(this.a);
    }
}
