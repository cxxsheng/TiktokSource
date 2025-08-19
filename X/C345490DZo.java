package X;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0DZo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C345490DZo {
    public static final JSONArray LIZ(JsonReader jsonReader) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            JsonToken jsonTokenPeek = jsonReader.peek();
            Intrinsics.checkNotNull(jsonTokenPeek);
            switch (C345500DZp.LIZ[jsonTokenPeek.ordinal()]) {
                case 1:
                    jSONArray.put(LIZ(jsonReader));
                    break;
                case 2:
                    jSONArray.put(LIZIZ(jsonReader));
                    break;
                case 3:
                    jSONArray.put(jsonReader.nextString());
                    break;
                case 4:
                    jSONArray.put(jsonReader.nextDouble());
                    break;
                case 5:
                    jSONArray.put(jsonReader.nextBoolean());
                    break;
                case 6:
                    jsonReader.nextNull();
                    break;
                case 7:
                case 8:
                case 9:
                case 10:
                    throw new IllegalArgumentException();
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        jsonReader.endArray();
        return jSONArray;
    }

    public static final JSONObject LIZIZ(JsonReader jsonReader) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            JsonToken jsonTokenPeek = jsonReader.peek();
            Intrinsics.checkNotNull(jsonTokenPeek);
            switch (C345500DZp.LIZ[jsonTokenPeek.ordinal()]) {
                case 1:
                    jSONObject.put(strNextName, LIZ(jsonReader));
                    break;
                case 2:
                    jSONObject.put(strNextName, LIZIZ(jsonReader));
                    break;
                case 3:
                    jSONObject.put(strNextName, jsonReader.nextString());
                    break;
                case 4:
                    jSONObject.put(strNextName, jsonReader.nextDouble());
                    break;
                case 5:
                    jSONObject.put(strNextName, jsonReader.nextBoolean());
                    break;
                case 6:
                    jsonReader.nextNull();
                    break;
                case 7:
                case 8:
                case 9:
                case 10:
                    throw new IllegalArgumentException();
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        jsonReader.endObject();
        return jSONObject;
    }
}
