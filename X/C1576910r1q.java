package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r1q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1576910r1q {
    public final List<Long> LIZ;
    public long LIZIZ;

    public C1576910r1q() {
        this(null, 3);
    }

    public C1576910r1q(List exposedEmojiIdList, int i) {
        exposedEmojiIdList = (i & 1) != 0 ? new ArrayList() : exposedEmojiIdList;
        Intrinsics.checkNotNullParameter(exposedEmojiIdList, "exposedEmojiIdList");
        this.LIZ = exposedEmojiIdList;
        this.LIZIZ = 0L;
    }
}
