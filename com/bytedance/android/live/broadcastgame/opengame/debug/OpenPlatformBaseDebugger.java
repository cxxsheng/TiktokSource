package com.bytedance.android.live.broadcastgame.opengame.debug;

import X.C056L;
import X.C1294604vF;
import X.C1465260o7l;
import X.C1465310o7q;
import X.InterfaceC1162304Zu;
import X.InterfaceC1298404vr;
import X.InterfaceC1464760o6x;
import X.InterfaceC1465150o7a;
import X.InterfaceC1465240o7j;
import android.content.Context;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.api.InteractGameContext;
import com.bytedance.android.live.broadcastgame.api.opengame.qrcode.IQRCodeService;
import com.bytedance.android.live.broadcastgame.api.openplatform.PluginType;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public abstract class OpenPlatformBaseDebugger implements InterfaceC1465150o7a, InterfaceC1298404vr {
    public static final C1465260o7l Companion = new Object() { // from class: X.0o7l
    };
    public String appId = "";
    public WeakReference<ViewGroup> containerViewWeakRef;
    public WeakReference<Context> contextWeakRef;
    public C1294604vF debugFloatBall;
    public long gameId;
    public InterfaceC1465240o7j initCallback;
    public InterfaceC1464760o6x pluginManager;

    public abstract /* synthetic */ PluginType getPluginType();

    public abstract boolean onScanFail(int i);

    public abstract boolean onScanSuccess(String str);

    public abstract /* synthetic */ void setPluginType(PluginType pluginType);

    @Override // X.InterfaceC1465150o7a
    public void stopDebug() {
    }

    public final String getAppId() {
        return this.appId;
    }

    public final long getGameId() {
        return this.gameId;
    }

    public final InterfaceC1465240o7j getInitCallback() {
        return this.initCallback;
    }

    public final InterfaceC1464760o6x getPluginManager() {
        return this.pluginManager;
    }

    public final WeakReference<ViewGroup> getContainerViewWeakRef() {
        WeakReference<ViewGroup> weakReference = this.containerViewWeakRef;
        if (weakReference != null) {
            return weakReference;
        }
        Intrinsics.throwUninitializedPropertyAccessException("containerViewWeakRef");
        return null;
    }

    public final WeakReference<Context> getContextWeakRef() {
        WeakReference<Context> weakReference = this.contextWeakRef;
        if (weakReference != null) {
            return weakReference;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contextWeakRef");
        return null;
    }

    @Override // X.InterfaceC1465150o7a
    public void releaseDebug() {
        C1294604vF c1294604vF = this.debugFloatBall;
        if (c1294604vF != null) {
            ViewGroup viewGroup = getContainerViewWeakRef().get();
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c1294604vF);
            }
            UtilityKotlinExtentionsKt.LJIJI(c1294604vF);
            c1294604vF.a = null;
        }
        this.debugFloatBall = null;
        this.pluginManager = null;
        this.initCallback = null;
    }

    @Override // X.InterfaceC1298404vr
    public void scanQRCode() {
        Context context;
        C1465310o7q.LJI("扫描二维码", "");
        IQRCodeService iQRCodeService = (IQRCodeService) ServiceManager.getService(IQRCodeService.class);
        if (iQRCodeService == null || (context = getContextWeakRef().get()) == null) {
            return;
        }
        iQRCodeService.startScanQRCode(context, new C056L() { // from class: X.0o7i
            @Override // X.C056L
            public final boolean LIZ(int i) {
                return this.a.onScanFail(i);
            }

            @Override // X.C056L
            public final boolean LIZIZ(String str) {
                return this.a.onScanSuccess(str);
            }
        });
    }

    public final void createDebugFloatBall() {
        ViewGroup viewGroup;
        InterfaceC1162304Zu interfaceC1162304Zu;
        Context context = getContextWeakRef().get();
        if (context == null || (viewGroup = getContainerViewWeakRef().get()) == null) {
            return;
        }
        C1294604vF c1294604vF = new C1294604vF(context, viewGroup);
        c1294604vF.a = this;
        this.debugFloatBall = c1294604vF;
        UtilityKotlinExtentionsKt.LJIL(c1294604vF);
        InteractGameContext.o.getClass();
        InteractGameContext interactGameContextLIZJ = InteractGameContext.Companion.LIZJ();
        if (interactGameContextLIZJ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) interactGameContextLIZJ.d.LIZ(interactGameContextLIZJ, InteractGameContext.p[2])) != null) {
            interfaceC1162304Zu.setValue(Boolean.TRUE);
        }
        C1465310o7q.LJI("执行 createDebugFloatBall()，显示调试悬浮球", "");
    }

    public final void setGameId(long j) {
        this.gameId = j;
    }

    public final void setInitCallback(InterfaceC1465240o7j interfaceC1465240o7j) {
        this.initCallback = interfaceC1465240o7j;
    }

    public final void setPluginManager(InterfaceC1464760o6x interfaceC1464760o6x) {
        this.pluginManager = interfaceC1464760o6x;
    }

    public final void setAppId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.appId = str;
    }

    public final void setContainerViewWeakRef(WeakReference<ViewGroup> weakReference) {
        Intrinsics.checkNotNullParameter(weakReference, "<set-?>");
        this.containerViewWeakRef = weakReference;
    }

    public final void setContextWeakRef(WeakReference<Context> weakReference) {
        Intrinsics.checkNotNullParameter(weakReference, "<set-?>");
        this.contextWeakRef = weakReference;
    }

    @Override // X.InterfaceC1465150o7a
    public void initDebug(Context context, DataCenter dataCenter, ViewGroup containerView, InterfaceC1464760o6x gameManager, Map<String, ? extends Object> extraParams, InterfaceC1465240o7j callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(gameManager, "gameManager");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        setContextWeakRef(new WeakReference<>(context));
        setContainerViewWeakRef(new WeakReference<>(containerView));
        this.pluginManager = gameManager;
        this.initCallback = callback;
    }
}
