package X;

import android.text.TextUtils;
import android.util.SparseBooleanArray;
import com.GlobalProxyLancet;
import com.bytedance.android.live.liveinteract.pre.VerticalNitaInflate;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: X.0C3G, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C3G {
    public final TransmitHandler LIZ;
    public final Map<String, String> LIZIZ = new HashMap();
    public final Map<String, Integer> LIZJ = new HashMap();
    public final SparseBooleanArray LIZLLL = new SparseBooleanArray();
    public long LJ = -1;
    public long LJFF = -1;
    public int LJI = -1;
    public int LJII = 0;
    public final C0C3H LJIIIIZZ = new Runnable() { // from class: X.0C3H
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            HashMap map = new HashMap();
            int iIntValue = 0;
            for (Map.Entry entry : ((HashMap) this.a.LIZJ).entrySet()) {
                iIntValue += ((Integer) entry.getValue()).intValue();
                map.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
            ((HashMap) this.a.LIZIZ).put("load_count_cache", String.valueOf(iIntValue));
            C0C3G c0c3g = this.a;
            ((HashMap) c0c3g.LIZIZ).put("load_count_total", String.valueOf(c0c3g.LJII));
            ((HashMap) this.a.LIZIZ).put("load_detail", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map)));
            C0C3G c0c3g2 = this.a;
            ((HashMap) c0c3g2.LIZIZ).put("load_time", String.valueOf(c0c3g2.LJFF - c0c3g2.LJ));
            MiddlewareLiveLogger.inst().sendLog("livesdk_vertical_preinflate_count", this.a.LIZIZ, new Object[0]);
            ((HashMap) this.a.LIZIZ).clear();
            ((HashMap) this.a.LIZJ).clear();
            C0C3G c0c3g3 = this.a;
            c0c3g3.LJII = 0;
            c0c3g3.LIZLLL.delete(c0c3g3.LJI);
        }
    };

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0C3H] */
    public C0C3G() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "VerticalNitaLogger_<init>_mHandler");
        this.LIZ = transmitHandler;
    }

    public final void LIZ(int i, int i2) {
        this.LIZLLL.put(i, true);
        QmiHandler.removeCallbacks2(this.LIZ, this.LJIIIIZZ);
        if (this.LIZLLL.get(this.LJI)) {
            MiddlewareLiveLogger.inst().sendLog("livesdk_vertical_preinflate_count", this.LIZIZ, new Object[0]);
            this.LIZLLL.delete(this.LJI);
        }
        this.LJI = i;
        this.LJ = System.currentTimeMillis();
        ((HashMap) this.LIZIZ).clear();
        ((HashMap) this.LIZJ).clear();
        this.LJII = 0;
        ((HashMap) this.LIZIZ).put("room_sei_local", String.valueOf(i2));
    }

    public final void LIZIZ(String str, boolean z) {
        this.LJII++;
        if (!TextUtils.equals(str, VerticalNitaInflate.Tag.GuestBattleQuickInteractView.name())) {
            this.LJFF = System.currentTimeMillis();
        }
        if (z) {
            Integer num = (Integer) ((HashMap) this.LIZJ).get(str);
            if (num == null) {
                ((HashMap) this.LIZJ).put(str, 1);
                return;
            }
            ((HashMap) this.LIZJ).put(str, Integer.valueOf(num.intValue() + 1));
        }
    }

    public final void LIZJ(IRoom iRoom, boolean z) {
        String str;
        Object obj;
        if (iRoom != null && iRoom.getLinkMap() != null && iRoom.getLinkerDetail() != null) {
            Set<String> setKeySet = iRoom.getLinkMap().keySet();
            ((HashMap) this.LIZIZ).put("cache_type", TrackLoadSettingsAtom.TYPE);
            Map<String, String> map = this.LIZIZ;
            if (z) {
                str = ProfileManager.VERSION;
            } else {
                str = "2";
            }
            ((HashMap) map).put("cache_scene", str);
            Map<String, String> map2 = this.LIZIZ;
            if (setKeySet.size() > 0) {
                obj = setKeySet.toArray()[0];
            } else {
                obj = "";
            }
            ((HashMap) map2).put("room_scene", obj);
            ((HashMap) this.LIZIZ).put("room_uilayout", String.valueOf(iRoom.getLinkerDetail().getUiLayout()));
        }
    }
}
