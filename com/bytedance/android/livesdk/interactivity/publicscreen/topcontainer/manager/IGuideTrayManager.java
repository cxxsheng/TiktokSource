package com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.manager;

/* loaded from: classes27.dex */
public interface IGuideTrayManager {
    boolean needIntercepted(Object obj);

    boolean prepareOnGuideTrayFinish(GuideTray guideTray);

    boolean prepareOnGuideTrayShow(GuideTray guideTray);
}
