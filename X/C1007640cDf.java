package X;

import android.net.Uri;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.delegate.IPreloadDelegate;
import com.ss.android.ugc.aweme.bizmodule.diamond.preload.NearbyC2LynxCardPreloadManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cDf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1007640cDf extends IBulletLifeCycle.Base implements IPreloadDelegate {
    public final IBulletLifeCycle.Base a;
    public IPreloadDelegate.State b;
    public final List<Runnable> c;

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.delegate.IPreloadDelegate
    public final List<Runnable> LJIIZILJ() {
        return this.c;
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.delegate.IPreloadDelegate
    public final IPreloadDelegate.State getState() {
        return this.b;
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.delegate.IPreloadDelegate
    public final boolean LJIIJJI() {
        return C1001310c3S.LIZJ(this);
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final ILynxClientDelegate getLynxClient() {
        return this.a.getLynxClient();
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onBulletViewCreate() {
        C1001310c3S.LIZIZ(this, new Runnable() { // from class: X.0cDn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                this.a.a.onBulletViewCreate();
            }
        });
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onBulletViewRelease() {
        C1001310c3S.LIZIZ(this, new Runnable() { // from class: X.0cDo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                this.a.a.onBulletViewRelease();
            }
        });
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onClose() {
        C1001310c3S.LIZIZ(this, new Runnable() { // from class: X.0cDp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                this.a.a.onClose();
            }
        });
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onOpen() {
        C1001310c3S.LIZIZ(this, new Runnable() { // from class: X.0cDq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                this.a.a.onOpen();
            }
        });
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.delegate.IPreloadDelegate
    public final void LJII(IPreloadDelegate.State state) {
        Intrinsics.checkNotNullParameter(state, "<set-?>");
        this.b = state;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void setLynxClient(ILynxClientDelegate iLynxClientDelegate) {
        C1IKA c1ika;
        IBulletLifeCycle.Base base = this.a;
        if (iLynxClientDelegate != null) {
            c1ika = new C1IKA(iLynxClientDelegate);
        } else {
            c1ika = null;
        }
        base.setLynxClient(c1ika);
    }

    public C1007640cDf(C995590buE delegateLifeCycle) {
        Intrinsics.checkNotNullParameter(delegateLifeCycle, "delegateLifeCycle");
        this.a = delegateLifeCycle;
        delegateLifeCycle.setLynxClient(new C1IKA(new ILynxClientDelegate.Base() { // from class: X.0cDr
        }));
        this.b = IPreloadDelegate.State.NORMAL_LOAD;
        this.c = Collections.synchronizedList(new ArrayList());
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewCreate(final Uri uri, final IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        C1001310c3S.LIZIZ(this, new Runnable() { // from class: X.0cDe
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                this.a.a.onKitViewCreate(uri, iKitViewService);
            }
        });
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadStart(final Uri uri, final IBulletContainer iBulletContainer) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        C1001310c3S.LIZIZ(this, new Runnable() { // from class: X.0cDk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                this.a.a.onLoadStart(uri, iBulletContainer);
            }
        });
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadUriSuccess(final Uri uri, final IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        C1001310c3S.LIZIZ(this, new Runnable() { // from class: X.0cDl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                this.a.a.onLoadUriSuccess(uri, iKitViewService);
            }
        });
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onRuntimeReady(final Uri uri, final IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        C1001310c3S.LIZIZ(this, new Runnable() { // from class: X.0cDm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                this.a.a.onRuntimeReady(uri, iKitViewService);
            }
        });
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onFallback(final Uri uri, final Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        C1001310c3S.LIZIZ(this, new Runnable() { // from class: X.0cDd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                this.a.a.onFallback(uri, e);
            }
        });
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadFail(final Uri uri, final Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        C1001310c3S.LIZIZ(this, new Runnable() { // from class: X.0cDh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                this.a.a.onLoadFail(uri, e);
            }
        });
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewDestroy(final Uri uri, final IKitViewService iKitViewService, final Throwable th) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        C1001310c3S.LIZIZ(this, new Runnable() { // from class: X.0cDg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                this.a.a.onKitViewDestroy(uri, iKitViewService, th);
            }
        });
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadModelSuccess(final Uri uri, final IKitViewService iKitViewService, final SchemaModelUnion schemaModelUnion) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
        C1001310c3S.LIZIZ(this, new Runnable() { // from class: X.0cDi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                this.a.a.onLoadModelSuccess(uri, iKitViewService, schemaModelUnion);
            }
        });
    }
}
