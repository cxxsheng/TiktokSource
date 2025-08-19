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

/* renamed from: X.0GzU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C437850GzU {
    public final Context LIZ;
    public Function1<? super C442020HEv, Unit> LIZIZ;
    public final C437610Gz6 LIZJ;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Gz6] */
    public C437850GzU(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZJ = new BroadcastReceiver() { // from class: X.0Gz6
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

    /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0038 A[PHI: r4
      0x0038: PHI (r4v1 int) = (r4v0 int), (r4v5 int) binds: [B:3:0x0002, B:8:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003c A[PHI: r3 r4
      0x003c: PHI (r3v1 int) = (r3v0 int), (r3v3 int) binds: [B:18:0x0039, B:11:0x0022] A[DONT_GENERATE, DONT_INLINE]
      0x003c: PHI (r4v2 int) = (r4v1 int), (r4v4 int) binds: [B:18:0x0039, B:11:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.content.Intent r6) {
        /*
            r5 = this;
            r4 = 100
            if (r6 == 0) goto L38
            android.os.Bundle r1 = r6.getExtras()
            if (r1 == 0) goto L11
            java.lang.String r0 = "scale"
            int r4 = r1.getInt(r0, r4)
        L11:
            android.os.Bundle r2 = r6.getExtras()
            if (r2 == 0) goto L38
            java.lang.String r1 = "level"
            r0 = 0
            int r3 = r2.getInt(r1, r0)
        L1e:
            android.os.Bundle r1 = r6.getExtras()
            if (r1 == 0) goto L3c
            java.lang.String r0 = "status"
            int r2 = r1.getInt(r0)
        L2b:
            kotlin.jvm.functions.Function1<? super X.0HEv, kotlin.Unit> r1 = r5.LIZIZ
            if (r1 == 0) goto L37
            X.0HEv r0 = new X.0HEv
            r0.<init>(r4, r3, r2)
            r1.invoke(r0)
        L37:
            return
        L38:
            r3 = r4
            if (r6 == 0) goto L3c
            goto L1e
        L3c:
            r2 = 1
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C437850GzU.LIZ(android.content.Intent):void");
    }
}
