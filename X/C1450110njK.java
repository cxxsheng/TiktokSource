package X;

import Y.AConsumerS117S0100000_30;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;
import org.json.JSONException;

/* renamed from: X.0njK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public class C1450110njK extends C1450070njG {
    public static final /* synthetic */ int W = 0;
    public boolean U;
    public final Queue<KVData> V = new LinkedList();

    @Override // X.C1450070njG, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/broadcast/LiveBroadcastFragmentMediaForStream";
    }

    @Override // X.C1450070njG, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveBroadcastFragmentMediaForStream";
    }

    @Override // X.C1450070njG, X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() throws JSONException {
        super.onDestroy();
        DataCenter dataCenter = this.n;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
    }

    @Override // X.C1450070njG
    public final void wV() {
        if (!this.U) {
            return;
        }
        super.wV();
    }

    @Override // X.C1450070njG, X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        while (!this.V.isEmpty()) {
            onChanged((KVData) ((LinkedList) this.V).poll());
        }
    }

    @Override // X.C1450070njG, X.InterfaceC304790BqM
    public final HashMap<String, String> EE() {
        String str;
        HashMap<String, String> mapEE = super.EE();
        mapEE.put("live_type", "media");
        if (getDataContext().cm1().getValue().intValue() >= 5) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        mapEE.put("live_status", str);
        return mapEE;
    }

    @Override // X.C1450070njG, X.InterfaceC304790BqM
    public final CharSequence jU() {
        if (getDataContext().cm1().getValue().intValue() < 4) {
            return C1621630sBy.LJJIII(R.string.__res_0x7f11a628);
        }
        return super.jU();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0086  */
    @Override // X.C1450070njG, X.InterfaceC304790BqM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void op() {
        /*
            r12 = this;
            boolean r0 = r12.U
            if (r0 != 0) goto L8e
            X.0Ovs r0 = r12.vG()
            if (r0 == 0) goto L8e
            X.0Ovs r7 = r12.vG()
            r3 = 9200009(0x8c6189, float:1.2891958E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            r2 = -462265554(0xffffffffe472632e, float:-1.7885035E22)
            r1 = 0
            if (r0 != 0) goto L86
            java.lang.Object[] r8 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r0 != 0) goto L86
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()V"
            r10.<init>(r1, r0)
            r10.setHashTokenValue(r2)
            r10.psm = r1
            r4 = 9200009(0x8c6189, float:1.2891958E-38)
            java.lang.String r5 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r6 = "startVideoCapture"
            java.lang.String r9 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L86
        L47:
            X.0Ovs r8 = r12.vG()
            r4 = 9200012(0x8c618c, float:1.2891963E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8)
            java.lang.String r3 = "start live stream"
            if (r0 != 0) goto L8a
            r0 = 1
            java.lang.Object[] r9 = new java.lang.Object[r0]
            r9[r1] = r3
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8, r9)
            if (r0 != 0) goto L8a
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;)V"
            r11.<init>(r1, r0)
            r11.setHashTokenValue(r2)
            r11.psm = r1
            r5 = 9200012(0x8c618c, float:1.2891963E-38)
            java.lang.String r6 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r7 = "startAudioCapture"
            java.lang.String r10 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L8a
            return
        L86:
            r7.startVideoCapture()
            goto L47
        L8a:
            r8.LJJJJL(r3)
            return
        L8e:
            super.op()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1450110njK.op():void");
    }

    @Override // X.C1450070njG, androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
        onChanged((KVData) obj);
    }

    @Override // X.C1450070njG, X.InterfaceC304790BqM
    public final void I8(HashMap<String, String> map) {
        if (map == null) {
            map = new HashMap<>();
        }
        map.put("live_type", "media");
        this.G.Lg(1, map);
    }

    @Override // X.C1450070njG, X.InterfaceC304790BqM
    public final InterfaceC1450130njM gm(int i) {
        InterfaceC1450130njM streamReporter = ((IPushStreamService) ServiceManager.getService(IPushStreamService.class)).getStreamReporter(this.h, this);
        streamReporter.LIZIZ(i);
        return streamReporter;
    }

    @Override // X.C1450070njG, X.InterfaceC304790BqM
    public final void pp(HashMap<String, String> map) {
        if (map == null) {
            map = new HashMap<>();
        }
        map.put("live_type", "media");
        super.pp(map);
    }

    @Override // X.C1450070njG
    public final void onChanged(KVData kVData) {
        if (isViewValid() && kVData != null && kVData.getData() != null) {
            if (!isActive()) {
                ((LinkedList) this.V).offer(kVData);
            } else if (TextUtils.equals(kVData.getKey(), "cmd_widget_loaded")) {
                LiveEffectContext.LJIIIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LJII().LIZ(true);
            }
        }
    }

    public final void xV(String str) {
        String str2;
        HashMap map = new HashMap();
        if (getDataContext().cm1().getValue().intValue() >= 5) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        map.put("live_status", str2);
        C2359291HGy.LIZLLL().sendLog(str, map, new Object[0]);
    }

    @Override // X.C1450070njG, X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        boolean z;
        super.onCreate(bundle);
        Room currentRoom = ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom();
        this.h = currentRoom;
        int i = 3;
        if (currentRoom != null && currentRoom.isRoomAuditStatusSuccess() && (this.h.getStatus() == 2 || this.h.getStatus() == 3)) {
            z = true;
        } else {
            z = false;
        }
        this.U = z;
        if (z) {
            getDataContext().cm1().setValue(4);
            return;
        }
        getDataContext().cm1().onValueChanged().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30(this, 226));
        Room room = this.h;
        if (room != null && room.isRoomAuditStatusSuccess()) {
            i = 2;
        } else {
            Room room2 = this.h;
            if (room2 == null || !room2.isRoomAuditStatusFail()) {
                i = 1;
            }
        }
        getDataContext().cm1().setValue(Integer.valueOf(i));
    }

    public final void zV(String str, String str2) {
        if (getActivity() == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        C1263404qD c1263404qD = new C1263404qD();
        c1263404qD.LIZIZ = "知道了";
        c1263404qD.LIZJ = new InterfaceC1818706xa() { // from class: X.0njJ
            @Override // X.InterfaceC1818706xa
            public final void LIZ(CommonAlertDialog commonAlertDialog) {
                C304780BqL c304780BqL;
                long id;
                C1450110njK c1450110njK = this.LIZIZ;
                if (c1450110njK.getDataContext().cm1().getValue().intValue() == 3 && (c304780BqL = c1450110njK.G) != null) {
                    Room room = c304780BqL.f1424t;
                    if (room != null) {
                        id = room.getId();
                    } else {
                        id = 0;
                    }
                    HashMap map = new HashMap();
                    map.put("room_id", String.valueOf(id));
                    c304780BqL.Lg(109, map);
                }
                c1450110njK.xV("livesdk_anchor_media_review_fail_close_dialog");
            }
        };
        arrayList.add(c1263404qD);
        C1872707Fa c1872707Fa = new C1872707Fa(getActivity());
        c1872707Fa.LIZIZ = str;
        c1872707Fa.LIZJ = str2;
        c1872707Fa.LJFF = arrayList;
        c1872707Fa.LIZ().setCanceledOnTouchOutside(false);
        xV("livesdk_anchor_media_review_fail");
    }

    @Override // X.C1450070njG, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }
}
