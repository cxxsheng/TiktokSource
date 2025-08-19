package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.delegate.IPreloadDelegate;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.ss.android.ugc.aweme.bizmodule.diamond.preload.NearbyC2LynxCardPreloadManager;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.utils.RealFpsMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import javax.xml.transform.Transformer;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1IKB, reason: invalid class name */
/* loaded from: classes49.dex */
public class C1IKB implements IPreloadDelegate, IAnnieXLifeCycle {
    public final IAnnieXLifeCycle a;
    public IPreloadDelegate.State b;
    public String c;
    public final List<Runnable> d;

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.delegate.IPreloadDelegate
    public final List<Runnable> LJIIZILJ() {
        return this.d;
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.delegate.IPreloadDelegate
    public final IPreloadDelegate.State getState() {
        return this.b;
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.delegate.IPreloadDelegate
    public final boolean LJIIJJI() {
        return C1001310c3S.LIZJ(this);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTemplateBundleReady(TemplateBundle templateBundle) {
        IAnnieXLifeCycle.DefaultImpls.onTemplateBundleReady(this, templateBundle);
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.delegate.IPreloadDelegate
    public final void LJII(IPreloadDelegate.State state) {
        Intrinsics.checkNotNullParameter(state, "<set-?>");
        this.b = state;
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onScrollStart(LynxViewClient.ScrollInfo scrollInfo) {
        this.a.onScrollStart(scrollInfo);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onScrollStop(LynxViewClient.ScrollInfo scrollInfo) {
        this.a.onScrollStop(scrollInfo);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final String shouldRedirectImageUrl(String str) {
        return this.a.shouldRedirectImageUrl(str);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onDataUpdated(final AnnieXLynxView annieXLynxView) {
        C1001310c3S.LIZIZ(this, new Runnable() { // from class: X.1IKL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                this.a.a.onDataUpdated(annieXLynxView);
            }
        });
    }

    public void onFirstScreen(final AnnieXLynxView annieXLynxView) {
        C1001310c3S.LIZIZ(this, new Runnable() { // from class: X.1IKM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                this.a.a.onFirstScreen(annieXLynxView);
            }
        });
    }

    public void onPageUpdate(final AnnieXLynxView annieXLynxView) {
        C1001310c3S.LIZIZ(this, new Runnable() { // from class: X.1IKa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.a.onPageUpdate(annieXLynxView);
            }
        });
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onRuntimeReady(final AnnieXLynxView annieXLynxView) {
        C1001310c3S.LIZIZ(this, new Runnable() { // from class: X.1IKQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                this.a.a.onRuntimeReady(annieXLynxView);
            }
        });
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTimingSetup(final Map<String, Object> map) {
        C1001310c3S.LIZIZ(this, new Runnable() { // from class: X.1IK6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                this.a.a.onTimingSetup(map);
                RealFpsMonitor realFpsMonitorLIZ = FpsMonitorFactory.Companion.create("bullet_lynx").LIZ(this.a.c, "url");
                realFpsMonitorLIZ.LIZ("before_fmp", "stage");
                realFpsMonitorLIZ.stop();
            }
        });
    }

    public C1IKB(IAnnieXLifeCycle annieXLifeCycle) {
        Intrinsics.checkNotNullParameter(annieXLifeCycle, "annieXLifeCycle");
        this.a = annieXLifeCycle;
        this.b = IPreloadDelegate.State.NORMAL_LOAD;
        this.d = Collections.synchronizedList(new ArrayList());
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onFirstLoadPerfReady(final AnnieXLynxView annieXLynxView, final JSONObject jSONObject) {
        C1001310c3S.LIZIZ(this, new Runnable() { // from class: X.1IKC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                this.a.a.onFirstLoadPerfReady(annieXLynxView, jSONObject);
            }
        });
    }

    public void onLoadFailed(final AnnieXLynxView annieXLynxView, final String str) {
        C1001310c3S.LIZIZ(this, new Runnable() { // from class: X.1IKN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                this.a.a.onLoadFailed(annieXLynxView, str);
            }
        });
    }

    public void onLoadUriSuccess(final Uri uri, final AnnieXLynxView annieXLynxView) {
        C1001310c3S.LIZIZ(this, new Runnable() { // from class: X.1IKF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                this.a.a.onLoadUriSuccess(uri, annieXLynxView);
            }
        });
    }

    public void onPageStart(final AnnieXLynxView annieXLynxView, final String str) {
        C1001310c3S.LIZIZ(this, new Runnable() { // from class: X.1IKO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                this.a.a.onPageStart(annieXLynxView, str);
            }
        });
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onReceivedError(final AnnieXLynxView annieXLynxView, final LynxError lynxError) {
        C1001310c3S.LIZIZ(this, new Runnable() { // from class: X.1IKG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                this.a.a.onReceivedError(annieXLynxView, lynxError);
            }
        });
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTemplateReady(final String resFrom, final boolean z) {
        Intrinsics.checkNotNullParameter(resFrom, "resFrom");
        C1001310c3S.LIZIZ(this, new Runnable() { // from class: X.1IKZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                this.a.a.onTemplateReady(resFrom, z);
            }
        });
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onUpdatePerfReady(final AnnieXLynxView annieXLynxView, final JSONObject jSONObject) {
        C1001310c3S.LIZIZ(this, new Runnable() { // from class: X.1IKH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                this.a.a.onUpdatePerfReady(annieXLynxView, jSONObject);
            }
        });
    }

    public void onLoadFail(final Uri uri, final Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        C1001310c3S.LIZIZ(this, new Runnable() { // from class: X.1IKD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                this.a.a.onLoadFail(uri, e);
            }
        });
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onReceivedError(final AnnieXLynxView annieXLynxView, final String str) {
        C1001310c3S.LIZIZ(this, new Runnable() { // from class: X.1IKP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                this.a.a.onReceivedError(annieXLynxView, str);
            }
        });
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadStart(final Uri uri, final AnnieXLynxView annieXLynxView) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.c = uri.toString();
        C1001310c3S.LIZIZ(this, new Runnable() { // from class: X.1IKE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                this.a.a.onLoadStart(uri, annieXLynxView);
            }
        });
        if (C1001310c3S.LIZJ(this)) {
            RealFpsMonitor realFpsMonitorLIZ = FpsMonitorFactory.Companion.create("bullet_lynx").LIZ(this.c, "url");
            realFpsMonitorLIZ.LIZ("before_fmp", "stage");
            realFpsMonitorLIZ.stop();
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onModuleMethodInvoked(String str, String str2, int i) {
        this.a.onModuleMethodInvoked(str, str2, i);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTimingUpdate(final Map<String, Object> map, final Map<String, Long> map2, final String str) {
        C1001310c3S.LIZIZ(this, new Runnable() { // from class: X.1IK7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                this.a.a.onTimingUpdate(map, map2, str);
            }
        });
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void loadImage(Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler handler) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.a.loadImage(context, str, str2, f, f2, transformer, handler);
    }
}
