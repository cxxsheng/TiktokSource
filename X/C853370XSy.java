package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XSy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C853370XSy {
    public static final CopyOnWriteArraySet<String> LIZ = new CopyOnWriteArraySet<>();

    public static void LIZJ(boolean z, int i, C852660XQf newMsg, long j) {
        Intrinsics.checkNotNullParameter(newMsg, "newMsg");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", !z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("error_code", i);
        eventMapBuilderNewBuilder.appendParam("cmd", newMsg.LIZIZ());
        eventMapBuilderNewBuilder.appendParam("res", newMsg.LIZLLL());
        eventMapBuilderNewBuilder.appendParam("act", newMsg.LIZ());
        eventMapBuilderNewBuilder.appendParam("version", newMsg.LJ());
        eventMapBuilderNewBuilder.appendParam("local_version", j);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hp_message_handle", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.syncmsg.HomeSyncMsgMobHelper", "com.ss.android.ugc.aweme.homepage.syncmsg.HomeSyncMsgMobHelper", "receivedMsgHandleResult", "(ZILcom/ss/android/ugc/aweme/homepage/syncmsg/HomeSyncMsg;J)V", "0");
    }

    public static void LIZ(int i, long j, int i2, long j2, String res) {
        Intrinsics.checkNotNullParameter(res, "res");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", i);
        eventMapBuilderNewBuilder.appendParam("cmd", i2);
        eventMapBuilderNewBuilder.appendParam("res", res);
        eventMapBuilderNewBuilder.appendParam("version", j);
        eventMapBuilderNewBuilder.appendParam("local_version", j2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hp_message_act_revoke", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.syncmsg.HomeSyncMsgMobHelper", "com.ss.android.ugc.aweme.homepage.syncmsg.HomeSyncMsgMobHelper", "msgRevokeResult", "(IILjava/lang/String;JJ)V", "0");
    }

    public static void LIZIZ(int i, long j, String res, int i2, boolean z, int i3) {
        int i4;
        Intrinsics.checkNotNullParameter(res, "res");
        String str = i2 + '_' + res;
        CopyOnWriteArraySet<String> copyOnWriteArraySet = LIZ;
        if (copyOnWriteArraySet.contains(str)) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (z) {
            i4 = 0;
        } else {
            i4 = 1;
        }
        eventMapBuilderNewBuilder.appendParam("status", i4);
        eventMapBuilderNewBuilder.appendParam("error_code", i);
        eventMapBuilderNewBuilder.appendParam("cmd", i2);
        eventMapBuilderNewBuilder.appendParam("res", res);
        eventMapBuilderNewBuilder.appendParam("act", i3);
        eventMapBuilderNewBuilder.appendParam("version", j);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hp_message_read", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.syncmsg.HomeSyncMsgMobHelper", "com.ss.android.ugc.aweme.homepage.syncmsg.HomeSyncMsgMobHelper", "readLocalMsgResult", "(ZIILjava/lang/String;IJ)V", "0");
        copyOnWriteArraySet.add(str);
    }
}
