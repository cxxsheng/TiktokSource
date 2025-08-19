package com.bytedance.android.ecom.arch.slice.slices;

import X.C324720ChP;
import X.C324730ChQ;
import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import java.util.Iterator;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KClass;

/* loaded from: classes53.dex */
public final class SliceTypeAdapter implements JsonDeserializer<ISlice>, JsonSerializer<ISlice> {
    static {
        new Object() { // from class: X.0CQP
        };
    }

    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(ISlice iSlice, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonElement jsonElementSerialize;
        if (iSlice != null && jsonSerializationContext != null && (jsonElementSerialize = jsonSerializationContext.serialize(iSlice, iSlice.getClass())) != null) {
            return jsonElementSerialize;
        }
        return new JsonObject();
    }

    /* JADX WARN: Type inference failed for: r0v21, types: [com.bytedance.android.ecom.arch.slice.ISlice, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.Object, java.lang.String] */
    @Override // com.google.gson.JsonDeserializer
    public final ISlice deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        C324730ChQ<? extends ISlice> c324730ChQ;
        KClass<Slice> kClass;
        Class javaClass;
        KClass<Slice> kClass2;
        if (!jsonElement.isJsonObject()) {
            return new C324720ChP();
        }
        JsonObject asJsonObject = jsonElement.getAsJsonObject();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        JsonElement jsonElement2 = asJsonObject.get("slice_type");
        if (jsonElement2 instanceof JsonPrimitive) {
            ?? asString = jsonElement2.getAsString();
            Intrinsics.checkExpressionValueIsNotNull(asString, "typeElement.asString");
            objectRef.element = asString;
        }
        SliceTypes sliceTypes = SliceTypes.LIZLLL;
        T t2 = objectRef.element;
        sliceTypes.getClass();
        C324730ChQ<? extends ISlice> c324730ChQ2 = SliceTypes.LIZ.get(t2);
        if ((c324730ChQ2 != null && (kClass2 = c324730ChQ2.LIZ) != 0 && (javaClass = JvmClassMappingKt.getJavaClass((KClass) kClass2)) != null) || ((c324730ChQ = SliceTypes.LIZIZ.get(t2)) != null && (kClass = c324730ChQ.LIZ) != 0 && (javaClass = JvmClassMappingKt.getJavaClass((KClass) kClass)) != null)) {
            return jsonDeserializationContext.deserialize(jsonElement, javaClass);
        }
        Iterator<Function1<JsonObject, ISlice>> it = SliceTypes.LIZJ.iterator();
        while (it.hasNext()) {
            ISlice iSliceInvoke = it.next().invoke(asJsonObject);
            if (iSliceInvoke != null) {
                return iSliceInvoke;
            }
        }
        SlcDebug.assertNotPossible(null, new Function0<String>() { // from class: com.bytedance.android.ecom.arch.slice.slices.SliceTypeAdapter$deserialize$1$3
            {
                super(0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("slice:SliceTypeAdapter error, cannot find class for type: ");
                sb.append((String) objectRef.element);
                return StringBuilderCache.release(sb);
            }
        });
        return new C324720ChP();
    }
}
