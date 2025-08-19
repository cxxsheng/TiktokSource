package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GzV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C437860GzV {
    public final Context LIZ;
    public Function1<? super C442010HEu, Unit> LIZIZ;
    public final C437600Gz5 LIZJ;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Gz5] */
    public C437860GzV(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZJ = new BroadcastReceiver() { // from class: X.0Gz5
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                    LocationManagerLancet.dealWithLocationEnableChanged(intent);
                    if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                        PlayerJatoHelper.onReceiverReceive();
                    }
                    this.LIZ.LIZ(intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003a A[PHI: r4
      0x003a: PHI (r4v1 int) = (r4v0 int), (r4v5 int) binds: [B:17:0x0037, B:7:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003e A[PHI: r3 r4
      0x003e: PHI (r3v1 int) = (r3v0 int), (r3v3 int) binds: [B:20:0x003b, B:10:0x001f] A[DONT_GENERATE, DONT_INLINE]
      0x003e: PHI (r4v2 int) = (r4v1 int), (r4v4 int) binds: [B:20:0x003b, B:10:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.content.Intent r6) {
        /*
            r5 = this;
            if (r6 == 0) goto L35
            android.os.Bundle r1 = r6.getExtras()
            if (r1 == 0) goto L35
            java.lang.String r0 = "scale"
            int r4 = r1.getInt(r0)
        Lf:
            android.os.Bundle r1 = r6.getExtras()
            if (r1 == 0) goto L3a
            java.lang.String r0 = "level"
            int r3 = r1.getInt(r0)
        L1b:
            android.os.Bundle r1 = r6.getExtras()
            if (r1 == 0) goto L3e
            java.lang.String r0 = "status"
            int r2 = r1.getInt(r0)
        L28:
            kotlin.jvm.functions.Function1<? super X.0HEu, kotlin.Unit> r1 = r5.LIZIZ
            if (r1 == 0) goto L34
            X.0HEu r0 = new X.0HEu
            r0.<init>(r4, r3, r2)
            r1.invoke(r0)
        L34:
            return
        L35:
            r4 = 100
            if (r6 == 0) goto L3a
            goto Lf
        L3a:
            r3 = r4
            if (r6 == 0) goto L3e
            goto L1b
        L3e:
            r2 = 1
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C437860GzV.LIZ(android.content.Intent):void");
    }
}
