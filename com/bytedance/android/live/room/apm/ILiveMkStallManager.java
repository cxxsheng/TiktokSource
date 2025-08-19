package com.bytedance.android.live.room.apm;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes16.dex */
public interface ILiveMkStallManager {
    void notifyCommerceLoaded(long j, String str);

    void notifyContinueShowStart(long j, String str);

    void notifyDirectShowStart(long j, String str);

    void notifyFastGiftLoaded(long j, String str);

    void notifyFirstFrameReady(long j, String str);

    void notifyGiftLoaded(long j, String str);

    void notifyInitRoomStart(long j, String str);

    void notifyOtherWidgetLoadStart(long j, String str);

    void notifyP0WidgetLoadStart(long j, String str);

    void notifyP0WidgetLoaded(long j, String str);

    void notifyP1WidgetLoadStart(long j, String str);

    void notifyP1WidgetLoaded(long j, String str);

    void notifyP2WidgetLoadStart(long j, String str);

    void notifyP2WidgetLoaded(long j, String str);

    void notifyPartShowStart(long j, String str);

    void notifyRoomFragmentCreated(long j, String str);

    void notifyWidgetLoaded(long j, String str);

    void sendLogIfCollected(long j, String str);

    void start(long j);

    void stop(long j, String str, String str2, boolean z, String str3, Function0<Unit> function0);
}
