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
import com.ss.android.ugc.aweme.c2page.impl.dislike.LPPresenter;
import com.ss.android.ugc.aweme.c2page.impl.ui.C2RecommendHolder;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Jg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20286514Jg {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(Aweme aweme, String str, String str2) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", awemeRawAdLIZIZ, str, null);
            c19818112ZcLJ.LIZLLL(str2, "refer");
            c19818112ZcLJ.LJIIIZ();
        }
    }

    public static void LIZIZ(C2Model itemData, C2ItemViewHolder holder, boolean z, View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Intrinsics.checkNotNullParameter(holder, "holder");
        LIZ(itemData, holder.getView(R.id.cw__res_0x7f0a1739), z, "cover", onClickListener, holder);
        LIZ(itemData, holder.getView(R.id.cxk), z, MiPushMessage.KEY_TITLE, onClickListener, holder);
        LIZ(itemData, holder.getView(R.id.user_name), z, "name", onClickListener, holder);
        LIZ(itemData, holder.getView(R.id.cv6), z, UGCMonitor.TYPE_PHOTO, onClickListener, holder);
        LIZ(itemData, holder.itemView, z, "blank", onClickListener, holder);
    }

    public static void LIZ(C2Model c2Model, View view, boolean z, String str, View.OnClickListener onClickListener, final C2ItemViewHolder c2ItemViewHolder) {
        C1B9D c1b9d;
        Aweme aweme;
        C2RecommendHolder c2RecommendHolder;
        LPPresenter lPPresenter;
        if (view == null) {
            return;
        }
        View.OnTouchListener onTouchListener = null;
        if ((c2Model instanceof C1B9D) && (c1b9d = (C1B9D) c2Model) != null && (aweme = c1b9d.b) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS1S1210000_2(onClickListener, z, aweme, str, 0));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view, new View.OnLongClickListener() { // from class: X.051t
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view2);
                    }
                    OperateMonitor.onLongClick(view2, ViewOnLongClickListenerC13286051t.class.getName());
                    return LIZ(this, view2);
                }

                public static boolean LIZ(ViewOnLongClickListenerC13286051t viewOnLongClickListenerC13286051t, View view2) {
                    C2RecommendHolder c2RecommendHolder2;
                    LPPresenter lPPresenter2;
                    String simpleName = null;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(viewOnLongClickListenerC13286051t.toString());
                            sb.append(',');
                            if (view2 != null) {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.im.ui.com1.C2CommercializeOuterMobUtils$bindClickListener$2", "com_ss_android_ugc_aweme_c2page_impl_ui_commercialize_C2CommercializeOuterMobUtils$bindClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    C2ItemViewHolder c2ItemViewHolder2 = c2ItemViewHolder;
                    if ((c2ItemViewHolder2 instanceof C2RecommendHolder) && (c2RecommendHolder2 = (C2RecommendHolder) c2ItemViewHolder2) != null && (lPPresenter2 = c2RecommendHolder2.o) != null) {
                        View itemView = c2ItemViewHolder2.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                        lPPresenter2.LIZJ(itemView);
                    }
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
            if ((c2ItemViewHolder instanceof C2RecommendHolder) && (c2RecommendHolder = (C2RecommendHolder) c2ItemViewHolder) != null && (lPPresenter = c2RecommendHolder.o) != null) {
                onTouchListener = (View.OnTouchListener) lPPresenter.LJIIL.getValue();
            }
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, onTouchListener);
        }
    }
}
