package com.byted.mgl.minigame.merge.interaction.runtime;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.he.jsbinding.JsEngine;
import com.tt.miniapp.jsbridge.JsThreadCallback;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class InteractionGameThread {
    public final long napiEnv;
    public boolean needPrepare;
    public final JsThreadCallback setupCallback;

    public final long getNapiEnv() {
        return this.napiEnv;
    }

    public final void initJsContextByNapi() {
        if (Looper.myLooper() == null) {
            this.needPrepare = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_prepare();
        }
        try {
            JsEngine jsEngine = new JsEngine(this.napiEnv);
            this.setupCallback.setup(jsEngine);
            if (this.needPrepare) {
                Looper.loop();
                this.setupCallback.cleanup();
                jsEngine.dispose();
            }
        } catch (Exception e) {
            this.setupCallback.createJsEngineFailed(e);
        } catch (UnsatisfiedLinkError e2) {
            this.setupCallback.createJsEngineFailed(e2);
        }
    }

    public InteractionGameThread(long j, JsThreadCallback setupCallback) {
        Intrinsics.checkNotNullParameter(setupCallback, "setupCallback");
        this.napiEnv = j;
        this.setupCallback = setupCallback;
    }
}
