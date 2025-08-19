package com.bytedance.android.ecom.arch.slice.action;

import X.C0CQD;
import X.C0DZI;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes53.dex */
public final class SlcActionTypeAdapter extends TypeAdapter<IAction> {
    public static final /* synthetic */ KProperty[] LIZLLL;
    public final Lazy LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcActionTypeAdapter.class), "hashMapTypeAdapter", "getHashMapTypeAdapter()Lcom/google/gson/TypeAdapter;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcActionTypeAdapter.class), "listTypeAdapter", "getListTypeAdapter()Lcom/google/gson/TypeAdapter;");
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcActionTypeAdapter.class), "mapTypeAdapter", "getMapTypeAdapter()Lcom/google/gson/TypeAdapter;");
        Reflection.property1(propertyReference1Impl3);
        LIZLLL = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public SlcActionTypeAdapter(Gson gson) {
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(gson, 117));
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(gson, 118));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(gson, 119));
    }

    /* JADX WARN: Type inference failed for: r1v11, types: [com.bytedance.android.ecom.arch.slice.action.IAction, com.google.gson.JsonElement] */
    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final IAction com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(JsonReader jsonReader) {
        if (this == TypeAdapters.JSON_ELEMENT) {
            return JsonElementSortNameTypeAdapter.INSTANCE.com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(jsonReader);
        }
        JsonToken jsonTokenPeek = jsonReader.peek();
        if (jsonTokenPeek != null) {
            int i = C0DZI.LIZ[jsonTokenPeek.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        Lazy lazy = this.LIZIZ;
                        KProperty[] kPropertyArr = LIZLLL;
                        ArrayList arrayList = (ArrayList) ((TypeAdapter) lazy.getValue()).com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(jsonReader);
                        SlcCommonAction.Companion.getClass();
                        return SlcCommonAction.Companion.LIZ(arrayList);
                    }
                } else {
                    Lazy lazy2 = this.LIZ;
                    KProperty[] kPropertyArr2 = LIZLLL;
                    return SlcCommonAction.Companion.fromMap((HashMap) ((TypeAdapter) lazy2.getValue()).com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(jsonReader));
                }
            } else {
                jsonReader.nextNull();
                return null;
            }
        }
        jsonReader.skipValue();
        C0CQD.LIZ.getClass();
        return new SlcCommonAction("__SLC_UNKNOWN__", null);
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final void write(JsonWriter jsonWriter, IAction iAction) {
        if (!(iAction instanceof SlcCommonAction)) {
            iAction = null;
        }
        SlcCommonAction slcCommonAction = (SlcCommonAction) iAction;
        if (slcCommonAction == null) {
            jsonWriter.nullValue();
            return;
        }
        if (!slcCommonAction.getData().isEmpty()) {
            Lazy lazy = this.LIZJ;
            KProperty[] kPropertyArr = LIZLLL;
            ((TypeAdapter) lazy.getValue()).write(jsonWriter, slcCommonAction.getData());
            return;
        }
        List<IAction> actions = slcCommonAction.getActions();
        if (actions != null && !actions.isEmpty()) {
            jsonWriter.beginArray();
            List<IAction> actions2 = slcCommonAction.getActions();
            if (actions2 != null) {
                Iterator<T> it = actions2.iterator();
                while (it.hasNext()) {
                    write(jsonWriter, (IAction) it.next());
                }
            }
            jsonWriter.endArray();
            return;
        }
        jsonWriter.nullValue();
    }
}
