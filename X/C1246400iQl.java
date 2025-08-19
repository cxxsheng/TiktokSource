package X;

import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.helios.api.consumer.PrivacyEventLegacy;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0iQl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1246400iQl implements InterfaceC1247570iSe {
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"0", GeckoXAdapter.INVALID_BUCKET_ID, "false", "null", "", "[]", "{}"});
    public InterfaceC1248080iTT LIZ;

    @Override // X.InterfaceC1247570iSe
    public final String LIZ() {
        return "PrivacyEvent";
    }

    @Override // X.InterfaceC1247570iSe
    public final void LIZIZ(InterfaceC1247650iSm interfaceC1247650iSm) {
        if (interfaceC1247650iSm instanceof PrivacyEventLegacy) {
            C1247060iRp.LIZIZ(this.LIZ, (PrivacyEventLegacy) interfaceC1247650iSm);
        }
    }
}
