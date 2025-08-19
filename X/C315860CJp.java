package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CJp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C315860CJp extends AbstractC315830CJm {
    public final String LIZIZ;
    public final AbstractC315820CJl LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C315860CJp(String linkId, AbstractC315820CJl closeType) {
        super("SelfClose");
        Intrinsics.checkNotNullParameter(linkId, "linkId");
        Intrinsics.checkNotNullParameter(closeType, "closeType");
        this.LIZIZ = linkId;
        this.LIZJ = closeType;
    }
}
