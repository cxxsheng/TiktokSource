package X;

import android.os.Bundle;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdkapi.paramtransfer.utils.BusinessParamsType;
import com.bytedance.android.shopping.api.mall.multitab.EzMallMultiTab;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0a1L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C923120a1L extends C534570Kr6 {
    @Override // com.bytedance.android.livesdkapi.paramtransfer.produce.BaseRoomParamsProducer
    public final void LJIIIIZZ() throws JSONException {
        LJIILJJIL();
    }

    @Override // com.bytedance.android.livesdkapi.paramtransfer.produce.BaseRoomParamsProducer
    public final void LJIIJ() throws JSONException {
        LJIILJJIL();
    }

    @Override // com.bytedance.android.livesdkapi.paramtransfer.produce.BaseRoomParamsProducer
    public final String LIZJ() {
        return C0BO1.LIZ(BusinessParamsType.ECOM_LIVE_PARAMS);
    }

    public final void LJIILJJIL() throws JSONException {
        Aweme aweme;
        String str;
        String previousPage;
        Aweme aweme2;
        Object obj = this.LIZ;
        if ((obj instanceof Aweme) && (aweme = (Aweme) obj) != null && aweme.isMultiTabMallCoinFeed) {
            Bundle bundle = this.LJ;
            JSONObject jSONObject = new JSONObject();
            Object obj2 = this.LIZ;
            if (!(obj2 instanceof Aweme) || (aweme2 = (Aweme) obj2) == null || (str = aweme2.ecomSceneID) == null) {
                str = "1099,1081";
            }
            jSONObject.put("ecom_scene_id", str);
            C534570Kr6.LJIILIIL(bundle, jSONObject, "ecom_live_params", "multi_room_data");
            Bundle bundle2 = this.LJ;
            JSONObject jSONObject2 = new JSONObject();
            EzMallMultiTab.INSTANCE.getClass();
            InterfaceC594700NEb interfaceC594700NEbLIZIZ = EzMallMultiTab.LIZIZ();
            if (interfaceC594700NEbLIZIZ == null || (previousPage = interfaceC594700NEbLIZIZ.getPreviousPage()) == null) {
                previousPage = "";
            }
            jSONObject2.put("previous_page", previousPage);
            C534570Kr6.LJIILIIL(bundle2, jSONObject2, "ecom_live_params", "pass_through_log_data");
        }
    }

    @Override // com.bytedance.android.livesdkapi.paramtransfer.produce.BaseRoomParamsProducer
    public final void LJFF() {
        Aweme aweme;
        SearchExtraStruct searchExtraStruct;
        Map<String, Object> ecomLiveParams;
        Object obj;
        String string;
        Object obj2;
        Boolean bool;
        Aweme aweme2;
        SearchExtraStruct searchExtraStruct2;
        Map<String, Object> ecomLiveParams2;
        try {
            Object obj3 = this.LIZ;
            Bundle enterLiveExtra = null;
            if (obj3 instanceof Aweme) {
                aweme = (Aweme) obj3;
            } else {
                aweme = null;
            }
            if (aweme == null || (searchExtraStruct = aweme.getSearchExtraStruct()) == null || (ecomLiveParams = searchExtraStruct.getEcomLiveParams()) == null || (obj = ecomLiveParams.get("related_info")) == null) {
                string = null;
            } else {
                string = obj.toString();
            }
            Object obj4 = this.LIZ;
            if ((obj4 instanceof Aweme) && (aweme2 = (Aweme) obj4) != null && (searchExtraStruct2 = aweme2.getSearchExtraStruct()) != null && (ecomLiveParams2 = searchExtraStruct2.getEcomLiveParams()) != null) {
                obj2 = ecomLiveParams2.get("enable_ecom_related_info");
            } else {
                obj2 = null;
            }
            if (obj2 instanceof Boolean) {
                bool = (Boolean) obj2;
            } else {
                bool = null;
            }
            if (string != null && string.length() > 0 && Intrinsics.areEqual(bool, Boolean.TRUE)) {
                Bundle bundle = this.LJ;
                if (bundle != null) {
                    enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(bundle);
                }
                if (enterLiveExtra == null) {
                    enterLiveExtra = this.LJ;
                }
                C534570Kr6.LJIILIIL(enterLiveExtra, new JSONObject(string), "ecom_live_params", "related_info");
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.com14.roo2.par16.EcomLiveParamsProducer", "addSearchRelatedInfoFeedParams", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public C923120a1L(Object obj) {
        super(obj);
    }
}
