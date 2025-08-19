package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HCQ, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HCQ {
    public final int LIZ;
    public final String LIZIZ;
    public final C1HCJ LIZJ;
    public final Object[] LIZLLL;

    public C1HCQ(int i, String originTag, C1HCJ asyncLog, Object[] message) {
        Intrinsics.checkNotNullParameter(originTag, "originTag");
        Intrinsics.checkNotNullParameter(asyncLog, "asyncLog");
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = i;
        this.LIZIZ = originTag;
        this.LIZJ = asyncLog;
        this.LIZLLL = message;
    }
}
