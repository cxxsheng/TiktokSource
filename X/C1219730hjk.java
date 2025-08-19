package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.discover.webview.SearchWebViewContainer;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hjk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1219730hjk {
    public final C1219670hje LIZ;
    public ViewGroup LIZIZ;
    public InterfaceC1219680hjf LIZJ;
    public C1219660hjd LIZLLL;
    public SearchWebViewContainer LJ;
    public BulletContainerView LJFF;
    public PthreadTimer LJI;
    public PthreadTimer LJII;
    public SSWebView LJIIIIZZ;
    public long LJIIIZ;
    public final Gson LJIIJ;
    public boolean LJIIJJI;
    public C1219690hjg LJIIL;
    public boolean LJIILIIL;
    public final C1219880hjz LJIILJJIL;
    public final C1219870hjy LJIILL;
    public final C1329180kaH LJIILLIIL;

    public final void LJ() {
        BulletContainerView bulletContainerView;
        BulletContainerView bulletContainerView2;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        if (!C3267018k.LIZ && (bulletContainerView = this.LJFF) != null) {
            ViewParent parent = bulletContainerView.getParent();
            if (parent instanceof ViewGroup) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, this.LJFF);
            }
            if (C229000nl.LIZ && (bulletContainerView2 = this.LJFF) != null) {
                bulletContainerView2.release();
            }
            this.LJFF = null;
        }
        PthreadTimer pthreadTimer = this.LJI;
        if (pthreadTimer != null) {
            pthreadTimer.cancel();
        }
        this.LJI = null;
        PthreadTimer pthreadTimer2 = this.LJII;
        if (pthreadTimer2 != null) {
            pthreadTimer2.cancel();
        }
        this.LJII = null;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0hjz] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0hjy] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0kaH] */
    public C1219730hjk(C1219670hje shotConfig) {
        Intrinsics.checkNotNullParameter(shotConfig, "shotConfig");
        this.LIZ = shotConfig;
        this.LJIIIZ = System.currentTimeMillis();
        this.LJIIJ = new Gson();
        this.LJIILJJIL = new TransmitTimerTask() { // from class: X.0hjz
            public CallbackRunnable _d_p;

            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                try {
                    StackCarrier.replay(this);
                    this.b.LIZLLL(1, null);
                } finally {
                    StackCarrier.restore(this);
                }
            }
        };
        this.LJIILL = new TransmitTimerTask() { // from class: X.0hjy
            public CallbackRunnable _d_p;

            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                try {
                    StackCarrier.replay(this);
                    this.b.LIZLLL(13, null);
                } finally {
                    StackCarrier.restore(this);
                }
            }
        };
        this.LJIILLIIL = new IBulletLifeCycle.Base() { // from class: X.0kaH
            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
            public final void onBulletViewCreate() {
                this.a.LIZJ("onBulletViewCreate");
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
            public final void onBulletViewRelease() {
                this.a.LIZJ("onBulletViewRelease");
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
            public final void onClose() {
                this.a.LIZJ("onClose");
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
            public final void onOpen() {
                this.a.LIZJ("onOpen");
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                this.a.LIZJ("onLoadStart");
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                this.a.LIZJ("onLoadUriSuccess");
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onRuntimeReady(Uri uri, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                this.a.LIZJ("onRuntimeReady");
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onFallback(Uri uri, Throwable e) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.LIZJ("onFallback");
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                this.a.LIZJ("onKitViewCreate");
                SSWebView sSWebViewLIZIZ = C1219730hjk.LIZIZ(this.a.LJFF);
                if (sSWebViewLIZIZ != null) {
                    sSWebViewLIZIZ.setLayerType(1, null);
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.LIZJ("onLoadFail");
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onKitViewDestroy(Uri uri, IKitViewService iKitViewService, Throwable th) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                this.a.LIZJ("onKitViewDestroy");
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
                this.a.LIZJ("onLoadModelSuccess");
            }
        };
    }

    public static SSWebView LIZIZ(View view) {
        if (view == null) {
            return null;
        }
        if (view instanceof SSWebView) {
            return (SSWebView) view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                SSWebView sSWebViewLIZIZ = LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i));
                if (sSWebViewLIZIZ != null) {
                    return sSWebViewLIZIZ;
                }
            }
        }
        return null;
    }

    public final void LIZJ(String str) {
        if (SearchTool.LJIIJJI()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("logTs ");
            sb.append(str);
            sb.append(": ts = ");
            sb.append(jCurrentTimeMillis);
            sb.append(", time = ");
            sb.append(jCurrentTimeMillis - this.LJIIIZ);
            StringBuilderCache.release(sb);
        }
    }

    public final void LIZ(Canvas canvas, float f) {
        if (f == 1.0f) {
            BulletContainerView bulletContainerView = this.LJFF;
            if (bulletContainerView != null) {
                bulletContainerView.draw(canvas);
                return;
            }
            return;
        }
        Matrix matrix = new Matrix();
        matrix.setScale(f, f);
        canvas.save();
        canvas.setMatrix(matrix);
        BulletContainerView bulletContainerView2 = this.LJFF;
        if (bulletContainerView2 != null) {
            bulletContainerView2.draw(canvas);
        }
        canvas.restore();
    }

    public final void LIZLLL(final int i, final Bitmap bitmap) {
        if (!SearchTool.LJIIJ()) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0hjp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZLLL(i, bitmap);
                }
            });
            return;
        }
        if (this.LJIILIIL) {
            InterfaceC1219680hjf interfaceC1219680hjf = this.LIZJ;
            if (interfaceC1219680hjf != null) {
                interfaceC1219680hjf.LIZ(6, null, this.LJIIL);
            }
        } else {
            InterfaceC1219680hjf interfaceC1219680hjf2 = this.LIZJ;
            if (interfaceC1219680hjf2 != null) {
                interfaceC1219680hjf2.LIZ(i, bitmap, this.LJIIL);
            }
        }
        LJ();
    }

    public final void LJFF(int i, int i2, int i3, Bitmap bitmap, Canvas canvas, float f, long j) {
        float f2 = i;
        float f3 = i3 * f;
        C1219760hjn c1219760hjn = new C1219760hjn((int) (f2 / f3), (int) (f2 % f3), 0, 0, canvas, bitmap, i2, i3, f, j);
        SSWebView sSWebView = this.LJIIIIZZ;
        if (sSWebView != null) {
            sSWebView.scrollTo(0, c1219760hjn.LIZLLL);
        }
        ThreadUtils.LIZJ(C206500k8.LIZ, new RunnableC1219750hjm(this, c1219760hjn));
    }
}
