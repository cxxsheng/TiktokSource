package X;

import com.ss.ugc.live.sdk.platform.bytelink.data.idl.AllTenantPublishers;
import com.ss.ugc.live.sdk.platform.bytelink.data.idl.TenantPublishers;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14da, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20352314da {
    public final ConcurrentHashMap<String, TenantPublishers> LIZ = new ConcurrentHashMap<>();

    public final AllTenantPublishers LIZ() {
        AllTenantPublishers.Builder builder = new AllTenantPublishers.Builder();
        builder.tenant_publishers_map(new HashMap(this.LIZ));
        AllTenantPublishers allTenantPublishersBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(allTenantPublishersBuild, "AllTenantPublishers.Buil…ap))\n            .build()");
        return allTenantPublishersBuild;
    }
}
