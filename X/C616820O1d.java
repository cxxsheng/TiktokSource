package X;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O1d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C616820O1d {
    public static final C0O1J LIZ = new C0O1U() { // from class: X.0O1J
        @Override // X.C0O1U
        public final AbstractC616910O1m LIZ(C0O1N dto, List<? extends C0O1N> siblings) {
            List<String> listEmptyList;
            Intrinsics.checkNotNullParameter(dto, "dto");
            Intrinsics.checkNotNullParameter(siblings, "siblings");
            C0O1W c0o1w = (C0O1W) C0O0Z.LIZ(dto.LIZ(), C0O1W.class);
            if (c0o1w == null || (listEmptyList = c0o1w.LIZ()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            return new C0O1I(listEmptyList);
        }
    };
}
