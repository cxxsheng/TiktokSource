package X;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.operators.OperatorConfig;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03PO, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03PO extends C03P2 {
    public final String c;

    @Override // X.InterfaceC886503Rs
    public final String LJII() {
        return this.c;
    }

    @Override // X.AbstractC886003Rn, X.InterfaceC886503Rs
    public final List<OperatorConfig> LJIIIIZZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(new OperatorConfig("old", null));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C03PO(C03QH selector) {
        super(selector);
        Intrinsics.checkNotNullParameter(selector, "selector");
        this.c = "s_ts";
    }
}
