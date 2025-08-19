package com.bytedance.android.livesdk.chatroom.event;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class ChangeStickerEventV2 {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final ChangeStickerListener LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChangeStickerEventV2)) {
            return false;
        }
        ChangeStickerEventV2 changeStickerEventV2 = (ChangeStickerEventV2) obj;
        return Intrinsics.areEqual(this.LIZ, changeStickerEventV2.LIZ) && Intrinsics.areEqual(this.LIZIZ, changeStickerEventV2.LIZIZ) && this.LIZJ == changeStickerEventV2.LIZJ && Intrinsics.areEqual(this.LIZLLL, changeStickerEventV2.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        ChangeStickerListener changeStickerListener = this.LIZLLL;
        return iHashCode + (changeStickerListener == null ? 0 : changeStickerListener.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChangeStickerEventV2(panel=");
        sb.append(this.LIZ);
        sb.append(", effectID=");
        sb.append(this.LIZIZ);
        sb.append(", use=");
        sb.append(this.LIZJ);
        sb.append(", listener=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEffectID() {
        return this.LIZIZ;
    }

    public final ChangeStickerListener getListener() {
        return this.LIZLLL;
    }

    public final String getPanel() {
        return this.LIZ;
    }

    public final boolean getUse() {
        return this.LIZJ;
    }

    public ChangeStickerEventV2(String panel, String effectID, boolean z, ChangeStickerListener changeStickerListener) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(effectID, "effectID");
        this.LIZ = panel;
        this.LIZIZ = effectID;
        this.LIZJ = z;
        this.LIZLLL = changeStickerListener;
    }
}
