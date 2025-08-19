package com.bytedance.android.ecom.arch.slice.render.elements;

import X.C329220Cof;
import com.bytedance.android.ecom.arch.slice.render.ISlcElement;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.arch.slice.render.bindinfo.SlcBindForConfig;
import com.bytedance.android.ecom.arch.slice.render.bindinfo.SlcBindInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.Streams;
import com.google.gson.internal.bind.JsonTreeWriter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes53.dex */
public final class SlcElementTypeAdapter extends TypeAdapter<ISlcElement> {
    public static final /* synthetic */ KProperty[] LJII;
    public static final C329220Cof LJIIIIZZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 123));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, BuildConfig.VERSION_CODE));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 122));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 125));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 124));
    public final Gson LJFF;
    public final TypeAdapter<SlcElement> LJI;

    public final TypeAdapter<HashMap<String, Object>> LIZIZ() {
        Lazy lazy = this.LIZ;
        KProperty[] kPropertyArr = LJII;
        return (TypeAdapter) lazy.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcElementTypeAdapter.class), "mapTypeAdapter", "getMapTypeAdapter()Lcom/google/gson/TypeAdapter;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcElementTypeAdapter.class), "actionTypeAdapter", "getActionTypeAdapter()Lcom/google/gson/TypeAdapter;");
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcElementTypeAdapter.class), "animationsTypeAdapter", "getAnimationsTypeAdapter()Lcom/google/gson/TypeAdapter;");
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcElementTypeAdapter.class), "slcTemplateMetaTypeAdapter", "getSlcTemplateMetaTypeAdapter()Lcom/google/gson/TypeAdapter;");
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcElementTypeAdapter.class), "slcTemplateConfigTypeAdapter", "getSlcTemplateConfigTypeAdapter()Lcom/google/gson/TypeAdapter;");
        Reflection.property1(propertyReference1Impl5);
        LJII = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
        LJIIIIZZ = new C329220Cof();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.bytedance.android.ecom.arch.slice.render.ISlcElement, com.google.gson.JsonElement] */
    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final ISlcElement com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(JsonReader jsonReader) {
        if (this == TypeAdapters.JSON_ELEMENT) {
            return JsonElementSortNameTypeAdapter.INSTANCE.com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(jsonReader);
        }
        return LIZJ(jsonReader);
    }

    /* JADX WARN: Code restructure failed: missing block: B:188:0x0358, code lost:
    
        if (r2 != null) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x035a, code lost:
    
        r2 = new java.util.HashMap();
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x035f, code lost:
    
        r2.put(r8, r9);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.ecom.arch.slice.render.SlcElement LIZJ(com.google.gson.stream.JsonReader r55) {
        /*
            Method dump skipped, instructions count: 1544
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.arch.slice.render.elements.SlcElementTypeAdapter.LIZJ(com.google.gson.stream.JsonReader):com.bytedance.android.ecom.arch.slice.render.SlcElement");
    }

    public static JsonObject LIZ(JsonObject jsonObject, String str) {
        JsonElement jsonElement = jsonObject.get(str);
        if (!(jsonElement instanceof JsonObject)) {
            jsonElement = null;
        }
        JsonObject jsonObject2 = (JsonObject) jsonElement;
        if (jsonObject2 == null) {
            JsonObject jsonObject3 = new JsonObject();
            jsonObject.add(str, jsonObject3);
            return jsonObject3;
        }
        return jsonObject2;
    }

    public SlcElementTypeAdapter(Gson gson, TypeAdapter<SlcElement> typeAdapter) {
        this.LJFF = gson;
        this.LJI = typeAdapter;
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter jsonWriter, ISlcElement iSlcElement) {
        boolean z;
        ISlcElement iSlcElement2 = iSlcElement;
        JsonElement jsonElement = null;
        if (!(iSlcElement2 instanceof SlcElement)) {
            iSlcElement2 = null;
        }
        SlcElement slcElement = (SlcElement) iSlcElement2;
        if (slcElement == null) {
            jsonWriter.nullValue();
            return;
        }
        JsonTreeWriter jsonTreeWriter = new JsonTreeWriter();
        this.LJI.write(jsonTreeWriter, slcElement);
        JsonElement jsonElement2 = jsonTreeWriter.get();
        if (jsonElement2 instanceof JsonObject) {
            jsonElement = jsonElement2;
        }
        JsonObject jsonObject = (JsonObject) jsonElement;
        if (jsonObject == null) {
            jsonWriter.nullValue();
            return;
        }
        SlcBindInfo slcBindInfo = slcElement.bindInfo;
        if (slcBindInfo != null) {
            String str = slcBindInfo.LJIIIIZZ;
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                LIZ(jsonObject, "style").addProperty(":display", slcBindInfo.LJIIIIZZ);
            }
            String str2 = slcBindInfo.LJIIIZ;
            if (str2 != null && str2.length() != 0) {
                LIZ(jsonObject, "style").addProperty("display", slcBindInfo.LJIIIZ);
            }
            LIZLLL("attr", slcBindInfo.LIZ, jsonObject);
            if (SliceRender.INSTANCE.getEnableCustomA11yProcess$slice_render_release()) {
                LIZLLL("attr", slcBindInfo.LJIIJJI, jsonObject);
            }
            LIZLLL("style", slcBindInfo.LIZIZ, jsonObject);
            LIZLLL("active_style", slcBindInfo.LIZJ, jsonObject);
            String str3 = slcBindInfo.LJ;
            if (str3 != null) {
                jsonObject.addProperty(":click_action", str3);
            }
            String str4 = slcBindInfo.LJFF;
            if (str4 != null) {
                jsonObject.addProperty(":long_click_action", str4);
            }
            LIZLLL("action", slcBindInfo.LJI, jsonObject);
            LIZLLL("storage", slcBindInfo.LJII, jsonObject);
            SlcBindForConfig slcBindForConfig = slcBindInfo.LIZLLL;
            if (slcBindForConfig != null) {
                SlcBindForConfig.LJFF.getClass();
                JsonObject jsonObject2 = new JsonObject();
                if (slcBindForConfig.LIZJ.length() > 0) {
                    jsonObject2.addProperty("items", slcBindForConfig.LIZJ);
                }
                if (slcBindForConfig.LIZIZ.length() > 0 && (!Intrinsics.areEqual(slcBindForConfig.LIZIZ, "item"))) {
                    jsonObject2.addProperty("item", slcBindForConfig.LIZIZ);
                }
                if (slcBindForConfig.LIZ.length() > 0 && (!Intrinsics.areEqual(slcBindForConfig.LIZ, "index"))) {
                    jsonObject2.addProperty("index", slcBindForConfig.LIZ);
                }
                if (slcBindForConfig.LIZLLL.length() > 0) {
                    jsonObject2.addProperty("start", slcBindForConfig.LIZLLL);
                }
                if (slcBindForConfig.LJ.length() > 0) {
                    jsonObject2.addProperty("end", slcBindForConfig.LJ);
                }
                jsonObject.add("for", jsonObject2);
            }
            String str5 = slcBindInfo.LJIIJ;
            if (str5 != null) {
                jsonObject.addProperty("if", str5);
            }
        }
        Streams.write(jsonObject, jsonWriter);
    }

    public static void LIZLLL(String str, Map map, JsonObject jsonObject) {
        if (map != null && (!map.isEmpty())) {
            JsonObject jsonObjectLIZ = LIZ(jsonObject, str);
            for (Map.Entry entry : map.entrySet()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(':');
                sb.append((String) entry.getKey());
                jsonObjectLIZ.addProperty(StringBuilderCache.release(sb), (String) entry.getValue());
            }
        }
    }
}
