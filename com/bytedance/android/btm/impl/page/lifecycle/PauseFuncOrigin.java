package com.bytedance.android.btm.impl.page.lifecycle;

/* loaded from: classes47.dex */
public enum PauseFuncOrigin {
    System,
    ManualForward,
    ManualBack,
    ManualNotSure,
    PausePre,
    EnterBackground,
    HybridJump;

    public final boolean isManual() {
        if (ordinal() != ManualForward.ordinal() && ordinal() != ManualBack.ordinal() && ordinal() != ManualNotSure.ordinal()) {
            return false;
        }
        return true;
    }
}
