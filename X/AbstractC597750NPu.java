package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NPu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC597750NPu extends AbstractC597700NPp {
    public final String LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC597750NPu(String desc, String uniqueId) {
        super(desc);
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        this.LIZJ = uniqueId;
    }
}
