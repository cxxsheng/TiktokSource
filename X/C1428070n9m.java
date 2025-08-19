package X;

import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.bridge.method.abs.IResultCode;
import com.bytedance.android.annie.bridge.method.abs.IResultModel;
import com.bytedance.android.annie.bridge.method.abs.ResultCodeEnumSerializer;
import com.bytedance.ies.web.jsbridge2.IDataConverter;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n9m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1428070n9m implements IDataConverter {
    public final IDataConverter LIZ = ((InterfaceC1426770n7g) Annie.LJIIIZ(InterfaceC1426770n7g.class, "host")).LJJLIIIJJIZ();
    public final Gson LIZIZ;

    public C1428070n9m() {
        GsonBuilder gsonBuilderNewBuilder = new Gson().newBuilder();
        gsonBuilderNewBuilder.registerTypeHierarchyAdapter(IResultCode.class, new ResultCodeEnumSerializer());
        this.LIZIZ = gsonBuilderNewBuilder.create();
    }

    @Override // com.bytedance.ies.web.jsbridge2.IDataConverter
    public final <T> String toRawData(T value) {
        String rawData;
        Intrinsics.checkNotNullParameter(value, "value");
        Class<?> cls = value.getClass();
        if (!Intrinsics.areEqual(cls, JsonObject.class) && !Intrinsics.areEqual(cls, JsonArray.class)) {
            if (Intrinsics.areEqual(cls, String.class)) {
                return value.toString();
            }
            if (value instanceof IResultModel) {
                rawData = GsonProtectorUtils.toJson(this.LIZIZ, value);
            } else {
                rawData = this.LIZ.toRawData(value);
            }
            Intrinsics.checkNotNullExpressionValue(rawData, "{\n                    if…      }\n                }");
            return rawData;
        }
        return value.toString();
    }

    @Override // com.bytedance.ies.web.jsbridge2.IDataConverter
    public final <T> T fromRawData(String data, Type type) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(type, "type");
        return (T) GsonProtectorUtils.fromJson(this.LIZIZ, data, type);
    }
}
