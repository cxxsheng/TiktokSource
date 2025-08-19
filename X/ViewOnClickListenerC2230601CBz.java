package X;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.video.core.VideoGestureSupportViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* renamed from: X.1CBz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class ViewOnClickListenerC2230601CBz extends C1CC1 implements View.OnClickListener {
    public ImageView c;
    public C1CC8 d;
    public boolean e;
    public boolean f;
    public boolean g;

    @Override // X.C1CC1
    public final int LIZIZ() {
        return R.layout.__res_0x7f0d25a0;
    }

    @Override // X.C1CC1
    public final int LIZJ() {
        return R.id.zej;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJFF(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC2230601CBz.class.getName());
            LJFF(this, view);
        }
    }

    @Override // X.C1CC1
    public final void LIZLLL(Context context, VideoGestureSupportViewGroup videoGestureSupportViewGroup) {
        super.LIZLLL(context, videoGestureSupportViewGroup);
        View view = this.a;
        if (view == null) {
            return;
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nr8);
        this.c = imageView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, this);
    }

    public final void LJI(boolean z, boolean z2) {
        int i;
        this.f = z2;
        this.e = z;
        ImageView imageView = this.c;
        if (imageView != null) {
            if (z) {
                if (this.g) {
                    i = R.drawable.__res_0x7f08484a;
                } else {
                    i = R.drawable.__res_0x7f08484d;
                }
            } else if (z2) {
                if (this.g) {
                    i = R.drawable.__res_0x7f08484c;
                } else {
                    i = R.drawable.__res_0x7f08484f;
                }
            } else if (this.g) {
                i = R.drawable.__res_0x7f08484b;
            } else {
                i = R.drawable.__res_0x7f08484e;
            }
            imageView.setImageResource(i);
        }
    }

    public static void LJFF(ViewOnClickListenerC2230601CBz viewOnClickListenerC2230601CBz, View view) {
        C1CC8 c1cc8;
        viewOnClickListenerC2230601CBz.getClass();
        if (view.getId() == R.id.nr8 && (c1cc8 = viewOnClickListenerC2230601CBz.d) != null) {
            C1CC4 c1cc4 = (C1CC4) c1cc8;
            if (!viewOnClickListenerC2230601CBz.e) {
                c1cc4.LIZ.LIZJ().execCommand(2007);
            } else {
                c1cc4.LIZ.LIZJ().execCommand(2008);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC2230601CBz.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.vi.plu.fea.to.CenterToolbarLayout", "com_minigame_merge_miniapp_video_plugin_feature_toolbar_CenterToolbarLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
