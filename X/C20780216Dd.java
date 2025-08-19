package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.commerce.base.json.JsonUtilKt;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.poi.utils.PoiBusinessAreaAwemeCacheController;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16Dd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20780216Dd extends AbstractC1506330pC0 {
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
    public C20780216Dd(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "fetch_poi_feed";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, final InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        PoiBusinessAreaAwemeCacheController value = PoiBusinessAreaAwemeCacheController.LIZLLL.getValue();
        C20780616Dh c20780616Dh = new C20780616Dh();
        c20780616Dh.LIZ = params.optInt("scene_type");
        c20780616Dh.LIZIZ = params.optLong("cursor");
        c20780616Dh.LIZJ = params.optInt("count");
        c20780616Dh.LIZLLL = params.optString("poi_id");
        c20780616Dh.LJ = params.optString("remove_aweme_id");
        c20780616Dh.LJFF = params.optString("extra_params");
        value.LIZ(new C20780116Dc(c20780616Dh), new InterfaceC20780916Dk() { // from class: X.16Dg
            @Override // X.InterfaceC20780916Dk
            public final void onFail() {
                iReturn.onFailed(0, "no data");
            }

            @Override // X.InterfaceC20780916Dk
            public final void onSuccess(String feedResponse) throws JSONException {
                Intrinsics.checkNotNullParameter(feedResponse, "feedResponse");
                InterfaceC537170KvI interfaceC537170KvI = iReturn;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("data", JsonUtilKt.toJsonObject(feedResponse));
                jSONObject.put("code", 1);
                interfaceC537170KvI.onRawSuccess(jSONObject);
            }
        }, false);
    }
}
