package com.bytedance.android.live.room.api;

import X.C06YA;
import X.C06YF;
import X.C06YO;
import X.C06YP;
import android.view.View;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.room.api.visibilitycontrol.LiveVisibilityControl;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import io.reactivex.Observable;
import kotlin.Unit;

@ServiceLookup("com.bytedance.android.live.room.IVisibilityControlService")
/* loaded from: classes34.dex */
public interface IVisibilityControlService extends IService {
    void addControlItem(C06YP c06yp);

    void addControlItem(LiveVisibilityControl.KEY key, LiveVisibilityControl.Type type, LiveVisibilityControl.Style style, View view, float f, boolean z, boolean z2, C06YO c06yo, boolean z3);

    void changeTetrisVisible();

    void changeVisibilityStatus();

    void clearControlWidget();

    void countDownShift(long j);

    NextLiveData<Integer> getControlItemStatus(LiveVisibilityControl.KEY key);

    boolean getLockStatus();

    boolean getVisibilityStatus();

    WidgetManager getWidgetManager();

    void injectWidgetManager(WidgetManager widgetManager);

    void markVisibilityStatusChangeByUser();

    void onUnload();

    void pausePlayBackTimer();

    C06YA provideContext();

    void registerControlWidget(C06YF c06yf);

    void releaseService();

    void removeControlItem(LiveVisibilityControl.KEY key);

    void resetHideTask();

    void resetPlayBackTimer();

    void setAutoHideTaskEnable(boolean z);

    void setControlItemStatus(LiveVisibilityControl.KEY key, boolean z);

    void setControlItemStatus(LiveVisibilityControl.KEY key, boolean z, long j);

    void setLockStatus(boolean z);

    void setVisibilityStatus(boolean z);

    void setVisibilityStatus(boolean z, long j);

    void shutdownPlayback(DataCenter dataCenter);

    void startPlayBackTimer();

    Observable<Unit> startVisibilityTimer();

    long stopPlayBackTimer(boolean z);

    void stopVisibilityTimer();
}
