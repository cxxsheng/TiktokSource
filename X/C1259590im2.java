package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.precisefuse.BusinessTokenManager;
import com.bytedance.mt.precisefuse.BusinessTokenType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: X.0im2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1259590im2 {
    public static JsonObject LIZ = new JsonObject();
    public static Context LIZIZ = null;
    public static InterfaceC1259610im4 LIZJ = new InterfaceC1259610im4() { // from class: X.0im5
        @Override // X.InterfaceC1259610im4
        public final void LIZ() {
        }

        @Override // X.InterfaceC1259610im4
        public final void LIZIZ() {
        }

        @Override // X.InterfaceC1259610im4
        public final void LIZJ() {
        }

        @Override // X.InterfaceC1259610im4
        public final void LIZLLL() {
        }

        @Override // X.InterfaceC1259610im4
        public final void LJ(String str, String str2) {
        }

        @Override // X.InterfaceC1259610im4
        public final void LJFF(Context context, String str) {
        }

        @Override // X.InterfaceC1259610im4
        public final void LJI(Throwable th) {
        }
    };

    public static JsonObject LIZ() {
        BusinessTokenManager businessTokenManager = BusinessTokenManager.LJFF;
        businessTokenManager.getClass();
        JsonObject jsonObject = new JsonObject();
        ArrayList arrayList = new ArrayList();
        for (Object obj : businessTokenManager.LIZ.values()) {
            if (obj instanceof BusinessTokenManager.TokenItem) {
                BusinessTokenManager.TokenItem tokenItem = (BusinessTokenManager.TokenItem) obj;
                if (!tokenItem.isValid()) {
                    arrayList.add(tokenItem.token);
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            businessTokenManager.LIZ.remove(next);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("remove token ");
            sb.append(next.toString());
            C1259600im3.LIZ("BusinessTokenManager", StringBuilderCache.release(sb));
        }
        HashMap map = new HashMap();
        for (Object obj2 : businessTokenManager.LIZ.values()) {
            if (obj2 instanceof BusinessTokenManager.TokenItem) {
                BusinessTokenManager.TokenItem tokenItem2 = (BusinessTokenManager.TokenItem) obj2;
                String str = tokenItem2.tokenType;
                JsonArray jsonArray = (JsonArray) map.get(str);
                if (jsonArray == null) {
                    JsonArray jsonArray2 = new JsonArray();
                    jsonArray2.add(tokenItem2.toJsonObject(businessTokenManager.LIZIZ));
                    map.put(str, jsonArray2);
                } else {
                    jsonArray.add(tokenItem2.toJsonObject(businessTokenManager.LIZIZ));
                }
            }
        }
        jsonObject.add("initTimeStamp", new JsonPrimitive((Number) Long.valueOf(businessTokenManager.LIZJ)));
        jsonObject.add("crashTimeStamp", new JsonPrimitive((Number) Long.valueOf(System.currentTimeMillis())));
        for (String str2 : map.keySet()) {
            jsonObject.add(str2, (JsonElement) map.get(str2));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("toJsonObject");
        sb2.append(jsonObject.toString());
        String strRelease = StringBuilderCache.release(sb2);
        InterfaceC1259610im4 interfaceC1259610im4 = LIZJ;
        String.format("%s %s", "BusinessTokenManager", strRelease);
        interfaceC1259610im4.LIZLLL();
        return jsonObject;
    }

    public static void LIZIZ(String str, String str2) {
        C1259600im3.LIZ("PreciseFuse", String.format("setTag %s %s", str, str2));
        LIZJ.LJ(str, str2);
    }

    public static void LIZJ(String str, BusinessTokenType businessTokenType, int i, JsonElement jsonElement) {
        LIZLLL(str, businessTokenType.getToken(), i, jsonElement);
    }

    public static void LIZLLL(String str, String str2, int i, JsonElement jsonElement) {
        boolean z;
        if (str != null && jsonElement != null) {
            BusinessTokenManager businessTokenManager = BusinessTokenManager.LJFF;
            long j = businessTokenManager.LJ;
            BusinessTokenManager.TokenItem tokenItem = (BusinessTokenManager.TokenItem) businessTokenManager.LIZ.get(str);
            if (tokenItem != null) {
                tokenItem.stage = i;
                tokenItem.payload = jsonElement;
                tokenItem.updateTime = System.currentTimeMillis();
                tokenItem.timeout = j;
                C1259600im3.LIZ("BusinessTokenManager", String.format("updateToken %s ", tokenItem.toString()));
            } else {
                BusinessTokenManager.TokenItem tokenItem2 = new BusinessTokenManager.TokenItem();
                tokenItem2.tokenType = str2;
                tokenItem2.stage = i;
                tokenItem2.token = str;
                tokenItem2.payload = jsonElement;
                tokenItem2.createTime = System.currentTimeMillis();
                tokenItem2.updateTime = System.currentTimeMillis();
                tokenItem2.timeout = j;
                businessTokenManager.LIZ.put(str, tokenItem2);
                C1259600im3.LIZ("BusinessTokenManager", String.format("addToken %s ", tokenItem2.toString()));
            }
            if (businessTokenManager.LIZLLL != null) {
                try {
                    if (LIZ.has("drillConfig")) {
                        if (!TextUtils.isEmpty(str) && LIZ.has("targetToken") && !str.contains(LIZ.get("targetToken").getAsString())) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (LIZ.has("targetTokenType")) {
                            if (z && str2.contains(LIZ.get("targetTokenType").getAsString())) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        if (LIZ.has("targetStage")) {
                            if (!z || i != LIZ.get("targetStage").getAsInt()) {
                                return;
                            }
                        } else if (!z) {
                            return;
                        }
                        if (LIZ.has("ignoreStack") && LIZ.get("ignoreStack").getAsBoolean()) {
                            StringWriter stringWriter = new StringWriter();
                            PrintWriter printWriter = new PrintWriter(stringWriter);
                            new Exception().printStackTrace(printWriter);
                            printWriter.flush();
                            LIZ.get("drillConfig").getAsJsonObject().addProperty("crashStack", stringWriter.toString());
                            C1259600im3.LIZ("PreciseFuse", "use cur stack to replace crashStack");
                        }
                        LIZJ.LJFF(LIZIZ, LIZ.get("drillConfig").toString());
                        return;
                    }
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.mt.pre89.PreciseFuse$1", "onTokenChange", "java/lang/Exception", ProfileManager.VERSION);
                    LIZJ.LIZ();
                    return;
                }
            }
            return;
        }
        InterfaceC1259610im4 interfaceC1259610im4 = LIZJ;
        String.format("%s %s", "PreciseFuse", "invalid params");
        interfaceC1259610im4.LIZIZ();
    }
}
