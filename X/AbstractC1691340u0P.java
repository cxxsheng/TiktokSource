package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonStatus;
import com.ss.android.ugc.aweme.payment.trackevent.CePaidEntrance;
import com.ss.android.ugc.aweme.payment.trackevent.CeWatchStatus;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u0P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1691340u0P extends C03O2 {
    public final C1691350u0Q LIZJ;

    public abstract Map<String, String> LIZLLL();

    @Override // X.C03O2
    public final Map<String, String> LIZIZ() {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("ce_button_status", this.LIZJ.LIZ.getValue());
        linkedHashMap.put("ce_watch_status", this.LIZJ.LIZIZ.getValue());
        linkedHashMap.put("ce_paid_entrance", this.LIZJ.LIZJ.getValue());
        if (this.LIZJ.LIZLLL) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("is_double_list", str);
        linkedHashMap.putAll(LIZLLL());
        return linkedHashMap;
    }

    public AbstractC1691340u0P(String scene, C1691350u0Q buttonInfo, List<? extends C03O3> specificConstraints) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(buttonInfo, "buttonInfo");
        Intrinsics.checkNotNullParameter(specificConstraints, "specificConstraints");
        C03O3[] c03o3Arr = new C03O3[5];
        c03o3Arr[0] = new C03O5(SetsKt__SetsKt.setOf((Object[]) new String[]{"ce_button_status", "ce_watch_status", "ce_paid_entrance", "is_double_list"}));
        CeButtonStatus[] ceButtonStatusArrValues = CeButtonStatus.values();
        ArrayList arrayList = new ArrayList(ceButtonStatusArrValues.length);
        for (CeButtonStatus ceButtonStatus : ceButtonStatusArrValues) {
            arrayList.add(ceButtonStatus.getValue());
        }
        c03o3Arr[1] = new C03O4("ce_button_status", CollectionsKt___CollectionsKt.toSet(arrayList));
        CeWatchStatus[] ceWatchStatusArrValues = CeWatchStatus.values();
        ArrayList arrayList2 = new ArrayList(ceWatchStatusArrValues.length);
        for (CeWatchStatus ceWatchStatus : ceWatchStatusArrValues) {
            arrayList2.add(ceWatchStatus.getValue());
        }
        c03o3Arr[2] = new C03O4("ce_watch_status", CollectionsKt___CollectionsKt.toSet(arrayList2));
        CePaidEntrance[] cePaidEntranceArrValues = CePaidEntrance.values();
        ArrayList arrayList3 = new ArrayList(cePaidEntranceArrValues.length);
        for (CePaidEntrance cePaidEntrance : cePaidEntranceArrValues) {
            arrayList3.add(cePaidEntrance.getValue());
        }
        c03o3Arr[3] = new C03O4("ce_paid_entrance", CollectionsKt___CollectionsKt.toSet(arrayList3));
        c03o3Arr[4] = new C03O4("is_double_list", SetsKt__SetsKt.setOf((Object[]) new String[]{ProfileManager.VERSION, "0"}));
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(c03o3Arr);
        listMutableListOf.addAll(specificConstraints);
        super(scene, listMutableListOf);
        this.LIZJ = buttonInfo;
    }
}
