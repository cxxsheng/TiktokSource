package X;

import com.bytedance.ies.ezlist.paging.EzPagingEvent;
import com.bytedance.ies.ezlist.paging.EzPagingLoadType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eum, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C383970Eum<T> extends EzPagingEvent<T> {
    public final EzPagingLoadType LIZIZ;

    public C383970Eum(EzPagingLoadType loadType) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        this.LIZIZ = loadType;
    }
}
