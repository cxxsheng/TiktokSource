package com.bytedance.android.livesdk.chatroom.event;

/* loaded from: classes34.dex */
public class VisibilityChangeEvent {
    public int fromWho;
    public boolean show;

    public VisibilityChangeEvent(int i, boolean z) {
        this.show = z;
        this.fromWho = i;
    }
}
