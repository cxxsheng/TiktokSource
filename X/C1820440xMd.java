package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.bytedance.android.xr.utils.SystemInteractManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.Iterator;
import kotlin.Lazy;

/* renamed from: X.0xMd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1820440xMd extends BroadcastReceiver {
    public static final int LIZIZ;
    public static final int LIZJ;
    public boolean LIZ = true;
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

    static {
        new Object() { // from class: X.0xKp
        };
        LIZIZ = -1;
        LIZJ = 1;
    }

    public static void LIZIZ(boolean z) {
        Lazy<SystemInteractManager> lazy = SystemInteractManager.LJIIIIZZ;
        Iterator<InterfaceC1819680xLP> it = C1812620xA1.LIZ().LJII.iterator();
        while (it.hasNext()) {
            InterfaceC1819680xLP next = it.next();
            next.LIZ();
            Lazy<SystemInteractManager> lazy2 = SystemInteractManager.LJIIIIZZ;
            next.LIZIZ(C1812620xA1.LIZ().LIZLLL());
        }
    }

    public final void LIZ(Intent intent) {
        String action;
        String action2;
        String str;
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceive broadcast receiver, action=");
        if (intent != null) {
            action = intent.getAction();
        } else {
            action = null;
        }
        sb.append(action);
        sb.append(", ");
        StringBuilderCache.release(sb);
        if (intent == null || (action2 = intent.getAction()) == null) {
            return;
        }
        switch (action2.hashCode()) {
            case -1692127708:
                if (!action2.equals("android.media.ACTION_SCO_AUDIO_STATE_UPDATED") || intent.getIntExtra("android.media.extra.SCO_AUDIO_STATE", LIZIZ) != 1) {
                    return;
                }
                Lazy<SystemInteractManager> lazy = SystemInteractManager.LJIIIIZZ;
                Iterator<InterfaceC1819680xLP> it = C1812620xA1.LIZ().LJII.iterator();
                while (it.hasNext()) {
                    InterfaceC1819680xLP next = it.next();
                    if (next instanceof C1819660xLN) {
                        next.getClass();
                    }
                }
                return;
            case -1676458352:
                if (!action2.equals("android.intent.action.HEADSET_PLUG")) {
                    return;
                }
                int i = LIZIZ;
                int intExtra = intent.getIntExtra("state", i);
                intent.getStringExtra("name");
                intent.getIntExtra("microphone", i);
                if (intExtra != LIZJ && this.LIZ) {
                    return;
                }
                Lazy<SystemInteractManager> lazy2 = SystemInteractManager.LJIIIIZZ;
                Iterator<InterfaceC1819680xLP> it2 = C1812620xA1.LIZ().LJII.iterator();
                while (it2.hasNext()) {
                    InterfaceC1819680xLP next2 = it2.next();
                    next2.LIZJ();
                    Lazy<SystemInteractManager> lazy3 = SystemInteractManager.LJIIIIZZ;
                    next2.LIZIZ(C1812620xA1.LIZ().LIZLLL());
                }
                if (!this.LIZ) {
                    return;
                }
                this.LIZ = false;
                return;
            case -1530327060:
                if (!action2.equals("android.bluetooth.adapter.action.STATE_CHANGED")) {
                    return;
                }
                intent.getIntExtra("android.bluetooth.adapter.extra.STATE", LIZIZ);
                return;
            case -1435586571:
                if (!action2.equals("android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED")) {
                    return;
                }
                int i2 = LIZIZ;
                intent.getIntExtra("android.bluetooth.profile.extra.STATE", i2);
                intent.getIntExtra("android.bluetooth.profile.extra.PREVIOUS_STATE", i2);
                intent.getStringExtra("android.bluetooth.device.extra.DEVICE");
                return;
            case -301431627:
                str = "android.bluetooth.device.action.ACL_CONNECTED";
                break;
            case 545516589:
                if (!action2.equals("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED")) {
                    return;
                }
                int i3 = LIZIZ;
                int intExtra2 = intent.getIntExtra("android.bluetooth.profile.extra.STATE", i3);
                intent.getIntExtra("android.bluetooth.profile.extra.PREVIOUS_STATE", i3);
                intent.getStringExtra("android.bluetooth.device.extra.DEVICE");
                if (intExtra2 != 0) {
                    if (intExtra2 != 2) {
                        return;
                    }
                    LIZIZ(true);
                    return;
                }
                LIZIZ(false);
                return;
            case 1821585647:
                str = "android.bluetooth.device.action.ACL_DISCONNECTED";
                break;
            default:
                return;
        }
        action2.equals(str);
    }
}
