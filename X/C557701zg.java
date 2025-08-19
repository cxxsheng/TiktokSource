package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.01zg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C557701zg {
    public static final /* synthetic */ int LIZ = 0;

    public static Pair LIZIZ(List list, JSONObject jSONObject) throws JSONException {
        Boolean boolValueOf;
        Iterator it = list.iterator();
        boolean z = true;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (jSONObject == null) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(jSONObject.has(str));
            }
            if (boolValueOf.booleanValue() && z) {
                Object obj = jSONObject.get(str);
                if (obj instanceof JSONObject) {
                    jSONObject = (JSONObject) obj;
                }
            } else {
                z = false;
            }
        }
        Boolean boolValueOf2 = Boolean.valueOf(z);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "data.toString()");
        return TuplesKt.to(boolValueOf2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    public static String LIZ(String type, JsonObject jsonObject, String str) {
        Object objCreateFailure;
        String strReplace$default;
        String string;
        Intrinsics.checkNotNullParameter(type, "type");
        if (jsonObject != null && str != null) {
            try {
                if (jsonObject.has(type)) {
                    JSONObject jSONObject = new JSONObject(str);
                    JsonElement jsonElement = jsonObject.get(type);
                    List listEmptyList = null;
                    if (jsonElement != null && (string = jsonElement.toString()) != null) {
                        strReplace$default = StringsKt__StringsJVMKt.replace$default(string, "\"", "", false, 4, (Object) null);
                    } else {
                        strReplace$default = null;
                    }
                    if (strReplace$default != null) {
                        listEmptyList = StringsKt__StringsKt.split$default((CharSequence) strReplace$default, new String[]{"."}, false, 0, 6, (Object) null);
                    }
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    Pair pairLIZIZ = LIZIZ(listEmptyList, jSONObject);
                    if (((Boolean) pairLIZIZ.getFirst()).booleanValue()) {
                        C557801zh.LIZ(Intrinsics.stringPlus("getComponentData use convert data, ", pairLIZIZ.getSecond()));
                        return (String) pairLIZIZ.getSecond();
                    }
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.man1.api.ut.MannorLynxRawDataPathUtils", "getComponentData", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        C557801zh.LIZ(Intrinsics.stringPlus("getComponentData ", str));
        return str;
    }
}
