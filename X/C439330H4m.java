package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.receiver.headset.HeadSetType;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0H4m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C439330H4m extends BroadcastReceiver {
    public static final /* synthetic */ int LIZIZ = 0;
    public final Map<String, InterfaceC439340H4n> LIZ = new LinkedHashMap();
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

    public final void LIZIZ(boolean z) {
        synchronized (this.LIZ) {
            Iterator it = ((LinkedHashMap) this.LIZ).entrySet().iterator();
            while (it.hasNext()) {
                ((InterfaceC439340H4n) ((Map.Entry) it.next()).getValue()).LIZ(z, HeadSetType.BLUETOOTH);
            }
        }
    }

    public final void LIZ(Intent intent) {
        String action;
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceive broadcast receiver, action=");
        String action2 = null;
        if (intent != null) {
            action2 = intent.getAction();
        }
        sb.append(action2);
        bulletLogger.onLog(StringBuilderCache.release(sb), LogLevel.I);
        if (intent != null && (action = intent.getAction()) != null) {
            int iHashCode = action.hashCode();
            boolean z = false;
            if (iHashCode != -1676458352) {
                if (iHashCode == 545516589 && action.equals("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED")) {
                    int intExtra = intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1);
                    String stringExtra = intent.getStringExtra("android.bluetooth.device.extra.DEVICE");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("action = ACTION_CONNECTION_STATE_CHANGED, state=");
                    sb2.append(intExtra);
                    sb2.append(", device=");
                    sb2.append(stringExtra);
                    bulletLogger.onLog(StringBuilderCache.release(sb2), LogLevel.I);
                    if (intExtra != 0) {
                        if (intExtra == 2) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("BT headset connection state change, device=");
                            sb3.append(stringExtra);
                            sb3.append(", connected");
                            bulletLogger.onLog(StringBuilderCache.release(sb3), LogLevel.I);
                            LIZIZ(true);
                            return;
                        }
                        return;
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("BT headset connection state change, device=");
                    sb4.append(stringExtra);
                    sb4.append(", disconnected");
                    bulletLogger.onLog(StringBuilderCache.release(sb4), LogLevel.I);
                    LIZIZ(false);
                    return;
                }
                return;
            }
            if (!action.equals("android.intent.action.HEADSET_PLUG")) {
                return;
            }
            int intExtra2 = intent.getIntExtra("state", -1);
            String stringExtra2 = intent.getStringExtra("name");
            int intExtra3 = intent.getIntExtra("microphone", -1);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("action = ACTION_HEADSET_PLUG, state=");
            sb5.append(intExtra2);
            sb5.append(", device=");
            sb5.append(stringExtra2);
            sb5.append(", hasMicrophone=");
            sb5.append(intExtra3);
            bulletLogger.onLog(StringBuilderCache.release(sb5), LogLevel.I);
            if (intExtra2 == 1) {
                z = true;
            }
            synchronized (this.LIZ) {
                Iterator it = ((LinkedHashMap) this.LIZ).entrySet().iterator();
                while (it.hasNext()) {
                    ((InterfaceC439340H4n) ((Map.Entry) it.next()).getValue()).LIZ(z, HeadSetType.WIRED);
                }
            }
        }
    }
}
