package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QUV, reason: invalid class name */
/* loaded from: classes9.dex */
public class C0QUV extends C0QUU {
    public final Object LIZIZ;

    public Object LIZ() {
        return this.LIZIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0QUV(String assetID, Object coverData) {
        super(assetID);
        Intrinsics.checkNotNullParameter(assetID, "assetID");
        Intrinsics.checkNotNullParameter(coverData, "coverData");
        this.LIZIZ = coverData;
    }
}
