package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cav, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1022060cav extends AbstractC1022050cau {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1022060cav(String message, AbstractC1022140cb3 abstractC1022140cb3, AbstractC1022140cb3 abstractC1022140cb32) {
        super(message, abstractC1022140cb3, abstractC1022140cb32);
        Intrinsics.checkNotNullParameter(message, "message");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1022060cav(String message, AbstractC1022140cb3 abstractC1022140cb3, int i) {
        abstractC1022140cb3 = (i & 2) != 0 ? null : abstractC1022140cb3;
        Intrinsics.checkNotNullParameter(message, "message");
        super(message, abstractC1022140cb3, (AbstractC1022140cb3) null);
    }
}
