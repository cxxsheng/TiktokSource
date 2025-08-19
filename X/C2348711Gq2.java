package X;

import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gq2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2348711Gq2 {
    public final Emoji LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2348711Gq2) {
            return CheckNpe.checkEqual(((C2348711Gq2) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DanmuEmojiUploadModel:%s,%s", LIZ());
    }

    public C2348711Gq2(Emoji emoji, String localPath) {
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        this.LIZ = emoji;
        this.LIZIZ = localPath;
    }
}
