package X;

import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.data.DitoPage;
import com.bytedance.locallife.dito.data.DitoStyle;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zkm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1912290zkm {
    public static Map LIZ(DitoPage ditoPage, C16MD containerViewModel) {
        Map<String, DitoNode> nodes;
        C1279420jI1 data;
        JsonObject jsonObject;
        JsonElement jsonElement;
        JsonObject asJsonObject;
        JsonElement jsonElement2;
        C1279420jI1 data2;
        JsonObject jsonObject2;
        JsonElement jsonElement3;
        Intrinsics.checkNotNullParameter(containerViewModel, "containerViewModel");
        String asString = null;
        if (ditoPage == null || (nodes = ditoPage.getNodes()) == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, DitoNode> entry : nodes.entrySet()) {
            if (!Intrinsics.areEqual(entry.getKey(), "detailImageList") || ((data2 = entry.getValue().getData()) != null && (jsonObject2 = data2.LIZ) != null && (jsonElement3 = jsonObject2.get("detailImageList")) != null && !jsonElement3.isJsonNull())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        DitoNode ditoNode = (DitoNode) linkedHashMap.get("header");
        if (ditoNode != null) {
            DitoNode ditoNode2 = (DitoNode) linkedHashMap.get("navigationBar");
            if (ditoNode2 != null && (data = ditoNode2.getData()) != null && (jsonObject = data.LIZ) != null && (jsonElement = jsonObject.get("view_info")) != null && (asJsonObject = jsonElement.getAsJsonObject()) != null && (jsonElement2 = asJsonObject.get("is_float")) != null) {
                asString = jsonElement2.getAsString();
            }
            boolean z = !Intrinsics.areEqual(asString, "0");
            ditoNode.setFloat(z);
            DitoStyle style = ditoNode.getStyle();
            if (style != null) {
                style.setStick(z);
            }
            containerViewModel.e.postValue(Boolean.valueOf(z));
        }
        DitoNode ditoNode3 = (DitoNode) linkedHashMap.get("footer");
        if (ditoNode3 != null) {
            ditoNode3.setFloat(true);
        }
        return linkedHashMap;
    }
}
