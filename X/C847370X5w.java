package X;

import Y.ACListenerS1S1210000_2;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.dislike.C2LPPresenter;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X5w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C847370X5w {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(Aweme aweme, String str, String str2) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", awemeRawAdLIZIZ, str, null);
            c19818112ZcLJ.LIZLLL(str2, "refer");
            c19818112ZcLJ.LJIIIZ();
        }
    }

    public static void LIZIZ(Aweme aweme, View rootView, boolean z, Function0 getLPP, View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(getLPP, "getLPP");
        if (aweme == null) {
            return;
        }
        LIZ(aweme, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.cw__res_0x7f0a1739), z, "cover", onClickListener, rootView, getLPP);
        LIZ(aweme, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.cxk), z, MiPushMessage.KEY_TITLE, onClickListener, rootView, getLPP);
        LIZ(aweme, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.user_name), z, "name", onClickListener, rootView, getLPP);
        LIZ(aweme, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.cv6), z, UGCMonitor.TYPE_PHOTO, onClickListener, rootView, getLPP);
        LIZ(aweme, rootView.getRootView(), z, "blank", onClickListener, rootView, getLPP);
    }

    public static void LIZ(Aweme aweme, View view, boolean z, String str, View.OnClickListener onClickListener, final View view2, final Function0 function0) {
        View.OnTouchListener onTouchListener;
        if (view == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS1S1210000_2(onClickListener, z, aweme, str, 1));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view, new View.OnLongClickListener() { // from class: X.051v
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view3) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view3);
                }
                OperateMonitor.onLongClick(view3, ViewOnLongClickListenerC13288051v.class.getName());
                return LIZ(this, view3);
            }

            public static boolean LIZ(ViewOnLongClickListenerC13288051v viewOnLongClickListenerC13288051v, View view3) throws Throwable {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(viewOnLongClickListenerC13288051v.toString());
                        sb.append(',');
                        if (view3 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view3.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.im.ui.com1.C2CommercializeOuterMobUtilsV2$bindClickListener$2", "com_ss_android_ugc_aweme_c2page_impl_ui_commercialize_C2CommercializeOuterMobUtilsV2$bindClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                C2LPPresenter c2LPPresenterInvoke = function0.invoke();
                if (c2LPPresenterInvoke != null) {
                    c2LPPresenterInvoke.LIZLLL(view2);
                }
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        C2LPPresenter c2LPPresenter = (C2LPPresenter) function0.invoke();
        if (c2LPPresenter != null) {
            onTouchListener = (View.OnTouchListener) c2LPPresenter.LJIIL.getValue();
        } else {
            onTouchListener = null;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, onTouchListener);
    }
}
