package com.bytedance.android.btm.impl.page;

import com.bytedance.android.btm.api.BtmHostDependManager;
import com.bytedance.android.btm.api.model.BufferBtm;
import com.bytedance.android.btm.api.tool.BtmDebugTool;
import com.bytedance.android.btm.impl.monitor.BtmMonitor;
import com.bytedance.android.btm.impl.page.model.PageInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.internal.ALambdaS174S1200000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class BufferQueue$addSourceBtmTokenBufferBtmMap$1$2 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ALambdaS174S1200000_50 a;

    public BufferQueue$addSourceBtmTokenBufferBtmMap$1$2(ALambdaS174S1200000_50 aLambdaS174S1200000_50) {
        this.a = aLambdaS174S1200000_50;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (BufferQueue.LJIIJ.containsKey(this.a.s0)) {
            BtmMonitor.LJFF(BtmMonitor.LIZJ, 2308, ((BufferBtm) this.a.l1).toString(), null, (PageInfo) this.a.l2, false, false, null, false, null, new ALambdaS934S0100000_50(this, 22), LivePhotoEditExperiments.DEFAULT);
            if (BtmHostDependManager.INSTANCE.getDebug()) {
                BtmDebugTool btmDebugTool = BtmDebugTool.INSTANCE;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("pageType", "CreateOrConsumption");
                    jSONObject.put("type", "consume");
                    if (this.a.s0.length() > 0) {
                        jSONObject.put("source_btm_token", this.a.s0);
                    }
                    jSONObject.put("success", 0);
                    jSONObject.put(MiPushCommandMessage.KEY_REASON, "consume_5");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.bt.im.pag.BufferQueue$addSourceBtmTokenBufferBtmMap$1$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                }
                btmDebugTool.updateSchemaPathInfo(jSONObject);
            }
        }
    }
}
