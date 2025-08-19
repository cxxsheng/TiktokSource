package X;

import com.bytedance.locallife.pdp.view.GoodsDetailDialogFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16IV, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16IV<T extends GoodsDetailDialogFragment> {
    public final String LIZ;
    public final Function0<T> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C16IV(String className, String simpleName, Function0<? extends T> getIns) {
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(simpleName, "simpleName");
        Intrinsics.checkNotNullParameter(getIns, "getIns");
        this.LIZ = className;
        this.LIZIZ = getIns;
    }
}
