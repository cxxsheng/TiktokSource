package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.0GzP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C437800GzP extends BroadcastReceiver {
    public static final C437800GzP LIZ = new C437800GzP();
    public static int LIZIZ;
    public static boolean LIZJ;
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

    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.content.Intent r4) {
        /*
            com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet.dealWithVolumeChangedActionReceive(r4)
            com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet.dealWithLocationEnableChanged(r4)
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            boolean r0 = r0.isAppBackground()
            if (r0 != 0) goto L27
            if (r4 == 0) goto L61
            java.util.List<java.lang.String> r1 = com.ss.android.ugc.aweme.lancet.JatoBoostLancet.ignoreActionList
            java.lang.String r0 = r4.getAction()
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L27
            java.lang.String r0 = "onBroadcastReceiverReceive"
            boolean r0 = com.ss.android.ugc.aweme.lancet.JatoBoostLancet.isEnable(r0)
            if (r0 == 0) goto L27
            com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper.onReceiverReceive()
        L27:
            r3 = -1
            if (r4 == 0) goto L61
            java.lang.String r0 = "level"
            int r2 = r4.getIntExtra(r0, r3)
            java.lang.String r0 = "scale"
            int r1 = r4.getIntExtra(r0, r3)
            if (r2 < 0) goto L40
            if (r1 <= 0) goto L40
            int r0 = r2 * 100
            int r0 = r0 / r1
            X.C437800GzP.LIZIZ = r0
        L40:
            if (r4 == 0) goto L61
            java.lang.String r0 = "status"
            int r0 = r4.getIntExtra(r0, r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            if (r2 == 0) goto L61
            int r1 = r2.intValue()
            r0 = 2
            if (r1 == r0) goto L5d
            int r1 = r2.intValue()
            r0 = 5
            if (r1 != r0) goto L61
        L5d:
            r0 = 1
        L5e:
            X.C437800GzP.LIZJ = r0
            return
        L61:
            r0 = 0
            goto L5e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C437800GzP.LIZ(android.content.Intent):void");
    }
}
