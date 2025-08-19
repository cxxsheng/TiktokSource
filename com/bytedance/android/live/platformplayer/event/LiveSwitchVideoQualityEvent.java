package com.bytedance.android.live.platformplayer.event;

import com.bytedance.android.livesdkapi.depend.model.live.IQuality;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;

/* loaded from: classes16.dex */
public class LiveSwitchVideoQualityEvent {
    public final IQuality LIZ;
    public String defaultResolution;
    public final String pullUrl;
    public final String qualityName;
    public String reason;
    public boolean restStreamData;
    public final String sdkParams;
    public boolean showSwitchHint;
    public boolean showToast;

    public LiveSwitchVideoQualityEvent(String str, String str2, String str3, LiveCoreSDKData.Quality quality) {
        this.reason = "unknown";
        this.defaultResolution = "";
        this.showToast = true;
        this.showSwitchHint = true;
        this.qualityName = str;
        this.pullUrl = str2;
        this.sdkParams = str3;
        this.LIZ = quality;
    }

    public LiveSwitchVideoQualityEvent(String str, String str2, String str3, LiveCoreSDKData.Quality quality, String str4) {
        this.defaultResolution = "";
        this.showToast = true;
        this.showSwitchHint = true;
        this.qualityName = str;
        this.pullUrl = str2;
        this.sdkParams = str3;
        this.LIZ = quality;
        this.reason = str4;
    }
}
