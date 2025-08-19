package X;

import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.LinkedHashMap;

/* renamed from: X.0qkP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1566100qkP {
    public final /* synthetic */ C1566090qkO LIZ;
    public final /* synthetic */ C1151110fx4 LIZIZ;

    public final void LIZIZ() {
        C1160410gC4.LIZJ("luckycatJumpAdApp", "jumpAdMidPage onSuccess");
        this.LIZ.getClass();
        C1566090qkO.LJ(1, 0, "mid_page", "");
        XCoreBridgeMethod.onSuccess$default(this.LIZ, this.LIZIZ, new LinkedHashMap(), null, 4, null);
    }

    public final void LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("jumpAdMidPage onFailed, errCode=");
        sb.append(0);
        sb.append(", errMsg=");
        sb.append(str);
        C1160410gC4.LIZJ("luckycatJumpAdApp", StringBuilderCache.release(sb));
        this.LIZ.getClass();
        C1566090qkO.LJ(0, 0, "mid_page", str);
        C1566090qkO c1566090qkO = this.LIZ;
        C1151110fx4 c1151110fx4 = this.LIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("errCode", 0);
        linkedHashMap.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
        c1566090qkO.onFailure(c1151110fx4, 0, str, linkedHashMap);
    }

    public C1566100qkP(C1566090qkO c1566090qkO, C1151110fx4 c1151110fx4) {
        this.LIZ = c1566090qkO;
        this.LIZIZ = c1151110fx4;
    }
}
