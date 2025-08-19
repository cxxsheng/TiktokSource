package X;

import Y.ACListenerS12S0300000_11;
import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.minigame.merge.miniapp.feedback.msg.FeedBackRedDotTipsHelper;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.minigame.merge.miniapp.titlemenu.MenuItemEventType;
import com.minigame.merge.miniapp.titlemenu.item.MenuItemOrder;
import com.minigame.merge.miniapp.titlemenu.view.MenuItemStyle;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0J0e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C489170J0e extends AbstractC489280J0p<BdpAppContext> {
    public C491350J8o a;

    @Override // com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final String getId() {
        return "feedback_and_helper";
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final C0JJY getView() {
        return this.a;
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final float getOrderId() {
        return MenuItemOrder.FeedbackAndHelperMenuItem.ordinal();
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final View getView() {
        return this.a;
    }

    public C489170J0e(BdpAppContext bdpAppContext, MenuItemStyle menuItemStyle) {
        super(bdpAppContext);
        initView(bdpAppContext, menuItemStyle);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0J8o, X.0JJY] */
    @Override // X.AbstractC489280J0p
    public final void initView(BdpAppContext bdpAppContext, final MenuItemStyle menuItemStyle) {
        int i;
        final Activity currentActivity = bdpAppContext.getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        ?? r2 = new C0JJY(currentActivity, menuItemStyle) { // from class: X.0J8o
            public final int o;

            public final int getResId() {
                return this.o;
            }

            @Override // X.C0JJY, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.tit2.v.RedDotMenuItemView", "com_minigame_merge_miniapp_titlemenu_view_RedDotMenuItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // X.C0JJY
            public final void LIZ(int i2) {
                RelativeLayout relativeLayout = new RelativeLayout(getContext());
                getContext();
                int iLIZIZ = ((int) C496360JRv.LIZIZ(this.i)) + 1;
                getContext();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, new LinearLayout.LayoutParams(iLIZIZ, ((int) C496360JRv.LIZIZ(this.j)) + 1));
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(this.a, this.b);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c, layoutParams);
                layoutParams.topMargin = C492840JEh.LIZ(getContext(), 1.0f);
                layoutParams.rightMargin = C492840JEh.LIZ(getContext(), 1.0f);
                relativeLayout.addView(this.c);
                View view = new View(getContext());
                view.setId(i2);
                SceneContextHookUtil.setViewInvokePoint(view, "com.minigame.merge.miniapp.titlemenu.view.RedDotMenuItemView.addChildView()");
                view.setVisibility(8);
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(C492840JEh.LIZ(getContext(), 7.0f), C492840JEh.LIZ(getContext(), 7.0f));
                layoutParams2.addRule(10);
                layoutParams2.addRule(11);
                view.setContentDescription(getContext().getApplicationContext().getString(R.string.__res_0x7f115ce0));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
                view.setBackground(getContext().getApplicationContext().getDrawable(R.drawable.__res_0x7f0845e5));
                relativeLayout.addView(view);
                addView(relativeLayout);
                addView(this.f);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(currentActivity, menuItemStyle, 0);
                Intrinsics.checkNotNullParameter(currentActivity, "context");
                Intrinsics.checkNotNullParameter(menuItemStyle, "style");
                this.o = R.id.quc;
            }
        };
        this.a = r2;
        r2.setIcon(this.applicationContext.getDrawable(R.drawable.__res_0x7f084825));
        C491350J8o c491350J8o = this.a;
        Context context = this.applicationContext;
        if (C489180J0f.LIZ == null) {
            HostAppInfoUtil.getHostApplication();
            C489180J0f.LIZ = new C489190J0g(C485420Iu1.LIZLLL(GameSettings.BDP_FEEDBACK_REPORT));
        }
        if (C489180J0f.LIZ.LIZ) {
            i = R.string.__res_0x7f1159b6;
        } else {
            i = R.string.__res_0x7f1159b5;
        }
        c491350J8o.setLabel(context.getString(i));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new ACListenerS12S0300000_11(bdpAppContext, currentActivity, this, 3));
        ((FeedBackRedDotTipsHelper) bdpAppContext.getService(FeedBackRedDotTipsHelper.class)).initFeedbackItemRedDotView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.quc));
        addEvent(this.a, "mp_more_selected_btn_show", MenuItemEventType.FEEDBACK.getTypeName());
    }

    public C489170J0e(BdpAppContext bdpAppContext, MenuItemStyle menuItemStyle, int i) {
        super(bdpAppContext);
        initView(bdpAppContext, menuItemStyle);
        this.isReady = false;
    }
}
