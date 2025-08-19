package X;

import com.bytedance.android.live.effect.sticker.viewmodel.StickerPreviewStatus;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lQ2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1361270lQ2 {
    public final StickerPreviewStatus LIZ;
    public final Sticker LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1361270lQ2)) {
            return false;
        }
        C1361270lQ2 c1361270lQ2 = (C1361270lQ2) obj;
        return this.LIZ == c1361270lQ2.LIZ && Intrinsics.areEqual(this.LIZIZ, c1361270lQ2.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Sticker sticker = this.LIZIZ;
        return iHashCode + (sticker == null ? 0 : sticker.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StickerPreviewStatusInfo(status=");
        sb.append(this.LIZ);
        sb.append(", sticker=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1361270lQ2(StickerPreviewStatus status, Sticker sticker) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.LIZ = status;
        this.LIZIZ = sticker;
    }
}
