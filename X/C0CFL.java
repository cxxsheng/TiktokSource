package X;

import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.core.LinkRoomFightContext;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0CFL, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CFL {
    public static final LiveTracingMonitor.EventModule LIZ = LiveTracingMonitor.EventModule.ROOM_BATTLE;
    public static final PublishSubject<Unit> LIZIZ;
    public static final PublishSubject<Unit> LIZJ;
    public static final C0CFN LIZLLL;
    public static long LJ;

    public static C0CFN LIZIZ() {
        return LIZLLL;
    }

    public static boolean LIZJ() {
        return ((Boolean) C0Q6W.l0.getValue(null, C0Q6W.LIZ[295])).booleanValue();
    }

    static {
        Intrinsics.checkNotNullExpressionValue(PublishSubject.create(), "create(...)");
        PublishSubject<Unit> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        LIZIZ = publishSubjectCreate;
        PublishSubject<Unit> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        LIZJ = publishSubjectCreate2;
        Intrinsics.checkNotNullExpressionValue(PublishSubject.create(), "create(...)");
        new CompositeDisposable();
        new CompositeDisposable();
        LIZLLL = new C0CFN();
    }

    public static void LIZ(JSONObject extra) throws JSONException {
        InterfaceC1162204Zt<ILinkMicTeamFightInfo> interfaceC1162204ZtZk1;
        ILinkMicTeamFightInfo value;
        String strRelease;
        Intrinsics.checkNotNullParameter(extra, "extra");
        LinkRoomFightContext.i.getClass();
        LinkRoomFightContext linkRoomFightContextLIZ = C308710Bwg.LIZ();
        if (linkRoomFightContextLIZ != null && (interfaceC1162204ZtZk1 = linkRoomFightContextLIZ.Zk1()) != null && (value = interfaceC1162204ZtZk1.getValue()) != null) {
            C02PF.LIZ("battle_id", Long.valueOf(value.getTeamFightId()), extra);
            int fightStatus = value.getFightStatus();
            if (fightStatus != 0) {
                if (fightStatus != 1) {
                    if (fightStatus != 2) {
                        if (fightStatus != 3) {
                            if (fightStatus != 4) {
                                if (fightStatus != 5) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("unknown(");
                                    sb.append(value.getFightStatus());
                                    sb.append(')');
                                    strRelease = StringBuilderCache.release(sb);
                                } else {
                                    strRelease = "punish_showing";
                                }
                            } else {
                                strRelease = "finished";
                            }
                        } else {
                            strRelease = "punishing";
                        }
                    } else {
                        strRelease = "playing";
                    }
                } else {
                    strRelease = "preparing";
                }
            } else {
                strRelease = "none";
            }
            C02PF.LIZ("battle_status", strRelease, extra);
            C02PF.LIZ("update_time", Long.valueOf(value.getCurrentTime()), extra);
        }
        C0CFN c0cfn = LIZLLL;
        C02PF.LIZ("inviter_anchor_id", c0cfn.LIZ.getFirst(), extra);
        C02PF.LIZ("inviter_room_id", c0cfn.LIZ.getSecond(), extra);
        C02PF.LIZ("invitee_anchor_id", c0cfn.LIZIZ.getFirst(), extra);
        C02PF.LIZ("invitee_room_id", c0cfn.LIZIZ.getSecond(), extra);
    }

    public static void LIZLLL(ILinkMicMessageBridge message) throws JSONException {
        String idStr;
        IRoom value;
        Intrinsics.checkNotNullParameter(message, "message");
        if (!LIZJ()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        C02PF.LIZ("msg_id", Long.valueOf(message.getMessageId()), jSONObject);
        C0CFN c0cfn = LIZLLL;
        String second = c0cfn.LIZ.getSecond();
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            idStr = value.getIdStr();
        } else {
            idStr = null;
        }
        C02PF.LIZ("is_inviter", Boolean.valueOf(Intrinsics.areEqual(second, idStr)), jSONObject);
        C02PF.LIZ("msg_type", "switch_scene", jSONObject);
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(c0cfn.LIZJ) && Intrinsics.areEqual(c0cfn.LIZJ, C309430Bxq.LJJJJZI())) {
            C02PF.LIZ("create_type", "unknown", jSONObject);
            LIZ(jSONObject);
            C0CKT.LJIJJLI(C0CKT.LIZ, LinkMonitorData.LayoutReady, jSONObject, LIZ, 0, null, false, null, 120);
            LIZIZ.onNext(Unit.INSTANCE);
        }
    }

    public static void LJ(int i, String streamId, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(streamId, "streamId");
        if (!LIZJ()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        C02PF.LIZ("stream_id", streamId, jSONObject);
        C02PF.LIZ("use_canvas", Boolean.valueOf(z), jSONObject);
        LIZ(jSONObject);
        C0CKT.LJIJJLI(C0CKT.LIZ, LinkMonitorData.SetPublicStreamVideoCanvas, jSONObject, LIZ, i, null, false, null, 112);
    }

    public static void LJFF(long j, Throwable throwable, boolean z) throws JSONException {
        int i;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (!LIZJ()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        C02PF.LIZ("silenceType", Integer.valueOf(i), jSONObject);
        LIZ(jSONObject);
        long jCurrentTimeMillis = 0;
        if (j > 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - j;
        }
        C0CKT.LIZ.LJJ(LinkMonitorData.SilenceOtherRoom, LIZ, jCurrentTimeMillis, throwable, jSONObject, false);
    }

    public static void LJI(long j, String str, boolean z) throws JSONException {
        int i;
        String str2 = str;
        if (!LIZJ()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        C02PF.LIZ("silenceType", Integer.valueOf(i), jSONObject);
        LIZ(jSONObject);
        long jCurrentTimeMillis = 0;
        if (j > 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - j;
        }
        LinkMonitorData linkMonitorData = LinkMonitorData.SilenceOtherRoom;
        LiveTracingMonitor.EventModule eventModule = LIZ;
        if (str2 == null) {
            str2 = "";
        }
        C0CKT.LJJIFFI(linkMonitorData, eventModule, jCurrentTimeMillis, str2, jSONObject, 96);
    }

    public static void LJII(Integer num, String streamId, String source) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(streamId, "streamId");
        Intrinsics.checkNotNullParameter(source, "source");
        if (!LIZJ()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        C02PF.LIZ("stream_id", streamId, jSONObject);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        C02PF.LIZ("result", Integer.valueOf(iIntValue), jSONObject);
        C02PF.LIZ("source", source, jSONObject);
        LIZ(jSONObject);
        if (num != null && num.intValue() == 0) {
            LJ = System.currentTimeMillis();
        }
        C0CKT.LJIJJLI(C0CKT.LIZ, LinkMonitorData.StopPlayPublicStream, jSONObject, LIZ, 0, null, false, null, 120);
    }
}
