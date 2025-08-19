package com.bytedance.android.livesdk.init;

import java.util.List;

/* loaded from: classes47.dex */
public interface ILiveInitExecutor {
    void doCompleteInit();

    void doInitSpecificUnits(List<? extends LiveInitUnitKey> list);

    void doPreInit();

    void ensureLazy(String str);

    int getInitStatus();
}
