package X;

import com.ss.ugc.aweme.creative.FilterModel;
import com.ss.ugc.aweme.creative.InfiniFilterData;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ldy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1369910ldy {
    public final InfiniFilterData LIZ;
    public List<FilterModel> LIZIZ;

    public C1369910ldy(InfiniFilterData initial) {
        Intrinsics.checkNotNullParameter(initial, "initial");
        this.LIZ = initial;
        this.LIZIZ = CollectionsKt___CollectionsKt.toMutableList((Collection) initial.getFilters());
    }
}
