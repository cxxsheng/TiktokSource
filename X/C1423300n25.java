package X;

import com.bytedance.android.livesdk.chatroom.event.ChangeStickerEventV2;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n25, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1423300n25 {
    public final ChangeStickerEventV2 LIZ;
    public boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1423300n25) {
            return CheckNpe.checkEqual(((C1423300n25) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveGiftMenuStickerServiceWidget$ChangeStickerTask:%s,%s", LIZ());
    }

    public C1423300n25(ChangeStickerEventV2 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZ = event;
        this.LIZIZ = false;
    }
}
