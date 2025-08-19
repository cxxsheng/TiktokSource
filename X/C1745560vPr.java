package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vPr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1745560vPr {
    public static final /* synthetic */ int LJFF = 0;
    public final Message LIZ;
    public final C1743790vN0 LIZIZ;
    public final Integer LIZJ;
    public final C2246011Com LIZLLL;
    public final int LJ;

    static {
        new C1745570vPs();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageNotification(message=");
        sb.append(this.LIZ);
        sb.append(", property=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1745560vPr(Message message, C1743790vN0 c1743790vN0, Integer num, C2246011Com c2246011Com, int i) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = message;
        this.LIZIZ = c1743790vN0;
        this.LIZJ = num;
        this.LIZLLL = c2246011Com;
        this.LJ = i;
    }
}
