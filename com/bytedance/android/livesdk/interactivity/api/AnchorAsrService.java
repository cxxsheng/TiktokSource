package com.bytedance.android.livesdk.interactivity.api;

import X.C07Y3;
import X.C1950207dh;
import X.C2270851Dnk;
import X.C442650HHg;
import X.InterfaceC2270621DnN;
import android.app.Application;
import android.os.SystemClock;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.livehostapi.foundation.depend.PluginType;
import com.bytedance.android.livesdk.interactivity.asr.widget.AnchorAsrHintWidget;
import com.bytedance.android.livesdk.interactivity.asr.widget.AnchorAsrServiceWidget;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes27.dex */
public class AnchorAsrService implements IAnchorAsrService {
    @Override // com.bytedance.android.livesdk.interactivity.api.IAnchorAsrService
    public Class<? extends Widget> getAnchorAsrHintWidget() {
        return AnchorAsrHintWidget.class;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IAnchorAsrService
    public Class<? extends Widget> getAnchorAsrServiceWidget() {
        return AnchorAsrServiceWidget.class;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IAnchorAsrService
    public void loadPlugin() {
        if (C07Y3.LIZ() && !C2270851Dnk.LIZIZ) {
            PluginType pluginType = PluginType.AsrSo;
            if (pluginType.isInstalled()) {
                C2270851Dnk.LIZIZ();
                C2270851Dnk.LIZ();
                return;
            }
            Application applicationLIZ = C442650HHg.LIZ();
            if (applicationLIZ == null) {
                return;
            }
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            C1950207dh.LIZJ("start install asr plugin");
            pluginType.checkInstall(applicationLIZ, "", new InterfaceC2270621DnN() { // from class: X.0rXb
                @Override // X.InterfaceC2270621DnN
                public final void onCancel(String str) {
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("install plugin ");
                    sb.append(str);
                    sb.append(" failed. cost ");
                    sb.append(jElapsedRealtime2);
                    sb.append(" ms");
                    C1950207dh.LIZ(StringBuilderCache.release(sb));
                    C1592010rQC.LIZJ(jElapsedRealtime2, false);
                }

                @Override // X.InterfaceC2270621DnN
                public final void onSuccess(String str) {
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("install plugin ");
                    sb.append(str);
                    sb.append(" success. cost ");
                    sb.append(jElapsedRealtime2);
                    sb.append(" ms.");
                    C1950207dh.LIZJ(StringBuilderCache.release(sb));
                    C1592010rQC.LIZJ(jElapsedRealtime2, true);
                    MainThreadPostUtils.LJ(new Runnable() { // from class: X.0rXc
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C2270851Dnk.LIZIZ();
                            C2270851Dnk.LIZ();
                        }
                    });
                }
            }, false);
        }
    }
}
