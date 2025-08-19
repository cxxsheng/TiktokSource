package com.bytedance.android.gamecp.base.core.service.depend;

import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Arrays;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GameCPWsMessage {
    public final int LIZ;
    public final int LIZIZ;
    public final byte[] LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public int LJFF;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameCPWsMessage(serviceId=");
        sb.append(this.LIZ);
        sb.append(", methodId=");
        sb.append(this.LIZIZ);
        sb.append(", payload=");
        sb.append(Arrays.toString(this.LIZJ));
        sb.append(", logId=");
        sb.append(this.LIZLLL);
        sb.append(", clientTimestamp=");
        sb.append(this.LJ);
        sb.append(", currentMessageState=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getMethodId() {
        return this.LIZIZ;
    }

    public final int getServiceId() {
        return this.LIZ;
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ * 31) + this.LIZIZ) * 31) + Arrays.hashCode(this.LIZJ)) * 31;
        long j = this.LIZLLL;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJ;
        return ((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LJFF;
    }

    public final JSONObject toJsonObject() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("service_id", Integer.valueOf(this.LIZ));
            jSONObject.putOpt("method_id", Integer.valueOf(this.LIZIZ));
            byte[] bArr = this.LIZJ;
            if (bArr != null) {
                jSONObject.putOpt("payload", new JSONObject(new String(bArr, Charsets.UTF_8)));
            } else {
                GameCPLogger.LIZIZ("WebSocket", "payload is null");
            }
            jSONObject.putOpt("log_id", Long.valueOf(this.LIZLLL));
            jSONObject.putOpt("client_timestamp", Long.valueOf(this.LJ));
            jSONObject.putOpt("message_state", Integer.valueOf(this.LJFF));
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.ba.co.se.dep.gam133", "tjob", "org/json/JSONException", ProfileManager.VERSION);
            GameCPLogger.LIZIZ("WebSocket", "toJsonObject e = " + e);
            return jSONObject;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GameCPWsMessage)) {
            return false;
        }
        GameCPWsMessage gameCPWsMessage = (GameCPWsMessage) obj;
        if (this.LIZ == gameCPWsMessage.LIZ && this.LIZIZ == gameCPWsMessage.LIZIZ && Arrays.equals(this.LIZJ, gameCPWsMessage.LIZJ) && this.LIZLLL == gameCPWsMessage.LIZLLL && this.LJ == gameCPWsMessage.LJ && this.LJFF == gameCPWsMessage.LJFF) {
            return true;
        }
        return false;
    }

    public GameCPWsMessage(int i, int i2, byte[] bArr, long j, long j2, int i3) {
        j = (i3 & 8) != 0 ? 0L : j;
        j2 = (i3 & 16) != 0 ? System.currentTimeMillis() : j2;
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = bArr;
        this.LIZLLL = j;
        this.LJ = j2;
        this.LJFF = 0;
    }
}
