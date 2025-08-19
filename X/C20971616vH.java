package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16vH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20971616vH implements InterfaceC20988216xx, InterfaceC20919716mu, C07VH {
    public C408820Ftl a;

    @Override // X.InterfaceC20988216xx
    public final void loadLinker(long j, long j2, boolean z, C20895616j1 logInfo) {
        Intrinsics.checkNotNullParameter(logInfo, "logInfo");
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC20988216xx
    public final void unloadLinker(long j, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
    }

    @Override // X.InterfaceC20919716mu
    public final C408820Ftl LIZ() {
        return this.a;
    }

    @Override // X.InterfaceC20988216xx
    public final void updateLinkInfo(Map<String, String> map, long j, Map<String, String> map2) {
        Map map3;
        Map map4;
        Map<String, String> map5;
        if (j == 0) {
            this.a = null;
            return;
        }
        if (map != null) {
            map3 = MapsKt__MapsKt.toMap(map);
        } else {
            map3 = null;
        }
        if (map2 != null) {
            map4 = MapsKt__MapsKt.toMap(map2);
        } else {
            map4 = null;
        }
        this.a = new C408820Ftl(map3, j, map4);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateLinkInfo ");
        C408820Ftl c408820Ftl = this.a;
        if (c408820Ftl != null) {
            map5 = c408820Ftl.LIZ;
        } else {
            map5 = null;
        }
        sb.append(map5);
        C21223317um.LIZJ(4, "LoadLinkerService", StringBuilderCache.release(sb), null);
    }
}
