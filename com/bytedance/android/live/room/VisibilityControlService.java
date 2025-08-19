package com.bytedance.android.live.room;

import X.C06Y9;
import X.C06YA;
import X.C06YE;
import X.C06YF;
import X.C06YO;
import X.C06YP;
import X.InterfaceC1162304Zu;
import X.InterfaceC1616790s4A;
import Y.AConsumerS91S0100000_3;
import android.view.View;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.api.IVisibilityControlService;
import com.bytedance.android.live.room.api.visibilitycontrol.LiveVisibilityControl;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class VisibilityControlService implements IVisibilityControlService {
    public static final C06Y9 Companion = new C06Y9();
    public static final String durationTag = "durationTag";
    public C06YF activeClearWidget;
    public long lastPlaybackStartTime;
    public long playbackDuration;
    public boolean prePlayingInPlayBack;
    public Disposable shiftDisposal;
    public WidgetManager widgetManager;
    public final long ANIM_DURATION = 300;
    public final long defaultTimer = 5;
    public final long HIDE_VIEW_DELAY_TIME = 5000;
    public final Lazy timer$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(38));
    public C06YA context = new C06YA();

    @Override // com.bytedance.android.live.room.api.IVisibilityControlService
    public WidgetManager getWidgetManager() {
        return this.widgetManager;
    }

    @Override // com.bytedance.android.live.room.api.IVisibilityControlService
    public C06YA provideContext() {
        return this.context;
    }

    @Override // com.bytedance.android.live.room.api.IVisibilityControlService
    public void stopVisibilityTimer() {
        getTimer().LIZ();
    }

    private final C06YE getTimer() {
        return (C06YE) this.timer$delegate.getValue();
    }

    @Override // com.bytedance.android.live.room.api.IVisibilityControlService
    public void clearControlWidget() {
        this.activeClearWidget = null;
        ALogger.w(Companion.LIZ(), "clear activeWidget!");
    }

    @Override // com.bytedance.android.live.room.api.IVisibilityControlService
    public void resetPlayBackTimer() {
        this.playbackDuration = 0L;
        this.lastPlaybackStartTime = 0L;
        this.prePlayingInPlayBack = false;
    }

    @Override // com.bytedance.android.live.room.api.IVisibilityControlService
    public Observable<Unit> startVisibilityTimer() {
        return getTimer().LIZIZ(this.defaultTimer);
    }

    @Override // com.bytedance.android.live.room.api.IVisibilityControlService
    public void changeTetrisVisible() {
        this.context.il1(!r1.el1().getValue().booleanValue());
    }

    @Override // com.bytedance.android.live.room.api.IVisibilityControlService
    public void changeVisibilityStatus() {
        this.context.jl1(!r1.fl1().getValue().booleanValue());
    }

    @Override // com.bytedance.android.live.room.api.IVisibilityControlService
    public boolean getLockStatus() {
        return this.context.gl1().getValue().booleanValue();
    }

    @Override // com.bytedance.android.live.room.api.IVisibilityControlService
    public boolean getVisibilityStatus() {
        return this.context.fl1().getValue().booleanValue();
    }

    @Override // com.bytedance.android.live.room.api.IVisibilityControlService
    public void markVisibilityStatusChangeByUser() {
        C06YA c06ya = this.context;
        ((InterfaceC1162304Zu) c06ya.j.LIZ(c06ya, C06YA.q[6])).setValue(Boolean.TRUE);
    }

    @Override // com.bytedance.android.live.room.api.IVisibilityControlService
    public void onUnload() {
        Disposable disposable = this.shiftDisposal;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
        this.context.il1(false);
    }

    @Override // com.bytedance.android.live.room.api.IVisibilityControlService
    public void releaseService() {
        this.activeClearWidget = null;
        this.widgetManager = null;
        C06YE timer = getTimer();
        timer.LIZ();
        timer.LIZ = null;
        ALogger.w(Companion.LIZ(), "release service");
    }

    @Override // com.bytedance.android.live.room.api.IVisibilityControlService
    public void resetHideTask() {
        C06YA c06ya = this.context;
        ((InterfaceC1616790s4A) c06ya.l.LIZ(c06ya, C06YA.q[7])).LIZ(Unit.INSTANCE);
    }

    @Override // com.bytedance.android.live.room.api.IVisibilityControlService
    public void startPlayBackTimer() {
        this.prePlayingInPlayBack = true;
        this.lastPlaybackStartTime = System.currentTimeMillis();
        String str = durationTag;
        ALogger.d(str, "startPlayBackTimer");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lastPlaybackStartTime is ");
        sb.append(this.lastPlaybackStartTime);
        ALogger.d(str, StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.live.room.api.IVisibilityControlService
    public void pausePlayBackTimer() {
        if (this.lastPlaybackStartTime != 0 && this.prePlayingInPlayBack) {
            String str = durationTag;
            ALogger.d(str, "pausePlayBackTimer");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lastPlaybackStartTime is ");
            sb.append(this.lastPlaybackStartTime);
            ALogger.d(str, StringBuilderCache.release(sb));
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("currentTimeMillis is ");
            sb2.append(jCurrentTimeMillis);
            ALogger.d(str, StringBuilderCache.release(sb2));
            long j = jCurrentTimeMillis - this.lastPlaybackStartTime;
            this.playbackDuration += j;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("该事件段消费时长为 is ");
            sb3.append(j);
            ALogger.d(str, StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("playbackDuration update to ");
            sb4.append(this.playbackDuration);
            ALogger.d(str, StringBuilderCache.release(sb4));
        }
        this.prePlayingInPlayBack = false;
    }

    @Override // com.bytedance.android.live.room.api.IVisibilityControlService
    public void setVisibilityStatus(boolean z) {
        this.context.jl1(z);
    }

    @Override // com.bytedance.android.live.room.api.IVisibilityControlService
    public NextLiveData<Integer> getControlItemStatus(LiveVisibilityControl.KEY key) {
        Intrinsics.checkNotNullParameter(key, "key");
        C06YF c06yf = this.activeClearWidget;
        if (c06yf != null) {
            return c06yf.Pa(key);
        }
        return null;
    }

    @Override // com.bytedance.android.live.room.api.IVisibilityControlService
    public void injectWidgetManager(WidgetManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.activeClearWidget = null;
        this.widgetManager = manager;
    }

    @Override // com.bytedance.android.live.room.api.IVisibilityControlService
    public void setLockStatus(boolean z) {
        this.context.gl1().setValue(Boolean.valueOf(z));
    }

    @Override // com.bytedance.android.live.room.api.IVisibilityControlService
    public void setAutoHideTaskEnable(boolean z) {
        C06YA c06ya = this.context;
        ((InterfaceC1162304Zu) c06ya.f1206m.LIZ(c06ya, C06YA.q[8])).setValue(Boolean.valueOf(z));
    }

    @Override // com.bytedance.android.live.room.api.IVisibilityControlService
    public void countDownShift(long j) {
        Disposable disposable = this.shiftDisposal;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
        this.shiftDisposal = Observable.timer(j, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 99), 47));
    }

    @Override // com.bytedance.android.live.room.api.IVisibilityControlService
    public void registerControlWidget(C06YF widget) {
        int iHashCode;
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.activeClearWidget = widget;
        String strLIZ = Companion.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register activeWidget![");
        C06YF c06yf = this.activeClearWidget;
        if (c06yf != null) {
            iHashCode = c06yf.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append(']');
        ALogger.w(strLIZ, StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.live.room.api.IVisibilityControlService
    public void removeControlItem(LiveVisibilityControl.KEY key) {
        int iHashCode;
        Intrinsics.checkNotNullParameter(key, "key");
        C06YF c06yf = this.activeClearWidget;
        if (c06yf != null) {
            c06yf.removeControlItem(key);
            String strLIZ = Companion.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("activeWidget[");
            C06YF c06yf2 = this.activeClearWidget;
            if (c06yf2 != null) {
                iHashCode = c06yf2.hashCode();
            } else {
                iHashCode = 0;
            }
            sb.append(iHashCode);
            sb.append("] not null,do remove, key:");
            sb.append(key.getDescribe());
            ALogger.d(strLIZ, StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.android.live.room.api.IVisibilityControlService
    public void shutdownPlayback(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        C06YA c06ya = this.context;
        if (c06ya != null) {
            c06ya.hl1();
        }
        C06YA c06ya2 = this.context;
        if (c06ya2 != null) {
            c06ya2.il1(false);
        }
        setControlItemStatus(LiveVisibilityControl.KEY.LiveProgressBar, false);
        setControlItemStatus(LiveVisibilityControl.KEY.LivePlayControl, false);
        setControlItemStatus(LiveVisibilityControl.KEY.LiveThumb, false);
    }

    @Override // com.bytedance.android.live.room.api.IVisibilityControlService
    public long stopPlayBackTimer(boolean z) {
        String str = durationTag;
        ALogger.d(str, "stopPlayBackTimer");
        if (z && this.prePlayingInPlayBack) {
            this.playbackDuration += System.currentTimeMillis() - this.lastPlaybackStartTime;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playbackDuration is  ");
        sb.append(this.playbackDuration);
        ALogger.d(str, StringBuilderCache.release(sb));
        return this.playbackDuration;
    }

    @Override // com.bytedance.android.live.room.api.IVisibilityControlService
    public void addControlItem(C06YP item) {
        int iHashCode;
        Intrinsics.checkNotNullParameter(item, "item");
        C06YF c06yf = this.activeClearWidget;
        if (c06yf != null) {
            c06yf.addControlItem(item);
            String strLIZ = Companion.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("activeWidget[");
            C06YF c06yf2 = this.activeClearWidget;
            if (c06yf2 != null) {
                iHashCode = c06yf2.hashCode();
            } else {
                iHashCode = 0;
            }
            sb.append(iHashCode);
            sb.append("] not null,do direct add, key:");
            sb.append(item.LIZ.getDescribe());
            ALogger.d(strLIZ, StringBuilderCache.release(sb));
            return;
        }
        ((ArrayList) this.context.k).add(item);
        String strLIZ2 = Companion.LIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("activeWidget null,add to tmp list,key:");
        sb2.append(item.LIZ.getDescribe());
        ALogger.w(strLIZ2, StringBuilderCache.release(sb2));
    }

    @Override // com.bytedance.android.live.room.api.IVisibilityControlService
    public void setControlItemStatus(LiveVisibilityControl.KEY key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        C06YF c06yf = this.activeClearWidget;
        if (c06yf != null) {
            c06yf.Aa(key, z, this.ANIM_DURATION);
        }
    }

    @Override // com.bytedance.android.live.room.api.IVisibilityControlService
    public void setVisibilityStatus(boolean z, long j) {
        String strLIZ = Companion.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVisibilityStatus[");
        sb.append(z);
        sb.append("] with customDuration:");
        sb.append(j);
        ALogger.w(strLIZ, StringBuilderCache.release(sb));
        this.context.bl1().setValue(Long.valueOf(j));
        this.context.jl1(z);
    }

    @Override // com.bytedance.android.live.room.api.IVisibilityControlService
    public void setControlItemStatus(LiveVisibilityControl.KEY key, boolean z, long j) {
        Intrinsics.checkNotNullParameter(key, "key");
        C06YF c06yf = this.activeClearWidget;
        if (c06yf != null) {
            c06yf.Aa(key, z, j);
        }
    }

    @Override // com.bytedance.android.live.room.api.IVisibilityControlService
    public void addControlItem(LiveVisibilityControl.KEY key, LiveVisibilityControl.Type type, LiveVisibilityControl.Style style, View view, float f, boolean z, boolean z2, C06YO c06yo, boolean z3) {
        C06YP c06yp;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(view, "view");
        if (c06yo != null) {
            c06yp = new C06YP(key, type, style, view, f, z, z2, c06yo, z3);
        } else {
            c06yp = new C06YP(key, type, style, view, f, z, z2, null, z3);
        }
        addControlItem(c06yp);
    }
}
