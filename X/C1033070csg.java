package X;

import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0csg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1033070csg extends AbstractC1506330pC0 {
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
    public C1033070csg(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "sendThirdTrack";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        JSONArray jSONArrayOptJSONArray = params.optJSONArray("track_url_list");
        String strOptString = params.optString("track_label");
        String strOptString2 = params.optString("creative_id");
        String strOptString3 = params.optString("log_extra");
        params.optString("ad_id");
        params.optString("group_id");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                ArrayList arrayList = new ArrayList();
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    String strOptString4 = jSONArrayOptJSONArray.optString(i);
                    Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                    arrayList.add(strOptString4);
                }
                InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ = C1033090csi.LIZ.LIZ();
                if (interfaceC1549190qJ8LIZ != null) {
                    Intrinsics.checkNotNull(strOptString);
                    Intrinsics.checkNotNull(strOptString2);
                    interfaceC1549190qJ8LIZ.track(strOptString, arrayList, StringsKt__StringNumberConversionsKt.toLongOrNull(strOptString2), strOptString3);
                }
                iReturn.onSuccess(null);
                return;
            }
            iReturn.onFailed(-1, "empty trackLabel or creativeId");
            return;
        }
        iReturn.onFailed(-1, "empty track_url_list");
    }
}
