package com.bytedance.android.btm.impl.page.lifecycle;

/* loaded from: classes47.dex */
public enum ResumeFuncOrigin {
    System,
    ManualForward,
    ManualBack,
    ManualNotSure,
    UserVisibleHint,
    HybridRegister,
    BackInternal,
    Background,
    BackActivity,
    BackProcess;

    public final boolean isManual() {
        if (ordinal() != ManualForward.ordinal() && ordinal() != ManualBack.ordinal() && ordinal() != ManualNotSure.ordinal()) {
            return false;
        }
        return true;
    }
}
