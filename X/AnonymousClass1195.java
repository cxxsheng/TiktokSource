package X;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.ss.android.ugc.aweme.commerce.OfflineInfo;
import com.ss.android.ugc.aweme.commercialize.utils.SmartPhoneSDKHelper;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1195, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1195 extends AbstractC1506330pC0 {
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
    public AnonymousClass1195(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "makeCall";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        Context context = getContext();
        if (context == null) {
            return;
        }
        String strOptString = params.optString("phone_number");
        String strOptString2 = params.optString("phone_id");
        String strOptString3 = params.optString("encrypt_key");
        String strOptString4 = params.optString("log_tag");
        String strOptString5 = params.optString("bussiness_from");
        int iOptInt = params.optInt("sub_business_scenario");
        int iOptInt2 = params.optInt("technology_support");
        JSONArray jSONArrayOptJSONArray = params.optJSONArray("phone_list");
        String strOptString6 = params.optString("custom_fields");
        String strOptString7 = params.optString("dialog_show_event");
        String strOptString8 = params.optString("dialog_item_click_event");
        int iOptInt3 = params.optInt("clue_scene_type");
        String strOptString9 = params.optString("clue_account_id");
        int iOptInt4 = params.optInt("skip_phone_list_panel");
        if (jSONArrayOptJSONArray != null) {
            Intrinsics.checkNotNull(strOptString4);
            Intrinsics.checkNotNull(strOptString6);
            Intrinsics.checkNotNull(strOptString7);
            Intrinsics.checkNotNull(strOptString8);
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                Intrinsics.checkNotNullExpressionValue(jSONObject, "this.getJSONObject(i)");
                OfflineInfo.Phone phone = new OfflineInfo.Phone();
                phone.setPhone(jSONObject.optString("phone_number"));
                phone.setEncryptKey(jSONObject.optString("encrypt_key"));
                phone.setPhoneId(jSONObject.optString("phone_id"));
                phone.setSmart(!TextUtils.isEmpty(phone.getEncryptKey()) ? 1 : 0);
                phone.setClueSceneType(jSONObject.optInt("clue_scene_type"));
                phone.setClueAccountId(jSONObject.optString("clue_account_id"));
                AnonymousClass1196.LIZJ(phone, jSONObject);
                arrayList.add(phone);
            }
            if (!arrayList.isEmpty()) {
                C10WG c10wg = new C10WG();
                c10wg.LIZ = iOptInt;
                c10wg.LIZIZ = iOptInt2;
                HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("gscenario", c10wg.LIZ()));
                mapHashMapOf.put("custom_fields", strOptString6);
                mapHashMapOf.put("skip_phone_list_panel", Integer.valueOf(iOptInt4));
                if (C1027510cji.LIZ(strOptString7)) {
                    mapHashMapOf.put("dialog_show_event", strOptString7);
                }
                if (C1027510cji.LIZ(strOptString8)) {
                    mapHashMapOf.put("dialog_item_click_event", strOptString8);
                }
                IEnterpriseService iEnterpriseServiceLJJJJLL = EnterpriseServiceImpl.LJJJJLL();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                iEnterpriseServiceLJJJJLL.LJJJJI((Activity) context, arrayList, strOptString4, mapHashMapOf);
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(strOptString2) || TextUtils.isEmpty(strOptString3)) {
            return;
        }
        Intrinsics.checkNotNull(strOptString5);
        if (StringUtils.equal("enterprise", strOptString5)) {
            Intrinsics.checkNotNull(strOptString);
            Intrinsics.checkNotNull(strOptString2);
            Intrinsics.checkNotNull(strOptString3);
            Intrinsics.checkNotNull(strOptString4);
            Intrinsics.checkNotNull(strOptString6);
            Intrinsics.checkNotNull(strOptString7);
            Intrinsics.checkNotNull(strOptString8);
            OfflineInfo.Phone phone2 = new OfflineInfo.Phone();
            phone2.setPhone(strOptString);
            phone2.setEncryptKey(strOptString3);
            phone2.setPhoneId(strOptString2);
            phone2.setClueSceneType(iOptInt3);
            phone2.setClueAccountId(strOptString9);
            phone2.setSmart(!TextUtils.isEmpty(strOptString3) ? 1 : 0);
            AnonymousClass1196.LIZJ(phone2, params);
            C10WG c10wg2 = new C10WG();
            c10wg2.LIZ = iOptInt;
            c10wg2.LIZIZ = iOptInt2;
            HashMap mapHashMapOf2 = MapsKt__MapsKt.hashMapOf(TuplesKt.to("gscenario", c10wg2.LIZ()));
            mapHashMapOf2.put("custom_fields", strOptString6);
            mapHashMapOf2.put("skip_phone_list_panel", Integer.valueOf(iOptInt4));
            if (C1027510cji.LIZ(strOptString7)) {
                mapHashMapOf2.put("dialog_show_event", strOptString7);
            }
            if (C1027510cji.LIZ(strOptString8)) {
                mapHashMapOf2.put("dialog_item_click_event", strOptString8);
            }
            IEnterpriseService iEnterpriseServiceLJJJJLL2 = EnterpriseServiceImpl.LJJJJLL();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            iEnterpriseServiceLJJJJLL2.LJJJJI((Activity) context, CollectionsKt__CollectionsJVMKt.listOf(phone2), strOptString4, mapHashMapOf2);
            return;
        }
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        HashMap map = new HashMap();
        map.put("clue_account_id", strOptString9);
        map.put("clue_scene_type", Integer.valueOf(iOptInt3));
        String str = SmartPhoneSDKHelper.LIZ;
        AnonymousClass1199.LIZ.getClass();
        SmartPhoneSDKHelper.LIZIZ((Activity) context, strOptString, strOptString2, strOptString3, strOptString4, strOptString6, map);
    }
}
