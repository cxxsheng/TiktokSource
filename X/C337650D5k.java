package X;

import Y.AConsumerS95S0100000_7;
import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.android.ec.core.hybrid.widgets.ECLynxTaskBannerApi;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0D5k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C337650D5k {
    public static String LIZ(Context context, Map map, FrameLayout frameLayout) {
        String str;
        String str2;
        String str3;
        if (context == null) {
            return "context should not be null";
        }
        if (map == null) {
            return "params should not be null";
        }
        C337640D5j c337640D5j = new C337640D5j(context, map, frameLayout);
        Object obj = c337640D5j.a.get("task_enter_from");
        JSONObject jSONObject = null;
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        c337640D5j.e = str;
        Object obj2 = c337640D5j.a.get("task_type");
        if (obj2 instanceof String) {
            str2 = (String) obj2;
        } else {
            str2 = null;
        }
        c337640D5j.f = str2;
        Object obj3 = c337640D5j.a.get("task_request_params");
        if ((!(obj3 instanceof JSONObject) || (jSONObject = (JSONObject) obj3) == null) && ((str3 = c337640D5j.f) == null || str3.length() == 0)) {
            return "task_request_params or task_type should not be empty";
        }
        CompositeDisposable compositeDisposable = c337640D5j.g;
        ECLynxTaskBannerApi eCLynxTaskBannerApi = (ECLynxTaskBannerApi) ECNetworkService.INSTANCE.create("https://aweme.snssdk.com", ECLynxTaskBannerApi.class);
        ECLynxTaskBannerApi.LIZ.getClass();
        String str4 = C337660D5l.LIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("taskType", c337640D5j.f);
        linkedHashMap.put("bizID", c337640D5j.e);
        linkedHashMap.put("user_id", ECUserService.INSTANCE.getCurrentUserId());
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                linkedHashMap.put(next, jSONObject.optString(next));
            }
        }
        compositeDisposable.add(eCLynxTaskBannerApi.getFloatWindowDetail(str4, linkedHashMap).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(c337640D5j, 30), 7), new AConsumerS95S0100000_7((Function1) AFLambdaS356S0000000_4.get$arr$(34), 7)));
        return c337640D5j.c;
    }
}
