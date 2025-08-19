package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ake, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class C951210ake extends C946100acP {
    public final String LIZIZ;
    public final boolean LIZJ;

    public /* synthetic */ C951210ake(int i, String str, int i2) {
        this(i, (i2 & 2) != 0 ? "" : str, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C951210ake(int i, String title, boolean z) {
        super(i);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZIZ = title;
        this.LIZJ = z;
    }
}
