package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.0Xcd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C856840Xcd {
    public static final IntentFilter LIZ;
    public static final C856820Xcb LIZIZ;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Xcb] */
    static {
        IntentFilter intentFilter = new IntentFilter();
        LIZ = intentFilter;
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        LIZIZ = new BroadcastReceiver() { // from class: X.0Xcb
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

            /* JADX WARN: Removed duplicated region for block: B:22:0x004c  */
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
                    if (r0 != 0) goto L49
                    if (r2 == 0) goto L4c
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
                    if (r2 == 0) goto L4c
                L2d:
                    int r1 = r2.hashCode()
                    r0 = -2128145023(0xffffffff81271581, float:-3.0688484E-38)
                    if (r1 == r0) goto L4f
                    r0 = -1454123155(0xffffffffa953d76d, float:-4.7038264E-14)
                    if (r1 != r0) goto L5d
                    java.lang.String r0 = "android.intent.action.SCREEN_ON"
                    boolean r0 = r2.equals(r0)
                    if (r0 == 0) goto L5d
                    X.0Xcc r0 = X.C856830Xcc.LIZIZ
                    r0.onScreenOn()
                    return
                L49:
                    if (r2 == 0) goto L4c
                    goto L27
                L4c:
                    java.lang.String r2 = ""
                    goto L2d
                L4f:
                    java.lang.String r0 = "android.intent.action.SCREEN_OFF"
                    boolean r0 = r2.equals(r0)
                    if (r0 == 0) goto L5d
                    X.0Xcc r0 = X.C856830Xcc.LIZIZ
                    r0.onScreenOff()
                    return
                L5d:
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "action: "
                    r1.append(r0)
                    r1.append(r2)
                    java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    r0 = 0
                    java.lang.Object[] r1 = new java.lang.Object[r0]
                    java.lang.String r0 = "ScreenStatusController"
                    com.bytedance.oscar.logger.LLog.LIZIZ(r0, r2, r1)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C856820Xcb.LIZ(android.content.Intent):void");
            }
        };
    }
}
