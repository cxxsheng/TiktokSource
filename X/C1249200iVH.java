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
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iVH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249200iVH {
    public static boolean LIZ;
    public static Integer LIZIZ;
    public static String LIZJ;
    public static String LIZLLL;
    public static String LJ;
    public static Integer LJFF;
    public static Integer LJI;
    public static final C438460H1d LJII = new BroadcastReceiver() { // from class: X.0H1d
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

        public static void LIZ(Intent intent) {
            String action;
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            if (!AppMonitor.INSTANCE.isAppBackground()) {
                if (intent != null) {
                    if (!JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                        PlayerJatoHelper.onReceiverReceive();
                    }
                    action = intent.getAction();
                }
                action = null;
            } else if (intent != null) {
                action = intent.getAction();
            } else {
                action = null;
            }
            if (Intrinsics.areEqual(action, "android.net.wifi.RSSI_CHANGED")) {
                boolean z = C1249200iVH.LIZ;
                Integer numValueOf = Integer.valueOf(intent.getIntExtra("newRssi", -127));
                if (C1249200iVH.LIZ) {
                    C1249200iVH.LIZIZ = numValueOf;
                }
            }
        }
    };
}
