package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.api.exceptions.local.ResponseNoDataException;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.multilink.ktv.SongUniqueInfo;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ab4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C269830Ab4 {
    public static final ArrayList<Integer> LIZ = CollectionsKt__CollectionsKt.arrayListOf(12, 8, 16, 5, 4);

    public static boolean LJ() {
        LiveMode value;
        InterfaceC1702306eo<LiveMode> liveMode;
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ != null && (liveMode = interfaceC1591810rPsLJIIJ.getLiveMode()) != null) {
            value = liveMode.getValue();
        } else {
            value = null;
        }
        if (value == LiveMode.SCREEN_RECORD) {
            return true;
        }
        return false;
    }

    public static String LIZIZ() {
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        MutableLiveData<Boolean> mutableLiveData;
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyEl1 = c650330PWaLIZ.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null && (mutableLiveData = value.n) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            return "score";
        }
        return "order_song";
    }

    public static void LJFF() {
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        NextLiveData<Integer> nextLiveData;
        Integer value2;
        String strLIZIZ = LIZIZ();
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        boolean z = false;
        if (c650330PWaLIZ != null && (interfaceC1162704ZyEl1 = c650330PWaLIZ.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null && (nextLiveData = value.j) != null && (value2 = nextLiveData.getValue()) != null && value2.intValue() > 0) {
            z = true;
        }
        C271180AdF.LJ(strLIZIZ, z);
    }

    public static String LIZJ(Throwable th) {
        C1430760nE7 response;
        String str;
        if (th instanceof CustomApiServerException) {
            String xTtLogId = ((CustomApiServerException) th).getXTtLogId();
            Intrinsics.checkNotNull(xTtLogId);
            return xTtLogId;
        }
        if ((th instanceof ResponseNoDataException) && (response = ((ResponseNoDataException) th).getResponse()) != null && (str = response.logId) != null) {
            return str;
        }
        return "";
    }

    public static boolean LIZLLL(DataCenter dataCenter) {
        int iIntValue;
        Integer num;
        if (dataCenter != null && (num = (Integer) dataCenter.get("data_link_state", (String) 0)) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (!C270180Abd.LIZ(iIntValue, 32) && !C270180Abd.LIZ(iIntValue, 2) && !C270180Abd.LIZ(iIntValue, 8)) {
            return false;
        }
        return true;
    }

    public static void LIZ(boolean z) {
        C650330PWa c650330PWaLIZ;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        NextLiveData<Integer> nextLiveData;
        Integer value2;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl12;
        C0PWW value3;
        NextLiveData<Integer> nextLiveData2;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl13;
        C0PWW value4;
        List<Pair<Long, String>> list;
        List<SongUniqueInfo> listHl1;
        ArrayList arrayList = new ArrayList();
        int i = C648360POl.g;
        C648360POl c648360POlLIZ = C269790Ab0.LIZ();
        if (c648360POlLIZ != null && (listHl1 = c648360POlLIZ.hl1()) != null) {
            for (SongUniqueInfo songUniqueInfo : listHl1) {
                arrayList.add(new Pair(Long.valueOf(songUniqueInfo.getSongId()), songUniqueInfo.getUserId()));
            }
        }
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ2 = C268680AYd.LIZ();
        if (c650330PWaLIZ2 != null && (interfaceC1162704ZyEl13 = c650330PWaLIZ2.el1()) != null && (value4 = interfaceC1162704ZyEl13.getValue()) != null && (list = value4.i) != null) {
            list.clear();
            list.addAll(arrayList);
        }
        C650330PWa c650330PWaLIZ3 = C268680AYd.LIZ();
        if (c650330PWaLIZ3 != null && (interfaceC1162704ZyEl12 = c650330PWaLIZ3.el1()) != null && (value3 = interfaceC1162704ZyEl12.getValue()) != null && (nextLiveData2 = value3.j) != null) {
            nextLiveData2.setValue(0);
        }
        if (z && (c650330PWaLIZ = C268680AYd.LIZ()) != null && (interfaceC1162704ZyEl1 = c650330PWaLIZ.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null && (nextLiveData = value.j) != null && (value2 = nextLiveData.getValue()) != null && value2.intValue() == 0) {
            LJFF();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @JvmStatic
    public static final String LJI(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1722036118:
                    if (str.equals("pk_chorus")) {
                        return "pk_chorus";
                    }
                    break;
                case -1384010634:
                    if (str.equals("link_interact_panel_tab")) {
                        return "link_interact_panel_tab";
                    }
                    break;
                case -1006593783:
                    if (str.equals("ktv_big_event")) {
                        return "ktv_big_event";
                    }
                    break;
                case -971457025:
                    if (str.equals("interaction_button")) {
                        return "interact";
                    }
                    break;
                case -388452221:
                    if (str.equals("ktv_tab")) {
                        return "ktv_tab";
                    }
                    break;
                case 3005871:
                    if (str.equals("auto")) {
                        return "auto";
                    }
                    break;
                case 156415682:
                    if (str.equals("order_by_user")) {
                        return "audience_empty";
                    }
                    break;
                case 179012560:
                    if (str.equals("link_setting_panel")) {
                        return "link_setting_panel";
                    }
                    break;
                case 377558170:
                    if (str.equals("more_panel")) {
                        return "more";
                    }
                    break;
            }
        }
        return "";
    }
}
