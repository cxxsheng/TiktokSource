package X;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.util.VideoUtils;
import com.minigame.merge.miniapp.video.core.VideoGestureSupportViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* renamed from: X.1CBy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class ViewOnClickListenerC2230591CBy extends C1CC1 implements View.OnClickListener {
    public ImageView c;
    public C1CC9 d;
    public boolean e;

    @Override // X.C1CC1
    public final int LIZIZ() {
        return R.layout.__res_0x7f0d25a4;
    }

    @Override // X.C1CC1
    public final int LIZJ() {
        return R.id.nsk;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJFF(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC2230591CBy.class.getName());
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
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nrv);
        this.c = imageView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, this);
        if (this.e) {
            C496360JRv.LJIJJ(this.c, 0);
        } else {
            C496360JRv.LJIJJ(this.c, 4);
        }
    }

    public static void LJFF(ViewOnClickListenerC2230591CBy viewOnClickListenerC2230591CBy, View view) {
        viewOnClickListenerC2230591CBy.getClass();
        if (view.getId() == R.id.nrv) {
            C496460JSf.LIZ(VideoUtils.LIZIZ(viewOnClickListenerC2230591CBy.a));
            C1CC9 c1cc9 = viewOnClickListenerC2230591CBy.d;
            if (c1cc9 != null) {
                C1CC5 c1cc5 = (C1CC5) c1cc9;
                if (c1cc5.LIZ.LIZJ() != null) {
                    c1cc5.LIZ.LIZJ().execCommand(1004);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC2230591CBy.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.vi.plu.fea.to.TopToolbarLayout", "com_minigame_merge_miniapp_video_plugin_feature_toolbar_TopToolbarLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
