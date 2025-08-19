package X;

import android.net.Uri;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.ss.android.ugc.aweme.ad.bullet.container.IBaseBulletRootContainer;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0qVR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1556820qVR {
    void LJIIL(Uri uri, Map<String, String> map, Bundle bundle, IBulletLifeCycle iBulletLifeCycle);

    void LJIJI(String str, C1541590q6s c1541590q6s);

    void LJIJJ(String str, BulletWebViewClient bulletWebViewClient, C1541590q6s c1541590q6s, LifecycleOwner lifecycleOwner);

    void LJIL(Uri uri, Bundle bundle, ContextProviderFactory contextProviderFactory, IBulletLifeCycle iBulletLifeCycle);

    IBaseBulletRootContainer getRootContainerView();

    SSWebView getSSWebView();

    BulletContainerView getView();

    void onEvent(String str, JSONObject jSONObject);

    void setCanScrollVertically(boolean z);

    void setEnableScrollControl(boolean z);

    void setXPlayerTag(String str);
}
