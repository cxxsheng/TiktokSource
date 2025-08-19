package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.emoji.aiemoji.model.AIEmojiAddResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vJO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1741550vJO {
    public final AIEmojiAddResponse LIZ;
    public final List<C1DDE> LIZIZ;
    public final Long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1741550vJO)) {
            return false;
        }
        C1741550vJO c1741550vJO = (C1741550vJO) obj;
        return Intrinsics.areEqual(this.LIZ, c1741550vJO.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1741550vJO.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1741550vJO.LIZJ);
    }

    public final int hashCode() {
        AIEmojiAddResponse aIEmojiAddResponse = this.LIZ;
        int iHashCode = (aIEmojiAddResponse == null ? 0 : aIEmojiAddResponse.hashCode()) * 31;
        List<C1DDE> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Long l = this.LIZJ;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIEmojiAddResult(addResponse=");
        sb.append(this.LIZ);
        sb.append(", originStickerList=");
        sb.append(this.LIZIZ);
        sb.append(", uploadDuration=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1741550vJO() {
        this(null, null, null);
    }

    public C1741550vJO(AIEmojiAddResponse aIEmojiAddResponse, List<C1DDE> list, Long l) {
        this.LIZ = aIEmojiAddResponse;
        this.LIZIZ = list;
        this.LIZJ = l;
    }
}
