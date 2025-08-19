package com.bytedance.android.live.revenue.platform.hybrid.impl.shareview;

import X.C0O59;
import X.C17RU;
import X.C21223317um;
import X.C2293941Ejt;
import X.C658270Pl8;
import X.InterfaceC21068717Qc;
import Y.AObjectS51S0000000_49;
import android.content.Context;
import android.graphics.Point;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.revenue.platform.hybrid.api.shareview.LoadFailCode;
import com.bytedance.android.live.revenue.platform.hybrid.api.shareview.ShareViewLoadError;
import com.bytedance.android.live.revenue.platform.hybrid.impl.shareview.RevShareViewUI;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.TouchEventDispatcher;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.lynx.tasm.behavior.ui.view.AndroidView;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxCustomEvent;
import defpackage.v2;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes46.dex */
public final class RevShareViewUI extends UIGroup<ViewGroup> {
    public static final C2293941Ejt Companion = new Object() { // from class: X.1Ejt
    };
    public C0O59 container;
    public final TouchEventDispatcher eventDispatcher;
    public boolean released;
    public String shareId;
    public final Lazy shareService$delegate;
    public final Lazy sharer$delegate;

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        super.destroy();
        release();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onNodeReload() {
        throw new Error("RevShareViewUI should not be reuse");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onNodeRemoved() {
        super.onNodeRemoved();
        release();
    }

    private final InterfaceC21068717Qc getShareService() {
        return (InterfaceC21068717Qc) this.shareService$delegate.getValue();
    }

    public static final InterfaceC21068717Qc shareService_delegate$lambda$0() {
        return (InterfaceC21068717Qc) C658270Pl8.LIZ(InterfaceC21068717Qc.class);
    }

    private final void release() {
        if (this.released) {
            return;
        }
        this.released = true;
        String str = this.shareId;
        if (str != null) {
            InterfaceC21068717Qc shareService = getShareService();
            C0O59 c0o59 = this.container;
            if (c0o59 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("container");
                c0o59 = null;
            }
            shareService.qH0(c0o59, str);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0O59] */
    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public ViewGroup createView(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.container = new AndroidView(this) { // from class: X.0O59
            public final RevShareViewUI a;
            public final Point b;

            /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View] */
            @Override // android.view.View, android.view.ViewParent
            public final void requestLayout() {
                super.requestLayout();
                RevShareViewUI revShareViewUI = this.a;
                if (revShareViewUI != null && !revShareViewUI.getView().isLayoutRequested()) {
                    this.a.requestLayout();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this.getLynxContext());
                Intrinsics.checkNotNullParameter(this, "shareUI");
                this.a = this;
                this.b = new Point(0, 0);
            }

            @Override // android.view.ViewGroup, android.view.View
            public final boolean dispatchTouchEvent(MotionEvent ev) throws JSONException {
                Intrinsics.checkNotNullParameter(ev, "ev");
                RevShareViewUI revShareViewUI = this.a;
                boolean zOnTouchEvent = revShareViewUI.eventDispatcher.onTouchEvent(ev, revShareViewUI);
                if (zOnTouchEvent && !this.a.eventDispatcher.consumeSlideEvent(ev)) {
                    super.dispatchTouchEvent(ev);
                }
                return zOnTouchEvent;
            }

            @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.b.a.l.rev1.pla.hy.im.shareview.RevShareViewUI$ShareViewContainer", "com_bytedance_android_live_revenue_platform_hybrid_impl_shareview_RevShareViewUI$ShareViewContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: Removed duplicated region for block: B:32:0x00e3  */
            @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.View
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onMeasure(int r10, int r11) {
                /*
                    r9 = this;
                    com.bytedance.android.live.revenue.platform.hybrid.impl.shareview.RevShareViewUI r0 = r9.a
                    r0.measure()
                    r0 = 2
                    java.lang.Integer[] r1 = new java.lang.Integer[r0]
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r10)
                    r7 = 0
                    r1[r7] = r0
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r11)
                    r6 = 1
                    r1[r6] = r0
                    java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r1)
                    java.util.ArrayList r4 = new java.util.ArrayList
                    r8 = 10
                    int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r8)
                    r4.<init>(r0)
                    java.util.Iterator r3 = r1.iterator()
                L29:
                    boolean r0 = r3.hasNext()
                    if (r0 == 0) goto L51
                    java.lang.Object r0 = r3.next()
                    java.lang.Number r0 = (java.lang.Number) r0
                    int r2 = r0.intValue()
                    int r0 = android.view.View.MeasureSpec.getMode(r2)
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                    int r0 = android.view.View.MeasureSpec.getSize(r2)
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
                    r4.add(r0)
                    goto L29
                L51:
                    java.util.ArrayList r5 = new java.util.ArrayList
                    int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r4, r8)
                    r5.<init>(r0)
                    java.util.Iterator r2 = r4.iterator()
                L5e:
                    boolean r0 = r2.hasNext()
                    r4 = -1
                    if (r0 == 0) goto La8
                    java.lang.Object r1 = r2.next()
                    kotlin.Pair r1 = (kotlin.Pair) r1
                    java.lang.Object r0 = r1.getFirst()
                    java.lang.Number r0 = (java.lang.Number) r0
                    int r3 = r0.intValue()
                    java.lang.Object r0 = r1.getSecond()
                    java.lang.Number r0 = (java.lang.Number) r0
                    int r1 = r0.intValue()
                    r0 = -2147483648(0xffffffff80000000, float:-0.0)
                    if (r3 == r0) goto L9f
                    if (r3 == 0) goto La0
                    r0 = 1073741824(0x40000000, float:2.0)
                    if (r3 == r0) goto L9f
                    java.lang.Error r2 = new java.lang.Error
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "unknown measure mode "
                    r1.append(r0)
                    r1.append(r3)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    r2.<init>(r0)
                    throw r2
                L9f:
                    r4 = r1
                La0:
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
                    r5.add(r0)
                    goto L5e
                La8:
                    java.lang.Object r0 = r5.get(r7)
                    java.lang.Number r0 = (java.lang.Number) r0
                    int r3 = r0.intValue()
                    java.lang.Object r0 = r5.get(r6)
                    java.lang.Number r0 = (java.lang.Number) r0
                    int r2 = r0.intValue()
                    if (r3 != r4) goto Lc0
                    if (r2 == r4) goto Le3
                Lc0:
                    android.graphics.Point r1 = r9.b
                    int r0 = r1.x
                    if (r0 != r3) goto Lca
                    int r0 = r1.y
                    if (r0 == r2) goto Lcf
                Lca:
                    com.bytedance.android.live.revenue.platform.hybrid.impl.shareview.RevShareViewUI r0 = r9.a
                    r0.onNativeSizeChanged(r3, r2)
                Lcf:
                    android.graphics.Point r0 = r9.b
                    r0.x = r3
                    r0.y = r2
                    if (r3 == r4) goto Le3
                Ld7:
                    if (r2 != r4) goto Ldf
                    com.bytedance.android.live.revenue.platform.hybrid.impl.shareview.RevShareViewUI r0 = r9.a
                    int r2 = r0.getHeight()
                Ldf:
                    r9.setMeasuredDimension(r3, r2)
                    return
                Le3:
                    com.bytedance.android.live.revenue.platform.hybrid.impl.shareview.RevShareViewUI r0 = r9.a
                    int r3 = r0.getWidth()
                    goto Ld7
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0O59.onMeasure(int, int):void");
            }

            @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.ViewGroup, android.view.View
            public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
                super.onLayout(z, i, i2, i3, i4);
                this.a.layout();
            }
        };
        return new AndroidView(context, this) { // from class: X.0O56
            public final C0O59 a;

            @Override // android.view.ViewGroup
            public final void removeViewAt(int i) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(this.a, i);
            }

            @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.b.a.l.rev1.pla.hy.im.shareview.RevShareViewUI$LynxViewProxy", "com_bytedance_android_live_revenue_platform_hybrid_impl_shareview_RevShareViewUI$LynxViewProxy_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(this, "shareUI");
                C0O59 c0o59 = this.container;
                if (c0o59 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("container");
                    c0o59 = null;
                }
                this.a = c0o59;
            }

            @Override // android.view.ViewGroup
            public final void addView(View child, int i, ViewGroup.LayoutParams params) {
                Intrinsics.checkNotNullParameter(child, "child");
                Intrinsics.checkNotNullParameter(params, "params");
                if (getChildCount() != 1) {
                    addView(child, i, new ViewGroup.LayoutParams(-1, -1));
                    return;
                }
                throw new Error("rev-share-view can only has one child");
            }
        };
    }

    @LynxProp(name = "share-id")
    public final void setShareId(String str) {
        String str2 = this.shareId;
        if (str2 != null) {
            if (Intrinsics.areEqual(str, str2)) {
            } else {
                throw new Error("share-id cannot be changed");
            }
        } else {
            if (str == null) {
                return;
            }
            this.shareId = str;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RevShareViewUI(final LynxContext lynxContext) {
        super(lynxContext);
        Intrinsics.checkNotNullParameter(lynxContext, "lynxContext");
        this.shareService$delegate = LazyKt__LazyJVMKt.lazy(new AObjectS51S0000000_49(8));
        this.sharer$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.1Ejs
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RevShareViewUI.sharer_delegate$lambda$1(this.a, lynxContext);
            }
        });
        this.eventDispatcher = new TouchEventDispatcher(lynxContext.getLynxUIOwner());
    }

    @LynxProp(name = "load-state")
    public final void setLoadState(Dynamic loadState) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(loadState, "loadState");
        try {
            objCreateFailure = loadState.asMap();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rev1.pla.hy.im.shareview.RevShareViewUI", "setLoadState", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        C0O59 c0o59 = null;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        ReadableMap readableMap = (ReadableMap) objCreateFailure;
        if (readableMap == null) {
            return;
        }
        String string = readableMap.getString("state", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        int i = readableMap.getInt("code", 0);
        String string2 = readableMap.getString("message", "unknown error");
        if (Intrinsics.areEqual(string, "loaded")) {
            InterfaceC21068717Qc shareService = getShareService();
            String str = this.shareId;
            Intrinsics.checkNotNull(str);
            C0O59 c0o592 = this.container;
            if (c0o592 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("container");
            } else {
                c0o59 = c0o592;
            }
            Result.m1866constructorimpl(c0o59);
            shareService.Kq0(c0o59, str);
            return;
        }
        if (!Intrinsics.areEqual(string, "failed")) {
            return;
        }
        InterfaceC21068717Qc shareService2 = getShareService();
        String str2 = this.shareId;
        Intrinsics.checkNotNull(str2);
        LoadFailCode.Companion.getClass();
        LoadFailCode loadFailCode = LoadFailCode.map.get(Integer.valueOf(i));
        Intrinsics.checkNotNull(loadFailCode);
        Intrinsics.checkNotNull(string2);
        Object objCreateFailure2 = ResultKt.createFailure(new ShareViewLoadError(loadFailCode, string2));
        Result.m1866constructorimpl(objCreateFailure2);
        shareService2.Kq0(objCreateFailure2, str2);
    }

    public static final C17RU sharer_delegate$lambda$1(RevShareViewUI revShareViewUI, LynxContext lynxContext) {
        InterfaceC21068717Qc shareService = revShareViewUI.getShareService();
        Context context = lynxContext.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C17RU c17ruXH = shareService.XH(context);
        Intrinsics.checkNotNull(c17ruXH);
        return c17ruXH;
    }

    public final void onNativeSizeChanged(int i, int i2) {
        Map<String, EventsListener> events = getEvents();
        if (events != null && events.containsKey("nativesizechange")) {
            LynxCustomEvent lynxCustomEvent = new LynxCustomEvent(getSign(), "nativesizechange");
            lynxCustomEvent.addDetail("width", Integer.valueOf(i));
            lynxCustomEvent.addDetail("height", Integer.valueOf(i2));
            lynxCustomEvent.addDetail("now", Long.valueOf(System.currentTimeMillis()));
            getLynxContext().getEventEmitter().sendCustomEvent(lynxCustomEvent);
            return;
        }
        C21223317um.LIZ("ShareView", "onNativeSizeChanged failed");
    }
}
