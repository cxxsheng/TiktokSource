package com.bytedance.android.livesdk.interactivity.service.emoji.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class EmojiUriNode {
    public final EmojiUriModel emojiUri;
    public final int endIndex;
    public final int startIndex;

    private Object[] getObjects() {
        return new Object[]{this.emojiUri, Integer.valueOf(this.startIndex), Integer.valueOf(this.endIndex)};
    }

    public final EmojiUriNode copy(EmojiUriModel emojiUri, int i, int i2) {
        Intrinsics.checkNotNullParameter(emojiUri, "emojiUri");
        return new EmojiUriNode(emojiUri, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EmojiUriNode) {
            return CheckNpe.checkEqual(((EmojiUriNode) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("EmojiUriNode:%s,%s,%s", getObjects());
    }

    public final EmojiUriModel getEmojiUri() {
        return this.emojiUri;
    }

    public final int getEndIndex() {
        return this.endIndex;
    }

    public final int getStartIndex() {
        return this.startIndex;
    }

    public EmojiUriNode(EmojiUriModel emojiUri, int i, int i2) {
        Intrinsics.checkNotNullParameter(emojiUri, "emojiUri");
        this.emojiUri = emojiUri;
        this.startIndex = i;
        this.endIndex = i2;
    }
}
