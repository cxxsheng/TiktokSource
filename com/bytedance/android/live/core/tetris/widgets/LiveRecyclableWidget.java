package com.bytedance.android.live.core.tetris.widgets;

import X.C1617490s5I;
import X.C187Q;
import X.InterfaceC1617500s5J;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.cmc.CMCIdentifyGen;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.performance.fwatchdog.WidgetFrameworkOptHelper;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.livesdk.preview.merge.AbsMergeWidget;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes27.dex */
public abstract class LiveRecyclableWidget extends LiveWidget implements C187Q {
    public boolean alive;
    public Object[] args;
    public boolean clearAfterDestroyed;
    public boolean initialized;
    public boolean isPreload;
    public final String TAG = getClass().getSimpleName();
    public boolean recyclable = false;

    public String getNitaTag() {
        return "";
    }

    public boolean isRecyclableOnRotation() {
        return true;
    }

    public abstract void onInit(Object[] objArr);

    public abstract void onLoad(Object[] objArr);

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public abstract void onUnload();

    @Override // X.C187Q
    public final void setRecyclable() {
        this.recyclable = true;
    }

    public void slideRecyclerListToEnd() {
    }

    @Override // X.C187Q
    public final boolean isAlive() {
        return this.alive;
    }

    public final boolean isInitialized() {
        return this.initialized;
    }

    public boolean isPreload() {
        return this.isPreload;
    }

    public Boolean recylerViewIsBottom() {
        return Boolean.FALSE;
    }

    public boolean isScreenLandscape() {
        return !isScreenPortrait();
    }

    @Override // X.C187Q
    public final void clearAfterDestroyed() {
        if (this.alive) {
            this.clearAfterDestroyed = true;
        } else {
            if (!this.isDestroyed) {
                return;
            }
            onClear();
        }
    }

    public boolean isScreenPortrait() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            return ((Boolean) dataCenter.get("data_is_portrait", (String) Boolean.FALSE)).booleanValue();
        }
        return false;
    }

    public void onClear() {
        List<? extends InterfaceC1617500s5J> list;
        C1617490s5I c1617490s5I = this.widgetLifeCycleObserver;
        if (c1617490s5I != null && (list = c1617490s5I.LIZIZ) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC1617500s5J) it.next()).LJIIIIZZ(c1617490s5I.LIZ);
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        List<? extends InterfaceC1617500s5J> list;
        this.alive = true;
        super.onCreate();
        if (!this.initialized) {
            onInit(this.args);
            C1617490s5I c1617490s5I = this.widgetLifeCycleObserver;
            if (c1617490s5I != null && (list = c1617490s5I.LIZIZ) != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1617500s5J) it.next()).LJIIJ(c1617490s5I.LIZ);
                }
            }
            this.initialized = true;
        }
        onLoad(this.args);
        C1617490s5I c1617490s5I2 = this.widgetLifeCycleObserver;
        if (c1617490s5I2 != null) {
            List<? extends InterfaceC1617500s5J> list2 = c1617490s5I2.LIZIZ;
            if (list2 != null) {
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    ((InterfaceC1617500s5J) it2.next()).onLoad(c1617490s5I2.LIZ);
                }
            }
            Widget widget = c1617490s5I2.LIZ;
            if (widget == null || widget.dataCenter == null) {
                C1617490s5I.LIZ("onLoad");
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public void onMergeUnLoad() {
        ViewGroup viewGroup;
        super.onMergeUnLoad();
        if (getLoadedEnvironment() == AbsMergeWidget.MergeWidgetEnvironment.PREVIEW) {
            View view = this.contentView;
            if (view != null && (viewGroup = this.containerView) != null) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.co.tet.wid.liv146", "omerunlo", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("ttlive_widget", getClass().getSimpleName().concat(" destroy crash."), e);
                }
            }
            releaseSubWidgetManager();
            this.containerView = null;
            setWidgetCallback(null);
            this.args = null;
            this.context = null;
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        List<? extends InterfaceC1617500s5J> list;
        ViewGroup viewGroup;
        if (getLoadedEnvironment() != AbsMergeWidget.MergeWidgetEnvironment.PREVIEW) {
            View view = this.contentView;
            if (view != null && (viewGroup = this.containerView) != null) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.co.tet.wid.liv146", "odes", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("ttlive_widget", getClass().getSimpleName().concat(" destroy crash."), e);
                }
            }
            releaseSubWidgetManager();
        }
        try {
            onUnload();
            C1617490s5I c1617490s5I = this.widgetLifeCycleObserver;
            if (c1617490s5I != null && (list = c1617490s5I.LIZIZ) != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1617500s5J) it.next()).LJFF(c1617490s5I.LIZ);
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.co.tet.wid.liv146", "odes", "java/lang/Exception", ProfileManager.VERSION);
            SafetyGuard.ensureNotReachHere(e2, "LiveRecyclableWidget onUnload error");
        }
        super.onDestroy();
        this.dataCenter = null;
        if (getLoadedEnvironment() != AbsMergeWidget.MergeWidgetEnvironment.PREVIEW) {
            this.containerView = null;
            setWidgetCallback(null);
            this.args = null;
            this.context = null;
        }
        this.alive = false;
        if (this.clearAfterDestroyed || !this.recyclable) {
            onClear();
            this.initialized = false;
        }
    }

    public final void setArgs(Object[] objArr) {
        this.args = objArr;
    }

    public void setPreload(Boolean bool) {
        this.isPreload = bool.booleanValue();
    }

    public void enqueueRunnableToMainThread(Runnable runnable) {
        if (WidgetFrameworkOptHelper.LIZ()) {
            GlobalHandler.post(CMCIdentifyGen.genRoomIdentify(this.dataCenter), runnable);
        } else {
            runnable.run();
        }
    }
}
