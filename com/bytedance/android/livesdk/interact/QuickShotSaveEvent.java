package com.bytedance.android.livesdk.interact;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class QuickShotSaveEvent {
    public final String LIZ;
    public final long LIZIZ;

    public final long getClickTime() {
        return this.LIZIZ;
    }

    public final String getQuickShotSavePath() {
        return this.LIZ;
    }

    public QuickShotSaveEvent(String quickShotSavePath, long j) {
        Intrinsics.checkNotNullParameter(quickShotSavePath, "quickShotSavePath");
        this.LIZ = quickShotSavePath;
        this.LIZIZ = j;
    }
}
