package X;

import com.bytedance.iesgurd.core.EventSubType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import org.json.JSONObject;

/* renamed from: X.0qbG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1560430qbG {
    public final EventSubType LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final long LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, Long.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1560430qbG) {
            return CheckNpe.checkEqual(((C1560430qbG) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EventMessageModel:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final void LIZIZ() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("sub_type", this.LIZ.getType());
        String str = this.LIZIZ;
        if (str != null) {
            jSONObject.put("access_key", str);
        }
        String str2 = this.LIZJ;
        if (str2 != null) {
            jSONObject.put("channels", str2);
        }
        String str3 = this.LIZLLL;
        if (str3 != null) {
            jSONObject.put("err_msg", str3);
        }
        String str4 = this.LJ;
        if (str4 != null) {
            jSONObject.put(MiPushMessage.KEY_EXTRA, str4);
        }
        long j = this.LJFF;
        if (j != 0) {
            jSONObject.put("duration", j);
        }
        C1559850qaK.LIZJ("geckosdk_event_message", jSONObject);
    }

    public C1560430qbG(EventSubType eventSubType, String str, String str2, String str3, String str4, long j) {
        this.LIZ = eventSubType;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = j;
    }

    public /* synthetic */ C1560430qbG(EventSubType eventSubType, String str, String str2, String str3, String str4, int i) {
        this(eventSubType, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) == 0 ? str4 : null, 0L);
    }
}
