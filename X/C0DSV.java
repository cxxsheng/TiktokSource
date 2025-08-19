package X;

import Y.ACallableS0S3100000_7;
import Y.AConsumerS95S0100000_7;
import android.content.Context;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.innerflow.di.IECInnerFlowDetailService;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParam;
import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionPackResponse;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.android.shopping.feed.repository.AnchorV3Repository;
import com.bytedance.android.shopping.feed.repository.api.AnchorV3Api;
import com.bytedance.common.utility.UIUtils;
import dagger.internal.Preconditions;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0DSV, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DSV {
    public InterfaceC343270DRa<IECInnerFlowDetailService> LIZ;

    public C0DSV(final C343330DRg c343330DRg) {
        this.LIZ = C548560LWp.LIZ(new InterfaceC343630DSk<IECInnerFlowDetailService>(c343330DRg) { // from class: X.0DSW
            public final C343330DRg LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                C0D8Z c0d8z = new IECInnerFlowDetailService() { // from class: X.0D8Z
                    @Override // com.bytedance.android.ec.innerflow.di.IECInnerFlowDetailService
                    public final void anchorPreloadInnerFlow() {
                        String promotionId;
                        String itemId;
                        String itemId2;
                        String sourcePage;
                        if (C338440D8l.LIZLLL) {
                            AnchorV3PromotionRequestParam anchorV3PromotionRequestParam = C338440D8l.LIZ;
                            if (anchorV3PromotionRequestParam != null) {
                                AnchorV3Api.Companion companion = AnchorV3Api.LIZ;
                                Map mapEmptyMap = MapsKt__MapsKt.emptyMap();
                                companion.getClass();
                                AnchorV3Api.Companion.LIZJ(anchorV3PromotionRequestParam, mapEmptyMap);
                                return;
                            }
                            return;
                        }
                        AnchorV3PromotionRequestParam anchorV3PromotionRequestParam2 = C338440D8l.LIZ;
                        String promotionId2 = null;
                        if (anchorV3PromotionRequestParam2 != null) {
                            promotionId = anchorV3PromotionRequestParam2.getPromotionId();
                        } else {
                            promotionId = null;
                        }
                        AnchorV3PromotionRequestParam anchorV3PromotionRequestParam3 = C338440D8l.LIZ;
                        if (anchorV3PromotionRequestParam3 != null) {
                            itemId = anchorV3PromotionRequestParam3.getItemId();
                        } else {
                            itemId = null;
                        }
                        if (C338440D8l.LIZIZ(promotionId, itemId) != null) {
                            ECLogService.INSTANCE.tag("anchor_inner_preload").i("ShopFeedPreloadCenter: preload cancel, get cache");
                            return;
                        }
                        C338440D8l.LIZJ = true;
                        FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
                        AnchorV3PromotionRequestParam anchorV3PromotionRequestParam4 = C338440D8l.LIZ;
                        if (anchorV3PromotionRequestParam4 != null) {
                            itemId2 = anchorV3PromotionRequestParam4.getItemId();
                        } else {
                            itemId2 = null;
                        }
                        AnchorV3PromotionRequestParam anchorV3PromotionRequestParam5 = C338440D8l.LIZ;
                        if (anchorV3PromotionRequestParam5 != null) {
                            sourcePage = anchorV3PromotionRequestParam5.getSourcePage();
                        } else {
                            sourcePage = null;
                        }
                        AnchorV3PromotionRequestParam anchorV3PromotionRequestParam6 = C338440D8l.LIZ;
                        if (anchorV3PromotionRequestParam6 != null) {
                            promotionId2 = anchorV3PromotionRequestParam6.getPromotionId();
                        }
                        feedProductEventTracker.getClass();
                        Single.fromCallable(new ACallableS0S3100000_7((Integer) 2, itemId2, promotionId2, sourcePage, 1)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(182), 60), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(183), 60));
                        ECLogService.INSTANCE.tag("anchor_inner_preload").i("ShopFeedPreloadCenter: preload");
                        AnchorV3PromotionRequestParam anchorV3PromotionRequestParam7 = C338440D8l.LIZ;
                        if (anchorV3PromotionRequestParam7 == null) {
                            return;
                        }
                        AnchorV3Repository.LJJI(AnchorV3Repository.a, anchorV3PromotionRequestParam7, C338440D8l.LIZIZ).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<PromotionPackResponse>() { // from class: X.0D8k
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

                            /* JADX WARN: Removed duplicated region for block: B:33:0x0079  */
                            /* JADX WARN: Removed duplicated region for block: B:36:0x0081  */
                            /* JADX WARN: Removed duplicated region for block: B:39:0x0089  */
                            /* JADX WARN: Removed duplicated region for block: B:42:0x0093  */
                            /* JADX WARN: Removed duplicated region for block: B:45:0x009b  */
                            /* JADX WARN: Removed duplicated region for block: B:48:0x00a8  */
                            /* JADX WARN: Removed duplicated region for block: B:49:0x00aa  */
                            /* JADX WARN: Removed duplicated region for block: B:50:0x00ac  */
                            /* JADX WARN: Removed duplicated region for block: B:51:0x00ae  */
                            /* JADX WARN: Removed duplicated region for block: B:55:0x00b4 A[PHI: r2
                              0x00b4: PHI (r2v7 java.lang.String) = (r2v6 java.lang.String), (r2v9 java.lang.String) binds: [B:53:0x00b1, B:29:0x006f] A[DONT_GENERATE, DONT_INLINE]] */
                            @Override // io.reactivex.Observer
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void onNext(com.bytedance.android.shopping.anchorv3.repository.dto.PromotionPackResponse r11) {
                                /*
                                    Method dump skipped, instructions count: 264
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C338430D8k.onNext(java.lang.Object):void");
                            }
                        });
                    }

                    @Override // com.bytedance.android.ec.innerflow.di.IECInnerFlowDetailService
                    public final void showTestToast(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, "detail", 1));
                    }

                    @Override // com.bytedance.android.ec.innerflow.di.IECInnerFlowDetailService
                    public final void LIZ(List promotionIds, String str, String str2, String str3, String str4, String str5, String str6, Context context, boolean z) throws JSONException {
                        String str7 = str2;
                        Intrinsics.checkNotNullParameter(promotionIds, "promotionIds");
                        Intrinsics.checkNotNullParameter(context, "context");
                        AnchorV3PromotionRequestParam anchorV3PromotionRequestParam = C338440D8l.LIZ;
                        C338440D8l.LIZLLL = z;
                        Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ecom_scene_id", String.valueOf(str6)));
                        if (str7 == null) {
                            str7 = "";
                        }
                        String strValueOf = String.valueOf(str3);
                        ECUserService eCUserService = ECUserService.INSTANCE;
                        String currentUserId = eCUserService.getCurrentUserId();
                        String currentSecUserId = eCUserService.getCurrentSecUserId();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("ecom_scene_id", str6);
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        int screenWidth = UIUtils.getScreenWidth(context);
                        int screenWidth2 = UIUtils.getScreenWidth(context);
                        C0CU7.LIZ.getClass();
                        AnchorV3PromotionRequestParam anchorV3PromotionRequestParam2 = new AnchorV3PromotionRequestParam(promotionIds, str, str7, strValueOf, str4, "null", null, currentUserId, currentSecUserId, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, str5, Integer.valueOf(screenWidth), Integer.valueOf(screenWidth2), null, 7, null, null, null, Boolean.FALSE, MapsKt__MapsKt.plus(C0CU7.LIZIZ(context), mapMapOf), null, null, null, null, null, 0, Boolean.TRUE, null, 0, null, false, null, "", false, false, null, 0, 0, null, null, null, null);
                        C338440D8l.LIZIZ = str;
                        C338440D8l.LIZ = anchorV3PromotionRequestParam2;
                        C338440D8l.LIZJ = false;
                        ECLogService.INSTANCE.tag("anchor_inner_preload").i("saveReqParams success");
                    }
                };
                Preconditions.checkNotNullFromProvides(c0d8z);
                return c0d8z;
            }

            {
                this.LIZ = c343330DRg;
            }
        });
    }
}
