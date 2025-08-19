package com.bytedance.android.livesdk.live.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class AnnouncementInstructionImage {
    public final String content;
    public final int height;
    public final String title;
    public final int width;

    public final String getContent() {
        return this.content;
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getWidth() {
        return this.width;
    }

    public AnnouncementInstructionImage(String title, String content, int i, int i2) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        this.title = title;
        this.content = content;
        this.width = i;
        this.height = i2;
    }
}
