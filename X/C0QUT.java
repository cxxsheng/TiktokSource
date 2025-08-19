package X;

import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QUT, reason: invalid class name */
/* loaded from: classes9.dex */
public class C0QUT extends C0QUV {
    public final List<String> LIZJ;
    public final String LIZLLL;
    public final String LJ;

    @Override // X.C0QUV
    public final Object LIZ() {
        return this.LJ;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0QUT(List<String> assetIDs, String name, String coverData) {
        Intrinsics.checkNotNullParameter(assetIDs, "assetIDs");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(coverData, "coverData");
        String str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) assetIDs);
        super(str == null ? "" : str, coverData);
        this.LIZJ = assetIDs;
        this.LIZLLL = name;
        this.LJ = coverData;
    }
}
