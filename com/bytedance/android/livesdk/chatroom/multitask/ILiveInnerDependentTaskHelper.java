package com.bytedance.android.livesdk.chatroom.multitask;

import android.app.Activity;

/* loaded from: classes16.dex */
public interface ILiveInnerDependentTaskHelper {
    Object getLiveConfig();

    void recordLiveActivityBackGround(Activity activity);

    boolean tryOpenPackage(Activity activity);
}
