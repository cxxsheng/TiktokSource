package com.bytedance.android.livesdk.linkvideo;

/* loaded from: classes25.dex */
public interface ILinkVideoManager {

    /* loaded from: classes16.dex */
    public interface LinkVideoListener {
        void onLinkVideo(long j);
    }

    void addLinkVideoListener(LinkVideoListener linkVideoListener);

    boolean clearLinkedVideoId();

    long getLinkedVideoId();

    boolean isVideoLinked();

    void linkVideo(long j);

    void removeLinkVideoListener();
}
