package X;

import Y.ACListenerS57S0100000_20;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.tag.DuxTagNew;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sidebar.SideBarMobHelper;
import com.ss.android.ugc.aweme.sidebar.setting.HomeSideBarUiStyle;
import com.ss.android.ugc.aweme.sidebar.templateui.BaseSideBarItemView;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WZp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C829620WZp extends BaseSideBarItemView implements InterfaceC828980WXd<C829490WZc> {
    public Map<Integer, View> h;
    public View i;
    public C829490WZc j;
    public View.OnClickListener k;
    public DuxTagNew l;

    public final View.OnClickListener getItemClickListener() {
        return this.k;
    }

    @Override // X.InterfaceC828980WXd
    public final AbstractC829770Wa4 LLJJJ() {
        return getCurrentTipsType();
    }

    @Override // X.InterfaceC828980WXd
    public View getBubbleAnchorView() {
        View view = this.i;
        if (view == null) {
            return C829000WXf.LIZ(this);
        }
        return view;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.templateui.BaseSideBarItemView
    public final void D1() {
        int i;
        if (HomeSideBarUiStyle.LIZ()) {
            i = R.layout.__res_0x7f0d1596;
        } else {
            i = R.layout.__res_0x7f0d1595;
        }
        LayoutInflater.from(getContext()).inflate(i, this);
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dn__res_0x7f0a1c10);
        this.l = (DuxTagNew) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zdq);
    }

    public final void setItemClickListener(View.OnClickListener onClickListener) {
        this.k = onClickListener;
    }

    @Override // X.InterfaceC828980WXd
    public final boolean LL(String subTitle) {
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        return false;
    }

    @Override // X.InterfaceC828980WXd
    public void setClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.k = listener;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C829620WZp(C849860XFl sideBarContext) {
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.tem2.GridListItemView", "com_ss_android_ugc_aweme_sidebar_templateui_GridListItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [T, kotlin.Unit] */
    @Override // X.InterfaceC828980WXd
    public final void updateDotTip(boolean z) {
        if (I1(R.id.sgc).getVisibility() == 0) {
            return;
        }
        if (!z && I1(R.id.gac).getVisibility() == 8) {
            return;
        }
        ((DuxBadgeView) I1(R.id.gac)).setMode(1);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        if (z) {
            I1(R.id.gac).setVisibility(0);
            setCurrentTipsType(C829800Wa7.LIZ);
        } else {
            ((DuxBadgeView) I1(R.id.gac)).hide();
            setCurrentTipsType(C829780Wa5.LIZ);
        }
        C849930XFs.LIZ.LIZLLL((DuxBadgeView) I1(R.id.gac));
    }

    @Override // X.InterfaceC828980WXd
    public final void updateSubTitle(String str) {
        DuxTagNew duxTagNew;
        TextPaint paint;
        if (!HomeSideBarUiStyle.LIZ()) {
            return;
        }
        if (str != null && str.length() != 0) {
            float width = (getWidth() - DuxUnitExtensionKt.dp2px(8.0f)) - DuxUnitExtensionKt.dp2px(6.0f);
            if (width > 0.0f && (duxTagNew = this.l) != null && (paint = duxTagNew.getPaint()) != null && paint.measureText(str) > width) {
                str = TextUtils.ellipsize(str, paint, width, TextUtils.TruncateAt.END).toString();
            }
            DuxTagNew duxTagNew2 = this.l;
            if (duxTagNew2 != null) {
                duxTagNew2.setText(str);
            }
            DuxTagNew duxTagNew3 = this.l;
            if (duxTagNew3 != null) {
                duxTagNew3.setVisibility(0);
                return;
            }
            return;
        }
        DuxTagNew duxTagNew4 = this.l;
        if (duxTagNew4 != null) {
            duxTagNew4.setVisibility(8);
        }
    }

    /* JADX WARN: Type inference failed for: r0v29, types: [T, kotlin.Unit] */
    @Override // X.InterfaceC828980WXd
    public final void updateData(C829490WZc c829490WZc) {
        int i;
        C829430WYw c829430WYwLIZ;
        String strLIZIZ;
        C829430WYw c829430WYwLIZ2;
        String strLIZ;
        String strLIZLLL;
        C829490WZc data = c829490WZc;
        Intrinsics.checkNotNullParameter(data, "data");
        this.j = data;
        TextView textView = (TextView) I1(R.id.j85);
        if (textView != null) {
            C829490WZc c829490WZc2 = this.j;
            if (c829490WZc2 != null) {
                strLIZLLL = c829490WZc2.LIZLLL();
            } else {
                strLIZLLL = null;
            }
            textView.setText(strLIZLLL);
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            C849930XFs c849930XFs = C849930XFs.LIZ;
            C829710WZy c829710WZyLJFF = C849930XFs.LJIIIZ().LJFF();
            c849930XFs.LIZ((TextView) I1(R.id.j85), c829710WZyLJFF.LJFF());
            c849930XFs.LJI(c829710WZyLJFF.LIZ(), I1(R.id.j8t));
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082a00);
        String str = "";
        if (getSContext().LIZIZ) {
            C829490WZc c829490WZc3 = this.j;
            if (c829490WZc3 != null && (c829430WYwLIZ2 = c829490WZc3.LIZ()) != null && (strLIZ = c829430WYwLIZ2.LIZ()) != null) {
                str = strLIZ;
            }
            TextView textView2 = (TextView) I1(R.id.j85);
            if (textView2 != null) {
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060e04));
            }
            if (drawable != null) {
                DrawableCompat.wrap(drawable);
                Drawable drawableMutate = drawable.mutate();
                Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
                DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060098));
            }
            setClickable(true);
            i = R.drawable.__res_0x7f082728;
        } else {
            C829490WZc c829490WZc4 = this.j;
            if (c829490WZc4 != null && (c829430WYwLIZ = c829490WZc4.LIZ()) != null && (strLIZIZ = c829430WYwLIZ.LIZIZ()) != null) {
                str = strLIZIZ;
            }
            TextView textView3 = (TextView) I1(R.id.j85);
            if (textView3 != null) {
                textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060e05));
            }
            if (drawable != null) {
                DrawableCompat.wrap(drawable);
                Drawable drawableMutate2 = drawable.mutate();
                Intrinsics.checkNotNullExpressionValue(drawableMutate2, "mutate(...)");
                DrawableCompat.setTint(drawableMutate2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06016f));
            }
            setClickable(true);
            i = R.drawable.__res_0x7f0828d2;
        }
        E1(new C829680WZv(i, (SmartImageView) I1(R.id.j8t), getSContext().LIZJ, str));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS57S0100000_20(this, 176));
        if (Intrinsics.areEqual(getSContext().LIZJ, "entertainment_and_skittles")) {
            SideBarMobHelper.LJIIL();
        }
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

    @Override // X.InterfaceC828980WXd
    public final void LLI(int i, Integer num) {
        if (i <= 0) {
            if (I1(R.id.sgc).getVisibility() == 8) {
                return;
            }
            I1(R.id.sgc).setVisibility(8);
            setCurrentTipsType(C829780Wa5.LIZ);
            return;
        }
        I1(R.id.gac).setVisibility(8);
        ((DuxBadgeView) I1(R.id.sgc)).setUseDefaultDraw(false);
        I1(R.id.sgc).setVisibility(0);
        if (num != null) {
            ((DuxBadgeView) I1(R.id.sgc)).setMaxNumberInCount(num.intValue());
        }
        ((DuxBadgeView) I1(R.id.sgc)).setCount(i);
        setCurrentTipsType(C829790Wa6.LIZ);
        C849930XFs.LIZ.LIZLLL((DuxBadgeView) I1(R.id.sgc));
    }
}
