package X;

import Y.ACListenerS57S0100000_20;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.homepage.tab.util.ViewExtKt;
import com.ss.android.ugc.aweme.sidebar.setting.SideBarLoadOptV1AB;
import com.ss.android.ugc.aweme.sidebar.templateui.BaseSideBarItemView;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0WZr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C829640WZr extends BaseSideBarItemView implements InterfaceC828980WXd<C829490WZc> {
    public Map<Integer, View> h;
    public DuxBadgeView i;
    public View.OnClickListener j;

    @Override // X.InterfaceC828980WXd
    public final void LLI(int i, Integer num) {
    }

    @Override // X.InterfaceC828980WXd
    public final void updateSubTitle(String str) {
    }

    @Override // X.InterfaceC828980WXd
    public final AbstractC829770Wa4 LLJJJ() {
        return getCurrentTipsType();
    }

    @Override // X.InterfaceC828980WXd
    public View getBubbleAnchorView() {
        return C829000WXf.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.templateui.BaseSideBarItemView
    public final void D1() {
        int i;
        boolean zBooleanValue;
        Boolean bool;
        if (SideBarLoadOptV1AB.LIZJ()) {
            C2234501CQz.LIZJ(getContext(), R.layout.__res_0x7f0d1597, this);
        } else {
            LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d1597, this);
        }
        Context context = getContext();
        if (getSContext().LIZIZ) {
            i = R.drawable.__res_0x7f0824b7;
        } else {
            i = R.drawable.__res_0x7f0824b8;
        }
        setBackground(ContextCompat.getDrawable(context, i));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        Object obj = getSContext().LJ.get("adapt_large_mode");
        if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (zBooleanValue) {
            ViewExtKt.setMarginStart(I1(R.id.fw7), DuxUnitExtensionKt.dp2px(8));
            ViewExtKt.LIZJ(DuxUnitExtensionKt.dp2px(8), I1(R.id.icon_iv));
        }
        this.i = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bma);
        C849930XFs c849930XFs = C849930XFs.LIZ;
        C829690WZw c829690WZwLIZLLL = C849930XFs.LJIIIZ().LIZLLL();
        c849930XFs.LIZ((TextView) I1(R.id.fw7), c829690WZwLIZLLL.LIZJ());
        c849930XFs.LJI(c829690WZwLIZLLL.LIZ(), I1(R.id.icon_iv));
    }

    @Override // X.InterfaceC828980WXd
    public final boolean LL(String subTitle) {
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        return false;
    }

    @Override // X.InterfaceC828980WXd
    public void setClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.j = listener;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C829640WZr(C849860XFl sideBarContext) {
        Intrinsics.checkNotNullParameter(sideBarContext, "sideBarContext");
        Context contextRequireContext = sideBarContext.LIZ.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        super(sideBarContext, contextRequireContext, null, 0);
        this.h = new LinkedHashMap();
    }

    public final View I1(int i) {
        if (this.h == null) {
            this.h = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.h.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.h.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.templateui.BaseSideBarItemView, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.tem2.TopAreaHorizontalCapsuleView", "com_ss_android_ugc_aweme_sidebar_templateui_TopAreaHorizontalCapsuleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC828980WXd
    public final void updateDotTip(boolean z) {
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sidebar updateDotTip show:");
        sb.append(z);
        sb.append(", bizId:");
        sb.append(getSContext().LIZJ);
        c1bqx.LIZLLL("TopAreaHorizontalCapsuleView", StringBuilderCache.release(sb));
        DuxBadgeView duxBadgeView = this.i;
        if (duxBadgeView != null && (duxBadgeView.getVisibility() != 0 || duxBadgeView.getMode() == 1)) {
            duxBadgeView.setMode(1);
            if (z) {
                duxBadgeView.setVisibility(0);
                setCurrentTipsType(C829800Wa7.LIZ);
            } else {
                duxBadgeView.hide();
                setCurrentTipsType(C829780Wa5.LIZ);
            }
        }
        C849930XFs.LIZ.LIZLLL(this.i);
        if (this.i == null) {
            c1bqx.LIZ("TopAreaHorizontalCapsuleView", "sidebar updateDotTip badgeView is null");
        }
    }

    @Override // X.InterfaceC828980WXd
    public final void updateData(C829490WZc c829490WZc) {
        int i;
        String strLIZIZ;
        String strLIZ;
        C829490WZc data = c829490WZc;
        Intrinsics.checkNotNullParameter(data, "data");
        Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082a00);
        String str = "";
        if (getSContext().LIZIZ) {
            C829430WYw c829430WYwLIZ = data.LIZ();
            if (c829430WYwLIZ != null && (strLIZ = c829430WYwLIZ.LIZ()) != null) {
                str = strLIZ;
            }
            if (drawable != null) {
                DrawableCompat.wrap(drawable);
                Drawable drawableMutate = drawable.mutate();
                Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
                DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060098));
            }
            ((TextView) I1(R.id.fw7)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060e26));
            setClickable(true);
            i = R.drawable.__res_0x7f082728;
        } else {
            C829430WYw c829430WYwLIZ2 = data.LIZ();
            if (c829430WYwLIZ2 != null && (strLIZIZ = c829430WYwLIZ2.LIZIZ()) != null) {
                str = strLIZIZ;
            }
            if (drawable != null) {
                DrawableCompat.wrap(drawable);
                Drawable drawableMutate2 = drawable.mutate();
                Intrinsics.checkNotNullExpressionValue(drawableMutate2, "mutate(...)");
                DrawableCompat.setTint(drawableMutate2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06016f));
            }
            ((TextView) I1(R.id.fw7)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060e27));
            setClickable(true);
            i = R.drawable.__res_0x7f0828d2;
        }
        ((TextView) I1(R.id.fw7)).setText(data.LIZLLL());
        E1(new C829680WZv(i, (SmartImageView) I1(R.id.icon_iv), getSContext().LIZJ, str));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS57S0100000_20(this, 177));
    }

    @Override // X.InterfaceC828980WXd
    public final void LJJLIIIJJIZ(Bundle bundle, String schema) {
        List<String> list;
        Intrinsics.checkNotNullParameter(schema, "schema");
        FragmentActivity activity = getSContext().LIZ.getActivity();
        if (activity != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            Object obj = getSContext().LJ.get("dependent_plugins");
            if (obj instanceof List) {
                list = (List) obj;
            } else {
                list = null;
            }
            H1(schema, activity, bundle, list);
        }
    }
}
