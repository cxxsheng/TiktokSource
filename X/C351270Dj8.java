package X;

import com.bytedance.jedi.model.combine.Combine;
import com.bytedance.jedi.model.fetcher.IFetcher;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dj8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C351270Dj8 {
    public static Combine LIZ(IFetcher fetcher, InterfaceC351220Dj3 cache, Function1 block) {
        Intrinsics.checkNotNullParameter(fetcher, "fetcher");
        Intrinsics.checkNotNullParameter(cache, "cache");
        Intrinsics.checkNotNullParameter(block, "block");
        Combine.Mapper mapper = new Combine.Mapper();
        block.invoke(mapper);
        return new Combine(fetcher, cache, mapper);
    }
}
