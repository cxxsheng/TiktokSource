package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ad.lynx.api.model.ComponentInfo;
import com.ss.android.excitingvideo.model.AdMeta;
import com.ss.android.excitingvideo.model.StyleInfo;
import com.ss.android.excitingvideo.model.data.onestop.ComponentType;
import com.ss.android.excitingvideo.model.data.onestop.OneStopAdData;
import com.ss.android.excitingvideo.utils.GsonUtil;
import com.ss.android.excitingvideo.utils.GsonUtilKt;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.StyleTemplate;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18w2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21485918w2 {

    @SerializedName("style_template")
    public final StyleTemplate LIZ;

    @SerializedName("ad_data")
    public final OneStopAdData LIZIZ;

    @SerializedName("log_extra")
    public final String LIZJ;
    public transient JSONObject LIZLLL;

    public final OneStopAdData LIZ() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final StyleTemplate LJFF() {
        return this.LIZ;
    }

    public final C20303514Pu LIZLLL() {
        return (C20303514Pu) GsonUtilKt.LIZ(GsonUtil.INSTANCE.getGson(), this.LIZJ, C20303514Pu.class);
    }

    public final AdMeta LIZIZ() {
        Map<String, ComponentData> componentDataMap;
        String meta;
        ComponentData componentData;
        StyleTemplate styleTemplate = this.LIZ;
        LinkedHashMap linkedHashMap = null;
        if (styleTemplate != null) {
            componentDataMap = styleTemplate.getComponentDataMap();
        } else {
            componentDataMap = null;
        }
        if (componentDataMap != null && (componentData = componentDataMap.get("1439")) != null) {
            meta = componentData.getMeta();
        } else {
            meta = null;
            if (componentDataMap != null) {
            }
            StyleInfo.Companion.getClass();
            return new AdMeta(C101U.LIZ(meta), linkedHashMap);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry<String, ComponentData> entry : componentDataMap.entrySet()) {
            if (!Intrinsics.areEqual(entry.getKey(), "1439")) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap2.size()));
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            linkedHashMap.put(entry2.getKey(), GsonUtilKt.LIZ(GsonUtil.INSTANCE.getGson(), ((ComponentData) entry2.getValue()).getMeta(), ComponentInfo.class));
        }
        StyleInfo.Companion.getClass();
        return new AdMeta(C101U.LIZ(meta), linkedHashMap);
    }

    public final <T> ComponentData LIZJ(Class<T> cls) {
        StyleTemplate styleTemplate;
        Map<String, ComponentData> componentDataMap;
        Intrinsics.checkNotNullParameter(cls, "cls");
        ComponentType componentType = (ComponentType) cls.getAnnotation(ComponentType.class);
        if (componentType != null && (styleTemplate = this.LIZ) != null && (componentDataMap = styleTemplate.getComponentDataMap()) != null) {
            return componentDataMap.get(componentType.type());
        }
        return null;
    }
}
