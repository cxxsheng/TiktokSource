package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.0XcT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C856740XcT {
    public static final IntentFilter LIZ;
    public static final C856730XcS LIZIZ;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0XcS] */
    static {
        IntentFilter intentFilter = new IntentFilter();
        LIZ = intentFilter;
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        LIZIZ = new BroadcastReceiver() { // from class: X.0XcS
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:18:0x003e  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static void LIZ(android.content.Intent r2) {
                /*
                    com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet.dealWithVolumeChangedActionReceive(r2)
                    com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet.dealWithLocationEnableChanged(r2)
                    com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
                    boolean r0 = r0.isAppBackground()
                    if (r0 != 0) goto L3b
                    if (r2 == 0) goto L3e
                    java.util.List<java.lang.String> r1 = com.ss.android.ugc.aweme.lancet.JatoBoostLancet.ignoreActionList
                    java.lang.String r0 = r2.getAction()
                    boolean r0 = r1.contains(r0)
                    if (r0 != 0) goto L27
                    java.lang.String r0 = "onBroadcastReceiverReceive"
                    boolean r0 = com.ss.android.ugc.aweme.lancet.JatoBoostLancet.isEnable(r0)
                    if (r0 == 0) goto L27
                    com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper.onReceiverReceive()
                L27:
                    java.lang.String r2 = r2.getAction()
                    if (r2 == 0) goto L3e
                L2d:
                    java.lang.String r0 = "android.intent.action.SCREEN_ON"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
                    if (r0 == 0) goto L41
                    X.0XcQ r0 = X.C856710XcQ.LIZIZ
                    r0.onScreenOn()
                    return
                L3b:
                    if (r2 == 0) goto L3e
                    goto L27
                L3e:
                    java.lang.String r2 = ""
                    goto L2d
                L41:
                    java.lang.String r0 = "android.intent.action.SCREEN_OFF"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
                    if (r0 == 0) goto L4f
                    X.0XcQ r0 = X.C856710XcQ.LIZIZ
                    r0.onScreenOff()
                    return
                L4f:
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "action: "
                    r1.append(r0)
                    r1.append(r2)
                    java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    r0 = 0
                    java.lang.Object[] r1 = new java.lang.Object[r0]
                    java.lang.String r0 = "ScreenStatusController"
                    com.bytedance.qss.logger.LLog.LIZ(r0, r2, r1)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C856730XcS.LIZ(android.content.Intent):void");
            }
        };
    }
}
