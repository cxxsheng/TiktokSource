package X;

import android.content.Context;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.base.lynx.LynxError;
import com.bytedance.ies.bullet.service.monitor.deviceperf.ScrollInfo;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.delegate.IPreloadDelegate;
import com.ss.android.ugc.aweme.bizmodule.diamond.preload.NearbyC2LynxCardPreloadManager;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.utils.RealFpsMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import javax.xml.transform.Transformer;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1IKA, reason: invalid class name */
/* loaded from: classes49.dex */
public class C1IKA implements IPreloadDelegate, ILynxClientDelegate {
    public final ILynxClientDelegate a;
    public String b;
    public IPreloadDelegate.State c;
    public final List<Runnable> d;

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.delegate.IPreloadDelegate
    public final List<Runnable> LJIIZILJ() {
        return this.d;
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.delegate.IPreloadDelegate
    public final IPreloadDelegate.State getState() {
        return this.c;
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.delegate.IPreloadDelegate
    public final boolean LJIIJJI() {
        return C1001310c3S.LIZJ(this);
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.delegate.IPreloadDelegate
    public final void LJII(IPreloadDelegate.State state) {
        Intrinsics.checkNotNullParameter(state, "<set-?>");
        this.c = state;
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
    public final void onScrollStart(ScrollInfo scrollInfo) {
        this.a.onScrollStart(scrollInfo);
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
    public final void onScrollStop(ScrollInfo scrollInfo) {
        this.a.onScrollStop(scrollInfo);
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
    public final String shouldRedirectImageUrl(String str) {
        return this.a.shouldRedirectImageUrl(str);
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
    public final void onDataUpdated(final IKitViewService iKitViewService) {
        C1001310c3S.LIZIZ(this, new Runnable() { // from class: X.1IKR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                this.a.a.onDataUpdated(iKitViewService);
            }
        });
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
    public final void onFirstScreen(final IKitViewService iKitViewService) {
        C1001310c3S.LIZIZ(this, new Runnable() { // from class: X.1IKS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                this.a.a.onFirstScreen(iKitViewService);
            }
        });
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
    public final void onLoadSuccess(final IKitViewService iKitViewService) {
        C1001310c3S.LIZIZ(this, new Runnable() { // from class: X.1IKU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                this.a.a.onLoadSuccess(iKitViewService);
            }
        });
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
    public final void onPageUpdate(final IKitViewService iKitViewService) {
        C1001310c3S.LIZIZ(this, new Runnable() { // from class: X.1IKW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                this.a.a.onPageUpdate(iKitViewService);
            }
        });
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
    public final void onRuntimeReady(final IKitViewService iKitViewService) {
        C1001310c3S.LIZIZ(this, new Runnable() { // from class: X.1IKY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                this.a.a.onRuntimeReady(iKitViewService);
            }
        });
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
    public final void onTimingSetup(final Map<String, Object> map) {
        C1001310c3S.LIZIZ(this, new Runnable() { // from class: X.1IK8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                this.a.a.onTimingSetup(map);
                RealFpsMonitor realFpsMonitorLIZ = FpsMonitorFactory.Companion.create("bullet_lynx").LIZ(this.a.b, "url");
                realFpsMonitorLIZ.LIZ("before_fmp", "stage");
                realFpsMonitorLIZ.stop();
            }
        });
    }

    public C1IKA(ILynxClientDelegate delegateILynxClientDelegate) {
        Intrinsics.checkNotNullParameter(delegateILynxClientDelegate, "delegateILynxClientDelegate");
        this.a = delegateILynxClientDelegate;
        this.c = IPreloadDelegate.State.NORMAL_LOAD;
        this.d = Collections.synchronizedList(new ArrayList());
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
    public final void onFirstLoadPerfReady(final IKitViewService iKitViewService, final JSONObject jSONObject) {
        C1001310c3S.LIZIZ(this, new Runnable() { // from class: X.1IKI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                this.a.a.onFirstLoadPerfReady(iKitViewService, jSONObject);
            }
        });
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
    public final void onLoadFailed(final IKitViewService iKitViewService, final String str) {
        C1001310c3S.LIZIZ(this, new Runnable() { // from class: X.1IKT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                this.a.a.onLoadFailed(iKitViewService, str);
            }
        });
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
    public final void onReceivedError(final IKitViewService iKitViewService, final String str) {
        C1001310c3S.LIZIZ(this, new Runnable() { // from class: X.1IKX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                this.a.a.onReceivedError(iKitViewService, str);
            }
        });
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
    public final void onUpdatePerfReady(final IKitViewService iKitViewService, final JSONObject jSONObject) {
        C1001310c3S.LIZIZ(this, new Runnable() { // from class: X.1IKK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                this.a.a.onUpdatePerfReady(iKitViewService, jSONObject);
            }
        });
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
    public final void onReceivedError(final IKitViewService iKitViewService, final LynxError lynxError) {
        C1001310c3S.LIZIZ(this, new Runnable() { // from class: X.1IKJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                this.a.a.onReceivedError(iKitViewService, lynxError);
            }
        });
    }

    public void onPageStart(final IKitViewService iKitViewService, final String str) {
        this.b = str;
        C1001310c3S.LIZIZ(this, new Runnable() { // from class: X.1IKV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                this.a.a.onPageStart(iKitViewService, str);
            }
        });
        if (C1001310c3S.LIZJ(this)) {
            RealFpsMonitor realFpsMonitorLIZ = FpsMonitorFactory.Companion.create("bullet_lynx").LIZ(str, "url");
            realFpsMonitorLIZ.LIZ("before_fmp", "stage");
            realFpsMonitorLIZ.stop();
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
    public final void onTimingUpdate(final Map<String, Object> map, final Map<String, Long> map2, final String str) {
        C1001310c3S.LIZIZ(this, new Runnable() { // from class: X.1IK9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                this.a.a.onTimingUpdate(map, map2, str);
            }
        });
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
    public final void loadImage(IKitViewService iKitViewService, Context context, String str, String str2, float f, float f2, Transformer transformer, Function2<Object, ? super Throwable, Unit> handler) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.a.loadImage(iKitViewService, context, str, str2, f, f2, transformer, handler);
    }
}
