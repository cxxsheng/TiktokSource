package com.bytedance.android.livesdk.live.provider;

import X.AbstractC19783912Ly;
import X.C12M5;
import X.C1430760nE7;
import X.C19843912dm;
import X.C288390BBy;
import X.C288400BBz;
import X.C345940DaX;
import X.C941030aUE;
import X.InterfaceC19845812e5;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.network.gson.EmptyResponseInstanceCreator;
import com.bytedance.android.live.network.gson.ExtraResponseInstanceCreator;
import com.bytedance.android.live.network.gson.SimpleResponseInstanceCreator;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.network.response.RequestError;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashMap;

/* loaded from: classes35.dex */
public final class GsonProvider implements InterfaceC19845812e5<Gson> {

    /* loaded from: classes53.dex */
    public static class BooleanTypeAdapter extends TypeAdapter<Boolean> {
        public BooleanTypeAdapter() {
        }

        public /* synthetic */ BooleanTypeAdapter(int i) {
            this();
        }

        /* JADX WARN: Type inference failed for: r0v12, types: [com.google.gson.JsonElement, java.lang.Boolean] */
        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public final Boolean com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(JsonReader jsonReader) {
            if (this == TypeAdapters.JSON_ELEMENT) {
                return JsonElementSortNameTypeAdapter.INSTANCE.com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(jsonReader);
            }
            JsonToken jsonTokenPeek = jsonReader.peek();
            int i = C345940DaX.LIZ[jsonTokenPeek.ordinal()];
            boolean z = true;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        if (jsonReader.nextInt() == 0) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Expected BOOLEAN or NUMBER but was ");
                    sb.append(jsonTokenPeek);
                    throw new JsonParseException(StringBuilderCache.release(sb));
                }
                jsonReader.nextNull();
                return null;
            }
            return Boolean.valueOf(jsonReader.nextBoolean());
        }

        @Override // com.google.gson.TypeAdapter
        public final void write(JsonWriter jsonWriter, Boolean bool) {
            Boolean bool2 = bool;
            if (bool2 == null) {
                jsonWriter.nullValue();
            } else {
                jsonWriter.value(bool2);
            }
        }
    }

    public static class RoomDeserializer implements JsonDeserializer<Room> {
        public final Gson LIZ;

        public RoomDeserializer() {
            this.LIZ = GsonHelper.get();
        }

        public /* synthetic */ RoomDeserializer(int i) {
            this();
        }

        @Override // com.google.gson.JsonDeserializer
        public final Room deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            Room room = (Room) GsonProtectorUtils.fromJson(this.LIZ, jsonElement, type);
            room.init();
            return room;
        }
    }

    public static class BaseListResponseDeserializer extends AbsJsonDeserializer<C288390BBy> {
        public BaseListResponseDeserializer(Gson gson) {
            super(gson);
        }

        @Override // com.google.gson.JsonDeserializer
        public final Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            int asInt;
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            if (asJsonObject.get("status_code") != null && (asInt = asJsonObject.get("status_code").getAsInt()) != 0) {
                C288390BBy c288390BBy = new C288390BBy();
                c288390BBy.LIZ = asInt;
                c288390BBy.LIZLLL = (RequestError) GsonProtectorUtils.fromJson(this.LIZ, asJsonObject.get("data"), RequestError.class);
                if (type instanceof ParameterizedType) {
                    Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
                    if (actualTypeArguments.length <= 1) {
                        c288390BBy.LIZJ = (R) GsonProtectorUtils.fromJson(this.LIZ, asJsonObject.get(MiPushMessage.KEY_EXTRA), Extra.class);
                        return c288390BBy;
                    }
                    c288390BBy.LIZJ = (R) GsonProtectorUtils.fromJson(this.LIZ, asJsonObject.get(MiPushMessage.KEY_EXTRA), actualTypeArguments[1]);
                    return c288390BBy;
                }
                c288390BBy.LIZJ = (R) GsonProtectorUtils.fromJson(this.LIZ, asJsonObject.get(MiPushMessage.KEY_EXTRA), Extra.class);
                return c288390BBy;
            }
            return GsonProtectorUtils.fromJson(this.LIZ, jsonElement, type);
        }
    }

    public static class BaseResponseDeserializer extends AbsJsonDeserializer<C1430760nE7> {
        public BaseResponseDeserializer(Gson gson) {
            super(gson);
        }

        @Override // com.google.gson.JsonDeserializer
        public final Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            C1430760nE7 c1430760nE7 = (C1430760nE7) GsonProtectorUtils.fromJson(this.LIZ, jsonElement, type);
            if (c1430760nE7.statusCode != 0) {
                c1430760nE7.error = (RequestError) GsonProtectorUtils.fromJson(this.LIZ, jsonElement.getAsJsonObject().get("data"), RequestError.class);
            }
            return c1430760nE7;
        }
    }

    public static class ListResponseDeserializer extends AbsJsonDeserializer<C288400BBz> {
        public ListResponseDeserializer(Gson gson) {
            super(gson);
        }

        @Override // com.google.gson.JsonDeserializer
        public final Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            int asInt = asJsonObject.get("status_code").getAsInt();
            if (asInt == 0) {
                return GsonProtectorUtils.fromJson(this.LIZ, jsonElement, type);
            }
            C288400BBz c288400BBz = new C288400BBz();
            c288400BBz.LIZ = asInt;
            c288400BBz.LIZJ = (R) GsonProtectorUtils.fromJson(this.LIZ, asJsonObject.get(MiPushMessage.KEY_EXTRA), Extra.class);
            c288400BBz.LIZLLL = (RequestError) GsonProtectorUtils.fromJson(this.LIZ, asJsonObject.get("data"), RequestError.class);
            return c288400BBz;
        }
    }

    public static class ResponseDeserializer extends AbsJsonDeserializer<C941030aUE> {
        public ResponseDeserializer(Gson gson) {
            super(gson);
        }

        @Override // com.google.gson.JsonDeserializer
        public final Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            C1430760nE7 c1430760nE7 = (C1430760nE7) GsonProtectorUtils.fromJson(this.LIZ, jsonElement, type);
            if (c1430760nE7.statusCode != 0) {
                c1430760nE7.error = (RequestError) GsonProtectorUtils.fromJson(this.LIZ, jsonElement.getAsJsonObject().get("data"), RequestError.class);
            }
            return c1430760nE7;
        }
    }

    public static abstract class AbsJsonDeserializer<T> implements JsonDeserializer<T> {
        public final Gson LIZ;

        public AbsJsonDeserializer(Gson gson) {
            this.LIZ = gson;
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [R, com.google.gson.Gson] */
    @Override // X.InterfaceC19845812e5
    public final C19843912dm<Gson> LIZ(C19843912dm<Gson> c19843912dm) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES);
        HashMap map = new HashMap();
        int i = 0;
        map.put(Room.class, new RoomDeserializer(i));
        map.put(Boolean.class, new BooleanTypeAdapter(i));
        map.put(Boolean.TYPE, new BooleanTypeAdapter(i));
        for (Type type : map.keySet()) {
            gsonBuilder.registerTypeAdapter(type, map.get(type));
        }
        GsonBuilder gsonBuilder2 = new GsonBuilder();
        gsonBuilder2.setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES);
        for (Type type2 : map.keySet()) {
            gsonBuilder2.registerTypeAdapter(type2, map.get(type2));
        }
        Gson gsonCreate = gsonBuilder2.create();
        gsonBuilder.registerTypeAdapter(C1430760nE7.class, new BaseResponseDeserializer(gsonCreate));
        gsonBuilder.registerTypeAdapter(C941030aUE.class, new ResponseDeserializer(gsonCreate));
        gsonBuilder.registerTypeAdapter(C288390BBy.class, new BaseListResponseDeserializer(gsonCreate));
        gsonBuilder.registerTypeAdapter(C288400BBz.class, new ListResponseDeserializer(gsonCreate));
        gsonBuilder.registerTypeAdapter(C12M5.class, new SimpleResponseInstanceCreator(gsonCreate));
        gsonBuilder.registerTypeAdapter(ExtraResponse.class, new ExtraResponseInstanceCreator(gsonCreate));
        gsonBuilder.registerTypeAdapter(AbstractC19783912Ly.class, new EmptyResponseInstanceCreator(gsonCreate));
        c19843912dm.LIZ = gsonBuilder.create();
        c19843912dm.LIZIZ = true;
        return c19843912dm;
    }
}
