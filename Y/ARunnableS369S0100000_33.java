package Y;

import X.C1271630j5S;
import X.C1278240jG7;
import X.C13ZJ;
import X.C1672760tWR;
import X.C8386039h;
import X.InterfaceC1672800tWV;
import android.view.View;
import androidx.transition.ChangeBounds;
import androidx.transition.TransitionManager;
import androidx.transition.TransitionSet;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.setting.ui.SettingCommonProtocolActivity;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes28.dex */
public class ARunnableS369S0100000_33 implements Runnable {
    public final int $t;
    public Object l0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$9(ARunnableS369S0100000_33 aRunnableS369S0100000_33) {
        ((VideoSurfaceHolderImpl) aRunnableS369S0100000_33.l0).LJIJI();
    }

    public static final void run$2(ARunnableS369S0100000_33 aRunnableS369S0100000_33) {
        VideoViewHolder videoViewHolder = (VideoViewHolder) aRunnableS369S0100000_33.l0;
        videoViewHolder.H2.LJLLL(videoViewHolder.L);
    }

    public static final void run$7(ARunnableS369S0100000_33 aRunnableS369S0100000_33) {
        C1278240jG7 c1278240jG7 = (C1278240jG7) aRunnableS369S0100000_33.l0;
        InterfaceC1672800tWV interfaceC1672800tWVLIZIZ = C1672760tWR.LIZIZ();
        Intrinsics.checkNotNull(interfaceC1672800tWVLIZIZ);
        interfaceC1672800tWVLIZIZ.LIZJ(c1278240jG7);
    }

    public static final void run$8(ARunnableS369S0100000_33 aRunnableS369S0100000_33) {
        ((View) aRunnableS369S0100000_33.l0).setVisibility(4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void run$0(ARunnableS369S0100000_33 aRunnableS369S0100000_33) {
        Ref.ObjectRef view = (Ref.ObjectRef) aRunnableS369S0100000_33.l0;
        Intrinsics.checkNotNullParameter(view, "$view");
        ((View) view.element).requestLayout();
    }

    public static final void run$1(ARunnableS369S0100000_33 aRunnableS369S0100000_33) {
        VideoViewHolder videoViewHolder = (VideoViewHolder) aRunnableS369S0100000_33.l0;
        videoViewHolder.LJJIFFI(videoViewHolder.L1, videoViewHolder.getPlayViewContainer(), videoViewHolder.H2, videoViewHolder.C);
        videoViewHolder.s.LJ(videoViewHolder.k);
    }

    public static final void run$5(ARunnableS369S0100000_33 aRunnableS369S0100000_33) {
        C13ZJ c13zj = (C13ZJ) aRunnableS369S0100000_33.l0;
        c13zj.getClass();
        SimRadar.keyScan(c13zj, "notifyOnPlayCompleted, ad play completed, need to change player to mainPlayer", new Object[0]);
        c13zj.l = 2;
        c13zj.LJJJJLI(1, c13zj.o, true);
    }

    public static final void run$6(ARunnableS369S0100000_33 aRunnableS369S0100000_33) {
        SettingCommonProtocolActivity settingCommonProtocolActivity = (SettingCommonProtocolActivity) aRunnableS369S0100000_33.l0;
        settingCommonProtocolActivity.getClass();
        if (C8386039h.LIZIZ() != -1) {
            settingCommonProtocolActivity.f12310t.setVisibility(0);
        } else {
            settingCommonProtocolActivity.f12310t.setVisibility(8);
        }
    }

    public static final void run$3(ARunnableS369S0100000_33 aRunnableS369S0100000_33) {
        VideoViewHolder videoViewHolder = (VideoViewHolder) aRunnableS369S0100000_33.l0;
        videoViewHolder.getClass();
        try {
            TransitionSet transitionSet = new TransitionSet();
            transitionSet.addTransition(new ChangeBounds());
            TransitionManager.beginDelayedTransition(videoViewHolder.x, transitionSet);
            videoViewHolder.a.bl1(-1, "show_poi_info_with_expend");
            videoViewHolder.H0.n.setValue(-1);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ada.vid53", "lambda$showAdPoiInfo$35", "java/lang/NullPointerException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair(BgAudioManagerClient.API_CALLBACK_ERRMSG, e.getMessage());
            C1271630j5S.monitorCommonLog("log_transition_empty", null, eventJsonBuilderNewBuilder.build());
        }
    }

    public static final void run$4(ARunnableS369S0100000_33 aRunnableS369S0100000_33) {
        VideoViewHolder videoViewHolder = (VideoViewHolder) aRunnableS369S0100000_33.l0;
        videoViewHolder.getClass();
        try {
            TransitionSet transitionSet = new TransitionSet();
            transitionSet.addTransition(new ChangeBounds());
            TransitionManager.beginDelayedTransition(videoViewHolder.x, transitionSet);
            videoViewHolder.a.bl1(-1, "show_poi_info_with_expend");
            videoViewHolder.H0.n.setValue(-1);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ada.vid53", "lambda$showAdPoiInfo$34", "java/lang/NullPointerException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair(BgAudioManagerClient.API_CALLBACK_ERRMSG, e.getMessage());
            C1271630j5S.monitorCommonLog("log_transition_empty", null, eventJsonBuilderNewBuilder.build());
        }
    }

    public ARunnableS369S0100000_33(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
