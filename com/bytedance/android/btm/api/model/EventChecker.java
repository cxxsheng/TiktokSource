package com.bytedance.android.btm.api.model;

/* loaded from: classes47.dex */
public interface EventChecker {
    ErrInfo check(Event2CheckModel event2CheckModel);

    boolean shouldCheck(Event2CheckModel event2CheckModel);
}
