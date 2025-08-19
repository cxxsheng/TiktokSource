package X;

import android.content.Context;
import android.graphics.Canvas;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.delegate.IPreloadDelegate;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bw0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C996690bw0 extends BulletContainerView implements InterfaceC999930c1E, InterfaceC973870bLC, InterfaceC995530bu8<IKitViewService> {
    public C996710bw2 a;
    public C0O9G b;
    public boolean c;
    public boolean d;
    public IBulletLifeCycle e;
    public boolean f;
    public InterfaceC996720bw3 g;

    @Override // X.InterfaceC995530bu8
    public View getRealContainerView() {
        return this;
    }

    @Override // X.InterfaceC995530bu8
    public void setNearbyPageType(NearbyPageType nearbyPageType) {
    }

    @Override // X.InterfaceC995530bu8
    public final void LJIIJJI() {
        release();
    }

    @Override // X.InterfaceC973870bLC
    public final void LJIILLIIL() {
        release();
    }

    public final boolean getCanReload() {
        return this.f;
    }

    public final C0O9G getListener() {
        return this.b;
    }

    public final IBulletLifeCycle getPreloadBulletLifeCycle() {
        return this.e;
    }

    @Override // X.InterfaceC973870bLC, X.InterfaceC995530bu8
    public final boolean isPreloadSuccess() {
        return this.d;
    }

    @Override // X.InterfaceC995530bu8
    public final void LIZJ() {
        bind("life_service");
    }

    @Override // X.InterfaceC995530bu8
    public Uri getLoadUri() {
        return getCurrentUri();
    }

    @Override // X.InterfaceC995530bu8
    public LynxView getLynxView() {
        View viewRealView;
        IKitViewService kitView = getKitView();
        if (kitView != null) {
            viewRealView = kitView.realView();
        } else {
            viewRealView = null;
        }
        if (!(viewRealView instanceof LynxView)) {
            return null;
        }
        return (LynxView) viewRealView;
    }

    public final void setCanReload(boolean z) {
        this.f = z;
    }

    @Override // X.InterfaceC995530bu8
    public void setLayoutListener(InterfaceC996720bw3 interfaceC996720bw3) {
        this.g = interfaceC996720bw3;
    }

    public final void setListener(C0O9G c0o9g) {
        this.b = c0o9g;
    }

    @Override // X.InterfaceC999930c1E
    public void setOnInterceptListener(C0O9G c0o9g) {
        this.b = c0o9g;
    }

    public final void setPreload(boolean z) {
        this.c = z;
    }

    public final void setPreloadBulletLifeCycle(IBulletLifeCycle iBulletLifeCycle) {
        this.e = iBulletLifeCycle;
    }

    public final void setPreloadSuccess(boolean z) {
        this.d = z;
    }

    public /* synthetic */ C996690bw0(Context context) {
        this(context, null, 0);
    }

    @Override // X.InterfaceC995530bu8
    public final void LJIILJJIL(TemplateData templateData) {
        Intrinsics.checkNotNullParameter(templateData, "templateData");
        LynxView lynxView = getLynxView();
        if (lynxView != null) {
            lynxView.updateData(templateData);
        }
    }

    @Override // X.InterfaceC995530bu8
    public final void LJIILL(IPreloadDelegate.State preLoad) {
        Intrinsics.checkNotNullParameter(preLoad, "preLoad");
        C996710bw2 c996710bw2 = this.a;
        if (c996710bw2 != null) {
            C1001310c3S.LIZ(c996710bw2, preLoad);
        }
    }

    @Override // X.InterfaceC995530bu8
    public final void LJIIZILJ(IEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        onEvent(event);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas2.sha1.im.dsl.lay.DiamondBulletContainerView", "com_ss_android_ugc_aweme_basicmodule_shark_impl_dsl_layout_DiamondBulletContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        C0O9G c0o9g = this.b;
        if (c0o9g != null) {
            c0o9g.onInterceptTouchEvent(this, ev);
        }
        Boolean boolValueOf = Boolean.valueOf(super.onInterceptTouchEvent(ev));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas2.sha1.im.dsl.lay.DiamondBulletContainerView", "com_ss_android_ugc_aweme_basicmodule_shark_impl_dsl_layout_DiamondBulletContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        Integer numLIZ;
        super.onMeasure(i, i2);
        InterfaceC996720bw3 interfaceC996720bw3 = this.g;
        if (interfaceC996720bw3 != null && (numLIZ = interfaceC996720bw3.LIZ()) != null && C547560LSt.LIZIZ(0, Integer.valueOf(numLIZ.intValue())) > 0) {
            setMeasuredDimension(getMeasuredWidth(), numLIZ.intValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C996690bw0(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0bw1] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0bw2, java.lang.Object] */
    @Override // X.InterfaceC995530bu8
    public final void LIZLLL(ContextProviderFactory contextProviderFactory, final InterfaceC995600buF<IKitViewService> delegate, final boolean z) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        final ?? r0 = new ILynxClientDelegate.Base() { // from class: X.0bw1
            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onFirstScreen(IKitViewService iKitViewService) {
                super.onFirstScreen(iKitViewService);
                delegate.LJII(iKitViewService);
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onLoadSuccess(IKitViewService iKitViewService) {
                super.onLoadSuccess(iKitViewService);
                delegate.LIZIZ(iKitViewService);
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onRuntimeReady(IKitViewService iKitViewService) {
                super.onRuntimeReady(iKitViewService);
                delegate.LIZLLL(iKitViewService);
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onTimingSetup(Map<String, Object> map) {
                super.onTimingSetup(map);
                delegate.onTimingSetup(map);
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onLoadFailed(IKitViewService iKitViewService, String str) {
                super.onLoadFailed(iKitViewService, str);
                delegate.LIZJ(iKitViewService, str);
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onPageStart(IKitViewService iKitViewService, String str) {
                super.onPageStart(iKitViewService, str);
                delegate.LJI(iKitViewService, str);
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
                super.onTimingUpdate(map, map2, str);
                delegate.LJFF(map);
            }
        };
        ?? r1 = new C1IKA(r0) { // from class: X.0bw2
            @Override // X.C1IKA, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onPageStart(IKitViewService iKitViewService, String str) {
                super.onPageStart(iKitViewService, str);
                if (z) {
                    this.d = true;
                }
            }
        };
        this.a = r1;
        if (contextProviderFactory != null) {
            contextProviderFactory.registerHolder(ILynxClientDelegate.class, r1);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // X.InterfaceC995530bu8
    public final void LJFF(String originUri, Uri uri, ContextProviderFactory contextProviderFactory, C995660buL c995660buL, TemplateData templateData) {
        Intrinsics.checkNotNullParameter(originUri, "originUri");
        Intrinsics.checkNotNullParameter(uri, "uri");
        loadUri(uri, null, contextProviderFactory, c995660buL);
    }
}
