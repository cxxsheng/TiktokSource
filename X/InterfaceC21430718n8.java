package X;

import android.content.Context;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* renamed from: X.18n8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public interface InterfaceC21430718n8 {
    void deleteStaticVariables(List<String> list);

    void formatComponentRules(Map<String, ? extends Object> map);

    void formatComponentRulesAsync(Map<String, ? extends Object> map, Function1<? super Result<? extends Map<String, ? extends Object>>, Unit> function1);

    void formatEncryptedRules(String str, Function1<? super Result<? extends Map<String, ? extends Object>>, Unit> function1);

    InterfaceC21430618n7 getALogProxy();

    InterfaceC21427718me getDataStore(String str);

    void init(C21428618mn c21428618mn);

    void init(C21428618mn c21428618mn, Context context);

    void injectStaticVariables(Map<String, ? extends Function0<? extends Object>> map);

    boolean onHookEvent(C824510WFy c824510WFy);

    void reportComponentEvent(Map<String, ? extends Object> map, JSONObject jSONObject, Map<String, ? extends Object> map2);

    void sendOfflineEvent(Map<String, ? extends Object> map, boolean z);
}
