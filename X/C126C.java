package X;

import Y.ACListenerS1S0400000_2;
import Y.ACListenerS4S0300000_2;
import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.hybrid.GamecpSubscriberJsEvent;
import com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CGLynxContainerLevel;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CGLynxContainerLifeCycle;
import com.bytedance.gamecp.cloudgame_impl.hybrid.LynxLoadStatus;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.126C, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C126C extends FrameLayout {
    public static final /* synthetic */ int p = 0;
    public final String a;
    public final C126B b;
    public HybridCard c;
    public final ConcurrentLinkedQueue<InterfaceC197516129n> d;
    public Function0<Unit> e;
    public CompositeDisposable f;
    public volatile LynxLoadStatus g;
    public volatile boolean h;
    public final ConcurrentLinkedQueue<Pair<String, JSONObject>> i;
    public boolean j;
    public Integer k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public C197397124y f4002m;
    public WeakReference<InterfaceC197519129q> n;
    public long o;

    public final C126B getCgLynxConfig() {
        return this.b;
    }

    public final String getCgLynxId() {
        return this.a;
    }

    public final LynxLoadStatus getLoadStatus() {
        return this.g;
    }

    public final HybridCard getLynxView() {
        return this.c;
    }

    public final void LJFF() {
        HybridCard hybridCard = this.c;
        if (hybridCard != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, hybridCard);
            hybridCard.release();
        }
        this.c = null;
        this.d.clear();
        this.h = false;
        this.i.clear();
        this.f.dispose();
        this.j = true;
    }

    public final void setLynxTracker(C197397124y c197397124y) {
        this.f4002m = c197397124y;
    }

    public final void setLynxReadyAction(Function0<Unit> lynxReadyAction) {
        Intrinsics.checkNotNullParameter(lynxReadyAction, "lynxReadyAction");
        this.e = lynxReadyAction;
    }

    public final void setLynxLifeCycleDispatcher(InterfaceC197519129q interfaceC197519129q) {
        if (interfaceC197519129q != null) {
            this.n = new WeakReference<>(interfaceC197519129q);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.b.LIZJ) {
            return super.dispatchTouchEvent(ev);
        }
        return false;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.g.cl.hy.cgl", "com_bytedance_gamecp_cloudgame_impl_hybrid_CGLynxCard_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final synchronized void LIZ(InterfaceC197516129n interfaceC197516129n) {
        int i = C197447126w.LIZ[this.g.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (interfaceC197516129n != null) {
                    String tag = interfaceC197516129n.getTag();
                    if (tag == null) {
                        this.d.add(interfaceC197516129n);
                    } else {
                        Iterator<InterfaceC197516129n> it = this.d.iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                        while (it.hasNext()) {
                            if (Intrinsics.areEqual(tag, it.next().getTag())) {
                                it.remove();
                            }
                        }
                        this.d.add(interfaceC197516129n);
                    }
                }
            } else if (interfaceC197516129n != null) {
                interfaceC197516129n.LIZIZ(this.k, this.l);
            }
        } else if (interfaceC197516129n != null) {
            interfaceC197516129n.onLoadSuccess();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0011 A[Catch: all -> 0x0043, PHI: r7
      0x0011: PHI (r7v3 android.view.ViewGroup) = (r7v0 android.view.ViewGroup), (r7v2 android.view.ViewGroup) binds: [B:3:0x0003, B:7:0x000f] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0043, blocks: (B:4:0x0005, B:6:0x000d, B:17:0x003d, B:8:0x0011, B:10:0x0018, B:12:0x002a, B:14:0x0032), top: B:22:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ(android.view.ViewGroup r7) {
        /*
            r6 = this;
            r2 = 0
            java.lang.String r5 = "CloudGameLynxCard"
            if (r7 != 0) goto L11
            android.view.ViewParent r7 = r6.getParent()     // Catch: java.lang.Throwable -> L43
            boolean r0 = r7 instanceof android.view.ViewGroup     // Catch: java.lang.Throwable -> L43
            if (r0 == 0) goto L3d
            android.view.ViewGroup r7 = (android.view.ViewGroup) r7     // Catch: java.lang.Throwable -> L43
            if (r7 == 0) goto L3d
        L11:
            int r1 = r7.indexOfChild(r6)     // Catch: java.lang.Throwable -> L43
            r0 = -1
            if (r1 == r0) goto L3d
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(r7, r6)     // Catch: java.lang.Throwable -> L43
            java.lang.String r1 = "cg.onLynxContainerLifeCycle"
            com.bytedance.gamecp.cloudgame_impl.hybrid.CGLynxContainerLifeCycle r0 = com.bytedance.gamecp.cloudgame_impl.hybrid.CGLynxContainerLifeCycle.DETACH_LYNX     // Catch: java.lang.Throwable -> L43
            int r0 = r0.getValue()     // Catch: java.lang.Throwable -> L43
            r6.LJII(r0, r1, r2)     // Catch: java.lang.Throwable -> L43
            java.lang.ref.WeakReference<X.129q> r0 = r6.n     // Catch: java.lang.Throwable -> L43
            if (r0 == 0) goto L3b
            java.lang.Object r2 = r0.get()     // Catch: java.lang.Throwable -> L43
            X.129q r2 = (X.InterfaceC197519129q) r2     // Catch: java.lang.Throwable -> L43
            if (r2 == 0) goto L3b
            java.lang.String r1 = r6.a     // Catch: java.lang.Throwable -> L43
            X.126B r0 = r6.b     // Catch: java.lang.Throwable -> L43
            java.lang.String r0 = r0.LIZ     // Catch: java.lang.Throwable -> L43
            r2.LJJIJLIJ(r1, r0)     // Catch: java.lang.Throwable -> L43
        L3b:
            r0 = 1
            return r0
        L3d:
            java.lang.String r0 = "fail to detach lynx view, lynx view is not in the parent View"
            X.C197347123a.LIZLLL(r5, r0)     // Catch: java.lang.Throwable -> L43
            goto L64
        L43:
            r4 = move-exception
            java.lang.String r3 = "c.b.g.cl.hy.cgl"
            java.lang.String r2 = "det4lyv"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "fail to detach lynx view, lynx token: "
            r1.append(r0)
            java.lang.String r0 = r6.a
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C197347123a.LIZIZ(r5, r0, r4)
        L64:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C126C.LIZJ(android.view.ViewGroup):boolean");
    }

    public final void LIZLLL(InterfaceC197516129n interfaceC197516129n) {
        Object obj;
        LynxLoadStatus lynxLoadStatus = this.g;
        LynxLoadStatus lynxLoadStatus2 = LynxLoadStatus.LOADING;
        if (lynxLoadStatus == lynxLoadStatus2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("already loading lynx schema: ");
            sb.append(this.b.LIZ);
            C197347123a.LIZLLL("CloudGameLynxCard", StringBuilderCache.release(sb));
            return;
        }
        this.o = System.currentTimeMillis();
        C197397124y c197397124y = this.f4002m;
        if (c197397124y != null) {
            C126B c126b = this.b;
            String schema = c126b.LIZ;
            boolean z = c126b.LJIIJ;
            boolean z2 = c126b.LJII;
            Intrinsics.checkNotNullParameter(schema, "schema");
            C124W c124w = c197397124y.LIZ;
            Pair[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to("lynx_schema", schema);
            String str = ProfileManager.VERSION;
            if (!z) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            pairArr[1] = TuplesKt.to("is_preload", obj);
            if (!z2) {
                str = "0";
            }
            pairArr[2] = TuplesKt.to("cache_enabled", str);
            c124w.LJL("dygame_tech_cg_lynx_start_load", MapsKt__MapsKt.mapOf(pairArr));
        }
        this.g = lynxLoadStatus2;
        this.h = false;
        this.j = false;
        Uri.Builder builderBuildUpon = Uri.parse(this.b.LIZ).buildUpon();
        for (Map.Entry<String, String> entry : this.b.LIZLLL.entrySet()) {
            builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        builderBuildUpon.appendQueryParameter("cg_lynx_id", this.a);
        Uri uriBuild = builderBuildUpon.build();
        LIZ(interfaceC197516129n);
        if (this.f.isDisposed()) {
            this.f = new CompositeDisposable();
        }
        Observable<GamecpSubscriberJsEvent> observableObserveOn = HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("cg.onLynxViewReady").observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        AnonymousClass1208.LIZ(AnonymousClass1208.LIZJ(observableObserveOn, new ALambdaS923S0100000_39(this, 418)), this.f);
        IBrowserService browserService = HostProxy.getHostService().getBrowserService();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Intrinsics.checkNotNull(uriBuild);
        HybridCard hybridCard = browserService.getHybridCard(context, uriBuild, new CommonLifecycle() { // from class: X.126D
            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadSuccess(View view) {
                InterfaceC197519129q interfaceC197519129q;
                C126C c126c = this.LIZ;
                String str2 = c126c.getCgLynxConfig().LIZ;
                synchronized (c126c) {
                    LynxLoadStatus lynxLoadStatus3 = c126c.g;
                    LynxLoadStatus lynxLoadStatus4 = LynxLoadStatus.SUCCESS;
                    if (lynxLoadStatus3 == lynxLoadStatus4) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("already loadSuccess schema: ");
                        sb2.append(str2);
                        C197347123a.LIZLLL("CloudGameLynxCard", StringBuilderCache.release(sb2));
                        return;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onLoadSuccess schema: ");
                    sb3.append(str2);
                    C197347123a.LIZLLL("CloudGameLynxCard", StringBuilderCache.release(sb3));
                    c126c.g = lynxLoadStatus4;
                    while (!c126c.d.isEmpty()) {
                        InterfaceC197516129n interfaceC197516129nPoll = c126c.d.poll();
                        if (interfaceC197516129nPoll != null) {
                            interfaceC197516129nPoll.onLoadSuccess();
                        }
                    }
                    WeakReference<InterfaceC197519129q> weakReference = c126c.n;
                    if (weakReference != null && (interfaceC197519129q = weakReference.get()) != null) {
                        interfaceC197519129q.LJIIIZ(c126c.a, c126c.b.LIZ);
                    }
                    C197397124y c197397124y2 = c126c.f4002m;
                    if (c197397124y2 != null) {
                        c197397124y2.LIZJ(c126c.b.LIZ, System.currentTimeMillis() - c126c.o, true, null, null);
                    }
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final boolean onFallback(int i, String errorMessage) {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                C126C c126c = this.LIZ;
                c126c.LJ(Integer.valueOf(i), c126c.getCgLynxConfig().LIZ, errorMessage);
                return super.onFallback(i, errorMessage);
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadFail(View view, String str2, String str3) {
                C126C c126c = this.LIZ;
                c126c.LJ(null, c126c.getCgLynxConfig().LIZ, str3);
            }
        });
        this.c = hybridCard;
        if (hybridCard != null) {
            addView(hybridCard);
            hybridCard.load(null, null);
        }
    }

    public final void LIZIZ(ViewGroup parentView, ViewGroup.LayoutParams layoutParams) {
        InterfaceC197519129q interfaceC197519129q;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        try {
            ViewParent parent = getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this);
            }
            parentView.addView(this, layoutParams);
            LJII(CGLynxContainerLifeCycle.ATTACH_LYNX.getValue(), "cg.onLynxContainerLifeCycle", null);
            WeakReference<InterfaceC197519129q> weakReference = this.n;
            if (weakReference != null && (interfaceC197519129q = weakReference.get()) != null) {
                interfaceC197519129q.LJJIJIIJI(this.a, this.b.LIZ);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.hy.cgl", "attlyv", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fail to attach lynx view, lynx token: ");
            sb.append(this.a);
            C197347123a.LIZIZ("CloudGameLynxCard", StringBuilderCache.release(sb), th);
        }
    }

    public final void LJI(String eventName, JSONObject data) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.g != LynxLoadStatus.FAILED && !this.j) {
            try {
                Result.m1866constructorimpl(data.put("cgLynxId", this.a));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.g.cl.hy.cgl", "senjsbeafrea2", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            if (this.h) {
                HybridCard hybridCard = this.c;
                if (hybridCard != null) {
                    hybridCard.sendJsEvent(eventName, data);
                    return;
                }
                return;
            }
            this.i.add(new Pair<>(eventName, data));
        }
    }

    public final void LJIIIIZZ(InterfaceC197516129n reloadListener, InterfaceC1272504rg fallBackPageListener) throws Throwable {
        Intrinsics.checkNotNullParameter(reloadListener, "reloadListener");
        Intrinsics.checkNotNullParameter(fallBackPageListener, "fallBackPageListener");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d1378, this, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.v6n), new ACListenerS1S0400000_2(fallBackPageListener, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, reloadListener, this, 5));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.h6g), new ACListenerS4S0300000_2(fallBackPageListener, this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, 30));
        addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new FrameLayout.LayoutParams(-1, -1));
    }

    public final void LJII(int i, String eventName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("type", i);
            Result.m1866constructorimpl(jSONObject2.put("data", jSONObject));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.hy.cgl", "senlylifcye", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        LJI(eventName, jSONObject2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C126C(Context context, String cgLynxId, C126B cgLynxConfig) {
        boolean z;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cgLynxId, "cgLynxId");
        Intrinsics.checkNotNullParameter(cgLynxConfig, "cgLynxConfig");
        this.a = cgLynxId;
        this.b = cgLynxConfig;
        this.d = new ConcurrentLinkedQueue<>();
        this.f = new CompositeDisposable();
        this.g = LynxLoadStatus.INIT;
        this.i = new ConcurrentLinkedQueue<>();
        CGLynxContainerLevel cGLynxContainerLevel = cgLynxConfig.LJ;
        if (cGLynxContainerLevel != CGLynxContainerLevel.GAME_PLAY_LAYER && cGLynxContainerLevel != CGLynxContainerLevel.OVERLAY_VIEW_LAYER) {
            z = false;
        } else {
            z = true;
        }
        if (C129D.LIZ.getValue().LIZJ() && z) {
            setWillNotDraw(false);
        }
    }

    public final synchronized void LJ(Integer num, String str, String str2) {
        InterfaceC197519129q interfaceC197519129q;
        LynxLoadStatus lynxLoadStatus = this.g;
        LynxLoadStatus lynxLoadStatus2 = LynxLoadStatus.FAILED;
        if (lynxLoadStatus == lynxLoadStatus2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("already loadFailed schema: ");
            sb.append(str);
            C197347123a.LIZLLL("CloudGameLynxCard", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onLoadFailed schema: ");
        sb2.append(str);
        C197347123a.LIZLLL("CloudGameLynxCard", StringBuilderCache.release(sb2));
        this.g = lynxLoadStatus2;
        this.k = num;
        this.l = str2;
        while (!this.d.isEmpty()) {
            InterfaceC197516129n interfaceC197516129nPoll = this.d.poll();
            if (interfaceC197516129nPoll != null) {
                interfaceC197516129nPoll.LIZIZ(num, str2);
            }
        }
        WeakReference<InterfaceC197519129q> weakReference = this.n;
        if (weakReference != null && (interfaceC197519129q = weakReference.get()) != null) {
            interfaceC197519129q.LJJJJJ(this.a, this.b.LIZ);
        }
        LJFF();
        C197397124y c197397124y = this.f4002m;
        if (c197397124y != null) {
            c197397124y.LIZJ(this.b.LIZ, System.currentTimeMillis() - this.o, false, num, str2);
        }
    }
}
