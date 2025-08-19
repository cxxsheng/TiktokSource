package com.bytedance.android.live.ai.api.har;

/* loaded from: classes16.dex */
public abstract class LiveHarService {
    public abstract /* synthetic */ boolean eventTriggerEnable();

    public abstract /* synthetic */ int getLastStatus();

    public abstract /* synthetic */ void init();

    public abstract /* synthetic */ boolean isEnable();

    public abstract /* synthetic */ boolean isLiveHarEnable();

    public abstract /* synthetic */ boolean reportEnable();

    public abstract /* synthetic */ boolean timerTriggerEnable();

    public abstract /* synthetic */ void timerTriggerSmartHarPredict(boolean z);

    public abstract /* synthetic */ boolean triggerSmartHarPredict();
}
