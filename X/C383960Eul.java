package X;

import com.bytedance.ies.ezlist.paging.EzPagingEvent;
import com.bytedance.ies.ezlist.paging.EzPagingLoadType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eul, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C383960Eul<T> extends EzPagingEvent<T> {
    public final Throwable LIZIZ;
    public final EzPagingLoadType LIZJ;

    public C383960Eul(Throwable error, EzPagingLoadType loadType) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        this.LIZIZ = error;
        this.LIZJ = loadType;
    }
}
