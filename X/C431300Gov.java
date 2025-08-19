package X;

import com.bytedance.ies.fluent2.net.FluentDataInterceptChain;
import com.bytedance.ies.fluent2.net.RequestType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gov, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C431300Gov<Item, Response> implements InterfaceC431310Gow {
    public final InterfaceC431310Gow<Item, Response, Object> LIZ;

    @Override // X.InterfaceC431310Gow
    public final RequestType LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // X.InterfaceC431310Gow
    public final List<Item> LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // X.InterfaceC431310Gow
    public final Response response() {
        return this.LIZ.response();
    }

    @Override // X.InterfaceC431310Gow
    public final List<Item> LIZ(List<? extends Item> list) {
        return this.LIZ.LIZ(list);
    }

    public C431300Gov(FluentDataInterceptChain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        this.LIZ = chain;
    }
}
