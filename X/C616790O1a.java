package X;

import com.google.gson.Gson;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O1a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C616790O1a {
    public static final C0O1K LIZ;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0O1K] */
    static {
        new Gson();
        LIZ = new C0O1U() { // from class: X.0O1K
            @Override // X.C0O1U
            public final AbstractC616910O1m LIZ(C0O1N dto, List<? extends C0O1N> siblings) {
                List<String> listEmptyList;
                Intrinsics.checkNotNullParameter(dto, "dto");
                Intrinsics.checkNotNullParameter(siblings, "siblings");
                C0O1X c0o1x = (C0O1X) C0O0Z.LIZ(dto.LIZ(), C0O1X.class);
                if (c0o1x == null || (listEmptyList = c0o1x.LIZ()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                return new C0O1V(listEmptyList);
            }
        };
    }
}
