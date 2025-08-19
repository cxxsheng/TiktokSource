package X;

import Y.ACListenerS57S0100000_20;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sidebar.SideBarMobHelper;
import com.ss.android.ugc.aweme.sidebar.templateui.BaseSideBarItemView;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WZo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C829610WZo extends BaseSideBarItemView implements InterfaceC828980WXd<C829490WZc> {
    public boolean h;
    public SmartImageView i;
    public DuxTextView j;
    public DuxTextView k;
    public DuxBadgeView l;

    /* renamed from: m, reason: collision with root package name */
    public DuxImageView f2373m;
    public C829490WZc n;
    public View.OnClickListener o;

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
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, DuxUnitExtensionKt.dp2px(48));
        setPadding(DuxUnitExtensionKt.dp2px(12), 0, DuxUnitExtensionKt.dp2px(12), 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d1594, this);
        this.i = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nxa);
        this.j = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vz6);
        this.k = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uvg);
        this.l = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gax);
        this.f2373m = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.a3__res_0x7f0a0b53);
        setBackground(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f0824c8));
    }

    @Override // X.InterfaceC828980WXd
    public final boolean LL(String subTitle) {
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        return false;
    }

    @Override // X.InterfaceC828980WXd
    public void setClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.o = listener;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C829610WZo(C849860XFl sideBarContext) {
        Intrinsics.checkNotNullParameter(sideBarContext, "sideBarContext");
        Context contextRequireContext = sideBarContext.LIZ.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        super(sideBarContext, contextRequireContext, null, 0);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.tem2.VerticalListItemView", "com_ss_android_ugc_aweme_sidebar_templateui_VerticalListItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC828980WXd
    public final void updateDotTip(boolean z) {
        DuxBadgeView duxBadgeView = this.l;
        if (duxBadgeView != null) {
            if (duxBadgeView.getVisibility() == 0 && duxBadgeView.getMode() != 1) {
                return;
            }
            duxBadgeView.setMode(1);
            C849930XFs.LIZ.LIZLLL(duxBadgeView);
            if (z) {
                duxBadgeView.setVisibility(0);
                setCurrentTipsType(C829800Wa7.LIZ);
            } else {
                duxBadgeView.setVisibility(8);
                setCurrentTipsType(C829780Wa5.LIZ);
            }
        }
    }

    @Override // X.InterfaceC828980WXd
    public final void updateSubTitle(String str) {
        if (str != null && str.length() != 0) {
            DuxTextView duxTextView = this.k;
            if (duxTextView != null) {
                duxTextView.setText(str);
            }
            DuxTextView duxTextView2 = this.k;
            if (duxTextView2 != null) {
                duxTextView2.setVisibility(0);
                return;
            }
            return;
        }
        DuxTextView duxTextView3 = this.k;
        if (duxTextView3 == null) {
            return;
        }
        duxTextView3.setVisibility(8);
    }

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
        this.n = data;
        DuxTextView duxTextView = this.j;
        if (duxTextView != null) {
            duxTextView.setText(data.LIZLLL());
        }
        DuxTextView duxTextView2 = this.j;
        String str = "";
        if (duxTextView2 != null) {
            Context context = getContext();
            Object[] objArr = new Object[1];
            C829490WZc c829490WZc2 = this.n;
            if (c829490WZc2 == null || (strLIZLLL = c829490WZc2.LIZLLL()) == null) {
                strLIZLLL = "";
            }
            objArr[0] = strLIZLLL;
            duxTextView2.setContentDescription(context.getString(R.string.__res_0x7f11395f, objArr));
        }
        Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082a00);
        if (!this.h) {
            C849930XFs c849930XFs = C849930XFs.LIZ;
            C829700WZx c829700WZxLJIIIIZZ = C849930XFs.LJIIIZ().LJIIIIZZ();
            c849930XFs.LIZ(this.j, c829700WZxLJIIIIZZ.LJII());
            c849930XFs.LIZ(this.k, c829700WZxLJIIIIZZ.LJI());
            c849930XFs.LJI(c829700WZxLJIIIIZZ.LIZIZ(), this.i);
            c849930XFs.LJI(c829700WZxLJIIIIZZ.LIZ(), this.f2373m);
            this.h = true;
        }
        if (getSContext().LIZIZ) {
            C829490WZc c829490WZc3 = this.n;
            if (c829490WZc3 != null && (c829430WYwLIZ2 = c829490WZc3.LIZ()) != null && (strLIZ = c829430WYwLIZ2.LIZ()) != null) {
                str = strLIZ;
            }
            if (drawable != null) {
                DrawableCompat.wrap(drawable);
                Drawable drawableMutate = drawable.mutate();
                Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
                DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060098));
                DuxImageView duxImageView = this.f2373m;
                if (duxImageView != null) {
                    duxImageView.setImageDrawable(drawableMutate);
                }
            }
            setClickable(true);
            i = R.drawable.__res_0x7f082728;
        } else {
            C829490WZc c829490WZc4 = this.n;
            if (c829490WZc4 != null && (c829430WYwLIZ = c829490WZc4.LIZ()) != null && (strLIZIZ = c829430WYwLIZ.LIZIZ()) != null) {
                str = strLIZIZ;
            }
            if (drawable != null) {
                DrawableCompat.wrap(drawable);
                Drawable drawableMutate2 = drawable.mutate();
                Intrinsics.checkNotNullExpressionValue(drawableMutate2, "mutate(...)");
                DrawableCompat.setTint(drawableMutate2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06016f));
                DuxImageView duxImageView2 = this.f2373m;
                if (duxImageView2 != null) {
                    duxImageView2.setImageDrawable(drawableMutate2);
                }
            }
            setClickable(true);
            i = R.drawable.__res_0x7f0828d2;
        }
        SmartImageView smartImageView = this.i;
        if (smartImageView != null) {
            E1(new C829680WZv(i, smartImageView, getSContext().LIZJ, str));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS57S0100000_20(this, 180));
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
        DuxBadgeView duxBadgeView = this.l;
        if (duxBadgeView != null) {
            if (i <= 0) {
                if (duxBadgeView.getMode() == 2 && duxBadgeView.getVisibility() == 0) {
                    duxBadgeView.setVisibility(8);
                    setCurrentTipsType(C829780Wa5.LIZ);
                    return;
                }
                return;
            }
            duxBadgeView.setMode(2);
            C849930XFs.LIZ.LIZLLL(duxBadgeView);
            duxBadgeView.setVisibility(0);
            if (num != null) {
                duxBadgeView.setMaxNumberInCount(num.intValue());
            }
            duxBadgeView.setCount(i);
            setCurrentTipsType(C829790Wa6.LIZ);
        }
    }
}
