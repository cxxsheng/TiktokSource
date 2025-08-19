package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.model.GreetEmojiList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ueU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1716190ueU {
    public final String LIZ;
    public final GreetEmojiList LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1716190ueU)) {
            return false;
        }
        C1716190ueU c1716190ueU = (C1716190ueU) obj;
        return Intrinsics.areEqual(this.LIZ, c1716190ueU.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1716190ueU.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        GreetEmojiList greetEmojiList = this.LIZIZ;
        return iHashCode + (greetEmojiList == null ? 0 : greetEmojiList.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoadData(secUid=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1716190ueU(String secUid, GreetEmojiList greetEmojiList) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        this.LIZ = secUid;
        this.LIZIZ = greetEmojiList;
    }
}
