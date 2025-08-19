package X;

import android.os.SystemClock;
import com.bytedance.android.xr.business.manager.xr.ChannelType;
import com.bytedance.android.xr.business.manager.xr.StateMachine;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xS8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1823850xS8 {
    public final XrRoomInfo LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final Map<String, C1824150xSc> LJ;
    public final Map<String, C1824120xSZ> LJFF;
    public int LJI;
    public int LJII;
    public final C1824080xSV LJIIIIZZ;
    public final C1824070xSU LJIIIZ;
    public final C1824090xSW LJIIJ;
    public boolean LJIIJJI;
    public long LJIIL;
    public int LJIILIIL;
    public int LJIILJJIL;
    public final C1823910xSE LJIILL;

    public final void LJ() {
        long jElapsedRealtime;
        int size;
        String str;
        List<ServerRoomParticipant> participantList;
        if (this.LJIIL > 0) {
            jElapsedRealtime = SystemClock.elapsedRealtime() - this.LJIIL;
        } else {
            jElapsedRealtime = -1;
        }
        ServerRoom serverRoom = this.LIZ.LIZJ;
        boolean z = false;
        if (serverRoom != null && (participantList = serverRoom.getParticipantList()) != null) {
            size = participantList.size();
        } else {
            size = 0;
        }
        if (this.LIZ.LJI.getCallStartPoint() >= 0) {
            z = true;
        }
        int i = this.LJIILIIL;
        int i2 = this.LJIILJJIL;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("room_id", this.LIZIZ);
        if (this.LIZLLL) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_host", str);
        eventMapBuilderNewBuilder.appendParam("media_type", this.LIZJ);
        eventMapBuilderNewBuilder.appendParam("is_answer", Boolean.valueOf(z));
        eventMapBuilderNewBuilder.appendParam("user_count", size);
        eventMapBuilderNewBuilder.appendParam("max_rtc_width", i);
        eventMapBuilderNewBuilder.appendParam("max_rtc_height", i2);
        eventMapBuilderNewBuilder.appendParam("duration", jElapsedRealtime);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_call_view_minimize_end", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.xr.business.manager.xr.XrReportParams", "com.bytedance.android.xr.business.manager.xr.XrReportParams", "logMinimizeEnd", "()V", "0");
    }

    public final void LIZ(String str) {
        C1824150xSc c1824150xScRemove;
        if (str != null && (c1824150xScRemove = this.LJ.remove(str)) != null) {
            if (this.LJ.isEmpty()) {
                this.LJIILL.LIZ();
            }
            c1824150xScRemove.LIZ();
        }
    }

    public final void LIZIZ(String str) {
        C1824120xSZ c1824120xSZRemove;
        if (str != null && (c1824120xSZRemove = this.LJFF.remove(str)) != null) {
            if (this.LJFF.isEmpty()) {
                this.LJIILL.LIZIZ();
            }
            c1824120xSZRemove.LIZ();
            LIZLLL(c1824120xSZRemove);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJFF(final String str) {
        if (str == null || this.LJ.containsKey(str)) {
            return;
        }
        C1823910xSE c1823910xSE = this.LJIILL;
        int i = C1823940xSH.LIZ[c1823910xSE.LIZ.ordinal()];
        if (i != 1) {
            if (i == 2) {
                c1823910xSE.LIZJ(StateMachine.VIDEO_AND_AUDIO);
            }
        } else {
            c1823910xSE.LIZJ(StateMachine.ONLY_AUDIO);
        }
        AbstractC1824110xSY abstractC1824110xSY = new AbstractC1824110xSY(str) { // from class: X.0xSc
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(ChannelType.AUDIO, str);
                Intrinsics.checkNotNullParameter(str, "uid");
            }
        };
        abstractC1824110xSY.LIZIZ = SystemClock.elapsedRealtime();
        this.LJ.put(str, abstractC1824110xSY);
    }

    public final void LJI(String str) {
        if (str == null || this.LJFF.containsKey(str)) {
            return;
        }
        C1823910xSE c1823910xSE = this.LJIILL;
        int i = C1823940xSH.LIZ[c1823910xSE.LIZ.ordinal()];
        if (i != 1) {
            if (i == 3) {
                c1823910xSE.LIZJ(StateMachine.VIDEO_AND_AUDIO);
            }
        } else {
            c1823910xSE.LIZJ(StateMachine.ONLY_VIDEO);
        }
        C1824120xSZ c1824120xSZ = new C1824120xSZ(str);
        c1824120xSZ.LIZIZ = SystemClock.elapsedRealtime();
        this.LJFF.put(str, c1824120xSZ);
    }

    public C1823850xS8(XrRoomInfo roomInfo) {
        XrRoomInfo xrRoomInfoLIZJ;
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        this.LIZ = roomInfo;
        String strLJIIZILJ = roomInfo.LJIIZILJ();
        this.LIZIZ = strLJIIZILJ;
        this.LIZJ = roomInfo.LJIILIIL();
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        boolean zLJJIIZ = false;
        if (strLJIIZILJ != null && (xrRoomInfoLIZJ = C1817110xHG.LIZJ(strLJIIZILJ)) != null) {
            zLJJIIZ = xrRoomInfoLIZJ.LJJIIZ();
        }
        this.LIZLLL = zLJJIIZ;
        this.LJ = new LinkedHashMap();
        this.LJFF = new LinkedHashMap();
        C1824080xSV c1824080xSV = new C1824080xSV();
        this.LJIIIIZZ = c1824080xSV;
        C1824070xSU c1824070xSU = new C1824070xSU();
        this.LJIIIZ = c1824070xSU;
        C1824090xSW c1824090xSW = new C1824090xSW();
        this.LJIIJ = c1824090xSW;
        C1823910xSE c1823910xSE = new C1823910xSE();
        c1823910xSE.LIZIZ.add(c1824080xSV);
        c1823910xSE.LIZIZ.add(c1824070xSU);
        c1823910xSE.LIZIZ.add(c1824090xSW);
        this.LJIILL = c1823910xSE;
    }

    public final void LIZLLL(C1824120xSZ c1824120xSZ) {
        String str;
        int i = this.LJI;
        int i2 = this.LJII;
        int i3 = c1824120xSZ.LIZJ;
        int i4 = c1824120xSZ.LIZLLL;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("room_id", this.LIZIZ);
        if (this.LIZLLL) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_host", str);
        eventMapBuilderNewBuilder.appendParam("media_type", this.LIZJ);
        eventMapBuilderNewBuilder.appendParam("pull_width", i3);
        eventMapBuilderNewBuilder.appendParam("pull_height", i4);
        eventMapBuilderNewBuilder.appendParam("video_duration", c1824120xSZ.LIZ);
        eventMapBuilderNewBuilder.appendParam("push_width", i);
        eventMapBuilderNewBuilder.appendParam("push_height", i2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_call_bill_video_steam", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.xr.business.manager.xr.XrReportParams", "com.bytedance.android.xr.business.manager.xr.XrReportParams", "logCallBillVideoStream", "(Lcom/bytedance/android/xr/business/manager/xr/XrChannelParamsVideo;)V", "0");
    }

    public final void LJII(boolean z) {
        String str;
        boolean z2 = this.LJIIJJI;
        this.LJIIJJI = z;
        if (!z2) {
            if (z) {
                this.LJIIL = SystemClock.elapsedRealtime();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("room_id", this.LIZIZ);
                if (this.LIZLLL) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                eventMapBuilderNewBuilder.appendParam("is_host", str);
                eventMapBuilderNewBuilder.appendParam("media_type", this.LIZJ);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("video_call_view_minimize_start", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.xr.business.manager.xr.XrReportParams", "com.bytedance.android.xr.business.manager.xr.XrReportParams", "logMinimizeStart", "()V", "0");
                return;
            }
            return;
        }
        if (z) {
            return;
        }
        LJ();
        this.LJIIL = 0L;
    }

    public final void LIZJ(int i, int i2, String str) {
        if (str == null) {
            return;
        }
        this.LJIILJJIL = Math.max(i2, this.LJIILJJIL);
        this.LJIILIIL = Math.max(i, this.LJIILIIL);
        C1824120xSZ c1824120xSZ = (C1824120xSZ) ((LinkedHashMap) this.LJFF).get(str);
        if (c1824120xSZ == null) {
            return;
        }
        int i3 = c1824120xSZ.LIZJ;
        if (i3 > 0 && i > 0 && i3 != i) {
            LIZIZ(str);
            LJI(str);
        }
        C1824120xSZ c1824120xSZ2 = (C1824120xSZ) ((LinkedHashMap) this.LJFF).get(str);
        if (c1824120xSZ2 != null) {
            c1824120xSZ2.LIZLLL = i2;
            c1824120xSZ2.LIZJ = i;
        }
    }
}
