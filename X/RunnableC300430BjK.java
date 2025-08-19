package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0BjK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class RunnableC300430BjK implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ InterfaceC300450BjM a;

    public RunnableC300430BjK(InterfaceC300450BjM interfaceC300450BjM) {
        this.a = interfaceC300450BjM;
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [X.0BjJ] */
    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        Long lValueOf;
        IRoom value;
        boolean zLJIIL = C0C7H.LJIIJ().LJIIL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("leaveMultiLinkRoom, isGuest: ");
        sb.append(zLJIIL);
        sb.append(", rtcRoomId: ");
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            lValueOf = Long.valueOf(value.getRoomId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        ALogger.i("AdventureLinkService", StringBuilderCache.release(sb));
        if (zLJIIL) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("adventure_call_user_type", C300470BjO.LIZ);
            C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiRevenue, MultiTraceData$TraceEvent.AdventureCall, "adventure_call_leave_multi_link", 0, null, jSONObject, 88);
            String str = String.format("leaveMultiLink, extra: %s", Arrays.copyOf(new Object[]{jSONObject}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            ALogger.d("AdventureFullLinkMonitor", str);
            C644470P9m c644470P9m = C644470P9m.LIZ;
            final InterfaceC300450BjM interfaceC300450BjM = this.a;
            C644470P9m.LJIIIIZZ = new InterfaceC1698806eF() { // from class: X.0BjJ
                @Override // X.InterfaceC1698806eF
                public final void onChanged(Object obj) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("leaveMultiLinkRoom, linkPlayerState onChanged: ");
                    sb2.append(obj);
                    ALogger.i("AdventureLinkService", StringBuilderCache.release(sb2));
                    if (!C0C7H.LJIIJ().LJIIL()) {
                        ALogger.i("AdventureLinkService", "leaveMultiLinkRoom success");
                        final InterfaceC300450BjM interfaceC300450BjM2 = interfaceC300450BjM;
                        MainThreadPostUtils.LIZJ(new Runnable() { // from class: X.0BjL
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws JSONException {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("adventure_call_user_type", C300470BjO.LIZ);
                                C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiRevenue, MultiTraceData$TraceEvent.AdventureCall, "adventure_call_leave_multi_link_result", 0, null, jSONObject2, 88);
                                String str2 = String.format("leaveMultiLinkSuccess, extra: %s", Arrays.copyOf(new Object[]{jSONObject2}, 1));
                                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                                ALogger.d("AdventureFullLinkMonitor", str2);
                                InterfaceC300450BjM interfaceC300450BjM3 = interfaceC300450BjM2;
                                if (interfaceC300450BjM3 != null) {
                                    interfaceC300450BjM3.LIZ();
                                }
                            }
                        }, ((Number) C0Q6W.k3.getValue(null, C0Q6W.LIZ[449])).longValue());
                        C0C7H.LJIIJ().LJIIIZ(C644470P9m.LJIIIIZZ);
                        C644470P9m.LJIIIIZZ = null;
                    }
                }
            };
            C0C7H.LJIIJ().LJI(C644470P9m.LJIIIIZZ);
            int linkMode = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode();
            if (C270180Abd.LIZ(linkMode, 32)) {
                InterfaceC309940Byf.o2.getClass();
                InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
                if (interfaceC309940ByfLIZ != null) {
                    interfaceC309940ByfLIZ.S7(204, false, false, null);
                    return;
                }
                return;
            }
            if (!C270180Abd.LIZ(linkMode, 8)) {
                return;
            }
            IVoiceChatGuestService.Companion.getClass();
            IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
            if (iVoiceChatGuestServiceLIZ == null) {
                return;
            }
            iVoiceChatGuestServiceLIZ.disconnect(204, false, false, false, null);
            return;
        }
        InterfaceC300450BjM interfaceC300450BjM2 = this.a;
        if (interfaceC300450BjM2 == null) {
            return;
        }
        interfaceC300450BjM2.LIZ();
    }
}
