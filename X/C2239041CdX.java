package X;

import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.helper.ECEventHook;
import com.bytedance.android.ec.sdk.helper.IECEventHookPlugin;
import com.bytedance.android.shopping.api.ligo.strategy.ILigoEventSource;
import com.bytedance.android.shopping.api.ligo.strategy.LigoEventProcessPluginInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collection;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1CdX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2239041CdX implements ILigoEventSource {
    public final CopyOnWriteArrayList<LigoEventProcessPluginInfo> LIZ = new CopyOnWriteArrayList<>();
    public String LIZIZ = "shopping";
    public volatile boolean LIZJ;

    public final synchronized void LIZ() {
        if (!this.LIZJ) {
            ECEventHook.INSTANCE.registerEventHookPlugin(new IECEventHookPlugin(this) { // from class: X.1CdY
                public final C2239041CdX LIZ;

                {
                    Intrinsics.checkNotNullParameter(this, "eventSource");
                    this.LIZ = this;
                }

                @Override // com.bytedance.android.ec.sdk.helper.IECEventHookPlugin
                public final void onLogV3(String eventName, JSONObject params) {
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    Intrinsics.checkNotNullParameter(params, "params");
                    C2239041CdX c2239041CdX = this.LIZ;
                    c2239041CdX.getClass();
                    c2239041CdX.LIZIZ = "shopping";
                    c2239041CdX.sendEvent(eventName, params);
                }
            });
            this.LIZJ = true;
        }
    }

    @Override // com.bytedance.android.shopping.api.ligo.strategy.ILigoEventSource
    public final void sendEvent(String eventName, JSONObject params) {
        String str;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        for (LigoEventProcessPluginInfo ligoEventProcessPluginInfo : CollectionsKt___CollectionsKt.toMutableList((Collection) this.LIZ)) {
            if (ligoEventProcessPluginInfo.getEnable()) {
                try {
                    if (Intrinsics.areEqual(this.LIZIZ, "shopping")) {
                        str = eventName;
                    } else {
                        str = this.LIZIZ + '_' + eventName;
                    }
                    ligoEventProcessPluginInfo.getListener().onEventReceived(str, params);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.lig.str.eve7.sou.lig19", "sene", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                }
            }
        }
    }
}
