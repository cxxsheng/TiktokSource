package X;

import Y.AComparatorS87S0000000_36;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xuT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1841420xuT implements C0LUE<IMContact> {
    @Override // X.C0LUE
    public final void LIZIZ(C0LUC dataContext) {
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
    }

    @Override // X.C0LUE
    public final void LIZJ(C0LUC dataContext) {
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
    }

    @Override // X.C0LUE
    public final List LIZ(C0LUC dataContext, List dataList) {
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        return CollectionsKt___CollectionsKt.sortedWith(dataList, new AComparatorS87S0000000_36(6));
    }
}
