package com.bytedance.android.live.core.tetris.widgets;

import X.C06KR;
import X.C06UU;
import X.C1617490s5I;
import X.C1631560sRz;
import X.C1634230sWI;
import X.C1634400sWZ;
import X.C1635006Lp;
import X.C924740a3x;
import X.C924760a3z;
import X.C924780a41;
import X.C924820a45;
import X.C945080aal;
import X.InterfaceC1617500s5J;
import X.InterfaceC1631180sRN;
import Y.AConsumerS119S0100000_32;
import android.animation.Animator;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.template.IExtraInfo;
import com.bytedance.android.livesdk.config.LiveWidgetMonitorConfig;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.logsdk.collect.data.ITrackData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.livesdk.preview.event.VHEvent;
import com.bytedance.livesdk.preview.merge.AbsMergeWidget;
import com.bytedance.livesdk.preview.merge.PreviewViewHolderStatus;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

@LiveWidgetRecord
/* loaded from: classes27.dex */
public abstract class LiveWidget extends AbsMergeWidget implements ITrackData, IExtraInfo {
    public CompositeDisposable compositeDisposable;
    public Map<String, String> extraInfo;
    public boolean isAppBackground;
    public C1631560sRz lifecycleTransformer;
    public PreviewState previewStatus = PreviewState.UNLOAD;
    public Animator showAnimator;
    public C945080aal transformer;
    public C1617490s5I widgetLifeCycleObserver;

    public enum PreviewState {
        LOADED,
        CREATED,
        STARTED,
        RESUMED,
        PAUSEED,
        STOPED,
        DESTORYED,
        UNLOAD
    }

    @Override // com.bytedance.android.logsdk.collect.data.IEnvData
    public Map<String, Object> getEnvData() {
        return null;
    }

    public String getSpm() {
        return "";
    }

    @Override // com.bytedance.android.logsdk.collect.data.ITrackData
    public boolean isIgnored() {
        return false;
    }

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public boolean isPreviewWidget() {
        return false;
    }

    public void onMergeHolderSelect() {
    }

    public void onMergeHolderUnSelect() {
    }

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public Animator startShowAnimation() {
        return null;
    }

    public int supportClearScene() {
        return 0;
    }

    public final <T> C1631560sRz<T> getAutoUnbindTransformer() {
        return this.lifecycleTransformer;
    }

    public Context getContext() {
        return this.context;
    }

    public DataCenter getDataCenter() {
        return this.dataCenter;
    }

    @Override // com.bytedance.android.live.core.tetris.template.IExtraInfo
    public Map<String, String> getExtraInfo() {
        return this.extraInfo;
    }

    public final <T> InterfaceC1631180sRN<T> autoDispose() {
        return C1634230sWI.LJFF(this);
    }

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public void onMergeLoad() {
        super.onMergeLoad();
        this.previewStatus = PreviewState.LOADED;
    }

    public final <T> InterfaceC1631180sRN<T> activityAutoDispose() {
        return C1634230sWI.LJFF((LifecycleOwner) this.context);
    }

    private void doMergePause() {
        PreviewState previewState = this.previewStatus;
        if (previewState == PreviewState.RESUMED) {
            onPause();
            onStop();
        } else {
            if (previewState != PreviewState.STARTED && previewState != PreviewState.PAUSEED) {
                return;
            }
            onStop();
        }
    }

    private void doMergeResume() {
        PreviewState previewState = this.previewStatus;
        if (previewState != PreviewState.CREATED && previewState != PreviewState.STOPED) {
            if (previewState == PreviewState.STARTED || previewState == PreviewState.PAUSEED) {
                onResume();
                return;
            }
            return;
        }
        onStart();
        onResume();
    }

    public final <T> InterfaceC1631180sRN<T> activityAutoDisposeWithTransformer() {
        if (this.transformer == null) {
            this.transformer = new C945080aal();
        }
        return C1634230sWI.LIZ(C1634400sWZ.LIZJ((LifecycleOwner) this.context, Lifecycle.Event.ON_DESTROY), this.transformer);
    }

    public final <T> InterfaceC1631180sRN<T> autoDisposeWithTransformer() {
        if (this.transformer == null) {
            this.transformer = new C945080aal();
        }
        return C1634230sWI.LIZ(C1634400sWZ.LIZIZ(getLifecycle(), Lifecycle.Event.ON_DESTROY), this.transformer);
    }

