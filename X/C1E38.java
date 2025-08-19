package X;

import com.bytedance.android.shopping.model.VisualSearchLogData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E38, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E38 extends C1E39 {
    public final C1E37 a;
    public final int b;
    public final VisualSearchLogData c;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 101;
    }

    public C1E38(C1E37 product, int i, VisualSearchLogData logData) {
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(logData, "logData");
        this.a = product;
        this.b = i;
        this.c = logData;
    }
}
