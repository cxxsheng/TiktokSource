package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.miniappaudience.entrancemonitor.EntranceSource;
import com.bytedance.android.live.openplatform.impl.miniappaudience.entrancemonitor.EntranceType;
import com.bytedance.android.live.openplatform.impl.miniappaudience.entrancemonitor.ShowEntranceTask;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0oIZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1471960oIZ extends AbstractC1465370o7w {
    public final Map<EntranceType, ShowEntranceTask> a;
    public final C1471970oIa b;

    @Override // X.AbstractC1465370o7w
    public final void onDestroy() {
        super.onDestroy();
        Iterator it = ((LinkedHashMap) this.a).entrySet().iterator();
        while (it.hasNext()) {
            ShowEntranceTask showEntranceTask = (ShowEntranceTask) ((Map.Entry) it.next()).getValue();
            AbstractC1479720oV5 abstractC1479720oV5LIZIZ = showEntranceTask.LJFF.LIZIZ();
            if (Intrinsics.areEqual(abstractC1479720oV5LIZIZ, C1479820oVF.LIZ)) {
                showEntranceTask.LIZ("canceled", null);
            } else if (Intrinsics.areEqual(abstractC1479720oV5LIZIZ, C1479850oVI.LIZ)) {
                String str = String.format("request %s canceled", Arrays.copyOf(new Object[]{"shelf/info"}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                showEntranceTask.LIZ(str, null);
            }
            showEntranceTask.LJFF.transition(C1479740oV7.LIZ, null);
        }
        ((LinkedHashMap) this.a).clear();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0oIa] */
    public C1471960oIZ(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        this.a = new LinkedHashMap();
        this.b = new InterfaceC1479700oV3() { // from class: X.0oIa
            @Override // X.InterfaceC1479700oV3
            public final void LIZ(String mpId, EntranceType entranceType, EntranceSource entranceSource) {
                Intrinsics.checkNotNullParameter(mpId, "mpId");
                Intrinsics.checkNotNullParameter(entranceType, "entranceType");
                Intrinsics.checkNotNullParameter(entranceSource, "entranceSource");
                C1471960oIZ c1471960oIZ = this.LIZ;
                ShowEntranceTask.Stage stage = ShowEntranceTask.Stage.Begin;
                c1471960oIZ.getClass();
                C1471960oIZ.LJII(mpId, entranceType, entranceSource, stage, 0L, "", null);
            }

            @Override // X.InterfaceC1479700oV3
            public final void LIZJ(String mpId, EntranceType entranceType, EntranceSource entranceSource, long j) {
                Intrinsics.checkNotNullParameter(mpId, "mpId");
                Intrinsics.checkNotNullParameter(entranceType, "entranceType");
                Intrinsics.checkNotNullParameter(entranceSource, "entranceSource");
                C1471960oIZ c1471960oIZ = this.LIZ;
                ShowEntranceTask.Stage stage = ShowEntranceTask.Stage.Success;
                c1471960oIZ.getClass();
                C1471960oIZ.LJII(mpId, entranceType, entranceSource, stage, j, "", null);
            }

            @Override // X.InterfaceC1479700oV3
            public final void LIZLLL(String mpId, EntranceType entranceType, EntranceSource entranceSource, long j, String stageDesc) {
                Intrinsics.checkNotNullParameter(mpId, "mpId");
                Intrinsics.checkNotNullParameter(entranceType, "entranceType");
                Intrinsics.checkNotNullParameter(entranceSource, "entranceSource");
                Intrinsics.checkNotNullParameter(stageDesc, "stageDesc");
                C1471960oIZ c1471960oIZ = this.LIZ;
                ShowEntranceTask.Stage stage = ShowEntranceTask.Stage.Running;
                c1471960oIZ.getClass();
                C1471960oIZ.LJII(mpId, entranceType, entranceSource, stage, j, stageDesc, null);
            }

            @Override // X.InterfaceC1479700oV3
            public final void LIZIZ(String mpId, EntranceType entranceType, EntranceSource entranceSource, long j, String stageDesc, JSONObject jSONObject) {
                Intrinsics.checkNotNullParameter(mpId, "mpId");
                Intrinsics.checkNotNullParameter(entranceType, "entranceType");
                Intrinsics.checkNotNullParameter(entranceSource, "entranceSource");
                Intrinsics.checkNotNullParameter(stageDesc, "stageDesc");
                C1471960oIZ c1471960oIZ = this.LIZ;
                ShowEntranceTask.Stage stage = ShowEntranceTask.Stage.Fail;
                c1471960oIZ.getClass();
                C1471960oIZ.LJII(mpId, entranceType, entranceSource, stage, j, stageDesc, jSONObject);
            }
        };
    }

    public final ShowEntranceTask LJI(EntranceType entranceType) {
        Intrinsics.checkNotNullParameter(entranceType, "entranceType");
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.a;
        Object showEntranceTask = linkedHashMap.get(entranceType);
        if (showEntranceTask == null) {
            showEntranceTask = new ShowEntranceTask(entranceType, this.b);
            linkedHashMap.put(entranceType, showEntranceTask);
        }
        return (ShowEntranceTask) showEntranceTask;
    }

    public static void LJII(String str, EntranceType entranceType, EntranceSource entranceSource, ShowEntranceTask.Stage stage, long j, String str2, JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        InterfaceC1162204Zt<Room> room;
        Room value;
        String string;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("mp_id", str);
        linkedHashMap.put("entrance_type", entranceType.getValue());
        linkedHashMap.put("entrance_source", entranceSource.getValue());
        linkedHashMap.put("stage", stage.getValue());
        linkedHashMap.put("duration", String.valueOf(j));
        linkedHashMap.put("stage_desc", str2);
        String str3 = "";
        if (jSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        linkedHashMap.put("stage_extra", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null && (string = Long.valueOf(value.appId).toString()) != null) {
            str3 = string;
        }
        linkedHashMap.put("anchor_app_id", str3);
        iLiveLoggerLIZLLL.sendLog("livesdk_microapp_entrance_monitor", linkedHashMap, Room.class);
    }
}
