package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.commercialize.egg.model.EasterEggPageParams;
import com.ss.android.ugc.aweme.commercialize.model.EasterEggInfo;
import com.ss.android.ugc.aweme.search.utils.SearchInternal;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0h23, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1192640h23 extends AbstractC1506330pC0 {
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
    public C1192640h23(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "showEasterEgg";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        try {
            EasterEggPageParams easterEggPageParams = new EasterEggPageParams();
            String string = JSONObjectProtectorUtils.getString(params, "easterEggInfo");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            EasterEggInfo easterEggInfo = (EasterEggInfo) GsonProtectorUtils.fromJson(GsonHolder.LIZIZ().getGson(), string, new TypeToken<EasterEggInfo>() { // from class: X.0h25
            }.getType());
            Intrinsics.checkNotNull(easterEggInfo);
            easterEggPageParams.setEasterEggInfo(easterEggInfo);
            easterEggPageParams.setKeyWords(JSONObjectProtectorUtils.getString(params, "keyWords"));
            easterEggPageParams.setEnterFrom(JSONObjectProtectorUtils.getString(params, "enterFrom"));
            easterEggPageParams.setEnterMethod(JSONObjectProtectorUtils.getString(params, "enterMethod"));
            SearchInternal.LIZLLL(getContext(), easterEggPageParams);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", 1);
            iReturn.onRawSuccess(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.bul.sho121", "h", "java/lang/Exception", ProfileManager.VERSION);
            C1166420gLl.LIZ(e, "ShowEasterEggMethod");
            iReturn.onFailed(0, e.getMessage());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
