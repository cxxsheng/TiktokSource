package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0uPN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1706820uPN {
    public static final /* synthetic */ int LIZJ = 0;
    public Message LIZ;
    public int LIZIZ;

    public C1706820uPN() {
        throw null;
    }

    public final CopyOnWriteArrayList<Long> LIZIZ() {
        throw null;
    }

    public final CopyOnWriteArrayList<IMMember> LIZJ() {
        throw null;
    }

    public final int LIZ() {
        return LIZIZ().size();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpotReadState:{");
        sb.append(this.LIZ.getMsgId());
        sb.append(", ");
        sb.append(this.LIZIZ);
        sb.append(", [");
        sb.append(LIZIZ());
        sb.append("], [");
        sb.append(LIZJ());
        sb.append("] getReaderCount = ");
        sb.append(LIZ());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZLLL(boolean z) {
        int i = this.LIZIZ;
        if (i != 2 && i != 3) {
            return true;
        }
        if (z || i != 2) {
            return false;
        }
        throw null;
    }
}
