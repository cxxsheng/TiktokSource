package X;

import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmPageInfo;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3Api;
import com.bytedance.android.shopping.anchorv3.repository.dto.AppointmentResponse;
import com.bytedance.android.shopping.anchorv3.repository.dto.PreviewWillListResponse;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Cy9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C335100Cy9 {
    public static final /* synthetic */ C335100Cy9 LIZ = new C335100Cy9();
    public static final AnchorV3Api LIZIZ = (AnchorV3Api) ECNetworkService.INSTANCE.create(C0D2T.LIZ(), AnchorV3Api.class);

    public static void LIZLLL(Map requestParams, final Function3 onResult) {
        Observable<AppointmentResponse> observableAppointPromotionWithParams;
        Observable<AppointmentResponse> observableSubscribeOn;
        Observable<AppointmentResponse> observableObserveOn;
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        AnchorV3Api anchorV3Api = LIZIZ;
        if (anchorV3Api != null && (observableAppointPromotionWithParams = anchorV3Api.appointPromotionWithParams(ECUserService.INSTANCE.getCurrentUserId(), requestParams)) != null && (observableSubscribeOn = observableAppointPromotionWithParams.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            observableObserveOn.subscribe(new Observer<AppointmentResponse>() { // from class: X.0Ctm
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    onResult.invoke(Boolean.FALSE, "", null);
                }

                @Override // io.reactivex.Observer
                public final void onNext(AppointmentResponse appointmentResponse) throws JSONException {
                    AppointmentResponse t2 = appointmentResponse;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    if (t2.getStatusCode() == 0) {
                        onResult.invoke(Boolean.TRUE, t2.getAppointToast(), t2);
                        return;
                    }
                    onResult.invoke(Boolean.FALSE, t2.getAppointToast(), t2);
                    C332400Ctn c332400Ctn = new C332400Ctn();
                    c332400Ctn.a.put("type", "api_error");
                    c332400Ctn.f = "api_error";
                    c332400Ctn.a.put("api_path", "/aweme/v1/promotion/appoint/");
                    c332400Ctn.e = "/aweme/v1/promotion/appoint/";
                    Integer numValueOf = Integer.valueOf(t2.getStatusCode());
                    if (numValueOf != null) {
                        int iIntValue = numValueOf.intValue();
                        c332400Ctn.a.put("status_code", iIntValue);
                        c332400Ctn.d = Integer.valueOf(iIntValue);
                    }
                    c332400Ctn.LIZ();
                }
            });
        }
    }

    public static void LJ(String roomId, String authorId, String productId, String enterFrom, String promotionId, final Function1 onResult) {
        Observable<CommerceBaseResponse> observableDepositPresaleAppointPromotion;
        Observable<CommerceBaseResponse> observableSubscribeOn;
        Observable<CommerceBaseResponse> observableObserveOn;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        AnchorV3Api anchorV3Api = LIZIZ;
        if (anchorV3Api != null && (observableDepositPresaleAppointPromotion = anchorV3Api.depositPresaleAppointPromotion(roomId, authorId, productId, enterFrom, promotionId)) != null && (observableSubscribeOn = observableDepositPresaleAppointPromotion.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            observableObserveOn.subscribe(new Observer<CommerceBaseResponse>() { // from class: X.0Cma
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.Observer
                public final void onNext(CommerceBaseResponse commerceBaseResponse) {
                    CommerceBaseResponse t2 = commerceBaseResponse;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    if (t2.getStatusCode() == 0) {
                        onResult.invoke(Boolean.TRUE);
                    } else {
                        onResult.invoke(Boolean.FALSE);
                    }
                }
            });
        }
    }

    public static void LIZJ(String promotionId, String productId, String awemeId, String authorId, String secAuthorId, String userId, int i, String metaParam, final Function2 onResult) {
        Observable<AppointmentResponse> observableAppointPromotion;
        Observable<AppointmentResponse> observableSubscribeOn;
        Observable<AppointmentResponse> observableObserveOn;
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(metaParam, "metaParam");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        AnchorV3Api anchorV3Api = LIZIZ;
        if (anchorV3Api != null && (observableAppointPromotion = anchorV3Api.appointPromotion(promotionId, productId, awemeId, authorId, secAuthorId, authorId, userId, i, metaParam)) != null && (observableSubscribeOn = observableAppointPromotion.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            observableObserveOn.subscribe(new Observer<AppointmentResponse>() { // from class: X.0Ctl
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.Observer
                public final void onNext(AppointmentResponse appointmentResponse) throws JSONException {
                    AppointmentResponse t2 = appointmentResponse;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    if (t2.getStatusCode() == 0) {
                        onResult.invoke(Boolean.TRUE, t2.getAppointToast());
                        return;
                    }
                    onResult.invoke(Boolean.FALSE, t2.getAppointToast());
                    C332400Ctn c332400Ctn = new C332400Ctn();
                    c332400Ctn.a.put("type", "api_error");
                    c332400Ctn.f = "api_error";
                    c332400Ctn.a.put("api_path", "/aweme/v1/promotion/appoint/");
                    c332400Ctn.e = "/aweme/v1/promotion/appoint/";
                    Integer numValueOf = Integer.valueOf(t2.getStatusCode());
                    if (numValueOf != null) {
                        int iIntValue = numValueOf.intValue();
                        c332400Ctn.a.put("status_code", iIntValue);
                        c332400Ctn.d = Integer.valueOf(iIntValue);
                    }
                    c332400Ctn.LIZ();
                }
            });
        }
    }

    public static Observable LIZ(String awemeId, String promotionId, Integer num, String authorId, String secAuthorId, String str, String str2, int i, String str3, String str4) {
        JSONObject jSONObject;
        String btmShowId;
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
        String str5 = "";
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        if (i == 1) {
            jSONObject = new JSONObject();
            BtmPageInfo btmPageInfo = BtmSDK.INSTANCE.getBtmPageInfo(null);
            if (btmPageInfo == null || (btmShowId = btmPageInfo.getBtmShowId()) == null) {
                btmShowId = "";
            }
            jSONObject.put("btm_show_id", btmShowId);
        } else {
            jSONObject = null;
        }
        AnchorV3Api anchorV3Api = LIZIZ;
        if (anchorV3Api != null) {
            if (str4 != null) {
                str5 = str4;
            }
            if (jSONObject != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            }
            Observable<PreviewWillListResponse> observableShopWillList = anchorV3Api.shopWillList(awemeId, promotionId, str5, authorId, secAuthorId, i, str, num, str2, str3, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            if (observableShopWillList != null) {
                return observableShopWillList;
            }
        }
        Observable observableError = Observable.error(new Throwable());
        Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        return observableError;
    }
}
