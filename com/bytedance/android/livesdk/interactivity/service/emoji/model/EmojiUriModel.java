package com.bytedance.android.livesdk.interactivity.service.emoji.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class EmojiUriModel {
    public final String emojiText;
    public final int iconId;
    public final String localFilePath;

    public final EmojiUriModel copy(int i, String str, String emojiText) {
        Intrinsics.checkNotNullParameter(emojiText, "emojiText");
        return new EmojiUriModel(i, str, emojiText);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EmojiUriModel)) {
            return false;
        }
        EmojiUriModel emojiUriModel = (EmojiUriModel) obj;
        return this.iconId == emojiUriModel.iconId && Intrinsics.areEqual(this.localFilePath, emojiUriModel.localFilePath) && Intrinsics.areEqual(this.emojiText, emojiUriModel.emojiText);
    }

    public int hashCode() {
        int i = this.iconId * 31;
        String str = this.localFilePath;
        return ((i + (str == null ? 0 : str.hashCode())) * 31) + this.emojiText.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EmojiUriModel(iconId=");
        sb.append(this.iconId);
        sb.append(", localFilePath=");
        sb.append(this.localFilePath);
        sb.append(", emojiText=");
        sb.append(this.emojiText);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEmojiText() {
        return this.emojiText;
    }

    public final int getIconId() {
        return this.iconId;
    }

    public final String getLocalFilePath() {
        return this.localFilePath;
    }

    public EmojiUriModel(int i, String str, String emojiText) {
        Intrinsics.checkNotNullParameter(emojiText, "emojiText");
        this.iconId = i;
        this.localFilePath = str;
        this.emojiText = emojiText;
    }
}
