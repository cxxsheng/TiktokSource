package com.bytedance.android.livesdk.chatroom.event;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class ChangeStickerEvent {
    public final String LIZ;
    public final Effect LIZIZ;
    public final boolean LIZJ;
    public final ChangeStickerListener LIZLLL;
    public final Bundle LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChangeStickerEvent)) {
            return false;
        }
        ChangeStickerEvent changeStickerEvent = (ChangeStickerEvent) obj;
        return Intrinsics.areEqual(this.LIZ, changeStickerEvent.LIZ) && Intrinsics.areEqual(this.LIZIZ, changeStickerEvent.LIZIZ) && this.LIZJ == changeStickerEvent.LIZJ && Intrinsics.areEqual(this.LIZLLL, changeStickerEvent.LIZLLL) && Intrinsics.areEqual(this.LJ, changeStickerEvent.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        ChangeStickerListener changeStickerListener = this.LIZLLL;
        return ((iHashCode + (changeStickerListener == null ? 0 : changeStickerListener.hashCode())) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChangeStickerEvent(panel=");
        sb.append(this.LIZ);
        sb.append(", effect=");
        sb.append(this.LIZIZ);
        sb.append(", use=");
        sb.append(this.LIZJ);
        sb.append(", listener=");
        sb.append(this.LIZLLL);
        sb.append(", extra=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Effect getEffect() {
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

    public ChangeStickerEvent(String panel, Effect effect, boolean z, ChangeStickerListener changeStickerListener, Bundle extra) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = panel;
        this.LIZIZ = effect;
        this.LIZJ = z;
        this.LIZLLL = changeStickerListener;
        this.LJ = extra;
    }
}
