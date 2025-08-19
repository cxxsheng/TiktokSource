package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.interaction.game.api.settings.IInteractiveGameSettings;
import com.bytedance.news.common.settings.api.annotation.ITypeConverter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.01w9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C535801w9 implements ITypeConverter<C535801w9>, IInteractiveGameSettings {
    public List<String> LIZ;

    @Override // com.bytedance.interaction.game.api.settings.IInteractiveGameSettings
    public final List<String> getSocialGamePreloadMetaConfig() {
        return this.LIZ;
    }

    @Override // com.bytedance.news.common.settings.api.annotation.ITypeConverter
    public final /* bridge */ /* synthetic */ C535801w9 to(String str) {
        return LIZ(str);
    }

    @Override // com.bytedance.news.common.settings.api.annotation.ITypeConverter
    public final String from(C535801w9 c535801w9) throws JSONException {
        C535801w9 c535801w92 = c535801w9;
        if (c535801w92 == null) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        List<String> list = c535801w92.LIZ;
        if (list != null) {
            JSONArray jSONArray = new JSONArray();
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
            jSONObject.putOpt("social_game_preload_meta_app_id", jSONArray);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().apply {\n   …  }\n\n        }.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public static C535801w9 LIZ(String str) {
        Object objCreateFailure;
        C535801w9 c535801w9 = new C535801w9();
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("social_game_preload_meta_app_id");
            if (jSONArrayOptJSONArray != null) {
                ArrayList arrayList = new ArrayList();
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i);
                    Intrinsics.checkNotNullExpressionValue(strOptString, "it.optString(i)");
                    arrayList.add(strOptString);
                }
                c535801w9.LIZ = arrayList;
                objCreateFailure = Unit.INSTANCE;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.int1.gam.ba.set1.mo.int113", "t", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1501000p3P.LIZIZ("InteractiveGameConfigs", O.C("convert InteractiveGameConfigs error: ", thM1869exceptionOrNullimpl.getMessage()), null);
        }
        return c535801w9;
    }
}
