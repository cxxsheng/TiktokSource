package com.bytedance.android.livesdk.gift.platform.core.scope.service;

import X.C07VH;
import X.C1642370sjQ;
import X.C1643210skm;
import X.C1643770slg;
import X.C658270Pl8;
import X.InterfaceC1643200skl;
import X.InterfaceC912090ZjY;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftListRepo;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.AssetDownloadPriority;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftClientAIIntegratedService;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class GiftClientAIIntegratedService implements C07VH {
    public boolean a;
    public C1643210skm b;
    public final Lazy c;

    @Override // X.C07VH
    public final void onStop() {
        if (!this.a) {
            return;
        }
        ((InterfaceC1643200skl) C658270Pl8.LIZ(InterfaceC1643200skl.class)).removeGiftAssetDownloadCallback();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0skk] */
    @Override // X.C07VH
    public final void onStart() {
        if (((C1642370sjQ) this.c.getValue()).LIZ() || ((C1642370sjQ) this.c.getValue()).LJI()) {
            this.a = true;
            ((InterfaceC1643200skl) C658270Pl8.LIZ(InterfaceC1643200skl.class)).xn0(new InterfaceC912090ZjY() { // from class: X.0skk
                @Override // X.InterfaceC912090ZjY
                public final JSONObject onMessage(String methodName, JSONObject jSONObject) {
                    int iOptInt;
                    long jOptLong;
                    JSONObject jSONObjectOptJSONObject;
                    JSONObject jSONObjectOptJSONObject2;
                    Intrinsics.checkNotNullParameter(methodName, "methodName");
                    GiftClientAIIntegratedService giftClientAIIntegratedService = this.LIZ;
                    giftClientAIIntegratedService.getClass();
                    if (jSONObject != null) {
                        iOptInt = jSONObject.optInt("business_type", 0);
                    } else {
                        iOptInt = 0;
                    }
                    if (iOptInt != 0) {
                        long j = 0;
                        long jOptLong2 = -1;
                        if (iOptInt == 10) {
                            if (((C1642370sjQ) giftClientAIIntegratedService.c.getValue()).LIZ() && jSONObject != null && (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("body")) != null) {
                                long jOptLong3 = jSONObjectOptJSONObject2.optLong("gift_id", -1L);
                                long jOptLong4 = jSONObjectOptJSONObject2.optLong("asset_id", -1L);
                                if ((jOptLong3 > 0 || jOptLong4 > 0) && C946800adX.LIZIZ() - GiftListRepo.LIZJ >= ((C1642370sjQ) giftClientAIIntegratedService.c.getValue()).LIZIZ()) {
                                    if (jOptLong4 > 0) {
                                        AssetsService assetsService = (AssetsService) C1486800ogV.LIZ(AssetsService.class);
                                        assetsService.u60(assetsService.Wa(jOptLong4), null, 1010, AssetDownloadPriority.LOCAL);
                                    } else {
                                        IGift iGiftLJIIIIZZ = GiftManagerKt.LJIIIIZZ(jOptLong3, null);
                                        if (iGiftLJIIIIZZ != null && iGiftLJIIIIZZ.getType() != 4) {
                                            Iterator<T> it = iGiftLJIIIIZZ.getAssetIds().iterator();
                                            while (it.hasNext()) {
                                                long jLongValue = ((Number) it.next()).longValue();
                                                AssetsService assetsService2 = (AssetsService) C1486800ogV.LIZ(AssetsService.class);
                                                assetsService2.u60(assetsService2.Wa(jLongValue), null, 1010, AssetDownloadPriority.LOCAL);
                                            }
                                        }
                                    }
                                }
                            }
                        } else if (iOptInt == 11 && ((C1642370sjQ) giftClientAIIntegratedService.c.getValue()).LJI()) {
                            if (giftClientAIIntegratedService.b != null) {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                C1643210skm c1643210skm = giftClientAIIntegratedService.b;
                                if (c1643210skm != null) {
                                    j = c1643210skm.LIZIZ;
                                }
                                if (jCurrentTimeMillis - j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                                    return null;
                                }
                            }
                            if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("body")) != null) {
                                jOptLong = jSONObjectOptJSONObject.optLong("gift_id", -1L);
                                jOptLong2 = jSONObjectOptJSONObject.optLong("duration", 60000L);
                            } else {
                                jOptLong = -1;
                            }
                            giftClientAIIntegratedService.b = new C1643210skm(jOptLong, System.currentTimeMillis(), jOptLong2);
                            return null;
                        }
                    }
                    return null;
                }
            });
        }
    }

    public GiftClientAIIntegratedService(C1643770slg giftListService) {
        Intrinsics.checkNotNullParameter(giftListService, "giftListService");
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(167));
    }
}
