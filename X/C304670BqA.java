package X;

import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import org.json.JSONObject;

/* renamed from: X.0BqA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C304670BqA {
    public long LIZ;
    public long LIZIZ;
    public int LIZJ;
    public long LIZLLL;
    public boolean LJ;

    public final void LIZJ() {
        this.LIZLLL = System.currentTimeMillis();
        this.LJ = true;
        this.LIZJ++;
    }

    public final void LIZ() {
        if (this.LIZLLL == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZLLL;
        if (this.LIZ == 0) {
            this.LIZ = jCurrentTimeMillis;
        }
        this.LIZIZ += jCurrentTimeMillis;
        this.LIZLLL = 0L;
        this.LJ = false;
    }

    public final void LIZIZ() {
        LIZ();
        long j = this.LIZ;
        if (j > 0) {
            TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", j);
            C0CKT.LJIJJ(LinkMonitorData.ANCHOR_FIRST_ZERO_LINK_DURATION, jSONObject, 0, null, false, 28);
            this.LIZ = 0L;
        }
        long j2 = this.LIZIZ;
        if (j2 > 0) {
            TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
            int i = this.LIZJ;
            talkRoomBusinessFullLinkMonitor.getClass();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("zero_link_count", i);
            jSONObject2.put("duration", j2);
            C0CKT.LJIJJ(LinkMonitorData.ANCHOR_TOTAL_ZERO_LINK_DURATION, jSONObject2, 0, null, false, 28);
            this.LIZIZ = 0L;
            this.LIZJ = 0;
        }
    }
}
