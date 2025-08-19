package com.bytedance.android.livesdk.headset;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdkapi.service.HeadsetType;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.jvm.internal.ALambdaS547S0200000_22;

/* loaded from: classes16.dex */
public final class HeadsetServiceImpl$headsetBroadcastReceiver$2$1 extends BroadcastReceiver {
    public final IntentFilter LIZ;
    public final /* synthetic */ HeadsetServiceImpl LIZIZ;
    public AsyncContext _async_context;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZ(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public HeadsetServiceImpl$headsetBroadcastReceiver$2$1(HeadsetServiceImpl headsetServiceImpl) {
        this.LIZIZ = headsetServiceImpl;
        IntentFilter intentFilter = new IntentFilter();
        this.LIZ = intentFilter;
        intentFilter.addAction("android.intent.action.HEADSET_PLUG");
        intentFilter.addAction("android.media.AUDIO_BECOMING_NOISY");
        intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
    }

    public final void LIZ(Context context, Intent intent) {
        HeadsetType headsetType;
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        if (context != null && intent != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onReceive, intent is ");
            sb.append(intent.getAction());
            ALogger.i("HeadsetServiceImpl", StringBuilderCache.release(sb));
            HeadsetType headsetType2 = this.LIZIZ.currentType;
            String action = intent.getAction();
            if (action != null) {
                int iHashCode = action.hashCode();
                if (iHashCode != -1676458352) {
                    if (iHashCode != -549244379) {
                        if (iHashCode == 545516589 && action.equals("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED")) {
                            int intExtra = intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1);
                            if (intExtra != 0) {
                                if (intExtra == 2) {
                                    this.LIZIZ.currentType = HeadsetType.BluetoothSco;
                                }
                            } else {
                                this.LIZIZ.currentType = HeadsetType.UnKnow;
                            }
                        }
                    } else if (action.equals("android.media.AUDIO_BECOMING_NOISY")) {
                        this.LIZIZ.currentType = HeadsetType.UnKnow;
                    }
                } else if (action.equals("android.intent.action.HEADSET_PLUG")) {
                    HeadsetServiceImpl headsetServiceImpl = this.LIZIZ;
                    if (intent.getIntExtra("state", 0) == 1) {
                        if (intent.getIntExtra("microphone", 0) == 1) {
                            headsetType = HeadsetType.WiredHeadPhones;
                        } else {
                            headsetType = HeadsetType.WiredHeadSet;
                        }
                    } else {
                        headsetType = HeadsetType.UnKnow;
                    }
                    headsetServiceImpl.currentType = headsetType;
                }
            }
            if (headsetType2 != this.LIZIZ.currentType) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("get headset type use receiver: ");
                sb2.append(this.LIZIZ.currentType.getTypeValue());
                ALogger.i("HeadsetServiceImpl", StringBuilderCache.release(sb2));
                UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS547S0200000_22(this.LIZIZ, headsetType2, 97));
                this.LIZIZ.updateFeatureValue();
            }
        }
    }
}
