package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ItemPreAccessChargeInfo;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u31, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1692960u31 extends C03O2 {
    public final Aweme LIZJ;

    @Override // X.C03O2
    public final Map<String, String> LIZIZ() {
        ItemPreAccessChargeInfo itemPreAccessChargeInfo;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Aweme aweme = this.LIZJ;
        if (aweme != null && (itemPreAccessChargeInfo = aweme.preAccessChargeInfo) != null) {
            String str = itemPreAccessChargeInfo.brandId;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            linkedHashMap.put("brand_id", str);
            String str3 = itemPreAccessChargeInfo.brandName;
            if (str3 != null) {
                str2 = str3;
            }
            linkedHashMap.put("brand_name", str2);
        }
        return linkedHashMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1692960u31(String scene, Aweme aweme) {
        super(scene, CollectionsKt__CollectionsJVMKt.listOf(new C03O5(SetsKt__SetsKt.setOf((Object[]) new String[]{"brand_id", "brand_name"}))));
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZJ = aweme;
    }
}
