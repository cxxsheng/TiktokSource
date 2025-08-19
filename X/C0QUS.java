package X;

import com.bytedance.ilasdk.jni.Face;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QUS, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QUS extends C0QUV {
    public final List<String> LIZJ;
    public final List<Face> LIZLLL;
    public final String LJ;
    public final Face LJFF;

    @Override // X.C0QUV
    public final Object LIZ() {
        return this.LJFF;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C0QUS(List<String> assetIDs, List<? extends Face> facesData, String name, Face coverData) {
        Intrinsics.checkNotNullParameter(assetIDs, "assetIDs");
        Intrinsics.checkNotNullParameter(facesData, "facesData");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(coverData, "coverData");
        String str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) assetIDs);
        super(str == null ? "" : str, coverData);
        this.LIZJ = assetIDs;
        this.LIZLLL = facesData;
        this.LJ = name;
        this.LJFF = coverData;
    }
}
