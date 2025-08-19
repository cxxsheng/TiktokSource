package X;

import O.O;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0gNS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1167470gNS extends AbstractC1506330pC0 {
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
    public C1167470gNS(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "ecomSearch.updateQuery";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        try {
            String strOptString = params.optString("search_word", "");
            String strOptString2 = params.optString("enter_method", "");
            String strOptString3 = params.optString("enterFrom", "");
            String strOptString4 = params.optString("client_engine_extra", "");
            SearchResultParam searchResultParam = new SearchResultParam();
            searchResultParam.setKeyword(strOptString);
            searchResultParam.setSearchFrom(strOptString3);
            searchResultParam.setEnterMethod(strOptString2);
            searchResultParam.setOpenNewSearchContainer(false);
            searchResultParam.setClientEngineExtra(strOptString4);
            searchResultParam.setSearchFrom(strOptString3);
            Intrinsics.checkNotNull(searchResultParam);
            EventBusWrapper.post(new C1162670gFi(searchResultParam));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.mar.br.eco35", "h", "java/lang/Exception", ProfileManager.VERSION);
            C1181120gjT.LIZJ("EcomSearchUpdateQueryMethod", O.C(" ", this.a, " error"), e);
            iReturn.onFailed(0, e.getMessage());
        }
    }
}
