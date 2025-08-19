package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.im.core.model.TraceStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMCloseFriendTopOnlineRefreshSetting;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.0yIi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1856450yIi implements InterfaceC20352914dg {
    public static final C1856450yIi a = new C1856450yIi();
    public static long b;

    @Override // X.InterfaceC20352914dg
    public void onLogConnectEvent(String str) {
        C1856470yIk.onLogConnectEvent(this, str);
    }

    @Override // X.InterfaceC20352914dg
    public final void LJIIJJI(C1354600lFH stateInfo) {
        Intrinsics.checkNotNullParameter(stateInfo, "stateInfo");
    }

    @Override // X.InterfaceC20352914dg
    public final void LJ(WsChannelMsg channelMsg, TraceStruct traceStruct) {
        Intrinsics.checkNotNullParameter(channelMsg, "channelMsg");
        Intrinsics.checkNotNullParameter(traceStruct, "traceStruct");
        if (channelMsg.getService() == 20364 && channelMsg.getMethod() == 1) {
            if (!C568800MCl.LJ()) {
                IMLog.e("IMCloseFriendWsBridge", "onReceivedMsg but not login");
                return;
            }
            try {
                byte[] payload = channelMsg.getPayload();
                Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
                C024Z c024z = (C024Z) GsonUtil.LJ(C024Z.class, new String(payload, Charsets.UTF_8));
                if (c024z != null) {
                    IMLog.i("IMCloseFriendWsBridge", "onReceivedMsg:  " + c024z.LIZIZ());
                    if (c024z.LIZIZ() == 1) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("close friend receive message, try refresh setting ");
                        sb.append(((Number) IMCloseFriendTopOnlineRefreshSetting.LIZ.getValue()).intValue());
                        IMLog.i("IMCloseFriendWsBridge", StringBuilderCache.release(sb));
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (jCurrentTimeMillis - b >= ((Number) r2.getValue()).intValue()) {
                            b = jCurrentTimeMillis;
                            IMLog.i("IMCloseFriendWsBridge", "close friend do fresh, post event");
                            EventBusWrapper.post(new Object() { // from class: X.0yAG
                            });
                            return;
                        }
                        return;
                    }
                    IMLog.e("IMCloseFriendWsBridge", "Unknown action: " + c024z.LIZIZ());
                    return;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.rel.clo26.imc33", "orec3ms", "java/lang/Throwable", ProfileManager.VERSION);
                IMLog.e("IMCloseFriendWsBridge", th);
            }
            IMLog.e("IMCloseFriendWsBridge", "onReceivedMsg payload null");
        }
    }
}
