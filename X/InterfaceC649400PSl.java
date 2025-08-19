package X;

import com.bytedance.android.live.ktv.common.util.MusicInfoError;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0PSl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public interface InterfaceC649400PSl {
    void LIZ(long j, long j2, String str);

    void LIZIZ(long j, MusicPanel musicPanel, String str, String str2);

    void LIZJ(long j, String str, Map map);

    void LIZLLL(MusicPanel musicPanel, String str, HashMap map);

    void LJ(String str);

    void LJFF(int i, long j, String str, String str2);

    void LJI(LinkMonitorData linkMonitorData, long j, Throwable th, JSONObject jSONObject);

    void LJII(MusicPanel musicPanel);

    void LJIIIIZZ(MusicPanel musicPanel, String str, String str2, int i, String str3);

    void LJIIIZ(KtvMusic ktvMusic, MusicInfoError musicInfoError);

    void LJIIJ(LinkMonitorData linkMonitorData, long j, String str, JSONObject jSONObject);
}
