package X;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.live.broadcastgame.api.openplatform.PluginType;
import com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformBaseDebugger;
import com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformLiveGameDebugManager;
import com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformMiniAppDebugger;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o7Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1465130o7Y {
    public static final /* synthetic */ int LIZJ = 0;
    public boolean LIZ;
    public OpenPlatformBaseDebugger LIZIZ;

    public final void LIZJ() {
        String name;
        this.LIZ = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("debugger 初始化成功，类型：");
        OpenPlatformBaseDebugger openPlatformBaseDebugger = this.LIZIZ;
        if (openPlatformBaseDebugger != null) {
            name = openPlatformBaseDebugger.getClass().getName();
        } else {
            name = null;
        }
        sb.append(name);
        C1465310o7q.LJI(StringBuilderCache.release(sb), "OP_Debugger_Provider");
    }

    public final void LIZIZ(Throwable th) {
        this.LIZ = false;
        OpenPlatformBaseDebugger openPlatformBaseDebugger = this.LIZIZ;
        if (openPlatformBaseDebugger != null) {
            openPlatformBaseDebugger.releaseDebug();
        }
        if (!Intrinsics.areEqual(th.getMessage(), "OpenPlatformMiniAppDebugger 初始化失败。原因：小程序观众端不需要 debugger")) {
            C1465310o7q.LJIIIIZZ("OP_Debugger_Provider", "", th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(PluginType pluginType, Context context, DataCenter dataCenter, ViewGroup containerView, InterfaceC1464760o6x gameManager, Map<String, ? extends Object> extraParams) {
        Intrinsics.checkNotNullParameter(pluginType, "pluginType");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(gameManager, "gameManager");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        OpenPlatformBaseDebugger openPlatformBaseDebugger = this.LIZIZ;
        if (openPlatformBaseDebugger != null) {
            openPlatformBaseDebugger.releaseDebug();
        }
        OpenPlatformLiveGameDebugManager openPlatformLiveGameDebugManager = null;
        this.LIZIZ = null;
        this.LIZ = false;
        int i = C1431180nEn.LIZ[pluginType.ordinal()];
        if (i != 1 && i != 2) {
            if (i == 3) {
                OpenPlatformMiniAppDebugger openPlatformMiniAppDebugger = new OpenPlatformMiniAppDebugger();
                openPlatformMiniAppDebugger.g = pluginType;
                openPlatformLiveGameDebugManager = openPlatformMiniAppDebugger;
            }
        } else {
            openPlatformLiveGameDebugManager = new OpenPlatformLiveGameDebugManager();
        }
        this.LIZIZ = openPlatformLiveGameDebugManager;
        if (openPlatformLiveGameDebugManager != null) {
            openPlatformLiveGameDebugManager.initDebug(context, dataCenter, containerView, gameManager, extraParams, new InterfaceC1465240o7j() { // from class: X.0o7Z
                @Override // X.InterfaceC1465240o7j
                public final void onInitSuccess() {
                    this.LIZ.LIZJ();
                }

                @Override // X.InterfaceC1465240o7j
                public final void LIZ(Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    this.LIZ.LIZIZ(throwable);
                }
            });
        } else {
            C1465310o7q.LJIIIIZZ("OP_Debugger_Provider", "", new Throwable("开平 debugger 创建失败，原因：没有适配的 debugger。"));
        }
    }
}
