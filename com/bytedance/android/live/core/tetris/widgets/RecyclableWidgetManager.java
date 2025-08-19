package com.bytedance.android.live.core.tetris.widgets;

import X.AnonymousClass0637;
import X.C06LN;
import X.C06LW;
import X.C1637006Mj;
import X.C187O;
import X.C187P;
import X.C187Q;
import X.C668520Q3z;
import X.InterfaceC2272471DqM;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.cmc.CMCIdentifyGen;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.performance.fwatchdog.WidgetFrameworkOptHelper;
import com.bytedance.android.live.core.tetris.ComponentManagerABHelper;
import com.bytedance.android.live.core.tetris.layout.IViewPool;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.NitaInflateUtil;
import com.bytedance.android.livesdk.config.LiveWidgetMonitorConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.ies.sdk.widgets.perf.WidgetPerfManager;
import com.bytedance.ies.sdk.widgets.priority.ContinueLoadTask;
import com.bytedance.ies.sdk.widgets.priority.GroupSchedule;
import com.bytedance.ies.sdk.widgets.priority.ILoadTask;
import com.bytedance.livesdk.preview.merge.AbsMergeWidget;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;

/* loaded from: classes46.dex */
public class RecyclableWidgetManager extends WidgetManager implements C06LN {
    public static final C187P h = new C06LW() { // from class: X.187P
        @Override // X.C06LW
        public final <T extends C187Q> T LIZ(Class<T> cls) {
            try {
                return cls.newInstance();
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.tet.wid.RecyclableWidgetManager$1", "pro12", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                throw new RuntimeException(e);
            } catch (InstantiationException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.co.tet.wid.RecyclableWidgetManager$1", "pro12", "java/lang/InstantiationException", ProfileManager.VERSION);
                throw new RuntimeException(e2);
            }
        }
    };
    public InterfaceC2272471DqM d;
    public C1637006Mj g;
    public IViewPool mViewPool;
    public C06LW c = h;
    public final AnonymousClass0637 e = new AnonymousClass0637();
    public boolean f = false;

    public boolean asyncTaskEmpty() {
        return this.e.LIZ.isEmpty();
    }

    @Override // com.bytedance.ies.sdk.widgets.WidgetManager
    public final WidgetManager createSubWidgetManager() {
        RecyclableWidgetManager recyclableWidgetManagerGV = GV(this, this.contentView);
        recyclableWidgetManagerGV.setDataCenter(this.dataCenter);
        recyclableWidgetManagerGV.setWidgetConfigHandler(this.widgetConfigHandler);
        recyclableWidgetManagerGV.IV(this.d);
        recyclableWidgetManagerGV.c = C187O.LIZJ();
        recyclableWidgetManagerGV.mViewPool = this.mViewPool;
        return recyclableWidgetManagerGV;
    }

