package com.bytedance.android.livesdk.backupsei.core;

import X.C0CKT;
import android.text.TextUtils;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.BackupSeiModel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class BackupSeiIndicator {
    public final ILivePlayerClient LIZ;
    public final int LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public String LJII;

    /* loaded from: classes13.dex */
    public enum FinishType {
        LEAVE_ROOM("leave_room"),
        SWITCH_SOURCE("switch_source");

        public final String type;

        public final String getType() {
            return this.type;
        }

        FinishType(String str) {
            this.type = str;
        }
    }

    public final void LIZ(FinishType finishType) throws JSONException {
        String strValueOf;
        long j = this.LIZJ;
        if (j >= 0) {
            long j2 = this.LIZLLL;
            if (j2 >= j) {
                long j3 = this.LJ;
                if (j3 > 0) {
                    long j4 = (j2 - j) + 1;
                    long jMin = Math.min(j4, j3);
                    HashMap map = new HashMap();
                    map.put("feed_type", String.valueOf(this.LIZIZ));
                    map.put("finish_type", finishType.toString());
                    map.put("source", this.LJII);
                    map.put("expected_sei_count", String.valueOf(j4));
                    map.put("received_sei_count", String.valueOf(jMin));
                    if (j4 > 0) {
                        strValueOf = String.valueOf((jMin * 1.0f) / j4);
                    } else {
                        strValueOf = "";
                    }
                    map.put("arrival_rate", strValueOf);
                    MiddlewareLiveLogger.inst().sendLog("livesdk_backup_sei_arrival_rate", map, IRoom.class);
                    TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                    JSONObject jSONObject = new JSONObject();
                    for (Map.Entry entry : map.entrySet()) {
                        jSONObject.put((String) entry.getKey(), entry.getValue());
                    }
                    C0CKT.LJIJJ(LinkMonitorData.BackupSeiArrivalRate, jSONObject, 0, null, true, 12);
                }
            }
        }
    }

    public final void LIZIZ(FinishType finishType) throws JSONException {
        String strValueOf;
        long j = this.LIZJ;
        if (j >= 0) {
            long j2 = this.LIZLLL;
            if (j2 >= j && this.LJI > 0) {
                long j3 = (j2 - j) + 1;
                long jMin = Math.min(j3, this.LJ);
                HashMap map = new HashMap();
                map.put("feed_type", String.valueOf(this.LIZIZ));
                map.put("finish_type", finishType.toString());
                map.put("source", this.LJII);
                map.put("expected_sei_count", String.valueOf(j3));
                map.put("received_sei_count", String.valueOf(jMin));
                map.put("dispatch_sei_count", String.valueOf(this.LJI));
                if (j3 > 0) {
                    strValueOf = String.valueOf((this.LJI * 1.0f) / j3);
                } else {
                    strValueOf = "";
                }
                map.put("work_rate", strValueOf);
                MiddlewareLiveLogger.inst().sendLog("livesdk_backup_sei_work_rate", map, IRoom.class);
                TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
                C0CKT.LJIJJ(LinkMonitorData.BackupSeiWorkRate, jSONObject, 0, null, true, 12);
            }
        }
    }

    public BackupSeiIndicator(ILivePlayerClient livePlayerClient, int i) {
        Intrinsics.checkNotNullParameter(livePlayerClient, "livePlayerClient");
        this.LIZ = livePlayerClient;
        this.LIZIZ = i;
        this.LIZJ = -1L;
        this.LIZLLL = -1L;
        this.LJFF = -1L;
        this.LJII = "";
    }

    public final void LIZJ(BackupSeiModel backupSeiModel, String str) {
        if (TextUtils.isEmpty(this.LJII)) {
            this.LJII = str;
        }
        if (TextUtils.equals(this.LJII, str)) {
            if (this.LIZJ < 0) {
                this.LIZJ = backupSeiModel.getSeiIndex();
            }
            if (backupSeiModel.getSeiIndex() > this.LIZLLL) {
                this.LJ++;
                this.LIZLLL = backupSeiModel.getSeiIndex();
                return;
            }
            return;
        }
        FinishType finishType = FinishType.SWITCH_SOURCE;
        LIZ(finishType);
        LIZIZ(finishType);
        this.LIZJ = -1L;
        this.LIZLLL = -1L;
        this.LJFF = -1L;
        this.LJ = 0L;
        this.LJI = 0L;
        this.LJII = "";
        LIZJ(backupSeiModel, str);
    }
}
