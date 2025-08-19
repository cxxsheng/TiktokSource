package com.bytedance.android.ec.yata.common.jsonadapter;

import X.C345540DZt;
import X.C363700E7p;
import com.bytedance.android.ec.yata.common.init.YataSDK;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.google.gson.JsonParseException;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes53.dex */
public final class YataFieldsReader {
    public final boolean LIZ;

    public YataFieldsReader(boolean z) {
        this.LIZ = z;
    }

    public static Object LIZIZ(String str) {
        long jLongValue;
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str);
        if (longOrNull != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = (long) Double.parseDouble(str);
        }
        if (jLongValue <= UserPublishActiveness.INVALID_VALUE && jLongValue >= Integer.MIN_VALUE) {
            return Integer.valueOf((int) jLongValue);
        }
        return Long.valueOf(jLongValue);
    }

    public final Object LIZ(JsonReader jsonReader) throws JSONException {
        JsonToken jsonTokenPeek = jsonReader.peek();
        if (jsonTokenPeek != null) {
            switch (C345540DZt.LIZ[jsonTokenPeek.ordinal()]) {
                case 1:
                    ArrayList arrayList = new ArrayList();
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        arrayList.add(LIZ(jsonReader));
                    }
                    jsonReader.endArray();
                    return arrayList;
                case 2:
                    LinkedTreeMap linkedTreeMap = new LinkedTreeMap();
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName = jsonReader.nextName();
                        Intrinsics.checkExpressionValueIsNotNull(strNextName, "reader.nextName()");
                        linkedTreeMap.put(strNextName, LIZ(jsonReader));
                    }
                    jsonReader.endObject();
                    return linkedTreeMap;
                case 3:
                    return jsonReader.nextString();
                case 4:
                    String content = jsonReader.nextString();
                    Intrinsics.checkExpressionValueIsNotNull(content, "content");
                    if (StringsKt__StringsKt.contains$default((CharSequence) content, (CharSequence) ".", false, 2, (Object) null)) {
                        if (StringsKt__StringsJVMKt.endsWith$default(content, ".0", false, 2, null)) {
                            YataSDK.INSTANCE.getClass();
                            if (YataSDK.LIZIZ() && C363700E7p.LJIILL && this.LIZ) {
                                YaTaLog yaTaLog = YaTaLog.INSTANCE;
                                AFLambdaS303S0000000_7 aFLambdaS303S0000000_7 = AFLambdaS303S0000000_7.get$arr$(180);
                                yaTaLog.getClass();
                                YaTaLog.LJIIIIZZ(aFLambdaS303S0000000_7);
                                throw new JsonParseException("因为历史版本兼容性问题，Yata不支持整数数字带「.0」");
                            }
                            return LIZIZ(content);
                        }
                        return Double.valueOf(Double.parseDouble(content));
                    }
                    return LIZIZ(content);
                case 5:
                    return Boolean.valueOf(jsonReader.nextBoolean());
                case 6:
                    jsonReader.nextNull();
                    return null;
            }
        }
        return null;
    }
}
