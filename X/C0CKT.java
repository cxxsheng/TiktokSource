package X;

import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0CKT, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CKT extends BaseMonitor {
    public static final C0CKT LIZ = new C0CKT();

    public static LiveTracingMonitor.EventModule LJIIZILJ() {
        Boolean boolValueOf;
        IRoom value;
        Integer numValueOf = Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene());
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            boolValueOf = Boolean.valueOf(value.isLiveTypeAudio());
        } else {
            boolValueOf = null;
        }
        return LJIJ(boolValueOf, numValueOf);
    }

    public static String LJJIII(LiveTracingMonitor.EventType eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        int i = C0CKX.LIZ[eventType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            return "business_api_name";
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    return "sdk_callback_name";
                }
                return "sdk_api_name";
            }
            return "server_message_name";
        }
        return "server_api_name";
    }

    public static LiveTracingMonitor.EventType LJIJI(String str) {
        if (!Intrinsics.areEqual(str, "SERVER_API_CALL") && !Intrinsics.areEqual(str, LiveTracingMonitor.EventType.SERVER_API_CALL.getName())) {
            if (!Intrinsics.areEqual(str, "SDK_CALLBACK") && !Intrinsics.areEqual(str, LiveTracingMonitor.EventType.SDK_CALLBACK.getName())) {
                if (!Intrinsics.areEqual(str, "BUSSINESS_API_CALL")) {
                    LiveTracingMonitor.EventType eventType = LiveTracingMonitor.EventType.BUSSINESS_API_CALL;
                    if (!Intrinsics.areEqual(str, eventType.getName())) {
                        if (!Intrinsics.areEqual(str, "MESSAGE_RECEIVED") && !Intrinsics.areEqual(str, LiveTracingMonitor.EventType.MESSAGE_RECEIVED.getName())) {
                            if (Intrinsics.areEqual(str, "SDK_INTERFACE_CALL") || Intrinsics.areEqual(str, LiveTracingMonitor.EventType.SDK_INTERFACE_CALL.getName())) {
                                return LiveTracingMonitor.EventType.SDK_INTERFACE_CALL;
                            }
                            return eventType;
                        }
                        return LiveTracingMonitor.EventType.MESSAGE_RECEIVED;
                    }
                }
                return LiveTracingMonitor.EventType.BUSSINESS_API_CALL;
            }
            return LiveTracingMonitor.EventType.SDK_CALLBACK;
        }
        return LiveTracingMonitor.EventType.SERVER_API_CALL;
    }

    public static LiveTracingMonitor.EventModule LJIJ(Boolean bool, Integer num) {
        if (num != null) {
            if (num.intValue() == 5) {
                return LiveTracingMonitor.EventModule.MULTI_AUDIO;
            }
            if (num.intValue() != 8 && num.intValue() != 12) {
                if (num.intValue() == 9) {
                    return LiveTracingMonitor.EventModule.KTV;
                }
                if (num.intValue() == 16) {
                    if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                        return LiveTracingMonitor.EventModule.MULTI_AUDIO;
                    }
                    return LiveTracingMonitor.EventModule.BIG_PARTY;
                }
            } else {
                return LiveTracingMonitor.EventModule.BIG_PARTY;
            }
        }
        return LiveTracingMonitor.EventModule.common;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008b A[PHI: r0 r3
      0x008b: PHI (r0v12 java.lang.String) = (r0v9 java.lang.String), (r0v10 java.lang.String), (r0v11 java.lang.String), (r0v13 java.lang.String) binds: [B:32:0x0087, B:30:0x0084, B:25:0x0079, B:20:0x006a] A[DONT_GENERATE, DONT_INLINE]
      0x008b: PHI (r3v3 int) = (r3v0 int), (r3v0 int), (r3v2 int), (r3v4 int) binds: [B:32:0x0087, B:30:0x0084, B:25:0x0079, B:20:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LJJII(java.lang.Throwable r5, org.json.JSONObject r6) {
        /*
            java.lang.String r0 = "extra"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r3 = -1
            java.lang.String r2 = ""
            if (r5 == 0) goto L48
            boolean r0 = r5 instanceof com.bytedance.android.live.core.network.CustomApiServerException
            if (r0 == 0) goto L23
            r4 = r5
            com.bytedance.android.live.core.network.CustomApiServerException r4 = (com.bytedance.android.live.core.network.CustomApiServerException) r4
            java.lang.String r1 = r4.getUrl()
            java.lang.String r0 = "detail_url"
            com.bytedance.android.live.core.monitor.BaseMonitor.LJIILJJIL(r6, r0, r1)
            java.lang.String r1 = "log_id"
            java.lang.String r0 = r4.getXTtLogId()
            com.bytedance.android.live.core.monitor.BaseMonitor.LJIILJJIL(r6, r1, r0)
        L23:
            boolean r0 = r5 instanceof com.bytedance.android.live.base.exception.ApiServerException
            if (r0 == 0) goto L5c
            r4 = r5
            com.bytedance.android.live.base.exception.ApiServerException r4 = (com.bytedance.android.live.base.exception.ApiServerException) r4
            java.lang.String r0 = r4.getErrorMsg()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L5c
            int r3 = r4.getErrorCode()
            java.lang.String r0 = r4.getErrorMsg()
            if (r0 == 0) goto L3f
            r2 = r0
        L3f:
            java.lang.String r1 = "prompt"
            java.lang.String r0 = r4.getPrompt()
            com.bytedance.android.live.core.monitor.BaseMonitor.LJIILJJIL(r6, r1, r0)
        L48:
            java.lang.String r0 = "error_code"
            com.bytedance.android.live.core.monitor.BaseMonitor.LJIIL(r6, r0, r3)
            java.lang.String r0 = "error_msg"
            com.bytedance.android.live.core.monitor.BaseMonitor.LJIILJJIL(r6, r0, r2)
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r1.<init>(r0, r2)
            return r1
        L5c:
            boolean r0 = r5 instanceof com.bytedance.android.live.base.exception.ApiException
            if (r0 == 0) goto L6d
            com.bytedance.android.live.base.exception.ApiException r5 = (com.bytedance.android.live.base.exception.ApiException) r5
            int r3 = r5.getErrorCode()
            java.lang.String r0 = r5.getMessage()
            if (r0 != 0) goto L8b
            goto L48
        L6d:
            boolean r0 = r5 instanceof com.bytedance.android.live.base.model.exception.NetworkErrorException
            if (r0 == 0) goto L7c
            com.bytedance.android.live.base.model.exception.NetworkErrorException r5 = (com.bytedance.android.live.base.model.exception.NetworkErrorException) r5
            int r3 = r5.statusCode
            java.lang.String r0 = r5.getMessage()
            if (r0 != 0) goto L8b
            goto L48
        L7c:
            boolean r0 = r5 instanceof java.lang.Exception
            if (r0 == 0) goto L87
            java.lang.String r0 = r5.getMessage()
            if (r0 != 0) goto L8b
            goto L48
        L87:
            java.lang.String r0 = r5.toString()
        L8b:
            r2 = r0
            goto L48
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0CKT.LJJII(java.lang.Throwable, org.json.JSONObject):kotlin.Pair");
    }

    public static void LJIL(String eventType, String eventTypeValue, JSONObject extra) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventTypeValue, "eventTypeValue");
        Intrinsics.checkNotNullParameter(extra, "extra");
        LiveTracingMonitor.EventModule eventModuleLJIIZILJ = LJIIZILJ();
        LiveTracingMonitor.EventType eventTypeLJIJI = LJIJI(eventType);
        BaseMonitor.LJIILJJIL(extra, LJJIII(eventTypeLJIJI), eventTypeValue);
        C1957207ep.LIZ(extra);
        LiveTracingMonitor.LIZJ("ttlive_av_monitor", eventModuleLJIIZILJ, eventTypeLJIJI, extra);
    }

    public static void LJIJJ(LinkMonitorData linkMonitorData, JSONObject extra, int i, String str, boolean z, int i2) {
        boolean z2 = z;
        String statusMsg = str;
        int i3 = i;
        C0CKT c0ckt = LIZ;
        if ((i2 & 4) != 0) {
            i3 = 0;
        }
        if ((i2 & 8) != 0) {
            statusMsg = "";
        }
        if ((i2 & 16) != 0) {
            z2 = false;
        }
        Intrinsics.checkNotNullParameter(linkMonitorData, "linkMonitorData");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        LJIJJLI(c0ckt, linkMonitorData, extra, LJIIZILJ(), i3, statusMsg, z2, null, 64);
    }

    public final void LJJ(LinkMonitorData linkMonitorData, LiveTracingMonitor.EventModule eventModule, long j, Throwable th, JSONObject extra, boolean z) {
        Intrinsics.checkNotNullParameter(linkMonitorData, "linkMonitorData");
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
        Intrinsics.checkNotNullParameter(extra, "extra");
        BaseMonitor.LJIILIIL(extra, "duration", j);
        Pair pairLJJII = LJJII(th, extra);
        LJIJJLI(this, linkMonitorData, extra, eventModule, ((Number) pairLJJII.getFirst()).intValue(), (String) pairLJJII.getSecond(), z, null, 64);
    }

    public static void LJJIFFI(LinkMonitorData linkMonitorData, LiveTracingMonitor.EventModule eventModule, long j, String logId, JSONObject extra, int i) {
        JSONObject metrics;
        LiveTracingMonitor.EventModule eventModule2 = eventModule;
        C0CKT c0ckt = LIZ;
        if ((i & 2) != 0) {
            eventModule2 = LJIIZILJ();
        }
        if ((i & 32) != 0) {
            metrics = new JSONObject();
        } else {
            metrics = null;
        }
        Intrinsics.checkNotNullParameter(linkMonitorData, "linkMonitorData");
        Intrinsics.checkNotNullParameter(eventModule2, "eventModule");
        Intrinsics.checkNotNullParameter(logId, "logId");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        BaseMonitor.LJIILIIL(extra, "duration", j);
        BaseMonitor.LJIILJJIL(extra, "log_id", logId);
        LJIJJLI(c0ckt, linkMonitorData, extra, eventModule2, 0, null, false, metrics, 24);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIJJLI(X.C0CKT r11, com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData r12, org.json.JSONObject r13, com.bytedance.android.live.core.monitor.LiveTracingMonitor.EventModule r14, int r15, java.lang.String r16, boolean r17, org.json.JSONObject r18, int r19) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0CKT.LJIJJLI(X.0CKT, com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData, org.json.JSONObject, com.bytedance.android.live.core.monitor.LiveTracingMonitor$EventModule, int, java.lang.String, boolean, org.json.JSONObject, int):void");
    }
}
