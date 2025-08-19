package com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.manager;

/* loaded from: classes27.dex */
public interface IGuideViewManager {
    void destroy();

    void init();

    void notifyHighPriorityMsgFinish(GuideTray guideTray);

    void notifyHighPriorityMsgShow(GuideTray guideTray);
}
