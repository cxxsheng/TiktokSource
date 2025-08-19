package X;

import X.C0D56;
import Y.AConsumerS95S0100000_7;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.sdk.helper.ECHostUIService;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.shopping.anchorv3.compat.AdNationalTaskInfo;
import com.bytedance.android.shopping.anchorv3.compat.AdUICompatUtils$setupTimer$2;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.mime.TypedByteArray;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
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

/* renamed from: X.0D56, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D56 {
    public static final C0D56 LIZ = new C0D56();
    public static Disposable LIZIZ;

    @JvmStatic
    public static final void LIZ(AdNationalTaskInfo adNationalTaskInfo) {
        if (adNationalTaskInfo != null && C337620D5h.LIZJ(adNationalTaskInfo.getDomainParams())) {
            C2399551Ipq c2399551Ipq = C2399551Ipq.LIZIZ;
            c2399551Ipq.getIECLightMissionService().setPageType(null, null);
            c2399551Ipq.getIECLightMissionService().clearLongLinkTask();
            Disposable disposable = LIZIZ;
            if (disposable != null) {
                disposable.dispose();
            }
            LIZIZ = null;
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [com.bytedance.android.shopping.anchorv3.compat.AdUICompatUtils$setupTimer$2] */
    @JvmStatic
    public static final void LIZIZ(final AdNationalTaskInfo adNationalTaskInfo) {
        JSONObject jSONObject;
        JSONArray jSONArrayOptJSONArray;
        if (adNationalTaskInfo != null && C337620D5h.LIZJ(adNationalTaskInfo.getDomainParams())) {
            C2399551Ipq c2399551Ipq = C2399551Ipq.LIZIZ;
            c2399551Ipq.getIECLightMissionService().setPageType(4, "");
            c2399551Ipq.getIECLightMissionService().checkLongLinkTask();
            final Ref.LongRef longRef = new Ref.LongRef();
            final Ref.IntRef intRef = new Ref.IntRef();
            final Ref.IntRef intRef2 = new Ref.IntRef();
            LIZ.getClass();
            try {
                jSONObject = new JSONObject(adNationalTaskInfo.getDomainParams());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com10.adu1", "gmis", "java/lang/Exception", ProfileManager.VERSION);
                jSONObject = new JSONObject();
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("light_mission_detail");
            if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("requirements")) != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                    Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(...)");
                    if (jSONObject2.optInt("type") == 505) {
                        longRef.element = jSONObject2.optLong("id");
                        intRef.element = jSONObject2.optInt("update_type");
                        intRef2.element = jSONObject2.optInt("duration", 15000);
                    }
                }
            }
            if (longRef.element != 0 && LIZIZ == null) {
                LIZIZ = Observable.timer(intRef2.element, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS95S0100000_7((AdUICompatUtils$setupTimer$2) new Function1<Long, Unit>() { // from class: com.bytedance.android.shopping.anchorv3.compat.AdUICompatUtils$setupTimer$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Long l) throws JSONException {
                        JSONObject jSONObject3;
                        long j = longRef.element;
                        int i2 = intRef.element;
                        int i3 = intRef2.element;
                        AdNationalTaskInfo adNationalTaskInfo2 = adNationalTaskInfo;
                        C0D56.LIZ.getClass();
                        try {
                            jSONObject3 = new JSONObject(adNationalTaskInfo2.getDomainParams());
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.sh.anc.com10.adu1", "gmispar", "java/lang/Exception", ProfileManager.VERSION);
                            jSONObject3 = new JSONObject();
                        }
                        String strOptString = jSONObject3.optJSONObject("light_mission_detail").optString("mission_id");
                        long jLongValue = 0;
                        if (strOptString != null) {
                            Long lValueOf = 0L;
                            try {
                                lValueOf = Long.valueOf(Long.parseLong(strOptString));
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.b.a.sh.anc.com10.adu3", "saftlon", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            if (lValueOf != null) {
                                jLongValue = lValueOf.longValue();
                            }
                        }
                        String promotionId = adNationalTaskInfo2.getPromotionId();
                        String productId = adNationalTaskInfo2.getProductId();
                        AdNationalShoppingTaskApi adNationalShoppingTaskApi = (AdNationalShoppingTaskApi) ECNetworkService.INSTANCE.create("https://aweme.snssdk.com", AdNationalShoppingTaskApi.class);
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("msg_type", 10004);
                        jSONObject4.put("update_type", i2);
                        jSONObject4.put("mission_id", String.valueOf(jLongValue));
                        jSONObject4.put("requirement_id", String.valueOf(j));
                        String authorId = adNationalTaskInfo2.getAuthorId();
                        if (authorId == null) {
                            authorId = "";
                        }
                        jSONObject4.put("author_id", authorId);
                        jSONObject4.put("duration", i3);
                        jSONObject4.put("promotion_id", promotionId);
                        jSONObject4.put("product_id", productId);
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        SchedulerUtilKt.io2main(adNationalShoppingTaskApi.finishProductScan(1, new TypedByteArray("application/json", bytes, new String[0]))).subscribe();
                        return Unit.INSTANCE;
                    }
                }, 14));
            }
        }
    }

    public static boolean LIZJ(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        boolean z = true;
        if (1 != intent.getIntExtra("feed_turnarounds", 0)) {
            z = false;
            String stringExtra = intent.getStringExtra("ad_award_param");
            if (StringUtilsKt.isNonNullOrEmpty(stringExtra)) {
                ECHostUIService eCHostUIService = ECHostUIService.INSTANCE;
                if (stringExtra == null) {
                    stringExtra = "";
                }
                eCHostUIService.showToast(context, stringExtra, false, false);
            }
        }
        return z;
    }
}
