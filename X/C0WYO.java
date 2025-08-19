package X;

import Y.ACListenerS19S0200000_6;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_impl.sidebar.view.base.BaseSideBarItemView;
import com.ss.ttm.player.MediaPlayer;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0WYO, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WYO extends BaseSideBarItemView implements InterfaceC828980WXd<C0WYQ> {
    public final C849860XFl d;
    public Map<Integer, View> e;
    public C0WYQ f;
    public View.OnClickListener g;

    @Override // X.InterfaceC828980WXd
    public final void LLI(int i, Integer num) {
    }

    @Override // X.InterfaceC828980WXd
    public final void updateSubTitle(String str) {
    }

    @Override // X.InterfaceC828980WXd
    public final AbstractC829770Wa4 LLJJJ() {
        return C829780Wa5.LIZ;
    }

    public final View.OnClickListener getItemClickListener() {
        return this.g;
    }

    @Override // X.InterfaceC828980WXd
    public View getBubbleAnchorView() {
        return C829000WXf.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.sidebar.view.base.BaseSideBarItemView
    public final void D1() {
        addView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2077, this, false));
    }

    public final void setItemClickListener(View.OnClickListener onClickListener) {
        this.g = onClickListener;
    }

    @Override // X.InterfaceC828980WXd
    public final boolean LL(String subTitle) {
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        return false;
    }

    @Override // X.InterfaceC828980WXd
    public void setClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.g = listener;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0WYO(C849860XFl sContext) {
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        Context contextRequireContext = sContext.LIZ.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        super(contextRequireContext, null, 0);
        this.d = sContext;
        this.e = new LinkedHashMap();
    }

    public final View H1(int i) {
        if (this.e == null) {
            this.e = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.e.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.e.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.sidebar.view.base.BaseSideBarItemView, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.si.v.fixed_pos.PadFixPosCellView", "com_ss_android_ugc_aweme_pad_impl_sidebar_view_fixed_pos_PadFixPosCellView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC828980WXd
    public final void updateDotTip(boolean z) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ((DuxBadgeView) H1(R.id.gac)).setMode(1);
        if (z) {
            H1(R.id.gac).setVisibility(0);
            ViewGroup.LayoutParams layoutParams = H1(R.id.gac).getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(DuxUnitExtensionKt.dp2px(16.5f));
                marginLayoutParams.leftMargin = MathKt__MathJVMKt.roundToInt(DuxUnitExtensionKt.dp2px(16.5f));
                return;
            }
            return;
        }
        H1(R.id.gac).setVisibility(8);
    }

    @Override // X.InterfaceC828980WXd
    public final void updateData(C0WYQ c0wyq) {
        C0WYP c0wypLJ;
        String strLIZIZ;
        C0WYP c0wypLJ2;
        String strLIZ;
        String strLIZLLL;
        C0WYQ data = c0wyq;
        Intrinsics.checkNotNullParameter(data, "data");
        this.f = data;
        TextView textView = (TextView) H1(R.id.is5);
        if (textView != null) {
            C0WYQ c0wyq2 = this.f;
            if (c0wyq2 != null) {
                strLIZLLL = c0wyq2.LIZLLL();
            } else {
                strLIZLLL = null;
            }
            textView.setText(strLIZLLL);
        }
        String str = "";
        if (this.d.LIZIZ) {
            C0WYQ c0wyq3 = this.f;
            if (c0wyq3 != null && (c0wypLJ2 = c0wyq3.LJ()) != null && (strLIZ = c0wypLJ2.LIZ()) != null) {
                str = strLIZ;
            }
            TextView textView2 = (TextView) H1(R.id.is5);
            if (textView2 != null) {
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060e04));
            }
            setClickable(true);
        } else {
            C0WYQ c0wyq4 = this.f;
            if (c0wyq4 != null && (c0wypLJ = c0wyq4.LJ()) != null && (strLIZIZ = c0wypLJ.LIZIZ()) != null) {
                str = strLIZIZ;
            }
            TextView textView3 = (TextView) H1(R.id.is5);
            if (textView3 != null) {
                textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060e05));
            }
            setClickable(true);
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
        lightenImageRequestBuilderLoad.callerId(this.d.LIZJ);
        lightenImageRequestBuilderLoad.into((ISmartImageView) H1(R.id.is4));
        lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f084b59);
        lightenImageRequestBuilderLoad.display();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS19S0200000_6(this, this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
    }

    @Override // X.InterfaceC828980WXd
    public final void LJJLIIIJJIZ(Bundle bundle, String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        FragmentActivity activity = this.d.LIZ.getActivity();
        if (activity != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            E1(activity, bundle, "fixed_pos", schema);
        }
    }
}
