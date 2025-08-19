package X;

import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* renamed from: X.0dqr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class ViewOnClickListenerC1070380dqr extends RecyclerView.ViewHolder implements View.OnClickListener {
    public final Activity a;
    public final View b;
    public final AvatarImageWithVerify c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public User g;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            h2(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1070380dqr.class.getName());
            h2(this, view);
        }
    }

    public ViewOnClickListenerC1070380dqr(Activity activity, View view) {
        super(view);
        this.a = activity;
        this.b = view;
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2jt_res_0x7f0ab995);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.seu);
        this.d = textView;
        AvatarImageWithVerify avatarImageWithVerify = (AvatarImageWithVerify) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sd4);
        this.c = avatarImageWithVerify;
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.seq);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(avatarImageWithVerify, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
    }

    public static void h2(ViewOnClickListenerC1070380dqr viewOnClickListenerC1070380dqr, View view) {
        Activity activity;
        String simpleName;
        viewOnClickListenerC1070380dqr.getClass();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (!platformAbility.getNetwork().LJIIJJI(C1740710vI2.LIZJ())) {
            C1745020vOz.LIZ(R.string.network_unavailable, viewOnClickListenerC1070380dqr.b.getContext());
        } else {
            User user = viewOnClickListenerC1070380dqr.g;
            if (user != null && (activity = viewOnClickListenerC1070380dqr.a) != null) {
                String uid = user.getUid();
                String secUid = viewOnClickListenerC1070380dqr.g.getSecUid();
                int followStatus = viewOnClickListenerC1070380dqr.g.getFollowStatus();
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("enter_from", "urge_update_page");
                c1849320y7D.LJJIFFI("enter_method", "click_head");
                c1849320y7D.LJJIFFI("to_user_id", uid);
                c1849320y7D.LJIL(followStatus, "relation_tag");
                c1849320y7D.LIZ.appendStagingFlag();
                platformAbility.getAwemeMain().z0(c1849320y7D, C1740710vI2.LJ());
                C1866710yZG.LJFF("enter_personal_detail", c1849320y7D.builder());
                InterfaceC1754250vds legacy = platformAbility.getLegacy();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("aweme://user/profile/");
                sb.append(uid);
                C0MIK c0mikLJJIJIIJIL = legacy.LJJIJIIJIL(StringBuilderCache.release(sb));
                c0mikLJJIJIIJIL.LIZ.LIZIZ("enter_from", "urge_update_page");
                c0mikLJJIJIIJIL.LIZ.LIZIZ("sec_user_id", secUid);
                c0mikLJJIJIIJIL.LIZ.LIZIZ("previous_page", "message");
                c0mikLJJIJIIJIL.LIZ.LIZIZ("enter_method", "follow_button");
                c0mikLJJIJIIJIL.LIZ.LIZIZ("extra_previous_page_position", "other_places");
                platformAbility.getLegacy().LJJIL(activity, c0mikLJJIJIIJIL.LIZIZ());
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(viewOnClickListenerC1070380dqr.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.ada.UrgeUserHolder", "com_ss_android_ugc_aweme_notification_adapter_UrgeUserHolder_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
