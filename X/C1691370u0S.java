package X;

import com.ss.android.ugc.aweme.payment.trackevent.CeButtonClickType;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u0S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1691370u0S extends AbstractC1691340u0P {
    public final CeButtonClickType LIZLLL;

    @Override // X.AbstractC1691340u0P
    public final Map<String, String> LIZLLL() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("click_type", this.LIZLLL.getValue());
        return linkedHashMap;
    }

    public C1691370u0S(String scene, C1691350u0Q buttonInfo, CeButtonClickType clickType) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(buttonInfo, "buttonInfo");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        CeButtonClickType[] ceButtonClickTypeArrValues = CeButtonClickType.values();
        ArrayList arrayList = new ArrayList(ceButtonClickTypeArrValues.length);
        for (CeButtonClickType ceButtonClickType : ceButtonClickTypeArrValues) {
            arrayList.add(ceButtonClickType.getValue());
        }
        super(scene, buttonInfo, CollectionsKt__CollectionsJVMKt.listOf(new C03O4("click_type", CollectionsKt___CollectionsKt.toSet(arrayList))));
        this.LIZLLL = clickType;
    }
}
