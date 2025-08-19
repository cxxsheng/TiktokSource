package X;

import android.content.Context;
import android.content.IntentFilter;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.deepfeed.utlis.VolumeBroadcastReceiver;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS894S0100000_10;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GzJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C437740GzJ {
    public static boolean LIZIZ = true;
    public static VolumeBroadcastReceiver LIZJ;
    public final C437730GzI LIZ;

    public final void LIZIZ() {
        VolumeBroadcastReceiver volumeBroadcastReceiver = LIZJ;
        if (volumeBroadcastReceiver != null) {
            C437730GzI listener = this.LIZ;
            Intrinsics.checkNotNullParameter(listener, "listener");
            volumeBroadcastReceiver.LIZIZ(new ALambdaS894S0100000_10(listener, 9));
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0GzI] */
    public C437740GzJ(final Function1<? super Integer, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = new InterfaceC437720GzH() { // from class: X.0GzI
            @Override // X.InterfaceC437720GzH
            public final void LIZ(int i) {
                callback.invoke(Integer.valueOf(i));
            }
        };
    }

    public final void LIZ(Context context) {
        Context applicationContext;
        Context applicationContext2;
        if (LIZJ == null) {
            if (context != null) {
                applicationContext = context.getApplicationContext();
            } else {
                applicationContext = null;
            }
            VolumeBroadcastReceiver volumeBroadcastReceiver = new VolumeBroadcastReceiver(applicationContext);
            if (context != null && (applicationContext2 = context.getApplicationContext()) != null) {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(applicationContext2, volumeBroadcastReceiver, intentFilter);
            }
            LIZJ = volumeBroadcastReceiver;
        }
        VolumeBroadcastReceiver volumeBroadcastReceiver2 = LIZJ;
        if (volumeBroadcastReceiver2 != null) {
            C437730GzI listener = this.LIZ;
            Intrinsics.checkNotNullParameter(listener, "listener");
            volumeBroadcastReceiver2.LIZIZ(new ALambdaS894S0100000_10(listener, 8));
            volumeBroadcastReceiver2.LIZ.add(new WeakReference<>(listener));
        }
    }
}
