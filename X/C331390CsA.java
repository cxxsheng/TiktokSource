package X;

import android.view.View;
import com.bytedance.android.bst.api.BstItem;
import com.bytedance.android.bst.api.BstItemBuilder;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.bst.api.IBstReporter;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CsA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C331390CsA {
    public AnchorV4VM LIZ;
    public final Map<String, Object> LIZIZ = new LinkedHashMap();
    public final Set<String> LIZJ = new LinkedHashSet();
    public final String LIZLLL = String.valueOf(System.currentTimeMillis());

    public static String LIZ(int i, Integer num) {
        int iIntValue;
        if (i == 1) {
            return "a1.b8094.c442160.d49291";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("a1.b8094.c442160.d043746+");
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        sb.append(iIntValue + 1);
        return StringBuilderCache.release(sb);
    }

    public final void LIZLLL(int i, int i2) {
        LIZJ(this, "pro_detail_module_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("show_type", String.valueOf(i)), TuplesKt.to("is_explain", String.valueOf(i2))), 28);
    }

    public final void LJ(int i, String str, View view) {
        Integer num;
        Intrinsics.checkNotNullParameter(view, "view");
        Object tag = view.getTag();
        if (tag instanceof Integer) {
            num = (Integer) tag;
        } else {
            num = null;
        }
        String strLIZ = LIZ(i, num);
        Map<String, ? extends Object> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("product_entrance_style", "pd_live_list_product"), TuplesKt.to("product_id", str), TuplesKt.to("is_explain", String.valueOf(i)));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show_product-");
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append('-');
        sb.append(i);
        LIZIZ(view, strLIZ, "show_product", mapMapOf, 1, StringBuilderCache.release(sb));
    }

    public static void LIZJ(C331390CsA c331390CsA, String str, Map map, int i) {
        boolean z;
        String str2 = null;
        if ((i & 2) != 0) {
            map = null;
        }
        if ((i & 4) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 8) != 0) {
            str2 = "";
        }
        c331390CsA.getClass();
        if (!z && str2 != null) {
            if (!c331390CsA.LIZJ.contains(str2)) {
                c331390CsA.LIZJ.add(str2);
            } else {
                return;
            }
        }
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VM = c331390CsA.LIZ;
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
        if (anchorV4TrackerImplLIZIZ != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(c331390CsA.LIZIZ);
            if (map != null) {
                linkedHashMap.putAll(map);
                linkedHashMap.put("module_request_id", c331390CsA.LIZLLL);
            }
            anchorV4TrackerImplLIZIZ.LIZLLL = linkedHashMap;
            anchorV4TrackerImplLIZIZ.LIZ(str, z, str2, false, null);
        }
    }

    public final void LIZIZ(View view, String str, String str2, final Map<String, ? extends Object> map, int i, String str3) {
        BstItemBuilder bstItemBuilder = new BstItemBuilder(view);
        bstItemBuilder.setBtm(str);
        bstItemBuilder.setEvent(str2);
        bstItemBuilder.setUniqueKey(str3);
        bstItemBuilder.setRuleKey("shopping");
        bstItemBuilder.setReporter(new IBstReporter() { // from class: X.0Ckl
            @Override // com.bytedance.android.bst.api.IBstReporter
            public final void report(String eventName, Map<Object, ? extends Object> params) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(params, "params");
                C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                AnchorV4VM anchorV4VM = this.LIZ.LIZ;
                c326810Ckm.getClass();
                AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                if (anchorV4TrackerImplLIZIZ != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    C331390CsA c331390CsA = this.LIZ;
                    Map<String, Object> map2 = map;
                    linkedHashMap.putAll(c331390CsA.LIZIZ);
                    if (map2 != null) {
                        linkedHashMap.putAll(map2);
                        linkedHashMap.put("module_request_id", c331390CsA.LIZLLL);
                    }
                    ArrayList arrayList = new ArrayList(params.size());
                    for (Map.Entry<Object, ? extends Object> entry : params.entrySet()) {
                        arrayList.add(TuplesKt.to(entry.getKey().toString(), entry.getValue()));
                    }
                    MapsKt__MapsKt.putAll(linkedHashMap, arrayList);
                    anchorV4TrackerImplLIZIZ.LIZLLL = linkedHashMap;
                    anchorV4TrackerImplLIZIZ.LIZ(eventName, true, "", false, null);
                }
            }
        });
        BstItem bstItemBuild = bstItemBuilder.build();
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf != null && numValueOf.intValue() == 1) {
            BstSDK.INSTANCE.autoShowTrack(bstItemBuild);
        } else {
            BstSDK.INSTANCE.clickTrack(bstItemBuild);
        }
    }
}
