package Y;

import X.C1114804Hn;
import X.C1130904Ns;
import X.C1139804Rd;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.livesdk.chatroom.LivePlayFragment;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.common.profilesdk.ProfileManager;
import io.reactivex.functions.Consumer;

/* loaded from: classes23.dex */
public class AConsumerS0S1302000_2 implements Consumer {
    public final int $t;
    public int i4;
    public int i5;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
        }
    }

    public static final void accept$0(AConsumerS0S1302000_2 aConsumerS0S1302000_2, Object obj) {
        int i = ((C1139804Rd) aConsumerS0S1302000_2.l1).LIZIZ;
        if (i == 2) {
            String strLIZ = C1130904Ns.LIZ(aConsumerS0S1302000_2.i4);
            ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
            if (currentClient != null && !strLIZ.isEmpty() && currentClient.getCurrentResolution() != strLIZ) {
                String currentResolution = currentClient.getCurrentResolution();
                if (ProfileManager.VERSION.equals(aConsumerS0S1302000_2.s0)) {
                    currentClient.smoothSwitchResolution(strLIZ, 2, false);
                } else {
                    currentClient.switchResolution(strLIZ, "switch_to_horizontal", ((LivePlayFragment) aConsumerS0S1302000_2.l3).getCommonRoomParams());
                }
                LivePlayFragment livePlayFragment = (LivePlayFragment) aConsumerS0S1302000_2.l3;
                if (livePlayFragment.switchError == null) {
                    livePlayFragment.switchError = new AObjectS11S2000000_22(currentResolution, strLIZ, 2);
                    MutableLiveData<Integer> smoothSwitchResolutionError = LivePlatformPlayerManager.getCurrentClient().getEventHub().getSmoothSwitchResolutionError();
                    LivePlayFragment livePlayFragment2 = (LivePlayFragment) aConsumerS0S1302000_2.l3;
                    smoothSwitchResolutionError.observe(livePlayFragment2, livePlayFragment2.switchError);
                }
                LivePlayFragment livePlayFragment3 = (LivePlayFragment) aConsumerS0S1302000_2.l3;
                if (livePlayFragment3.abrError == null) {
                    livePlayFragment3.abrError = new AObjectS11S2000000_22(currentResolution, strLIZ, 3);
                    MutableLiveData<Integer> abrSwitch = LivePlatformPlayerManager.getCurrentClient().getEventHub().getAbrSwitch();
                    LivePlayFragment livePlayFragment4 = (LivePlayFragment) aConsumerS0S1302000_2.l3;
                    abrSwitch.observe(livePlayFragment4, livePlayFragment4.abrError);
                }
            }
        } else if (i == 1) {
            String strLIZ2 = C1130904Ns.LIZ(aConsumerS0S1302000_2.i5);
            ILivePlayerClient currentClient2 = LivePlatformPlayerManager.getCurrentClient();
            if (currentClient2 != null && !strLIZ2.isEmpty() && currentClient2.getCurrentResolution() != strLIZ2) {
                String currentResolution2 = currentClient2.getCurrentResolution();
                if (ProfileManager.VERSION.equals(aConsumerS0S1302000_2.s0)) {
                    currentClient2.smoothSwitchResolution(strLIZ2, 2, false);
                } else {
                    currentClient2.switchResolution(strLIZ2, "switch_to_portrait", ((LivePlayFragment) aConsumerS0S1302000_2.l3).getCommonRoomParams());
                }
                LivePlayFragment livePlayFragment5 = (LivePlayFragment) aConsumerS0S1302000_2.l3;
                if (livePlayFragment5.switchError == null) {
                    livePlayFragment5.switchError = new AObjectS11S2000000_22(currentResolution2, strLIZ2, 0);
                    MutableLiveData<Integer> smoothSwitchResolutionError2 = LivePlatformPlayerManager.getCurrentClient().getEventHub().getSmoothSwitchResolutionError();
                    LivePlayFragment livePlayFragment6 = (LivePlayFragment) aConsumerS0S1302000_2.l3;
                    smoothSwitchResolutionError2.observe(livePlayFragment6, livePlayFragment6.switchError);
                }
                LivePlayFragment livePlayFragment7 = (LivePlayFragment) aConsumerS0S1302000_2.l3;
                if (livePlayFragment7.abrError == null) {
                    livePlayFragment7.abrError = new AObjectS11S2000000_22(currentResolution2, strLIZ2, 1);
                    MutableLiveData<Integer> abrSwitch2 = LivePlatformPlayerManager.getCurrentClient().getEventHub().getAbrSwitch();
                    LivePlayFragment livePlayFragment8 = (LivePlayFragment) aConsumerS0S1302000_2.l3;
                    abrSwitch2.observe(livePlayFragment8, livePlayFragment8.abrError);
                }
            }
        }
        boolean[] zArr = (boolean[]) aConsumerS0S1302000_2.l2;
        if (zArr[0]) {
            zArr[0] = false;
        } else {
            ((LivePlayFragment) aConsumerS0S1302000_2.l3).disposable.dispose();
        }
    }

    public static final void accept$1(AConsumerS0S1302000_2 aConsumerS0S1302000_2, Object obj) {
        int i = ((C1139804Rd) aConsumerS0S1302000_2.l1).LIZIZ;
        if (i == 2) {
            String strLIZ = C1130904Ns.LIZ(aConsumerS0S1302000_2.i4);
            ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
            if (currentClient != null && !strLIZ.isEmpty() && currentClient.getCurrentResolution() != strLIZ) {
                String currentResolution = currentClient.getCurrentResolution();
                if (ProfileManager.VERSION.equals(aConsumerS0S1302000_2.s0)) {
                    currentClient.smoothSwitchResolution(strLIZ, 2, false);
                } else {
                    currentClient.switchResolution(strLIZ, "switch_to_horizontal", ((C1114804Hn) aConsumerS0S1302000_2.l3).LJIILLIIL());
                }
                C1114804Hn c1114804Hn = (C1114804Hn) aConsumerS0S1302000_2.l3;
                if (c1114804Hn.f1174m == null) {
                    c1114804Hn.f1174m = new AObjectS11S2000000_22(currentResolution, strLIZ, 4);
                    MutableLiveData<Integer> smoothSwitchResolutionError = LivePlatformPlayerManager.getCurrentClient().getEventHub().getSmoothSwitchResolutionError();
                    C1114804Hn c1114804Hn2 = (C1114804Hn) aConsumerS0S1302000_2.l3;
                    smoothSwitchResolutionError.observe(c1114804Hn2.b.LJII, c1114804Hn2.f1174m);
                }
                C1114804Hn c1114804Hn3 = (C1114804Hn) aConsumerS0S1302000_2.l3;
                if (c1114804Hn3.n == null) {
                    c1114804Hn3.n = new AObjectS11S2000000_22(currentResolution, strLIZ, 5);
                    MutableLiveData<Integer> abrSwitch = LivePlatformPlayerManager.getCurrentClient().getEventHub().getAbrSwitch();
                    C1114804Hn c1114804Hn4 = (C1114804Hn) aConsumerS0S1302000_2.l3;
                    abrSwitch.observe(c1114804Hn4.b.LJII, c1114804Hn4.n);
                }
            }
        } else if (i == 1) {
            String strLIZ2 = C1130904Ns.LIZ(aConsumerS0S1302000_2.i5);
            ILivePlayerClient currentClient2 = LivePlatformPlayerManager.getCurrentClient();
            if (currentClient2 != null && !strLIZ2.isEmpty() && currentClient2.getCurrentResolution() != strLIZ2) {
                String currentResolution2 = currentClient2.getCurrentResolution();
                if (ProfileManager.VERSION.equals(aConsumerS0S1302000_2.s0)) {
                    currentClient2.smoothSwitchResolution(strLIZ2, 2, false);
                } else {
                    currentClient2.switchResolution(strLIZ2, "switch_to_portrait", ((C1114804Hn) aConsumerS0S1302000_2.l3).LJIILLIIL());
                }
                C1114804Hn c1114804Hn5 = (C1114804Hn) aConsumerS0S1302000_2.l3;
                if (c1114804Hn5.f1174m == null) {
                    c1114804Hn5.f1174m = new AObjectS11S2000000_22(currentResolution2, strLIZ2, 6);
                    MutableLiveData<Integer> smoothSwitchResolutionError2 = LivePlatformPlayerManager.getCurrentClient().getEventHub().getSmoothSwitchResolutionError();
                    C1114804Hn c1114804Hn6 = (C1114804Hn) aConsumerS0S1302000_2.l3;
                    smoothSwitchResolutionError2.observe(c1114804Hn6.b.LJII, c1114804Hn6.f1174m);
                }
                C1114804Hn c1114804Hn7 = (C1114804Hn) aConsumerS0S1302000_2.l3;
                if (c1114804Hn7.n == null) {
                    c1114804Hn7.n = new AObjectS11S2000000_22(currentResolution2, strLIZ2, 7);
                    MutableLiveData<Integer> abrSwitch2 = LivePlatformPlayerManager.getCurrentClient().getEventHub().getAbrSwitch();
                    C1114804Hn c1114804Hn8 = (C1114804Hn) aConsumerS0S1302000_2.l3;
                    abrSwitch2.observe(c1114804Hn8.b.LJII, c1114804Hn8.n);
                }
            }
        }
        boolean[] zArr = (boolean[]) aConsumerS0S1302000_2.l2;
        if (zArr[0]) {
            zArr[0] = false;
        } else {
            ((C1114804Hn) aConsumerS0S1302000_2.l3).l.dispose();
        }
    }

    public AConsumerS0S1302000_2(Object obj, Object obj2, int i, String str, int i2, Object obj3, int i3) {
        this.$t = i3;
        this.l3 = obj;
        this.l1 = obj2;
        this.i4 = i;
        this.s0 = str;
        this.i5 = i2;
        this.l2 = obj3;
    }
}
