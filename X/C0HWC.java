package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.alliance.base.component.BaseProvider;
import com.bytedance.alliance.bean.PassData;
import com.bytedance.alliance.bean.WakeUpLog;
import com.bytedance.alliance.bean.WakeupComponentType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import org.json.JSONObject;

/* renamed from: X.0HWC, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0HWC extends BroadcastReceiver {
    public long LIZ = -1;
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

    public final void LIZ(Context context, Intent intent) {
        Bundle extras;
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        C0HTH.LIZ("BDAlliance", "BaseReceiver#onReceive");
        C0HWX c0hwx = C443700HLh.LIZ;
        c0hwx.LJIILL(context);
        this.LIZ = ToolUtils.LJFF();
        boolean andSetFirstProcess = BaseProvider.getAndSetFirstProcess();
        if (intent != null && (extras = intent.getExtras()) != null) {
            String string = extras.getString("md5");
            if (string != null && string.equals(DigestUtils.md5Hex("com.bytedance.push.alliance"))) {
                try {
                    String string2 = extras.getString("awareness_capability_type", null);
                    if (!TextUtils.isEmpty(string2)) {
                        int i = extras.getInt("context_barrier_current_state", 2);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("capabilityType:");
                        sb.append(string2);
                        sb.append(" barrierCurrentState:");
                        sb.append(i);
                        C0HTH.LIZ("BDAlliance", StringBuilderCache.release(sb));
                        if (i != 1) {
                            C0HTH.LJ("BDAlliance", "cur barrierCurrentState is not true,do nothing");
                            return;
                        }
                        String string3 = extras.getString("awareness_type");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("awarenessWakeupType:");
                        sb2.append(string3);
                        C0HTH.LIZ("BDAlliance", StringBuilderCache.release(sb2));
                        if (TextUtils.equals(string3, "pre_load")) {
                            ((C0HYF) c0hwx.LIZJ()).LIZIZ();
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.all.ba.com3.BaseReceiver", "com_bytedance_alliance_base_component_BaseReceiver__onReceive$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                    C0HTH.LIZJ("BDAlliance", "error when detect barrier state ", th);
                }
                PassData passData = new PassData(extras);
                WakeUpLog wakeUpLog = new WakeUpLog();
                wakeUpLog.b = passData.i;
                wakeUpLog.c = passData.j;
                wakeUpLog.a = "send_receiver";
                String string4 = extras.getString("method", null);
                if (!TextUtils.isEmpty(string4)) {
                    wakeUpLog.a = string4;
                }
                wakeUpLog.d = passData.c;
                wakeUpLog.e = getClass().getName();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("extra_on_receive_timestamp", this.LIZ);
                    jSONObject.put("initiative_alliance_sdk_version_name", passData.e);
                    jSONObject.put("initiative_alliance_sdk_version_code", passData.d);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.all.ba.com3.BaseReceiver", "com_bytedance_alliance_base_component_BaseReceiver__onReceive$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                }
                ((C446540HWf) C443700HLh.LIZ.LJIILIIL()).LJIILIIL(context.getApplicationContext(), passData, wakeUpLog, andSetFirstProcess, jSONObject, WakeupComponentType.RECEIVER);
                return;
            }
            C0HTH.LIZIZ("BDAlliance", "receiver onReceive md5 check not pass");
            return;
        }
        C0HTH.LIZIZ("BDAlliance", "receiver onReceive bundle is null");
    }
}
