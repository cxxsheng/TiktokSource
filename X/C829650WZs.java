package X;

import Y.ACListenerS57S0100000_20;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.widget.RadiusLayout;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.sidebar.setting.SideBarLoadOptV1AB;
import com.ss.android.ugc.aweme.sidebar.templateui.BaseSideBarItemView;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0WZs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C829650WZs extends BaseSideBarItemView implements InterfaceC828980WXd<C829490WZc> {
    public C829490WZc h;
    public View.OnClickListener i;
    public DuxTextView j;
    public SmartImageView k;
    public RadiusLayout l;

    /* renamed from: m, reason: collision with root package name */
    public DuxBadgeView f2374m;
    public boolean n;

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
        if (SideBarLoadOptV1AB.LIZJ()) {
            C2234501CQz.LIZJ(getContext(), R.layout.__res_0x7f0d15bc, this);
        } else {
            LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d15bc, this);
        }
        setClipChildren(false);
        RadiusLayout radiusLayout = (RadiusLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cg);
        this.l = radiusLayout;
        if (radiusLayout != null) {
            radiusLayout.setRadius(TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        this.j = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.title);
        this.k = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.icon);
        this.f2374m = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bma);
        C849930XFs c849930XFs = C849930XFs.LIZ;
        C829730Wa0 c829730Wa0LJII = C849930XFs.LJIIIZ().LJII();
        c849930XFs.LIZ(this.j, c829730Wa0LJII.LIZJ());
        c849930XFs.LJI(c829730Wa0LJII.LIZ(), this.k);
    }

    @Override // X.InterfaceC828980WXd
    public void setClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.i = listener;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C829650WZs(C849860XFl sideBarContext) {
        Intrinsics.checkNotNullParameter(sideBarContext, "sideBarContext");
        Context contextRequireContext = sideBarContext.LIZ.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        super(sideBarContext, contextRequireContext, null, 0);
    }

    @Override // X.InterfaceC828980WXd
    public final boolean LL(String subTitle) {
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        if (HomeSideBarServiceProxy.INSTANCE.pageWidth() < 288) {
            return true;
        }
        return false;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.tem2.TopAreaVerticalCellView", "com_ss_android_ugc_aweme_sidebar_templateui_TopAreaVerticalCellView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
        c1bqx.LIZLLL("TopAreaVerticalCellView", StringBuilderCache.release(sb));
        DuxBadgeView duxBadgeView = this.f2374m;
        if (duxBadgeView != null) {
            if (z) {
                duxBadgeView.setMode(1);
                I1(duxBadgeView);
                duxBadgeView.setVisibility(0);
                setCurrentTipsType(C829800Wa7.LIZ);
            } else {
                if (duxBadgeView.getMode() != 1) {
                    return;
                }
                duxBadgeView.hide();
                setCurrentTipsType(C829780Wa5.LIZ);
            }
        }
        if (this.f2374m == null) {
            c1bqx.LIZ("TopAreaVerticalCellView", "sidebar updateDotTip badgeView is null");
        }
    }

    @Override // X.InterfaceC828980WXd
    public final void updateSubTitle(String str) {
        boolean z;
        DuxBadgeView duxBadgeView = this.f2374m;
        if (duxBadgeView != null) {
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                if (LL(str)) {
                    updateDotTip(true);
                    this.n = true;
                    return;
                }
                duxBadgeView.setMode(3);
                duxBadgeView.setText(str);
                I1(duxBadgeView);
                duxBadgeView.setVisibility(0);
                setCurrentTipsType(C829810Wa8.LIZ);
                return;
            }
            if (duxBadgeView.getMode() != 3 && !this.n) {
                return;
            }
            duxBadgeView.hide();
            setCurrentTipsType(C829780Wa5.LIZ);
        }
    }

    public static void I1(DuxBadgeView duxBadgeView) {
        int i;
        C849930XFs.LIZ.LIZLLL(duxBadgeView);
        int mode = duxBadgeView.getMode();
        if (mode != 1) {
            if (mode != 2) {
                if (mode == 3) {
                    duxBadgeView.measure(View.MeasureSpec.makeMeasureSpec(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 59, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), Integer.MIN_VALUE), 1073741824);
                    duxBadgeView.setTranslationY(TypedValue.applyDimension(1, -4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    if (C849930XFs.LJIIJ() > 1.0f) {
                        i = 16;
                    } else {
                        i = 18;
                    }
                    if (duxBadgeView.getMeasuredWidth() <= TypedValue.applyDimension(1, i + 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) {
                        duxBadgeView.setTranslationX(duxBadgeView.getMeasuredWidth() - TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        return;
                    } else {
                        duxBadgeView.setTranslationX(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        return;
                    }
                }
                return;
            }
            duxBadgeView.measure(0, 1073741824);
            duxBadgeView.setTranslationX(duxBadgeView.getMeasuredWidth() - TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            duxBadgeView.setTranslationY(TypedValue.applyDimension(1, -4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            return;
        }
        duxBadgeView.setTranslationX(0.0f);
        duxBadgeView.setTranslationY(TypedValue.applyDimension(1, 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // X.InterfaceC828980WXd
    public final void updateData(C829490WZc c829490WZc) {
        int i;
        C829430WYw c829430WYwLIZ;
        String strLIZIZ;
        C829430WYw c829430WYwLIZ2;
        String strLIZ;
        C829490WZc data = c829490WZc;
        Intrinsics.checkNotNullParameter(data, "data");
        this.h = data;
        DuxTextView duxTextView = this.j;
        if (duxTextView != null) {
            duxTextView.setText(data.LIZLLL());
        }
        String str = "";
        if (getSContext().LIZIZ) {
            C829490WZc c829490WZc2 = this.h;
            if (c829490WZc2 != null && (c829430WYwLIZ2 = c829490WZc2.LIZ()) != null && (strLIZ = c829430WYwLIZ2.LIZ()) != null) {
                str = strLIZ;
            }
            DuxTextView duxTextView2 = this.j;
            if (duxTextView2 != null) {
                duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060e04));
            }
            RadiusLayout radiusLayout = this.l;
            if (radiusLayout != null) {
                radiusLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060104));
            }
            setClickable(true);
            i = R.drawable.__res_0x7f082728;
        } else {
            C829490WZc c829490WZc3 = this.h;
            if (c829490WZc3 != null && (c829430WYwLIZ = c829490WZc3.LIZ()) != null && (strLIZIZ = c829430WYwLIZ.LIZIZ()) != null) {
                str = strLIZIZ;
            }
            DuxTextView duxTextView3 = this.j;
            if (duxTextView3 != null) {
                duxTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060e05));
            }
            RadiusLayout radiusLayout2 = this.l;
            if (radiusLayout2 != null) {
                radiusLayout2.setBackgroundColor(-1);
            }
            setClickable(true);
            i = R.drawable.__res_0x7f0828d2;
        }
        SmartImageView smartImageView = this.k;
        if (smartImageView != null) {
            E1(new C829680WZv(i, smartImageView, getSContext().LIZJ, str));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS57S0100000_20(this, 179));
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
        DuxBadgeView duxBadgeView = this.f2374m;
        if (duxBadgeView != null) {
            if (i > 0) {
                duxBadgeView.setMode(2);
                if (num != null) {
                    duxBadgeView.setMaxNumberInCount(num.intValue());
                }
                duxBadgeView.setCount(i);
                I1(duxBadgeView);
                duxBadgeView.setVisibility(0);
                setCurrentTipsType(C829790Wa6.LIZ);
                return;
            }
            if (duxBadgeView.getMode() != 2) {
                return;
            }
            duxBadgeView.hide();
            setCurrentTipsType(C829780Wa5.LIZ);
        }
    }
}
