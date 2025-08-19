package X;

import com.bytedance.android.shopping.abscontainer.arch.core.starter.PageInfo;
import com.bytedance.android.shopping.skubuy.starter.SkuBuyPageInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DhN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C350180DhN {
    public final PageInfo LIZ;
    public final InterfaceC356010Dqm LIZIZ;
    public final Class<?> LIZJ;

    public C350180DhN(SkuBuyPageInfo pageInfo, C350110DhG queryAPI, Class containerClazz) {
        Intrinsics.checkNotNullParameter(pageInfo, "pageInfo");
        Intrinsics.checkNotNullParameter(queryAPI, "queryAPI");
        Intrinsics.checkNotNullParameter(containerClazz, "containerClazz");
        this.LIZ = pageInfo;
        this.LIZIZ = queryAPI;
        this.LIZJ = containerClazz;
    }
}
