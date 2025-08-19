package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.rips.State;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uZG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1712950uZG implements State {
    public final boolean a;
    public final List<Emoji> b;

    public C1712950uZG() {
        this(3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1712950uZG)) {
            return false;
        }
        C1712950uZG c1712950uZG = (C1712950uZG) obj;
        return this.a == c1712950uZG.a && Intrinsics.areEqual(this.b, c1712950uZG.b);
    }

    public final int hashCode() {
        int i = (this.a ? 1231 : 1237) * 31;
        List<Emoji> list = this.b;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BirthdayState(show=");
        sb.append(this.a);
        sb.append(", emojiList=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1712950uZG(int i) {
        this(false, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1712950uZG(boolean z, List<? extends Emoji> list) {
        this.a = z;
        this.b = list;
    }
}
