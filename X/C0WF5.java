package X;

import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.closefriends.audio.wave.player.AudioPlayerState;
import com.ss.android.ugc.aweme.closefriends.audio.wave.player.IAudioPlayerContext;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* renamed from: X.0WF5, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WF5 implements View.OnClickListener {
    public final IAudioPlayerContext a;
    public long b;

    public C0WF5(IAudioPlayerContext iAudioPlayerContext) {
        this.a = iAudioPlayerContext;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C0WF5.class.getName());
            LIZ(this, view);
        }
    }

    public static void LIZ(C0WF5 c0wf5, View view) {
        AudioPlayerState state;
        c0wf5.getClass();
        String simpleName = null;
        if (view != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (Math.abs(jCurrentTimeMillis - c0wf5.b) > 500) {
                c0wf5.b = jCurrentTimeMillis;
                IAudioPlayerContext iAudioPlayerContext = c0wf5.a;
                if (iAudioPlayerContext != null && (state = iAudioPlayerContext.getState()) != null) {
                    switch (C1406690mbI.LIZ[state.ordinal()]) {
                        case 1:
                        case 2:
                            c0wf5.a.tryPause();
                            break;
                        case 3:
                            c0wf5.a.LIZIZ();
                            break;
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                            c0wf5.a.LIZ();
                            break;
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c0wf5.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.au.wave.lis2.DefaultAudioViewClickListener", "com_ss_android_ugc_aweme_closefriends_audio_wave_listener_DefaultAudioViewClickListener_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
