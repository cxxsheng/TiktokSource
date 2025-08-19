package X;

import com.ss.android.ad.applinksdk.model.AppLinkResult;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12WB, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12WB {
    public final List<C12WO> LIZ;
    public final C12W5 LIZIZ;
    public final int LIZJ;

    public final AppLinkResult LIZ() {
        return this.LIZ.get(this.LIZJ).intercept(new C12WB(this.LIZ, this.LIZIZ, this.LIZJ + 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C12WB(List<? extends C12WO> interceptors, C12W5 model, int i) {
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = interceptors;
        this.LIZIZ = model;
        this.LIZJ = i;
    }
}
