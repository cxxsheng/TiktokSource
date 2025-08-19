package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11cz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19584211cz extends BroadcastReceiver {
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
        String stringExtra;
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        String stringExtra2 = null;
        if (intent != null) {
            action = intent.getAction();
            stringExtra = intent.getStringExtra("key_with_game_id");
            stringExtra2 = intent.getStringExtra("key_with_type");
        } else {
            action = null;
            stringExtra = null;
        }
        if (!Intrinsics.areEqual(action, "com.bytedance.android.gamecp.OrderDownloadAlarmReceiver")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("action not match :");
            sb.append(action);
            sb.append(", return");
            C11LO.LIZ("OrderTrigger", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("AlarmReceiver :action:");
        sb2.append(action);
        sb2.append(",key:");
        sb2.append(stringExtra);
        sb2.append(", type:");
        sb2.append(stringExtra2);
        C11LO.LIZ("OrderTrigger", StringBuilderCache.release(sb2));
        C19584311d0.a.LIZ(stringExtra, stringExtra2);
    }
}
