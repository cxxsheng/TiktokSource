package X;

import com.bytedance.ies.ezlist.paging.EzPagingEvent;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XEW, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XEW<T> extends EzPagingEvent.Success<T> {
    public final List<T> LIZJ;
    public final boolean LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0XEW(List<? extends T> data, List<? extends T> loadData, boolean z) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(loadData, "loadData");
        this.LIZJ = loadData;
        this.LIZLLL = z;
    }
}
