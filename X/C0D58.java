package X;

import Y.AConsumerS95S0100000_7;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.shopping.api.host.IECLightMissionService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.mime.TypedByteArray;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0D58, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D58 {
    public static Disposable LIZ;

    @JvmStatic
    public static final void LIZ(String str, final String str2) {
        if (str == null || str2 == null) {
            return;
        }
        try {
            final JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("light_mission_detail");
            if (jSONObjectOptJSONObject != null) {
                C2399541Ipp c2399541Ipp = C2399541Ipp.LIZIZ;
                IECLightMissionService iECLightMissionService = c2399541Ipp.getIECLightMissionService();
                if (iECLightMissionService != null) {
                    iECLightMissionService.setPageType(5, "");
                }
                IECLightMissionService iECLightMissionService2 = c2399541Ipp.getIECLightMissionService();
                if (iECLightMissionService2 != null) {
                    iECLightMissionService2.checkLongLinkTask();
                }
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("requirements");
                final Ref.LongRef longRef = new Ref.LongRef();
                final Ref.IntRef intRef = new Ref.IntRef();
                final Ref.IntRef intRef2 = new Ref.IntRef();
                if (jSONArrayOptJSONArray != null) {
                    int length = jSONArrayOptJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                        Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                        if (Intrinsics.areEqual(jSONObject.opt("type"), (Object) 508)) {
                            longRef.element = jSONObject.optLong("id");
                            intRef.element = jSONObject.optInt("update_type");
                            intRef2.element = jSONObject.optInt("duration", 15000);
                        }
                    }
                }
                if (longRef.element != 0 && LIZ == null) {
                    LIZ = Observable.timer(intRef2.element, TimeUnit.MILLISECONDS).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) new Function1<Long, Unit>() { // from class: com.bytedance.android.shopping.store.utils.AdTaskUtils$setUpTimer$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Long l) throws JSONException {
                            long j = longRef.element;
                            int i2 = intRef.element;
                            int i3 = intRef2.element;
                            JSONObject jSONObject2 = jSONObjectOptJSONObject;
                            String str3 = str2;
                            String strOptString = jSONObject2.optString("mission_id");
                            AdTaskShopApi adTaskShopApi = (AdTaskShopApi) ECNetworkService.INSTANCE.create("https://aweme.snssdk.com", AdTaskShopApi.class);
                            JSONObject jSONObject3 = new JSONObject();
                            try {
                                jSONObject3.put("msg_type", 10007);
                                strOptString.toString();
                                jSONObject3.put("mission_id", strOptString);
                                jSONObject3.put("requirement_id", String.valueOf(j));
                                jSONObject3.put("update_type", i2);
                                jSONObject3.put("sec_shop_id", str3);
                                jSONObject3.put("duration", i3);
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.ut.adt1", "rsho1vis2", "org/json/JSONException", ProfileManager.VERSION);
                                ECExceptionMonitor.ensureNotReachHere(e);
                            }
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
                            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                            byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                            adTaskShopApi.finishProductScan(1, new TypedByteArray("application/json", bytes, new String[0])).subscribe();
                            return Unit.INSTANCE;
                        }
                    }, 99));
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.ut.adt1", "hosho1iores3", "org/json/JSONException", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
    }
}