    @Override // com.bytedance.android.logsdk.collect.data.ITrackData
    public Map<String, Object> getPropertyParams() {
        HashMap map = new HashMap();
        map.put("uni_key", Integer.valueOf(hashCode()));
        return map;
    }

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public void onMergeUnLoad() {
        super.onMergeUnLoad();
        this.previewStatus = PreviewState.UNLOAD;
        if (getLoadedEnvironment() == AbsMergeWidget.MergeWidgetEnvironment.PREVIEW) {
            this.subWidgetManager = null;
            this.extraInfo = null;
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public void onPause() {
        List<? extends InterfaceC1617500s5J> list;
        try {
            super.onPause();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.tet.wid.liv49", "opau", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("LiveWidget", e);
        }
        C1617490s5I c1617490s5I = this.widgetLifeCycleObserver;
        if (c1617490s5I != null && (list = c1617490s5I.LIZIZ) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC1617500s5J) it.next()).LJIIJJI(c1617490s5I.LIZ);
            }
        }
        this.previewStatus = PreviewState.PAUSEED;
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public void onStart() {
        List<? extends InterfaceC1617500s5J> list;
        try {
            super.onStart();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.tet.wid.liv49", "ost", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("LiveWidget", e);
        }
        C1617490s5I c1617490s5I = this.widgetLifeCycleObserver;
        if (c1617490s5I != null && (list = c1617490s5I.LIZIZ) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC1617500s5J) it.next()).LIZJ(c1617490s5I.LIZ);
            }
        }
        this.previewStatus = PreviewState.STARTED;
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public void onStop() {
        List<? extends InterfaceC1617500s5J> list;
        try {
            super.onStop();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.tet.wid.liv49", "osto", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("LiveWidget", e);
        }
        C1617490s5I c1617490s5I = this.widgetLifeCycleObserver;
        if (c1617490s5I != null && (list = c1617490s5I.LIZIZ) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC1617500s5J) it.next()).LJIIIZ(c1617490s5I.LIZ);
            }
        }
        this.previewStatus = PreviewState.STOPED;
    }

    public void releaseSubWidgetManager() {
        Widget.WidgetCallback widgetCallback;
        if (this.subWidgetManager != null && (widgetCallback = this.widgetCallback) != null && widgetCallback.getWidgetManager() != null && this.widgetCallback.getWidgetManager().getHost() != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = this.widgetCallback.getWidgetManager().getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.remove(this.subWidgetManager);
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        }
        this.subWidgetManager = null;
    }

    private void registerClearScreen() {
        boolean zBooleanValue;
        Scheduler schedulerMainThread;
        if (supportClearScene() != 0) {
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null) {
                zBooleanValue = ((Boolean) dataCenter.get("enable_rxjava_async", (String) Boolean.FALSE)).booleanValue();
            } else {
                zBooleanValue = false;
            }
            Observable observableFilter = RxBus.LIZJ().LIZIZ(C06KR.class).filter(new Predicate<C06KR>() { // from class: X.0ruY
                @Override // io.reactivex.functions.Predicate
                public final boolean test(C06KR c06kr) {
                    C06KR c06kr2 = c06kr;
                    if ((c06kr2.LIZIZ & this.a.supportClearScene()) == c06kr2.LIZIZ) {
                        return true;
                    }
                    return false;
                }
            });
            if (zBooleanValue) {
                schedulerMainThread = Schedulers.io();
            } else {
                schedulerMainThread = AndroidSchedulers.mainThread();
            }
            this.compositeDisposable.add(observableFilter.subscribeOn(schedulerMainThread).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32(this, 10)));
        }
    }

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        List<? extends InterfaceC1617500s5J> list;
        try {
            super.onDestroy();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.tet.wid.liv49", "odes", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("LiveWidget", e);
        }
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        if (getLoadedEnvironment() != AbsMergeWidget.MergeWidgetEnvironment.PREVIEW) {
            this.subWidgetManager = null;
            this.extraInfo = null;
        }
        Animator animator = this.showAnimator;
        if (animator != null) {
            if (animator.isRunning()) {
                this.showAnimator.cancel();
            }
            this.showAnimator.removeAllListeners();
            this.showAnimator = null;
        }
        C1617490s5I c1617490s5I = this.widgetLifeCycleObserver;
        if (c1617490s5I != null && (list = c1617490s5I.LIZIZ) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC1617500s5J) it.next()).onDestroy(c1617490s5I.LIZ);
            }
        }
        this.widgetLifeCycleObserver = null;
        this.previewStatus = PreviewState.DESTORYED;
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public void onResume() {
        try {
            super.onResume();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.tet.wid.liv49", "ores3", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("LiveWidget", e);
        }
        super.onResume();
        C1617490s5I c1617490s5I = this.widgetLifeCycleObserver;
        if (c1617490s5I != null) {
            List<? extends InterfaceC1617500s5J> list = c1617490s5I.LIZIZ;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1617500s5J) it.next()).LIZ(c1617490s5I.LIZ);
                }
            }
            Widget widget = c1617490s5I.LIZ;
            if (widget == null || widget.dataCenter == null) {
                C1617490s5I.LIZ("onResume");
            }
        }
        this.previewStatus = PreviewState.RESUMED;
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() {
        C1617490s5I c1617490s5I;
        DataCenter dataCenter;
        LiveWidgetMonitorConfig config;
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        CompositeDisposable compositeDisposable2 = new CompositeDisposable();
        this.compositeDisposable = compositeDisposable2;
        this.lifecycleTransformer = new C1631560sRz(compositeDisposable2);
        try {
            super.onCreate();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.tet.wid.liv49", "oc", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("LiveWidget", e);
        }
        this.showAnimator = startShowAnimation();
        registerClearScreen();
        boolean z = false;
        if (LiveWidgetMonitorSwitch.LIZ() && (config = LiveWidgetMonitorSwitch.getConfig()) != null && config.getEnableWidgetLifeCycleObserver()) {
            z = true;
        }
        List<? extends InterfaceC1617500s5J> list = null;
        if (z) {
            c1617490s5I = new C1617490s5I(this);
        } else {
            c1617490s5I = null;
        }
        this.widgetLifeCycleObserver = c1617490s5I;
        if (c1617490s5I != null) {
            Widget widget = c1617490s5I.LIZ;
            if (widget != null && (dataCenter = widget.dataCenter) != null) {
                list = (List) dataCenter.get("data_live_widget_lifecycle_observers", (String) null);
            }
            c1617490s5I.LIZIZ = list;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1617500s5J) it.next()).LJII(c1617490s5I.LIZ);
                }
            }
        }
        this.previewStatus = PreviewState.CREATED;
    }

    public final <T extends View> T findViewById(int i) {
        return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, i);
    }

    @Override // com.bytedance.android.live.core.tetris.template.IExtraInfo
    public void setExtraInfo(Map<String, String> map) {
        String str;
        Map<String, String> map2 = this.extraInfo;
        if (map2 == null) {
            this.extraInfo = map;
        } else {
            map2.putAll(map);
        }
        Map<String, String> map3 = this.extraInfo;
        if (C06UU.LIZ.getValue().LIZLLL() && map3 != null && (str = map3.get("widget_level")) != null) {
            String simpleName = getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            C1635006Lp.LIZ.put(simpleName, str);
        }
    }

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public void handleLifeEvent(VHEvent vHEvent) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("event: ");
        sb.append(vHEvent);
        sb.append(" previewStatus = ");
        sb.append(this.previewStatus.name());
        ALogger.i("LiveWidget", StringBuilderCache.release(sb));
        PreviewState previewState = this.previewStatus;
        if (previewState == PreviewState.UNLOAD) {
            return;
        }
        if ((vHEvent instanceof C924820a45) && previewState != PreviewState.LOADED) {
            onDestroy();
        }
        if (this.mergeContext.getViewHolderStatus() == PreviewViewHolderStatus.UN_BIND) {
            return;
        }
        if (vHEvent instanceof C924740a3x) {
            onCreate();
            return;
        }
        if (vHEvent instanceof VHEvent.OnViewHolderSelect) {
            onMergeHolderSelect();
            doMergeResume();
        } else {
            if (vHEvent instanceof C924780a41) {
                doMergeResume();
                return;
            }
            if (vHEvent instanceof VHEvent.OnViewHolderUnSelect) {
                onMergeHolderUnSelect();
                doMergePause();
            } else {
                if (!(vHEvent instanceof C924760a3z)) {
                    return;
                }
                doMergePause();
            }
        }
    }

    public void onEnterClear(int i) {
        C1617490s5I c1617490s5I = this.widgetLifeCycleObserver;
        if (c1617490s5I != null) {
            List<? extends InterfaceC1617500s5J> list = c1617490s5I.LIZIZ;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1617500s5J) it.next()).LJI(c1617490s5I.LIZ);
                }
            }
            try {
                if (this.widgetLifeCycleObserver.LIZ != null) {
                    ALogger.i("IClearScreen", this.widgetLifeCycleObserver.LIZ.getWidgetTag() + "_onEnterClear_" + i);
                }
            } catch (NullPointerException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.tet.wid.liv49", "oencle", "java/lang/NullPointerException", ProfileManager.VERSION);
                ALogger.e("IClearScreen", "onEnterClear:" + e);
            }
        }
    }

    public void onExitClear(int i) {
        C1617490s5I c1617490s5I = this.widgetLifeCycleObserver;
        if (c1617490s5I != null) {
            List<? extends InterfaceC1617500s5J> list = c1617490s5I.LIZIZ;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1617500s5J) it.next()).LIZLLL(c1617490s5I.LIZ);
                }
            }
            try {
                if (this.widgetLifeCycleObserver.LIZ != null) {
                    ALogger.i("IClearScreen", this.widgetLifeCycleObserver.LIZ.getWidgetTag() + "_onExitClear_" + i);
                }
            } catch (NullPointerException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.tet.wid.liv49", "oexicle", "java/lang/NullPointerException", ProfileManager.VERSION);
                ALogger.e("IClearScreen", "onExitClear:" + e);
            }
        }
    }
}
