package X;

import Y.AObjectS134S0000000_43;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitorKt;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.ILinkerReplyContent;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16qf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20943016qf extends BaseMonitor {
    public static final /* synthetic */ int LIZJ = 0;
    public final IRoom LIZ;
    public final ArrayList<InterfaceC20945616r5> LIZIZ = new ArrayList<>();

    public C20943016qf(IRoom iRoom) {
        this.LIZ = iRoom;
    }

    public final void LJIIZILJ(JSONObject jSONObject, int i, LiveTracingMonitorKt.EventModule eventModule) throws JSONException {
        long channelId;
        long channelId2;
        LiveData<AbstractC20956016sl> liveDataCg;
        AbstractC20956016sl value;
        String string;
        C20991216yR c20991216yRLJLJLJ;
        String idStr;
        String strValueOf;
        Iterator<InterfaceC20945616r5> it = this.LIZIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC20945616r5 next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LIZJ(jSONObject, eventModule);
        }
        InterfaceC20938316pu interfaceC20938316puLIZIZ = C20936616pd.LIZIZ();
        long j = 0;
        if (interfaceC20938316puLIZIZ != null) {
            channelId = interfaceC20938316puLIZIZ.getChannelId();
        } else {
            channelId = 0;
        }
        BaseMonitor.LJIILIIL(jSONObject, "channel_id", channelId);
        InterfaceC20938316pu interfaceC20938316puLIZIZ2 = C20936616pd.LIZIZ();
        if (interfaceC20938316puLIZIZ2 != null) {
            channelId2 = interfaceC20938316puLIZIZ2.getChannelId();
        } else {
            channelId2 = 0;
        }
        BaseMonitor.LJIILIIL(jSONObject, "event_session_id", channelId2);
        IRoom iRoom = this.LIZ;
        if (iRoom == null || !C1576260r0n.LIZ(iRoom)) {
            iRoom = null;
        }
        String str = "0";
        if (iRoom != null) {
            IRoom iRoom2 = this.LIZ;
            if (iRoom2 == null || !C1576260r0n.LIZ(iRoom2)) {
                idStr = "0";
            } else {
                idStr = iRoom.getIdStr();
            }
            BaseMonitor.LJIILJJIL(jSONObject, "room_id", idStr);
            IRoom iRoom3 = this.LIZ;
            if (iRoom3 != null && C1576260r0n.LIZ(iRoom3)) {
                strValueOf = String.valueOf(C1639270seQ.LIZ(iRoom.getOwner()));
            } else {
                strValueOf = "";
            }
            BaseMonitor.LJIILJJIL(jSONObject, "anchor_id", strValueOf);
        }
        InterfaceC20862716di interfaceC20862716diLIZJ = C20936616pd.LIZJ();
        if (interfaceC20862716diLIZJ != null && (c20991216yRLJLJLJ = interfaceC20862716diLIZJ.LJLJLJ()) != null) {
            if (c20991216yRLJLJLJ.LJJLL()) {
                j = 1;
            }
            BaseMonitor.LJIILIIL(jSONObject, "is_client_mixstream", j);
            BaseMonitor.LJIILJJIL(jSONObject, "linker_session_id", c20991216yRLJLJLJ.LLJJIJI());
        }
        BaseMonitor.LJIIL(jSONObject, Scene.SCENE_SERVICE, i);
        InterfaceC20938316pu interfaceC20938316puLIZIZ3 = C20936616pd.LIZIZ();
        if (interfaceC20938316puLIZIZ3 != null && (liveDataCg = interfaceC20938316puLIZIZ3.Cg()) != null && (value = liveDataCg.getValue()) != null && (string = Integer.valueOf(value.LIZJ).toString()) != null) {
            str = string;
        }
        BaseMonitor.LJIILJJIL(jSONObject, "biz_type", str);
        BaseMonitor.LJIILJJIL(jSONObject, "inviter_id", String.valueOf(C1639270seQ.LIZ(((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUser())));
    }

    public final void LJIJJLI(int i, long j, String apiPath, final String reqFrom) {
        Intrinsics.checkNotNullParameter(apiPath, "apiPath");
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        LJIJ(this, LiveTracingMonitorKt.LIZ(i), i, apiPath, 0, "", j, 0, new Function1() { // from class: X.0Api
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws JSONException {
                String str = reqFrom;
                JSONObject it = (JSONObject) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                if (!TextUtils.isEmpty(str)) {
                    BaseMonitor.LJIILJJIL(it, "req_from", str);
                }
                return Unit.INSTANCE;
            }
        }, null, 320);
    }

    public final void LJIL(int i, String apiPath, long j, int i2, Function1<? super JSONObject, Unit> putExtra) {
        Intrinsics.checkNotNullParameter(apiPath, "apiPath");
        Intrinsics.checkNotNullParameter(putExtra, "putExtra");
        LJIJ(this, LiveTracingMonitorKt.LIZ(i), i, apiPath, 0, "", j, i2, putExtra, null, 256);
    }

    public final void LJIJI(int i, String apiPath, Throwable th, long j, Function1<? super JSONObject, Unit> putExtra) {
        Intrinsics.checkNotNullParameter(apiPath, "apiPath");
        Intrinsics.checkNotNullParameter(putExtra, "putExtra");
        LiveTracingMonitorKt.EventModule eventModuleLIZ = LiveTracingMonitorKt.LIZ(i);
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            int errorCode = apiServerException.getErrorCode();
            String errorMsg = apiServerException.getErrorMsg();
            if (errorMsg == null) {
                errorMsg = "";
            }
            LJIJ(this, eventModuleLIZ, i, apiPath, errorCode, errorMsg, j, 0, putExtra, th, 64);
            return;
        }
        LJIJ(this, eventModuleLIZ, i, apiPath, 1, String.valueOf(th), j, 0, putExtra, th, 64);
    }

    public static void LJJI(C20943016qf c20943016qf, int i, ILinkerMessage baseMessage, long j, int i2, long j2, boolean z, int i3) {
        int i4;
        AObjectS134S0000000_43 putExtra;
        String str;
        String str2;
        if ((i3 & 64) != 0) {
            i4 = 1;
        } else {
            i4 = 0;
        }
        if ((i3 & 128) != 0) {
            putExtra = new AObjectS134S0000000_43(4);
        } else {
            putExtra = null;
        }
        c20943016qf.getClass();
        Intrinsics.checkNotNullParameter(baseMessage, "baseMessage");
        Intrinsics.checkNotNullParameter(putExtra, "putExtra");
        ICommonMessageData commonData = baseMessage.getCommonData();
        if (commonData != null) {
            String method = commonData.getMethod();
            InterfaceC20945216r1 interfaceC20945216r1LJFF = C20936616pd.LJFF();
            Intrinsics.checkNotNull(method);
            if (!interfaceC20945216r1LJFF.LIZ(method)) {
                LiveTracingMonitorKt.EventModule eventModuleLIZ = LiveTracingMonitorKt.LIZ(i);
                JSONObject jSONObject = new JSONObject();
                Iterator<InterfaceC20945616r5> it = c20943016qf.LIZIZ.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    InterfaceC20945616r5 next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    next.LIZLLL(baseMessage, jSONObject);
                }
                BaseMonitor.LJIILIIL(jSONObject, "server_message_type", i2);
                BaseMonitor.LJIILIIL(jSONObject, "server_message_id", baseMessage.getMessageId());
                BaseMonitor.LJIILIIL(jSONObject, "server_message_fetch_time", commonData.getCreateTime());
                BaseMonitor.LJIILIIL(jSONObject, "server_message_process_time", j2);
                BaseMonitor.LJIILJJIL(jSONObject, "server_message_log_id", commonData.getLogId());
                BaseMonitor.LJIILIIL(jSONObject, "server_message_channel_id", j);
                BaseMonitor.LJIILJJIL(jSONObject, "server_message_name", commonData.getMethod());
                BaseMonitor.LJIIL(jSONObject, "is_trigger", i4);
                if (baseMessage.getFromChannelFlex() == 1) {
                    str = "rtm";
                } else {
                    str = "ttlive";
                }
                BaseMonitor.LJIILJJIL(jSONObject, "msg_source", str);
                C630990OiE.LIZ.getClass();
                BaseMonitor.LJIILIIL(jSONObject, "duration", baseMessage.getReceiveNtpTimeFlex(C630990OiE.LIZIZ) - commonData.getCreateTime());
                if (z) {
                    str2 = "0";
                } else {
                    str2 = ProfileManager.VERSION;
                }
                BaseMonitor.LJIILJJIL(jSONObject, "from_status", str2);
                BaseMonitor.LJIILJJIL(jSONObject, Scene.SCENE_SERVICE, String.valueOf(baseMessage.getScene()));
                ILinkerReplyContent reply = baseMessage.getReply();
                if (reply != null) {
                    BaseMonitor.LJIILJJIL(jSONObject, "reply_type", String.valueOf(reply.getReplyStatus()));
                    BaseMonitor.LJIILJJIL(jSONObject, "to_self", C279740Ar3.LIZIZ(Intrinsics.areEqual(C20933016p3.LIZLLL(), reply.getFromUid())));
                    BaseMonitor.LJIILJJIL(jSONObject, "to_biz_type", String.valueOf(reply.getToBizType()));
                    if (((int) baseMessage.getType()) == 8) {
                        BaseMonitor.LJIILJJIL(jSONObject, "permit_type", String.valueOf(reply.getReplyStatus()));
                    }
                }
                c20943016qf.LJIIZILJ(jSONObject, i, eventModuleLIZ);
                putExtra.invoke(jSONObject);
                HashMap map = new HashMap();
                map.put("server_message_name", commonData.getMethod());
                StringBuilder sb = StringBuilderCache.get();
                sb.append(commonData.getMethod());
                sb.append('_');
                sb.append(baseMessage.getType());
                map.put("android_event_key", StringBuilderCache.release(sb));
                C20936616pd.LJFF().LIZIZ("ttlive_interact_message_receive", eventModuleLIZ, commonData.getLogId(), map, jSONObject, j);
            }
        }
    }

    public static void LJIJ(C20943016qf c20943016qf, LiveTracingMonitorKt.EventModule eventModule, int i, String str, int i2, String str2, long j, int i3, Function1 function1, Throwable th, int i4) throws JSONException {
        boolean z;
        InterfaceC20938316pu interfaceC20938316puLIZIZ;
        LiveData<AbstractC20956016sl> liveDataCg;
        AbstractC20956016sl value;
        LiveData<AbstractC20956016sl> liveDataCg2;
        AbstractC20956016sl value2;
        Function1 aObjectS134S0000000_43 = function1;
        Throwable th2 = th;
        int i5 = i3;
        if ((i4 & 64) != 0) {
            i5 = -1;
        }
        if ((i4 & 128) != 0) {
            aObjectS134S0000000_43 = new AObjectS134S0000000_43(0);
        }
        if ((i4 & 256) != 0) {
            th2 = null;
        }
        c20943016qf.getClass();
        if (!C20936616pd.LJFF().LIZ(str)) {
            JSONObject jSONObject = new JSONObject();
            c20943016qf.LJIIZILJ(jSONObject, i, eventModule);
            BaseMonitor.LJIILIIL(jSONObject, "duration", j);
            BaseMonitor.LJIILJJIL(jSONObject, "server_api_name", str);
            if (Intrinsics.areEqual(str, "linkmic/invite/")) {
                InterfaceC20938316pu interfaceC20938316puLIZIZ2 = C20936616pd.LIZIZ();
                if (interfaceC20938316puLIZIZ2 != null && (liveDataCg2 = interfaceC20938316puLIZIZ2.Cg()) != null && (value2 = liveDataCg2.getValue()) != null && value2.LIZLLL == 4) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && (interfaceC20938316puLIZIZ = C20936616pd.LIZIZ()) != null && (liveDataCg = interfaceC20938316puLIZIZ.Cg()) != null && (value = liveDataCg.getValue()) != null && value.LIZIZ == 1) {
                    BaseMonitor.LJIIL(jSONObject, "is_pk_to_multi", 1);
                } else {
                    BaseMonitor.LJIIL(jSONObject, "is_pk_to_multi", 0);
                }
            }
            if (i5 >= 0) {
                BaseMonitor.LJIIL(jSONObject, "request_type", i5);
            }
            if (th2 != null && (th2 instanceof CustomApiServerException)) {
                BaseMonitor.LJIILJJIL(jSONObject, "log_id", ((CustomApiServerException) th2).getXTtLogId());
            }
            aObjectS134S0000000_43.invoke(jSONObject);
            HashMap map = new HashMap();
            map.put("server_api_name", str);
            map.put("android_event_key", str);
            C20936616pd.LJFF().LJ("ttlive_interact_server_api_call", eventModule, i2, str2, map, jSONObject);
        }
    }
}
