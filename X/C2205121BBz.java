package X;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BBz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2205121BBz {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final List<C2205121BBz> LJ;

    public C2205121BBz(String id, String title, String str, String str2, List subItems, int i) {
        str = (i & 8) != 0 ? null : str;
        str2 = (i & 32) != 0 ? null : str2;
        subItems = (i & 64) != 0 ? CollectionsKt__CollectionsKt.emptyList() : subItems;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subItems, "subItems");
        this.LIZ = id;
        this.LIZIZ = title;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = subItems;
    }
}
