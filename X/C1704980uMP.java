package X;

import X.C0MXR;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uMP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1704980uMP<D extends C0MXR<? extends BaseContent>> {
    public final InjectionAware LIZ;
    public final D LIZIZ;
    public final CellInteract LIZJ;

    public C1704980uMP(InjectionAware injectionAware, D data, CellInteract cellInteract) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(cellInteract, "cellInteract");
        this.LIZ = injectionAware;
        this.LIZIZ = data;
        this.LIZJ = cellInteract;
    }
}
