package com.bytedance.android.live.platformplayer.event;

/* loaded from: classes16.dex */
public class LiveBackgroundVideoQualityEvent {
    public final boolean isBack;
    public final String reason;
    public final String sdkKey;

    public LiveBackgroundVideoQualityEvent(String str, String str2, boolean z) {
        this.sdkKey = str;
        this.isBack = z;
        this.reason = str2;
    }
}
