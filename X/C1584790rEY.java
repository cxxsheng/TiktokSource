package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0rEY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1584790rEY {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InputCheckResult{validEndIndex=");
        sb.append(this.LIZ);
        sb.append(", totalCount=");
        sb.append(this.LIZIZ);
        sb.append(", emojiCount=");
        sb.append(this.LIZJ);
        sb.append(", liveEmojiCount=");
        sb.append(this.LIZLLL);
        sb.append(", length=");
        sb.append(this.LJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
