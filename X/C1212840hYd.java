package X;

import androidx.lifecycle.Lifecycle;
import com.ss.android.ugc.aweme.search.smart.rerank.strategy.SearchSmartTrigger;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hYd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1212840hYd {
    public final String LIZ;
    public final Lifecycle LIZIZ;
    public final InterfaceC1213200hZD LIZJ;
    public final List<AbstractC1213220hZF<C1213000hYt>> LIZLLL;
    public final List<SearchSmartTrigger> LJ;
    public final List<SearchSmartTrigger> LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public C1212840hYd(String businessName, Lifecycle lifecycle, InterfaceC1213200hZD depend, List<? extends AbstractC1213220hZF<C1213000hYt>> handlerList, List<? extends SearchSmartTrigger> list, List<? extends SearchSmartTrigger> list2) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(depend, "depend");
        Intrinsics.checkNotNullParameter(handlerList, "handlerList");
        this.LIZ = businessName;
        this.LIZIZ = lifecycle;
        this.LIZJ = depend;
        this.LIZLLL = handlerList;
        this.LJ = list;
        this.LJFF = list2;
    }
}
