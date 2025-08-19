package com.alipay.sdk.m.i0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.ArrayList;

/* loaded from: classes41.dex */
public final class e extends BroadcastReceiver {
    public AsyncContext _async_context;

    public final void com_alipay_sdk_m_i0_e__onReceive$___twin___(Context context, Intent intent) {
        a aVar;
        if (context == null || intent == null) {
            return;
        }
        int intExtra = intent.getIntExtra("openIdNotifyFlag", 0);
        f.a("shouldUpdateId, notifyFlag : ".concat(String.valueOf(intExtra)));
        if (intExtra == 1) {
            if (!TextUtils.equals(intent.getStringExtra("openIdPackage"), context.getPackageName())) {
                return;
            }
        } else if (intExtra == 2) {
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("openIdPackageList");
            if (stringArrayListExtra == null || !stringArrayListExtra.contains(context.getPackageName())) {
                return;
            }
        } else if (intExtra != 0) {
            return;
        }
        String stringExtra = intent.getStringExtra("openIdType");
        f fVarA = f.a();
        if ("oaid".equals(stringExtra)) {
            aVar = fVarA.b;
        } else if ("vaid".equals(stringExtra)) {
            aVar = fVarA.d;
        } else if ("aaid".equals(stringExtra)) {
            aVar = fVarA.c;
        } else if (!"udid".equals(stringExtra)) {
            return;
        } else {
            aVar = fVarA.a;
        }
        if (aVar != null) {
            aVar.b();
        }
    }

    public final void com_alipay_sdk_m_i0_e_fork_by_transmit_onReceive(Context context, Intent intent) {
        com_alipay_sdk_m_i0_e_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            com_alipay_sdk_m_i0_e_fork_by_transmit_onReceive(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public static void com_alipay_sdk_m_i0_e_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(e eVar, Context context, Intent intent) {
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        com_alipay_sdk_m_i0_e_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(eVar, context, intent);
    }

    public static void com_alipay_sdk_m_i0_e_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(e eVar, Context context, Intent intent) {
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        eVar.com_alipay_sdk_m_i0_e__onReceive$___twin___(context, intent);
    }
}
