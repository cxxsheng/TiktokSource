package com.bytedance.android.livesdk.interactivity.quickcomment;

import com.bytedance.android.livesdk.interactivity.api.quickcomment.IQuickCommentShowWord;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class QuickCommentShowWord implements IQuickCommentShowWord {
    public final String backgroundColor;
    public final String content;
    public final int source;

    @Override // com.bytedance.android.livesdk.interactivity.api.quickcomment.IQuickCommentShowWord
    public String getBackgroundColor() {
        return this.backgroundColor;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.quickcomment.IQuickCommentShowWord
    public String getContent() {
        return this.content;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.quickcomment.IQuickCommentShowWord
    public int getSource() {
        return this.source;
    }

    public QuickCommentShowWord(String content, int i, String str) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.content = content;
        this.source = i;
        this.backgroundColor = str;
    }
}
