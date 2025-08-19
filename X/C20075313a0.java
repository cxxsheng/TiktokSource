package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.player.sdk.util.LimitSizeLinkedHashMap;
import com.ss.android.ugc.aweme.simreporterdt.service.ISimAntiLostService;
import com.ss.android.ugc.aweme.simreporterdt.service.ISimConvergeService;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: X.13a0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20075313a0 implements ISimConvergeService {
    public final LinkedList<String> LIZ = new LinkedList<>();
    public final LinkedList<String> LIZIZ = new LinkedList<>();
    public final List<ISimAntiLostService> LIZJ = new LinkedList();
    public final LimitSizeLinkedHashMap<String, Integer> LIZLLL = new LimitSizeLinkedHashMap<>(20);
    public final LimitSizeLinkedHashMap<String, HashMap<String, JSONObject>> LJ = new LimitSizeLinkedHashMap<>(20);
    public final LimitSizeLinkedHashMap<String, Boolean> LJFF = new LimitSizeLinkedHashMap<>(20);
    public final LimitSizeLinkedHashMap<String, Boolean> LJI = new LimitSizeLinkedHashMap<>(20);

    public final HashMap<String, JSONObject> LIZ(String str) {
        if (TextUtils.isEmpty(str) || !this.LJ.containsKey(str)) {
            return null;
        }
        return this.LJ.get(str);
    }

    public final ISimAntiLostService LIZIZ(String str) {
        Integer num;
        int iIntValue;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str) || !this.LIZLLL.containsKey(str) || (num = this.LIZLLL.get(str)) == null || (iIntValue = num.intValue()) < 0 || iIntValue >= ((LinkedList) this.LIZJ).size()) {
            return null;
        }
        return (ISimAntiLostService) ((LinkedList) this.LIZJ).get(iIntValue);
    }

    public final HashMap<String, JSONObject> LJ(String str) {
        HashMap<String, JSONObject> mapLIZ;
        if (TextUtils.isEmpty(str) || (mapLIZ = LIZ(str)) == null) {
            return null;
        }
        if (!TextUtils.isEmpty(str) && this.LIZ.contains(str)) {
            this.LIZ.remove(str);
        }
        if (!TextUtils.isEmpty(str) && this.LJ.containsKey(str)) {
            this.LJ.remove(str);
        }
        if (!TextUtils.isEmpty(str)) {
            this.LJI.put(str, Boolean.TRUE);
        }
        ISimAntiLostService iSimAntiLostServiceLIZIZ = LIZIZ(str);
        if (iSimAntiLostServiceLIZIZ != null) {
            iSimAntiLostServiceLIZIZ.free();
        }
        return mapLIZ;
    }

    public final ISimAntiLostService LJFF(String str) {
        ISimAntiLostService iSimAntiLostService;
        int i = 0;
        while (true) {
            if (i < ((LinkedList) this.LIZJ).size()) {
                ISimAntiLostService iSimAntiLostService2 = (ISimAntiLostService) ((LinkedList) this.LIZJ).get(i);
                if (iSimAntiLostService2 != null && iSimAntiLostService2.LIZIZ(ISimAntiLostService.Status.VALID_STATUS) && !iSimAntiLostService2.LIZIZ(ISimAntiLostService.Status.USING_STATUS)) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i < 0 || i >= ((LinkedList) this.LIZJ).size() || (iSimAntiLostService = (ISimAntiLostService) ((LinkedList) this.LIZJ).get(i)) == null) {
            return null;
        }
        if (!TextUtils.isEmpty(str) && i >= 0) {
            this.LIZLLL.put(str, Integer.valueOf(i));
        }
        return iSimAntiLostService;
    }

    public static C20075313a0 LIZLLL(String str) {
        C20075313a0 c20075313a0 = new C20075313a0();
        if (TextUtils.isEmpty(str)) {
            return c20075313a0;
        }
        int iMin = Math.min(Math.max(5120, 102400), 307200);
        int iMin2 = Math.min(Math.max(2, 4), 32);
        for (int i = 0; i < iMin2; i++) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("play_session_events_data_");
            sb.append(i);
            C1289880jYt c1289880jYt = new C1289880jYt(StringBuilderCache.release(sb), iMin);
            HashMap<String, HashMap<String, JSONObject>> mapLIZJ = c1289880jYt.LIZJ();
            if (mapLIZJ != null && !mapLIZJ.isEmpty()) {
                Set<String> setKeySet = mapLIZJ.keySet();
                c20075313a0.LJ.putAll(mapLIZJ);
                c20075313a0.LIZIZ.addAll(setKeySet);
                Iterator<String> it = setKeySet.iterator();
                if (it.hasNext()) {
                    String next = it.next();
                    if (!TextUtils.isEmpty(next) && i >= 0) {
                        c20075313a0.LIZLLL.put(next, Integer.valueOf(i));
                    }
                }
            }
            ((LinkedList) c20075313a0.LIZJ).add(c1289880jYt);
        }
        return c20075313a0;
    }

    public final Boolean LIZJ(ISimConvergeService.EventName eventName, String str) {
        HashMap<String, JSONObject> mapLIZ = LIZ(str);
        if (mapLIZ == null) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(mapLIZ.containsKey(eventName.name()));
    }

    public final void LJI(ISimConvergeService.EventName eventName, String str, JSONObject jSONObject) {
        Boolean bool;
        int i = C20079413af.LIZ[eventName.ordinal()];
        if ((i == 1 || i == 2 || i == 3) && !TextUtils.isEmpty(str)) {
            int minNoStopEventCheckSize = PlayerSettingCenter.INSTANCE.getMinNoStopEventCheckSize();
            int size = this.LIZ.size();
            if (minNoStopEventCheckSize > 0 && size > minNoStopEventCheckSize) {
                while (true) {
                    int i2 = size - 1;
                    if (size <= minNoStopEventCheckSize) {
                        break;
                    }
                    String first = this.LIZ.getFirst();
                    if (!TextUtils.isEmpty(first)) {
                        this.LIZ.remove(0);
                        this.LIZIZ.addLast(first);
                    }
                    size = i2;
                }
            }
            if (eventName == ISimConvergeService.EventName.VIDEO_REQUEST && !TextUtils.isEmpty(str)) {
                this.LIZ.addLast(str);
            }
            String strName = eventName.name();
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(strName)) {
                HashMap<String, JSONObject> mapLIZ = LIZ(str);
                if (mapLIZ == null) {
                    mapLIZ = new HashMap<>();
                    if (!TextUtils.isEmpty(str)) {
                        this.LJ.put(str, mapLIZ);
                    }
                }
                mapLIZ.put(strName, jSONObject);
            }
            if (!TextUtils.isEmpty(str) && this.LJI.containsKey(str) && (bool = this.LJI.get(str)) != null && bool.booleanValue()) {
                if (!TextUtils.isEmpty(str)) {
                    for (int i3 = 0; i3 < this.LIZIZ.size(); i3++) {
                        if (TextUtils.equals(str, this.LIZIZ.get(i3))) {
                            break;
                        }
                    }
                    this.LIZIZ.addLast(str);
                } else {
                    this.LIZIZ.addLast(str);
                }
            }
            String strName2 = eventName.name();
            if (!PlayerSettingCenter.INSTANCE.getEnableAntiLostWriteLast() && ISimConvergeService.EventName.VIDEO_REQUEST.name().equals(strName2)) {
                ISimAntiLostService iSimAntiLostServiceLIZIZ = LIZIZ(str);
                if (iSimAntiLostServiceLIZIZ == null && (iSimAntiLostServiceLIZIZ = LJFF(str)) == null) {
                    return;
                }
                iSimAntiLostServiceLIZIZ.LIZ(str, eventName.name(), jSONObject);
            }
        }
    }
}
