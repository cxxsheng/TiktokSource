package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeBatteryView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.jvm.internal.ALambdaS853S0100000_22;

/* renamed from: X.0Zdb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C908400Zdb extends LiveRecyclableWidget {
    public TextView a;
    public LandscapeBatteryView b;
    public int c = -1;
    public int d = -1;
    public int e = -1;
    public final C908390Zda f = new BroadcastReceiver() { // from class: X.0Zda
        public AsyncContext _async_context;

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
                this.LIZ.Ig(intent);
                C908400Zdb c908400Zdb = this.LIZ;
                c908400Zdb.getClass();
                UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS853S0100000_22(c908400Zdb, 368));
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }
    };

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4390;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        ALogger.i("LandscapeBattery", "onUnload");
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(this.context, this.f);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.w.lan.lan27", "ounl", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("LandscapeBattery", e.toString());
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        ALogger.i("LandscapeBattery", "onInit");
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._1r4_res_0x7f0ab499);
        this.b = (LandscapeBatteryView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.bq5);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        ALogger.i("LandscapeBattery", "onLoad");
        Ig(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.context, this.f, new IntentFilter("android.intent.action.BATTERY_CHANGED")));
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS853S0100000_22(this, 368));
    }

    public final void Ig(Intent intent) {
        int i;
        int i2;
        int i3;
        Bundle extras;
        Bundle extras2;
        Bundle extras3;
        if (intent != null && (extras3 = intent.getExtras()) != null) {
            i = extras3.getInt("scale");
        } else {
            i = 100;
        }
        this.c = i;
        if (intent != null && (extras2 = intent.getExtras()) != null) {
            i2 = extras2.getInt("level");
        } else {
            i2 = this.c;
        }
        this.d = i2;
        if (intent != null && (extras = intent.getExtras()) != null) {
            i3 = extras.getInt("status");
        } else {
            i3 = 1;
        }
        this.e = i3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive data = ");
        sb.append(this.c);
        sb.append("  current = ");
        sb.append(this.d);
        sb.append("   status = ");
        sb.append(this.e);
        ALogger.i("LandscapeBattery", StringBuilderCache.release(sb));
    }
}
