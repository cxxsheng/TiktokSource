package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.trackevent.CeContentSaleType;
import java.util.ArrayList;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u2x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1692920u2x extends C03O2 {
    public final Aweme LIZJ;

    /* JADX WARN: Removed duplicated region for block: B:63:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x017c  */
    @Override // X.C03O2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.String> LIZIZ() {
        /*
            Method dump skipped, instructions count: 809
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1692920u2x.LIZIZ():java.util.Map");
    }

    public C1692920u2x(Aweme aweme, String scene) {
        boolean z;
        Intrinsics.checkNotNullParameter(scene, "scene");
        C03O3[] c03o3Arr = new C03O3[4];
        c03o3Arr[0] = new C03O5(SetsKt__SetsKt.setOf((Object[]) new String[]{"ce_spu_id", "ce_sku_id", "ce_contentsale_type"}));
        if (!C1693080u3D.LIZJ(aweme) && !C1693080u3D.LIZLLL(aweme) && !C1693080u3D.LJIIJ(aweme) && !C1693080u3D.LJIILJJIL(aweme)) {
            z = false;
        } else {
            z = true;
        }
        c03o3Arr[1] = new C03O6("ce_sale_type", z);
        CeContentSaleType[] ceContentSaleTypeArrValues = CeContentSaleType.values();
        ArrayList arrayList = new ArrayList(ceContentSaleTypeArrValues.length);
        for (CeContentSaleType ceContentSaleType : ceContentSaleTypeArrValues) {
            arrayList.add(ceContentSaleType.getValue());
        }
        Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(arrayList);
        mutableSet.add("null");
        c03o3Arr[2] = new C03O4("ce_sale_type", mutableSet);
        CeContentSaleType[] ceContentSaleTypeArrValues2 = CeContentSaleType.values();
        ArrayList arrayList2 = new ArrayList(ceContentSaleTypeArrValues2.length);
        for (CeContentSaleType ceContentSaleType2 : ceContentSaleTypeArrValues2) {
            arrayList2.add(ceContentSaleType2.getValue());
        }
        c03o3Arr[3] = new C03O4("ce_contentsale_type", CollectionsKt___CollectionsKt.toSet(arrayList2));
        super(scene, CollectionsKt__CollectionsKt.listOf((Object[]) c03o3Arr));
        this.LIZJ = aweme;
    }
}
