package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KQc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C521390KQc extends AbstractC525390KcI {
    public final String LJFF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C521390KQc(long j, String convId, String messageRange, boolean z, boolean z2) {
        super("manual", j, convId, z, z2);
        Intrinsics.checkNotNullParameter(convId, "convId");
        Intrinsics.checkNotNullParameter(messageRange, "messageRange");
        this.LJFF = messageRange;
    }
}