    @Override // androidx.fragment.app.Fragment, androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        if (ComponentManagerABHelper.LIZ() && ComponentManagerABHelper.LJ().getEnableWidgetManagerLifecycleDelegate()) {
            if (this.g == null) {
                this.g = new C1637006Mj(super.getLifecycle());
            }
            return this.g;
        }
        return super.getLifecycle();
    }

    @Override // com.bytedance.ies.sdk.widgets.WidgetManager, androidx.fragment.app.Fragment
    public final void onDestroy() {
        Fragment fragment;
        if ((this.f || C668520Q3z.LIZ.getValue().LIZ()) && (fragment = this.parentFragment) != null && fragment.getFragmentManager() != null) {
            this.parentFragment.getFragmentManager().unregisterFragmentLifecycleCallbacks(this.parentDestroyedCallback);
        }
        super.onDestroy();
    }

    public final void onScreenRotation() {
        C187Q c187qRemove;
        if (!(this.c instanceof C187O)) {
            return;
        }
        for (Widget widget : this.widgets) {
            if (widget instanceof LiveRecyclableWidget) {
                LiveRecyclableWidget liveRecyclableWidget = (LiveRecyclableWidget) widget;
                if (!liveRecyclableWidget.isRecyclableOnRotation()) {
                    C187O c187o = (C187O) this.c;
                    Class<?> cls = liveRecyclableWidget.getClass();
                    if (c187o.LIZJ) {
                        WeakReference<C187Q> weakReferenceRemove = c187o.LIZIZ.remove(cls);
                        if (weakReferenceRemove != null) {
                            c187qRemove = weakReferenceRemove.get();
                        }
                    } else {
                        c187qRemove = c187o.LIZ.remove(cls);
                    }
                    if (c187qRemove != null) {
                        c187qRemove.clearAfterDestroyed();
                    }
                }
            }
        }
    }

    @Override // X.C06LN
    public final void KI(AbsMergeWidget absMergeWidget) {
        unload(absMergeWidget);
    }

    @Override // com.bytedance.ies.sdk.widgets.WidgetManager, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        onScreenRotation();
    }

    public static void uV(Widget widget) {
        if (widget instanceof AbsMergeWidget) {
            ((AbsMergeWidget) widget).setLoadedEnvironment(AbsMergeWidget.MergeWidgetEnvironment.LIVE);
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.WidgetManager
    public final void continueLoad(Widget widget) {
        super.continueLoad(widget);
        InterfaceC2272471DqM interfaceC2272471DqM = this.d;
        if (interfaceC2272471DqM != null) {
            interfaceC2272471DqM.LJ(widget);
        }
    }

    @Override // X.C06LN
    public final void vp(AbsMergeWidget absMergeWidget) {
        if (absMergeWidget != null) {
            absMergeWidget.setMergeWidgetManager(this);
            uV(absMergeWidget);
            load(absMergeWidget);
        }
    }

    public final void IV(InterfaceC2272471DqM interfaceC2272471DqM) {
        LiveWidgetMonitorConfig config;
        if (interfaceC2272471DqM != null && LiveWidgetMonitorSwitch.LIZ() && (config = LiveWidgetMonitorSwitch.getConfig()) != null && config.getEnableWidgetLoadStateObserver()) {
            this.d = interfaceC2272471DqM;
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.WidgetManager
    public final void mayInsertHandlerQueue(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (WidgetFrameworkOptHelper.LIZIZ()) {
            GlobalHandler.LIZJ(runnable);
        } else {
            GlobalHandler.post(CMCIdentifyGen.genRoomIdentify(this.dataCenter), runnable);
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.WidgetManager
    public final void mayInsertHighPriorityHandlerQueue(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (WidgetFrameworkOptHelper.LIZIZ()) {
            GlobalHandler.LIZLLL(runnable);
        } else {
            GlobalHandler.post(CMCIdentifyGen.genRoomIdentify(this.dataCenter), runnable);
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.WidgetManager
    public final void onLoadByAsync(Widget widget) {
        if (widget instanceof LiveRecyclableWidget) {
            ((LiveRecyclableWidget) widget).setPreload(Boolean.TRUE);
        }
        AnonymousClass0637 anonymousClass0637 = this.e;
        if (anonymousClass0637.LIZIZ == null) {
            anonymousClass0637.LIZ.add(widget);
        }
    }

    @Override // X.C06LN
    public final <T extends C187Q> T tp(Class<T> cls) {
        if (LiveRecyclableWidget.class.isAssignableFrom(cls)) {
            LiveRecyclableWidget liveRecyclableWidget = (LiveRecyclableWidget) this.c.LIZ(cls);
            liveRecyclableWidget.setMergeWidgetManager(this);
            return liveRecyclableWidget;
        }
        return null;
    }

    @Override // com.bytedance.ies.sdk.widgets.WidgetManager
    public final void onLoadSuccessByAsync(Widget widget) {
        Runnable runnable;
        if (widget instanceof LiveRecyclableWidget) {
            ((LiveRecyclableWidget) widget).setPreload(Boolean.FALSE);
        }
        AnonymousClass0637 anonymousClass0637 = this.e;
        anonymousClass0637.LIZ.remove(widget);
        if (anonymousClass0637.LIZ.isEmpty() && (runnable = anonymousClass0637.LIZIZ) != null) {
            runnable.run();
            anonymousClass0637.LIZIZ = null;
        }
    }

    public final void BV(int i, Class cls) {
        wV(i, cls, false, null);
    }

    public final <T extends LiveRecyclableWidget> T vV(int i, Class<T> cls) {
        return (T) wV(i, cls, true, null);
    }

    public static RecyclableWidgetManager GV(Fragment fragment, View view) {
        RecyclableWidgetManager recyclableWidgetManager = new RecyclableWidgetManager();
        recyclableWidgetManager.config(null, fragment, view, fragment.getContext(), WidgetFrameworkOptHelper.LIZLLL());
        return recyclableWidgetManager;
    }

    public static RecyclableWidgetManager of(FragmentActivity fragmentActivity, View view) {
        RecyclableWidgetManager recyclableWidgetManager = new RecyclableWidgetManager();
        recyclableWidgetManager.config(fragmentActivity, null, view, fragmentActivity, WidgetFrameworkOptHelper.LIZLLL());
        return recyclableWidgetManager;
    }

    @Override // com.bytedance.ies.sdk.widgets.WidgetManager
    public final WidgetManager load(int i, Widget widget, boolean z) {
        load((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, i), widget, z);
        return this;
    }

    @Override // com.bytedance.ies.sdk.widgets.WidgetManager
    public final WidgetManager load(ViewGroup viewGroup, Widget widget, boolean z) {
        if (widget instanceof LiveRecyclableWidget) {
            FV(viewGroup, (LiveRecyclableWidget) widget, z, null);
            return this;
        }
        InterfaceC2272471DqM interfaceC2272471DqM = this.d;
        if (interfaceC2272471DqM != null) {
            interfaceC2272471DqM.LIZIZ(widget);
        }
        uV(widget);
        super.load(viewGroup, widget, z);
        return this;
    }

    public final LiveRecyclableWidget zV(Class cls, boolean z, boolean z2) {
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ca3);
        LiveRecyclableWidget liveRecyclableWidget = (LiveRecyclableWidget) this.c.LIZ(cls);
        FV(viewGroup, liveRecyclableWidget, z, null);
        return liveRecyclableWidget;
    }

    public final <T extends LiveRecyclableWidget> T EV(Class<T> cls, final boolean z, final boolean z2) {
        final T t2 = (T) this.c.LIZ(cls);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load widget:");
        sb.append(t2.getClass().getCanonicalName());
        sb.append("@");
        sb.append(t2.hashCode());
        sb.append(", async: ");
        sb.append(z);
        ALogger.i("【widget】", StringBuilderCache.release(sb));
        t2.setWidgetCallback(this.widgetCallback);
        t2.context = this.context;
        t2.dataCenter = this.dataCenter;
        t2.setStatusAsync(z);
        t2.setStatusRecycle(true);
        t2.setStatusHasUI(false);
        WidgetPerfManager.getInstance().onPerfStart(t2, "onLoad");
        WidgetManager.IWidgetConfigHandler iWidgetConfigHandler = this.widgetConfigHandler;
        if (iWidgetConfigHandler != null) {
            iWidgetConfigHandler.onLoad(t2);
        }
        GroupSchedule.getInstance().enqueueLoad(t2, new ILoadTask<Object>() { // from class: X.1DqC
            public final /* synthetic */ WidgetManager.LoadCallback LIZLLL = null;

            @Override // com.bytedance.ies.sdk.widgets.priority.ILoadTask
            public final Object run() {
                final RecyclableWidgetManager recyclableWidgetManager = this.LJ;
                final LiveRecyclableWidget liveRecyclableWidget = t2;
                boolean z3 = z;
                boolean z4 = z2;
                InterfaceC2272471DqM interfaceC2272471DqM = recyclableWidgetManager.d;
                if (interfaceC2272471DqM != null) {
                    interfaceC2272471DqM.LIZIZ(liveRecyclableWidget);
                }
                if (z3) {
                    WidgetPerfManager.getInstance().onPerfStart(liveRecyclableWidget, "inflate");
                    recyclableWidgetManager.onLoadByAsync(liveRecyclableWidget);
                    if (z4) {
                        recyclableWidgetManager.mayInsertHighPriorityHandlerQueue(new ContinueLoadTask(liveRecyclableWidget, new Runnable() { // from class: X.1DqD
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                WidgetPerfManager.getInstance().onPerfEnd(liveRecyclableWidget, "inflate");
                                recyclableWidgetManager.onLoadSuccessByAsync(liveRecyclableWidget);
                                LiveRecyclableWidget liveRecyclableWidget2 = liveRecyclableWidget;
                                if (liveRecyclableWidget2.dataCenter != null) {
                                    recyclableWidgetManager.continueLoad(liveRecyclableWidget2);
                                }
                            }
                        }));
                    } else {
                        recyclableWidgetManager.mayInsertHandlerQueue(new ContinueLoadTask(liveRecyclableWidget, new Runnable() { // from class: X.1DqE
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                WidgetPerfManager.getInstance().onPerfEnd(liveRecyclableWidget, "inflate");
                                recyclableWidgetManager.onLoadSuccessByAsync(liveRecyclableWidget);
                                LiveRecyclableWidget liveRecyclableWidget2 = liveRecyclableWidget;
                                if (liveRecyclableWidget2.dataCenter != null) {
                                    recyclableWidgetManager.continueLoad(liveRecyclableWidget2);
                                }
                            }
                        }));
                    }
                } else {
                    GroupSchedule.getInstance().enqueueContinueLoad(liveRecyclableWidget, new Runnable() { // from class: X.1DqK
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            recyclableWidgetManager.continueLoad(liveRecyclableWidget);
                        }
                    });
                }
                WidgetPerfManager.getInstance().onPerfEnd(liveRecyclableWidget, "onLoad");
                WidgetManager.LoadCallback loadCallback = this.LIZLLL;
                if (loadCallback != null) {
                    loadCallback.onLoaded(t2);
                }
                return t2;
            }
        });
        return t2;
    }

    public final void HV(LiveRecyclableWidget liveRecyclableWidget, ViewGroup viewGroup, View view) {
        WidgetPerfManager.getInstance().onPerfEnd(liveRecyclableWidget, "inflate");
        onLoadSuccessByAsync(liveRecyclableWidget);
        if (!isRemoving() && !isDetached() && getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
            if (liveRecyclableWidget.widgetCallback == this.widgetCallback) {
                if (isAdded()) {
                    continueLoad(liveRecyclableWidget, viewGroup, view);
                    return;
                } else {
                    ALogger.i("RecyclableWidgetManager", "fragment is not add, so intercept");
                    return;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("abort load, opt: ");
            sb.append(true);
            ALogger.i("RecyclableWidgetManager", StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.WidgetManager
    public void continueLoad(Widget widget, ViewGroup viewGroup, View view) {
        if (widget.containerView == null) {
            InterfaceC2272471DqM interfaceC2272471DqM = this.d;
            if (interfaceC2272471DqM != null) {
                interfaceC2272471DqM.LJ(widget);
                return;
            }
            return;
        }
        if (view != null) {
            UIUtils.detachFromParent(view);
        }
        try {
            super.continueLoad(widget, viewGroup, view);
            InterfaceC2272471DqM interfaceC2272471DqM2 = this.d;
            if (interfaceC2272471DqM2 != null) {
                interfaceC2272471DqM2.LJ(widget);
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.tet.wid.rec55", "con20lo", "java/lang/IllegalStateException", ProfileManager.VERSION);
            StringBuilder sb = new StringBuilder("contentView: ");
            sb.append(view);
            sb.append('\n');
            if (view != null) {
                sb.append("real parent: ");
                sb.append(view.getParent());
                sb.append('\n');
            }
            sb.append("target parent: ");
            sb.append(viewGroup);
            sb.append("\nwidget: ");
            sb.append(widget.getClass().getName());
            throw new IllegalStateException(sb.toString(), e);
        }
    }

    public final void AV(int i, Widget widget, boolean z, boolean z2) {
        CV((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, i), widget, z, z2);
    }

    public final <T extends LiveRecyclableWidget> T wV(int i, Class<T> cls, boolean z, Object[] objArr) {
        return (T) xV((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, i), cls, z, objArr);
    }

    public final <T extends LiveRecyclableWidget> T xV(ViewGroup viewGroup, Class<T> cls, boolean z, Object[] objArr) {
        T t2 = (T) this.c.LIZ(cls);
        FV(viewGroup, t2, z, objArr);
        return t2;
    }

    @Override // X.C06LN
    public final void Ay(ViewGroup viewGroup, AbsMergeWidget absMergeWidget, boolean z, boolean z2) {
        if (absMergeWidget != null) {
            absMergeWidget.setMergeWidgetManager(this);
        }
        if (absMergeWidget instanceof LiveRecyclableWidget) {
            FV(viewGroup, (LiveRecyclableWidget) absMergeWidget, z, null);
            return;
        }
        InterfaceC2272471DqM interfaceC2272471DqM = this.d;
        if (interfaceC2272471DqM != null) {
            interfaceC2272471DqM.LIZIZ(absMergeWidget);
        }
        uV(absMergeWidget);
        super.load(viewGroup, absMergeWidget, z);
    }

    public final void CV(ViewGroup viewGroup, Widget widget, boolean z, boolean z2) {
        if (widget instanceof LiveRecyclableWidget) {
            FV(viewGroup, (LiveRecyclableWidget) widget, z, null);
            return;
        }
        InterfaceC2272471DqM interfaceC2272471DqM = this.d;
        if (interfaceC2272471DqM != null) {
            interfaceC2272471DqM.LIZIZ(widget);
        }
        uV(widget);
        super.load(viewGroup, widget, z);
    }

    public final void FV(final ViewGroup viewGroup, final LiveRecyclableWidget liveRecyclableWidget, final boolean z, Object[] objArr) {
        System.nanoTime();
        liveRecyclableWidget.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load widget:");
        sb.append(liveRecyclableWidget.getClass().getCanonicalName());
        sb.append("@");
        sb.append(liveRecyclableWidget.hashCode());
        sb.append(", async: ");
        sb.append(z);
        ALogger.i("【widget】", StringBuilderCache.release(sb));
        liveRecyclableWidget.setArgs(objArr);
        liveRecyclableWidget.setWidgetCallback(this.widgetCallback);
        liveRecyclableWidget.context = this.context;
        liveRecyclableWidget.dataCenter = this.dataCenter;
        liveRecyclableWidget.containerView = viewGroup;
        boolean z2 = false;
        liveRecyclableWidget.setMergeMode(false);
        liveRecyclableWidget.setStatusAsync(z);
        liveRecyclableWidget.setStatusRecycle(true);
        if (liveRecyclableWidget.getLayoutId() != 0) {
            z2 = true;
        }
        liveRecyclableWidget.setStatusHasUI(z2);
        uV(liveRecyclableWidget);
        WidgetPerfManager.getInstance().onPerfStart(liveRecyclableWidget, "onLoad");
        WidgetManager.IWidgetConfigHandler iWidgetConfigHandler = this.widgetConfigHandler;
        if (iWidgetConfigHandler != null) {
            iWidgetConfigHandler.onLoad(liveRecyclableWidget);
        }
        this.widgetViewGroupHashMap.put(liveRecyclableWidget, viewGroup);
        GroupSchedule.getInstance().enqueueLoad(liveRecyclableWidget, new ILoadTask<Object>() { // from class: X.1DqB
            public final /* synthetic */ boolean LIZLLL = false;
            public final /* synthetic */ WidgetManager.LoadCallback LJ = null;

            @Override // com.bytedance.ies.sdk.widgets.priority.ILoadTask
            public final Object run() throws Throwable {
                Activity activity;
                final RecyclableWidgetManager recyclableWidgetManager = this.LJFF;
                final ViewGroup viewGroup2 = viewGroup;
                final LiveRecyclableWidget liveRecyclableWidget2 = liveRecyclableWidget;
                boolean z3 = z;
                boolean z4 = this.LIZLLL;
                Context context = recyclableWidgetManager.context;
                if (context instanceof Activity) {
                    activity = (Activity) context;
                } else {
                    activity = null;
                }
                InterfaceC2272471DqM interfaceC2272471DqM = recyclableWidgetManager.d;
                if (interfaceC2272471DqM != null) {
                    interfaceC2272471DqM.LIZIZ(liveRecyclableWidget2);
                }
                if (liveRecyclableWidget2.isInitialized()) {
                    try {
                        if (WidgetFrameworkOptHelper.LIZ() && z3) {
                            WidgetPerfManager.getInstance().onPerfStart(liveRecyclableWidget2, "inflate");
                            recyclableWidgetManager.onLoadByAsync(liveRecyclableWidget2);
                            ContinueLoadTask continueLoadTask = new ContinueLoadTask(liveRecyclableWidget2, new Runnable() { // from class: X.1DqF
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    WidgetPerfManager.getInstance().onPerfEnd(liveRecyclableWidget2, "inflate");
                                    recyclableWidgetManager.onLoadSuccessByAsync(liveRecyclableWidget2);
                                    RecyclableWidgetManager recyclableWidgetManager2 = recyclableWidgetManager;
                                    LiveRecyclableWidget liveRecyclableWidget3 = liveRecyclableWidget2;
                                    recyclableWidgetManager2.continueLoad(liveRecyclableWidget3, viewGroup2, liveRecyclableWidget3.contentView);
                                }
                            });
                            if (!WidgetFrameworkOptHelper.LIZIZ()) {
                                GlobalHandler.post(CMCIdentifyGen.genRoomIdentify(liveRecyclableWidget2.dataCenter), continueLoadTask);
                            } else if (z4) {
                                GlobalHandler.LIZLLL(continueLoadTask);
                            } else {
                                GlobalHandler.LIZJ(continueLoadTask);
                            }
                        } else {
                            GroupSchedule.getInstance().enqueueContinueLoad(liveRecyclableWidget2, new Runnable() { // from class: X.0PnW
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    RecyclableWidgetManager recyclableWidgetManager2 = recyclableWidgetManager;
                                    LiveRecyclableWidget liveRecyclableWidget3 = liveRecyclableWidget2;
                                    recyclableWidgetManager2.continueLoad(liveRecyclableWidget3, viewGroup2, liveRecyclableWidget3.contentView);
                                }
                            });
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.co.tet.wid.rec55", "innlo", "java/lang/Exception", ProfileManager.VERSION);
                        throw new RuntimeException(recyclableWidgetManager.syncLayoutInflater.getContext().getResources().getClass().getName(), e);
                    }
                } else if (liveRecyclableWidget2.getLayoutId() != 0 && liveRecyclableWidget2.getLayoutView() == null) {
                    if (NitaInflateUtil.hasCachedView(liveRecyclableWidget2.getNitaTag(), liveRecyclableWidget2.getLayoutId()) && activity != null) {
                        final View viewLIZ = liveRecyclableWidget2.contentView;
                        if (viewLIZ == null) {
                            viewLIZ = NitaInflateUtil.LIZ(liveRecyclableWidget2.getNitaTag(), activity, liveRecyclableWidget2.getLayoutId(), viewGroup2);
                        }
                        GroupSchedule.getInstance().enqueueContinueLoad(liveRecyclableWidget2, new Runnable() { // from class: X.0QIb
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                recyclableWidgetManager.continueLoad(liveRecyclableWidget2, viewGroup2, viewLIZ);
                            }
                        });
                    } else if (z3) {
                        WidgetPerfManager.getInstance().onPerfStart(liveRecyclableWidget2, "inflate");
                        recyclableWidgetManager.onLoadByAsync(liveRecyclableWidget2);
                        if (liveRecyclableWidget2.contentView == null) {
                            recyclableWidgetManager.asyncLayoutInflater.inflate(liveRecyclableWidget2.getLayoutId(), viewGroup2, new AsyncLayoutInflater.OnInflateFinishedListener() { // from class: X.1DqG
                                @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
                                public final /* synthetic */ void onCancel(int i) {
                                    AsyncLayoutInflater.OnInflateFinishedListener.CC.$default$onCancel(this, i);
                                }

                                @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
                                public final void onInflateFinished(final View view, int i, ViewGroup viewGroup3) {
                                    final RecyclableWidgetManager recyclableWidgetManager2 = recyclableWidgetManager;
                                    final LiveRecyclableWidget liveRecyclableWidget3 = liveRecyclableWidget2;
                                    final ViewGroup viewGroup4 = viewGroup2;
                                    C187P c187p = RecyclableWidgetManager.h;
                                    recyclableWidgetManager2.getClass();
                                    GroupSchedule.getInstance().enqueueContinueLoad(liveRecyclableWidget3, new Runnable() { // from class: X.1DqL
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            recyclableWidgetManager2.HV(liveRecyclableWidget3, viewGroup4, view);
                                        }
                                    });
                                }
                            });
                        } else {
                            GlobalHandler.post(CMCIdentifyGen.genRoomIdentify(liveRecyclableWidget2.dataCenter), new ContinueLoadTask(liveRecyclableWidget2, new Runnable() { // from class: X.1DqJ
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    RecyclableWidgetManager recyclableWidgetManager2 = recyclableWidgetManager;
                                    LiveRecyclableWidget liveRecyclableWidget3 = liveRecyclableWidget2;
                                    recyclableWidgetManager2.HV(liveRecyclableWidget3, viewGroup2, liveRecyclableWidget3.contentView);
                                }
                            }));
                        }
                    } else {
                        IViewPool iViewPool = recyclableWidgetManager.mViewPool;
                        if (iViewPool != null && iViewPool.LIZ(liveRecyclableWidget2.getLayoutId())) {
                            if (!recyclableWidgetManager.isRemoving() && !recyclableWidgetManager.isDetached() && recyclableWidgetManager.getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED && recyclableWidgetManager.widgetCallback.getWidgetManager() == recyclableWidgetManager) {
                                GroupSchedule.getInstance().enqueueContinueLoad(liveRecyclableWidget2, new Runnable() { // from class: X.1DqH
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        RecyclableWidgetManager recyclableWidgetManager2 = recyclableWidgetManager;
                                        LiveRecyclableWidget liveRecyclableWidget3 = liveRecyclableWidget2;
                                        recyclableWidgetManager2.continueLoad(liveRecyclableWidget3, viewGroup2, recyclableWidgetManager2.mViewPool.LIZIZ(liveRecyclableWidget3.getLayoutId()));
                                    }
                                });
                            }
                        } else {
                            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = liveRecyclableWidget2.contentView;
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate == null) {
                                WidgetPerfManager.getInstance().onPerfStart(liveRecyclableWidget2, "inflate");
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(recyclableWidgetManager.syncLayoutInflater, liveRecyclableWidget2.getLayoutId(), viewGroup2, false);
                                WidgetPerfManager.getInstance().onPerfEnd(liveRecyclableWidget2, "inflate");
                            }
                            GroupSchedule.getInstance().enqueueContinueLoad(liveRecyclableWidget2, new Runnable() { // from class: X.0QIa
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    recyclableWidgetManager.continueLoad(liveRecyclableWidget2, viewGroup2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                                }
                            });
                        }
                    }
                } else {
                    GroupSchedule.getInstance().enqueueContinueLoad(liveRecyclableWidget2, new Runnable() { // from class: X.1DqI
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            RecyclableWidgetManager recyclableWidgetManager2 = recyclableWidgetManager;
                            LiveRecyclableWidget liveRecyclableWidget3 = liveRecyclableWidget2;
                            recyclableWidgetManager2.continueLoad(liveRecyclableWidget3, viewGroup2, liveRecyclableWidget3.getLayoutView());
                        }
                    });
                }
                WidgetPerfManager.getInstance().onPerfEnd(liveRecyclableWidget2, "onLoad");
                WidgetManager.LoadCallback loadCallback = this.LJ;
                if (loadCallback != null) {
                    loadCallback.onLoaded(liveRecyclableWidget2);
                }
                return liveRecyclableWidget2;
            }
        });
    }

    @Override // X.C06LN
    public final AbsMergeWidget sb(ViewGroup viewGroup, LiveRecyclableWidget liveRecyclableWidget, boolean z, boolean z2, Object[] objArr) {
        FV(viewGroup, liveRecyclableWidget, z, objArr);
        return liveRecyclableWidget;
    }
}
