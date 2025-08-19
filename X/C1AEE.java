package X;

import com.bytedance.ies.fluent2.cache.ListCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AEE, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AEE<Item> extends C2180381AEv<Item> implements C1AF1<Item> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1AEE(InterfaceC2180411AEy cache, ListCache uiCache) {
        super(cache);
        Intrinsics.checkNotNullParameter(cache, "cache");
        Intrinsics.checkNotNullParameter(uiCache, "uiCache");
        new C2180381AEv(uiCache);
    }
}
