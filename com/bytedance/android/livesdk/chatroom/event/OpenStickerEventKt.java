package com.bytedance.android.livesdk.chatroom.event;

import com.bytedance.android.livesdkapi.depend.model.InsertStickerInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class OpenStickerEventKt {
    public final InsertStickerInfo LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OpenStickerEventKt) && Intrinsics.areEqual(this.LIZ, ((OpenStickerEventKt) obj).LIZ);
    }

    public final int hashCode() {
        InsertStickerInfo insertStickerInfo = this.LIZ;
        if (insertStickerInfo == null) {
            return 0;
        }
        return insertStickerInfo.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenStickerEventKt(insertStickerInfo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final InsertStickerInfo getInsertStickerInfo() {
        return this.LIZ;
    }

    public OpenStickerEventKt() {
        this(null);
    }

    public OpenStickerEventKt(InsertStickerInfo insertStickerInfo) {
        this.LIZ = insertStickerInfo;
    }
}
