package X;

import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomBaseDynamicEmoji;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q1A, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q1A {
    public final int LIZ;
    public final TalkRoomBaseDynamicEmoji LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0Q1A) {
            return CheckNpe.checkEqual(((C0Q1A) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TalkRoomEmojiEvent:%s,%s,%s", LIZ());
    }

    public C0Q1A(TalkRoomBaseDynamicEmoji emoji) {
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        this.LIZ = 2;
        this.LIZIZ = emoji;
        this.LIZJ = false;
    }
}
