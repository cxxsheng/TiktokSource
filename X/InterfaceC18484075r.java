package X;

import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSLinkedRoomNode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.075r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public interface InterfaceC18484075r {
    String LIZ(Object obj, String str);

    void LIZIZ(DataCenter dataCenter);

    Map<String, String> LIZJ(VSLinkedRoomNode vSLinkedRoomNode);

    Map<String, String> LIZLLL(DataCenter dataCenter);

    void LJFF(int i, long j, DataCenter dataCenter);

    boolean LJII(Object obj);

    Map<String, String> LJIIIIZZ(IRoom iRoom);

    boolean LJIIIZ(Object obj, String str);

    void LJIIJ(Class<?> cls, Map<String, String> map);

    InterfaceC1702406ep<C06ZD> LJIIJJI(DataCenter dataCenter);

    ILiveLogFilter LJIILIIL(Class cls);

    void LJIILJJIL(DataCenter dataCenter, String str, Map<String, String> map);

    void LJIILL(String str, String str2, String str3, String str4, Map map);

    void LJIILLIIL(DataCenter dataCenter, String str, Map<String, String> map);

    JSONObject getPlayerStatsLog();

    void sendLog(String str, Map<String, String> map, Object... objArr);
}
