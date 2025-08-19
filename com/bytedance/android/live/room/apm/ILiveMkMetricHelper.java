package com.bytedance.android.live.room.apm;

import android.os.Bundle;

/* loaded from: classes34.dex */
public interface ILiveMkMetricHelper {
    String getDuration(Bundle bundle);

    String getType(Bundle bundle);

    void onContinueShowStart(long j, Bundle bundle);

    void onDirectShowStart(long j, Bundle bundle);

    void onOtherWidgetLoadStart(long j, Bundle bundle);

    void onP0WidgetLoadStart(long j, Bundle bundle);

    void onP0WidgetLoaded(long j, Bundle bundle);

    void onP1WidgetLoadStart(long j, Bundle bundle);

    void onP1WidgetLoaded(long j, Bundle bundle);

    void onP2WidgetLoadStart(long j, Bundle bundle);

    void onP2WidgetLoaded(long j, Bundle bundle);

    void onPartShowStart(long j, Bundle bundle);

    void onToolbarButtonVisible(String str, long j, Bundle bundle);

    void onWidgetLoaded(long j, Bundle bundle);

    void sendLog(long j, String str);

    void stopAnchorTrace(long j, String str, Bundle bundle);
}
