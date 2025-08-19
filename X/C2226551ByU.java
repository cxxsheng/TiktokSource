package X;

import android.net.Uri;
import com.bytedance.bdp.app.miniapp.lynx.OneBullet;
import com.bytedance.bdp.app.miniapp.lynx.optimize.DynamicContainerOptimizer;
import com.bytedance.bdp.app.miniapp.lynx.view.CardView;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.lynx.BulletLocation;
import com.tt.miniapp.lynx.IBulletLifecycleListener;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* renamed from: X.1ByU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2226551ByU implements IBulletLifeCycle {
    public final /* synthetic */ C2226541ByT a;
    public final /* synthetic */ BdpAppContext b;
    public final /* synthetic */ IBulletLifecycleListener c;
    public final /* synthetic */ C2226501ByP d;
    public final /* synthetic */ JsEventSubscriber e;
    public final /* synthetic */ AtomicBoolean f;
    public final /* synthetic */ BulletLocation g;

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onBulletViewCreate() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onBulletViewRelease() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onFallback(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onRuntimeReady(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void setLynxClient(ILynxClientDelegate iLynxClientDelegate) {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final ILynxClientDelegate getLynxClient() {
        final C2226541ByT c2226541ByT = this.a;
        return new ILynxClientDelegate.Base() { // from class: X.1Byg
            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onFirstScreen(IKitViewService iKitViewService) {
                CardView cardView = c2226541ByT.LIZLLL;
                if (cardView != null) {
                    cardView.setCanTouch(true);
                }
            }
        };
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onClose() {
        C2226341By9.LIZ.LJI(this.d.LIZ);
        IBulletLifecycleListener iBulletLifecycleListener = this.c;
        if (iBulletLifecycleListener != null) {
            iBulletLifecycleListener.onClose(this.d.LIZ);
        }
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onOpen() throws JSONException {
        CardView cardView = this.a.LIZLLL;
        if (cardView != null) {
            final C2226501ByP c2226501ByP = this.d;
            TimonTransmit.android_view_View_post(cardView, new Runnable() { // from class: X.1Bya
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C2226341By9.LJ(C2226341By9.LIZ, c2226501ByP.LIZIZ, null, "onOpen", 6);
                }
            });
        }
        C2226341By9.LJFF(this.b);
        IBulletLifecycleListener iBulletLifecycleListener = this.c;
        if (iBulletLifecycleListener != null) {
            iBulletLifecycleListener.onOpen();
        }
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (iKitViewService != null) {
            DynamicContainerOptimizer.LIZIZ(uri, iKitViewService);
        }
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadFail(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        IBulletLifecycleListener iBulletLifecycleListener = this.c;
        if (iBulletLifecycleListener != null) {
            iBulletLifecycleListener.onLoadFailed(e);
        }
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        boolean z = OneBullet.LIZ;
        OneBullet.LJ("ma_publish_to_tma_event", this.e, this.d.LIZ);
        OneBullet.LJ("ma_publish_to_client_event", this.e, this.d.LIZ);
        if (!this.f.get()) {
            OneBullet.LJFF(this.d, this.a, this.g, this.c);
        }
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewDestroy(Uri uri, IKitViewService iKitViewService, Throwable th) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        boolean z = OneBullet.LIZ;
        OneBullet.LJI(this.e);
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
        IBulletLifecycleListener iBulletLifecycleListener = this.c;
        if (iBulletLifecycleListener != null) {
            iBulletLifecycleListener.onLoadSuccess(this.d.LIZ);
        }
    }

    public C2226551ByU(C2226541ByT c2226541ByT, BdpAppContext bdpAppContext, IBulletLifecycleListener iBulletLifecycleListener, C2226501ByP c2226501ByP, C2226621Byb c2226621Byb, AtomicBoolean atomicBoolean, BulletLocation bulletLocation) {
        this.a = c2226541ByT;
        this.b = bdpAppContext;
        this.c = iBulletLifecycleListener;
        this.d = c2226501ByP;
        this.e = c2226621Byb;
        this.f = atomicBoolean;
        this.g = bulletLocation;
    }
}
