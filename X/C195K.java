package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.195K, reason: invalid class name */
/* loaded from: classes40.dex */
public interface C195K {
    void attach(ViewGroup viewGroup, FragmentManager fragmentManager, String str);

    void detach(ViewGroup viewGroup, FragmentManager fragmentManager);

    void enableScrollWebViewInside(boolean z);

    void enableTouchWebViewInside(boolean z);

    JSONArray errorCache();

    LifecycleOwner getLifecycleOwner();

    View getWebView();

    void hide(FragmentManager fragmentManager);

    void initCallback(InterfaceC1333190kgk interfaceC1333190kgk);

    void initCloseBtnRes(int i);

    boolean loadError();

    boolean loadLynxError();

    boolean loadLynxSuccess();

    void loadNow();

    boolean loadSuccess();

    void loadUrl(String str);

    void onAdCardActionReady();

    void sendJsEvent(String str, JSONObject jSONObject);

    void setCloseBtnVisibility(int i);

    void setCloseButtonOffsetTop(int i);

    void setContextProvider(ContextProviderFactory contextProviderFactory);

    void show(FragmentManager fragmentManager);
}
