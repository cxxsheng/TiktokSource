package X;

import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fo3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1145520fo3 {
    public final LinkedList<String> LIZ = new LinkedList<>();

    public final void LIZ(String emoji) {
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        if (this.LIZ.contains(emoji)) {
            this.LIZ.remove(emoji);
        }
        if (this.LIZ.size() >= 8) {
            this.LIZ.poll();
        }
        this.LIZ.offer(emoji);
    }
}
