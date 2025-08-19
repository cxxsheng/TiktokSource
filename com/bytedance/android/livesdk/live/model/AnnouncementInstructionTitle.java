package com.bytedance.android.livesdk.live.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class AnnouncementInstructionTitle {
    public final String content;

    public final String getContent() {
        return this.content;
    }

    public AnnouncementInstructionTitle(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.content = content;
    }
}
