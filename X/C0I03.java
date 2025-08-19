package X;

import android.net.Uri;
import android.os.Bundle;
import com.bytedance.user.engagement.service.SysSuggestionService;
import com.bytedance.user.engagement.service.model.ServiceCard;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0I03, reason: invalid class name */
/* loaded from: classes3.dex */
public interface C0I03 {
    void clearPicCache(String str, List<String> list);

    void convertPicUrlToUri(String str, String str2, C0I0H c0i0h);

    String convertUriWithCardInfo(ServiceCard serviceCard, String str);

    void dispatchCardClick(Uri uri, Bundle bundle);

    void donation(JSONArray jSONArray, C0I0E c0i0e);

    C463480Hzj getDeviceToken(boolean z);

    SysSuggestionService.SuggestionType getSuggestionType();

    void init();

    void initDeviceToken(Function0<Unit> function0);

    boolean isAvailable();

    boolean isServiceEnable(String str);

    void sendEventToSDK(AbstractC404640Fn1 abstractC404640Fn1);

    void setFeatureProvider(C0I0K c0i0k);

    void setServiceCardLifecycleCallback(C0I0D c0i0d);

    void updateCardUIData(ServiceCard serviceCard, JSONObject jSONObject, boolean z);
}
