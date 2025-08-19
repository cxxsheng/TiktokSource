package X;

import android.os.Bundle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import org.json.JSONObject;

/* renamed from: X.1962, reason: invalid class name */
/* loaded from: classes40.dex */
public interface AnonymousClass1962 {
    void LIZ(Bundle bundle, String str);

    void LIZIZ();

    SSWebView LIZJ();

    void destroy();

    BulletContainerView getView();

    void hideLoadingView();

    void loadUrl(String str);

    void sendJsEvent(String str, JSONObject jSONObject);

    void setCanScrollVertically(boolean z);

    void setContextProvider(ContextProviderFactory contextProviderFactory);

    void setEnableScrollControl(boolean z);

    void showLoadingView();
}
