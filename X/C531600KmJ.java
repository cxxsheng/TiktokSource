package X;

import Y.ACListenerS30S1100000_3;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.bullet.container.IBulletRootContainer;
import com.ss.android.ugc.aweme.bullet.views.BulletCommonTitleBar;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0KmJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C531600KmJ extends AbstractC1506330pC0 {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C531600KmJ(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "setNavBarRightActions";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        AbstractC1549270qJG abstractC1549270qJG;
        BulletCommonTitleBar bulletCommonTitleBar;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.handle(params, iReturn);
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArrayOptJSONArray = params.optJSONArray("actions_info");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                    String strOptString = jSONObject.optString("event_id");
                    String strOptString2 = jSONObject.optString("icon_url");
                    Intrinsics.checkNotNull(strOptString);
                    Intrinsics.checkNotNull(strOptString2);
                    arrayList.add(new C0L4N(strOptString, strOptString2, new ACListenerS30S1100000_3(this, strOptString, 8)));
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.web.set31", "h", "org/json/JSONException", ProfileManager.VERSION);
        }
        if (arrayList.size() > 0) {
            Object objProvideInstance = getContextProviderFactory().provideInstance(IBulletRootContainer.class);
            if ((objProvideInstance instanceof AbstractC1549270qJG) && (abstractC1549270qJG = (AbstractC1549270qJG) objProvideInstance) != null && (bulletCommonTitleBar = abstractC1549270qJG.d) != null) {
                bulletCommonTitleBar.setNavBarRightActions(arrayList);
            }
            iReturn.onSuccess(new JSONObject());
        }
    }
}
