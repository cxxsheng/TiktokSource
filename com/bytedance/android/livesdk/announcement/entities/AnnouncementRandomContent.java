package com.bytedance.android.livesdk.announcement.entities;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AnnouncementRandomContent {

    @SerializedName("random_content")
    public final String content;

    public final String getContent() {
        return this.content;
    }

    public AnnouncementRandomContent(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.content = content;
    }
}
