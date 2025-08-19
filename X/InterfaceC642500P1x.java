package X;

import com.bytedance.live.livelink.kmp.api.base.config.InteractMode;
import com.ss.bytertc.engine.RTCRoomConfig;
import com.ss.bytertc.engine.UserInfo;
import com.ss.bytertc.engine.type.MediaTypeEnhancementConfig;
import org.json.JSONObject;

/* renamed from: X.0P1x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public interface InterfaceC642500P1x {
    void LIZ(JSONObject jSONObject);

    void LIZIZ(String str, String str2);

    void LIZJ(String str, Object obj, boolean z, boolean z2);

    void LIZLLL(String str);

    void LJ(Object obj);

    void LJFF();

    String LJI();

    void LJII(String str, String str2, String str3);

    void LJIIIIZZ(String str);

    void LJIIIZ(Object obj, String str, boolean z);

    int LJIIJ(String str, String str2, UserInfo userInfo, boolean z, RTCRoomConfig rTCRoomConfig);

    void LJIIJJI(String str);

    void LJIIL(InteractMode interactMode);

    int LJLJJI(int i);

    int LJLJJL(float f);

    void LLF(String str, boolean z);

    void LLILL(int i, int i2, int i3, int i4);

    void LLILZ(boolean z);

    int setCellularEnhancement(MediaTypeEnhancementConfig mediaTypeEnhancementConfig);

    int stopNetworkDetection();
}
