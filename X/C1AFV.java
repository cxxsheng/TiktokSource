package X;

import com.bytedance.ies.fluent.cache.ListCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AFV, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AFV<RequestParam, Item, Response> {
    public final InterfaceC2180461AFd<Item> LIZ;

    public final C2180591AFq<Response, RequestParam> LIZ() {
        Object extra = this.LIZ.getExtra();
        if (extra instanceof C2180591AFq) {
            return (C2180591AFq) extra;
        }
        return null;
    }

    public C1AFV(ListCache cache) {
        Intrinsics.checkNotNullParameter(cache, "cache");
        this.LIZ = cache;
    }
}
