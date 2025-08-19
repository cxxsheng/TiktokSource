package X;

import android.webkit.WebView;
import com.bytedance.ug.sdk.service.IUgService;
import org.json.JSONObject;

/* renamed from: X.0g6q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1157170g6q extends IUgService {
    void addPrefetchApiData(JSONObject jSONObject, InterfaceC1157210g6u interfaceC1157210g6u);

    boolean checkIfNeedInjectByUrl(String str);

    void clearPrefetchApiData();

    JSONObject getInjectData(String str, boolean z);

    void injectDataIntoWebView(WebView webView, String str, InterfaceC1157210g6u interfaceC1157210g6u);

    boolean isEnable();
}
