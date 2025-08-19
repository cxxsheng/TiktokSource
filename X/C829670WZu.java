package X;

import X.C0XD3;
import X.C0XNL;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.sidebar.SideBarMobHelper;
import com.ss.android.ugc.aweme.sidebar.setting.SideBarLoadOptV1AB;
import com.ss.android.ugc.aweme.sidebar.templateui.BaseSideBarItemView;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WZu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C829670WZu extends BaseSideBarItemView implements InterfaceC828980WXd<C829490WZc> {
    public View.OnClickListener h;
    public DuxBadgeView i;
    public SmartImageView j;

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
        if (SideBarLoadOptV1AB.LIZJ()) {
            C2234501CQz.LIZJ(getContext(), R.layout.__res_0x7f0d15bd, this);
        } else {
            LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d15bd, this);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(DuxUnitExtensionKt.dp2px(36), DuxUnitExtensionKt.dp2px(36)));
        Context context = getContext();
        if (getSContext().LIZIZ) {
            i = R.drawable.__res_0x7f0824c6;
        } else {
            i = R.drawable.__res_0x7f0824c7;
        }
        setBackground(ContextCompat.getDrawable(context, i));
        this.i = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bma);
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0vk_res_0x7f0aaedb);
        this.j = smartImageView;
        C849930XFs.LIZ.LJI(C849930XFs.LJIIIZ().LIZLLL().LIZ(), smartImageView);
    }

    @Override // X.InterfaceC828980WXd
    public final boolean LL(String subTitle) {
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        return false;
    }

    @Override // X.InterfaceC828980WXd
    public void setClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.h = listener;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C829670WZu(C849860XFl sideBarContext) {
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.tem2.TopAreaHorizontalCircleView", "com_ss_android_ugc_aweme_sidebar_templateui_TopAreaHorizontalCircleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
        c1bqx.LIZLLL("TopAreaHorizontalCircleView", StringBuilderCache.release(sb));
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
            c1bqx.LIZ("TopAreaHorizontalCircleView", "sidebar updateDotTip badgeView is null");
        }
    }

    @Override // X.InterfaceC828980WXd
    public final void updateData(C829490WZc c829490WZc) {
        String strLIZIZ;
        int i;
        final C829490WZc data = c829490WZc;
        Intrinsics.checkNotNullParameter(data, "data");
        Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082a00);
        String str = "";
        if (getSContext().LIZIZ) {
            C829430WYw c829430WYwLIZ = data.LIZ();
            if (c829430WYwLIZ == null || (strLIZIZ = c829430WYwLIZ.LIZ()) == null) {
                strLIZIZ = "";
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
            C829430WYw c829430WYwLIZ2 = data.LIZ();
            if (c829430WYwLIZ2 == null || (strLIZIZ = c829430WYwLIZ2.LIZIZ()) == null) {
                strLIZIZ = "";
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
        SmartImageView smartImageView = this.j;
        if (smartImageView != null) {
            E1(new C829680WZv(i, smartImageView, getSContext().LIZJ, strLIZIZ));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.sidebar.templateui.TopAreaHorizontalCircleView$updateData$4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, TopAreaHorizontalCircleView$updateData$4.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(TopAreaHorizontalCircleView$updateData$4 topAreaHorizontalCircleView$updateData$4, View view) {
                String string;
                String string2;
                topAreaHorizontalCircleView$updateData$4.getClass();
                String simpleName = null;
                if (!NoDoubleClickUtils.LIZ(view, 500L)) {
                    C0XD3 c0xd3 = new C0XD3();
                    c0xd3.LIZIZ(topAreaHorizontalCircleView$updateData$4.a.getSContext().LIZJ);
                    Object obj = topAreaHorizontalCircleView$updateData$4.a.getSContext().LJ.get("schema");
                    String str2 = "";
                    if (obj == null || (string = obj.toString()) == null) {
                        string = "";
                    }
                    c0xd3.LJ(string);
                    Object obj2 = topAreaHorizontalCircleView$updateData$4.a.getSContext().LJ.get(MiPushMessage.KEY_TITLE);
                    if (obj2 != null && (string2 = obj2.toString()) != null) {
                        str2 = string2;
                    }
                    c0xd3.LIZIZ = str2;
                    c0xd3.LIZJ(topAreaHorizontalCircleView$updateData$4.a.getCurrentTipsType());
                    SideBarMobHelper.LJIILLIIL(c0xd3.LIZ(), false, null, null);
                    if (data.LIZIZ() && !AccountProxyService.userService().isLogin()) {
                        AccountProxyService.showLogin(topAreaHorizontalCircleView$updateData$4.a.getSContext().LIZ.getContext(), (String) IPadCommonServiceDelegate.INSTANCE.LJJIIJ(AFLambdaS318S0000000_20.get$arr$(657), AFLambdaS318S0000000_20.get$arr$(658)), "click", null, new AccountProxyService.OnLoginCallback() { // from class: X.0WWh
                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final void onResultCancelled(Bundle bundle) {
                            }

                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final void onResultOK() {
                            }
                        });
                    } else {
                        View.OnClickListener onClickListener = topAreaHorizontalCircleView$updateData$4.a.h;
                        if (onClickListener != null) {
                            onClickListener.onClick(view);
                        }
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(topAreaHorizontalCircleView$updateData$4.toString());
                        sb.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.tem2.TopAreaHorizontalCircleView$updateData$4", "com_ss_android_ugc_aweme_sidebar_templateui_TopAreaHorizontalCircleView$updateData$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        setImportantForAccessibility(1);
        String strLIZLLL = data.LIZLLL();
        if (strLIZLLL != null) {
            str = strLIZLLL;
        }
        setContentDescription(str);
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
