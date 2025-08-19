package X;

import Y.AConsumerS95S0100000_7;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.model.response.anchorv3.AdInfoStruct;
import com.bytedance.android.shopping.anchorv3.guessulike.model.GULFeedbackDislikeReq;
import com.bytedance.android.shopping.anchorv3.guessulike.model.ItemCardLiveStruct;
import com.bytedance.android.shopping.anchorv3.guessulike.model.ItemCardProductStruct;
import com.bytedance.android.shopping.anchorv3.guessulike.model.ItemCardRecommendReasonStruct;
import com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager;
import com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.model.fetcher.AbstractFetcher;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cu8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C332610Cu8 implements InterfaceC324990Chq {
    public final /* synthetic */ C334360Cwx LIZ;

    public C332610Cu8(C334360Cwx c334360Cwx) {
        this.LIZ = c334360Cwx;
    }

    @Override // X.InterfaceC324990Chq
    public final void LIZJ(GULFeedbackDislikeReq req) {
        Intrinsics.checkNotNullParameter(req, "req");
        AnchorV4VM anchorV4VM = this.LIZ.c;
        anchorV4VM.getClass();
        String str = anchorV4VM.c;
        if (str != null) {
            AnchorV4DataManager.LIZ.getClass();
            AnchorV4Repository anchorV4RepositoryLJII = AnchorV4DataManager.LJII(str);
            anchorV4RepositoryLJII.LJJIIJ().add(((AbstractFetcher) anchorV4RepositoryLJII.u.getValue()).request(req).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS95S0100000_7(new Function1<CommerceBaseResponse, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository$postGULFeedbackDislike$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(CommerceBaseResponse commerceBaseResponse) {
                    return Unit.INSTANCE;
                }
            }, 27), new AConsumerS95S0100000_7(new Function1<Throwable, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository$postGULFeedbackDislike$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    Throwable th2 = th;
                    Intrinsics.checkNotNull(th2);
                    ECExceptionMonitor.ensureNotReachHere(th2);
                    return Unit.INSTANCE;
                }
            }, 27)));
        }
    }

    @Override // X.InterfaceC324990Chq
    public final void LJFF(C332620Cu9 c332620Cu9, String clickArea) {
        String uid;
        String roomId;
        String productId;
        String string;
        AdInfoStruct adInfoStructLIZ;
        ItemCardLiveStruct itemCardLiveStructLIZIZ;
        Integer status;
        ItemCardProductStruct itemCardProductStructLJFF;
        ItemCardLiveStruct itemCardLiveStructLIZIZ2;
        ItemCardLiveStruct itemCardLiveStructLIZIZ3;
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VM = this.LIZ.c;
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
        if (anchorV4TrackerImplLIZIZ != null) {
            Pair[] pairArr = new Pair[7];
            Integer numValueOf = null;
            if (c332620Cu9 != null && (itemCardLiveStructLIZIZ3 = c332620Cu9.LIZIZ()) != null) {
                uid = itemCardLiveStructLIZIZ3.getUid();
            } else {
                uid = null;
            }
            pairArr[0] = TuplesKt.to("anchor_id", uid);
            if (c332620Cu9 != null && (itemCardLiveStructLIZIZ2 = c332620Cu9.LIZIZ()) != null) {
                roomId = itemCardLiveStructLIZIZ2.getRoomId();
            } else {
                roomId = null;
            }
            pairArr[1] = TuplesKt.to("room_id", roomId);
            if (c332620Cu9 != null && (itemCardProductStructLJFF = c332620Cu9.LJFF()) != null) {
                productId = itemCardProductStructLJFF.getProductId();
            } else {
                productId = null;
            }
            pairArr[2] = TuplesKt.to("product_id", productId);
            if (c332620Cu9 == null || (itemCardLiveStructLIZIZ = c332620Cu9.LIZIZ()) == null || (status = itemCardLiveStructLIZIZ.getStatus()) == null || (string = status.toString()) == null) {
                string = "0";
            }
            pairArr[3] = TuplesKt.to("live_status", string);
            pairArr[4] = TuplesKt.to("click_area", clickArea);
            pairArr[5] = TuplesKt.to("enter_from_merge", "guessyoulike_product_detail");
            pairArr[6] = TuplesKt.to("enter_method", "native");
            Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            C334360Cwx c334360Cwx = this.LIZ;
            if (c332620Cu9 != null) {
                adInfoStructLIZ = c332620Cu9.LIZ();
                numValueOf = Integer.valueOf(c332620Cu9.k);
            } else {
                adInfoStructLIZ = null;
            }
            c334360Cwx.getClass();
            C334360Cwx.h2(adInfoStructLIZ, numValueOf, mapMutableMapOf);
            anchorV4TrackerImplLIZIZ.LIZLLL = mapMutableMapOf;
            anchorV4TrackerImplLIZIZ.LIZ("anchor_card_click", true, "", false, null);
        }
    }

    @Override // X.InterfaceC324990Chq
    public final void LIZIZ(ItemCardRecommendReasonStruct itemCardRecommendReasonStruct, C332620Cu9 c332620Cu9, Integer num) {
        String productId;
        ItemCardProductStruct itemCardProductStructLJFF;
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VM = this.LIZ.c;
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
        if (anchorV4TrackerImplLIZIZ != null) {
            Pair[] pairArr = new Pair[4];
            pairArr[0] = TuplesKt.to("page_name", "product_detail_guessyoulike");
            pairArr[1] = TuplesKt.to("display_rank", String.valueOf(num));
            String rankId = null;
            if (c332620Cu9 != null && (itemCardProductStructLJFF = c332620Cu9.LJFF()) != null) {
                productId = itemCardProductStructLJFF.getProductId();
            } else {
                productId = null;
            }
            pairArr[2] = TuplesKt.to("product_id", productId);
            if (itemCardRecommendReasonStruct != null) {
                rankId = itemCardRecommendReasonStruct.getRankId();
            }
            pairArr[3] = TuplesKt.to("rank_id", rankId);
            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.mapOf(pairArr);
            anchorV4TrackerImplLIZIZ.LIZ("product_ranking_entrance_click", true, "", false, null);
        }
    }

    @Override // X.InterfaceC324990Chq
    public final void LJII(String str, String enterMethod, String str2, String str3) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VM = this.LIZ.c;
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
        if (anchorV4TrackerImplLIZIZ != null) {
            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.mapOf(TuplesKt.to("product_id", str2), TuplesKt.to("commodity_type", str3), TuplesKt.to("enter_method", enterMethod), TuplesKt.to("ecom_type", str));
            anchorV4TrackerImplLIZIZ.LIZ("show_ecom_similar", true, "", false, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00bf  */
    @Override // X.InterfaceC324990Chq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r15, java.lang.String r16, com.bytedance.android.btm.api.model.PageFinder r17, boolean r18) {
        /*
            r14 = this;
            java.lang.String r0 = "event"
            r9 = r15
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            X.0Cwx r0 = r14.LIZ
            java.lang.Object r0 = r0.getItem()
            X.0Cu9 r0 = (X.C332620Cu9) r0
            java.lang.Integer r4 = r0.LJIIJJI()
            r2 = 4
            r3 = 3
            r1 = 2
            r11 = 0
            r6 = 1
            if (r4 == 0) goto Lbf
            int r0 = r4.intValue()
            if (r0 != r6) goto La1
            java.lang.String r7 = "live"
        L21:
            X.0Ckm r4 = X.C326810Ckm.LIZ
            X.0Cwx r0 = r14.LIZ
            com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM r0 = r0.c
            r4.getClass()
            com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl r8 = X.C326810Ckm.LIZIZ(r0)
            if (r8 == 0) goto L9e
            r0 = 5
            kotlin.Pair[] r4 = new kotlin.Pair[r0]
            java.lang.String r5 = "page_name"
            java.lang.String r0 = "product_detail"
            kotlin.Pair r5 = kotlin.TuplesKt.to(r5, r0)
            r0 = 0
            r4[r0] = r5
            X.0Cwx r0 = r14.LIZ
            java.lang.Object r0 = r0.getItem()
            X.0Cu9 r0 = (X.C332620Cu9) r0
            int r0 = r0.k
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "outflow_order"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r5)
            r4[r6] = r0
            java.lang.String r0 = "ecom_type"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r7)
            r4[r1] = r0
            X.0Cwx r0 = r14.LIZ
            java.lang.Object r0 = r0.getItem()
            X.0Cu9 r0 = (X.C332620Cu9) r0
            com.bytedance.android.ec.model.response.anchorv3.AdInfoStruct r0 = r0.LIZ()
            if (r0 == 0) goto L9f
            java.lang.String r1 = "effective_ad"
        L6c:
            java.lang.String r0 = "is_other_channel"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r4[r3] = r0
            java.lang.String r0 = "btm"
            r1 = r16
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r4[r2] = r0
            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r4)
            r8.LIZLLL = r0
            X.0Cwx r0 = r14.LIZ
            java.lang.Object r0 = r0.getItem()
            X.0Cu9 r0 = (X.C332620Cu9) r0
            com.bytedance.android.shopping.anchorv3.guessulike.model.ItemCardProductStruct r0 = r0.LJFF()
            if (r0 == 0) goto L96
            java.lang.String r11 = r0.getProductId()
        L96:
            r12 = 0
            r10 = r18
            r13 = r17
            r8.LIZ(r9, r10, r11, r12, r13)
        L9e:
            return
        L9f:
            r1 = r11
            goto L6c
        La1:
            int r0 = r4.intValue()
            if (r0 != r1) goto Lab
            java.lang.String r7 = "product"
            goto L21
        Lab:
            int r0 = r4.intValue()
            if (r0 != r3) goto Lb5
            java.lang.String r7 = "activity"
            goto L21
        Lb5:
            int r0 = r4.intValue()
            if (r0 != r2) goto Lbf
            java.lang.String r7 = "video"
            goto L21
        Lbf:
            r7 = r11
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C332610Cu8.LIZ(java.lang.String, java.lang.String, com.bytedance.android.btm.api.model.PageFinder, boolean):void");
    }

    @Override // X.InterfaceC324990Chq
    public final void LIZLLL(String ecomType, String enterMethod, String str, String str2) {
        String str3;
        Intrinsics.checkNotNullParameter(ecomType, "ecomType");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VM = this.LIZ.c;
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
        if (anchorV4TrackerImplLIZIZ != null) {
            Pair[] pairArr = new Pair[6];
            pairArr[0] = TuplesKt.to("product_id", str2);
            pairArr[1] = TuplesKt.to("commodity_type", str);
            pairArr[2] = TuplesKt.to("enter_method", enterMethod);
            pairArr[3] = TuplesKt.to("ecom_type", ecomType);
            C324970Cho c324970Cho = C324970Cho.LIZ;
            Integer numLJIIJJI = ((C332620Cu9) this.LIZ.getItem()).LJIIJJI();
            c324970Cho.getClass();
            if (C324970Cho.LIZIZ(numLJIIJJI)) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            pairArr[4] = TuplesKt.to("with_more", str3);
            pairArr[5] = TuplesKt.to("outflow_order", Integer.valueOf(((C332620Cu9) this.LIZ.getItem()).k));
            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.mapOf(pairArr);
            anchorV4TrackerImplLIZIZ.LIZ("show_ecom_dislike", true, "", false, null);
        }
    }

    @Override // X.InterfaceC324990Chq
    public final void LJI(String ecomType, String enterMethod, String str, String str2, String str3) {
        int itemCount;
        String str4;
        Intrinsics.checkNotNullParameter(ecomType, "ecomType");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        int adapterPosition = this.LIZ.getAdapterPosition();
        RecyclerView.Adapter adapter = this.LIZ.b.getAdapter();
        if (adapter != null) {
            itemCount = adapter.getItemCount();
        } else {
            itemCount = 0;
        }
        AnchorV4VM anchorV4VM = this.LIZ.c;
        int i = (adapterPosition - itemCount) + anchorV4VM.g1 + 1;
        C326810Ckm.LIZ.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
        if (anchorV4TrackerImplLIZIZ != null) {
            Pair[] pairArr = new Pair[7];
            pairArr[0] = TuplesKt.to("product_id", str2);
            pairArr[1] = TuplesKt.to("commodity_type", str);
            pairArr[2] = TuplesKt.to("enter_method", enterMethod);
            pairArr[3] = TuplesKt.to("ecom_type", ecomType);
            C324970Cho c324970Cho = C324970Cho.LIZ;
            Integer numLJIIJJI = ((C332620Cu9) this.LIZ.getItem()).LJIIJJI();
            c324970Cho.getClass();
            if (C324970Cho.LIZIZ(numLJIIJJI)) {
                str4 = ProfileManager.VERSION;
            } else {
                str4 = "0";
            }
            pairArr[4] = TuplesKt.to("with_more", str4);
            pairArr[5] = TuplesKt.to("outflow_order", Integer.valueOf(i));
            pairArr[6] = TuplesKt.to("close_type", str3);
            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.mapOf(pairArr);
            anchorV4TrackerImplLIZIZ.LIZ("close_ecom_dislike", true, "", false, null);
        }
    }

    @Override // X.InterfaceC324990Chq
    public final void LJ(String confirmContent, String ecomType, String enterMethod, boolean z, String clickArea, C332620Cu9 item) {
        int itemCount;
        String productId;
        String str;
        String recommendInfo;
        Intrinsics.checkNotNullParameter(confirmContent, "confirmContent");
        Intrinsics.checkNotNullParameter(ecomType, "ecomType");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        Intrinsics.checkNotNullParameter(item, "item");
        int adapterPosition = this.LIZ.getAdapterPosition();
        RecyclerView.Adapter adapter = this.LIZ.b.getAdapter();
        if (adapter != null) {
            itemCount = adapter.getItemCount();
        } else {
            itemCount = 0;
        }
        AnchorV4VM anchorV4VM = this.LIZ.c;
        int i = (adapterPosition - itemCount) + anchorV4VM.g1 + 1;
        C326810Ckm.LIZ.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
        if (anchorV4TrackerImplLIZIZ != null) {
            Pair[] pairArr = new Pair[11];
            pairArr[0] = TuplesKt.to("confirm_content", confirmContent);
            pairArr[1] = TuplesKt.to("ecom_type", ecomType);
            pairArr[2] = TuplesKt.to("enter_method", enterMethod);
            ItemCardProductStruct itemCardProductStructLJFF = item.LJFF();
            String commodityType = null;
            if (itemCardProductStructLJFF != null) {
                productId = itemCardProductStructLJFF.getProductId();
            } else {
                productId = null;
            }
            pairArr[3] = TuplesKt.to("product_id", productId);
            ItemCardProductStruct itemCardProductStructLJFF2 = item.LJFF();
            if (itemCardProductStructLJFF2 != null) {
                commodityType = itemCardProductStructLJFF2.getCommodityType();
            }
            pairArr[4] = TuplesKt.to("commodity_type", commodityType);
            if (z) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            pairArr[5] = TuplesKt.to("with_more", str);
            pairArr[6] = TuplesKt.to("click_area", clickArea);
            pairArr[7] = TuplesKt.to("page_name", "product_detail");
            String requestId = item.getRequestId();
            String str2 = "";
            if (requestId == null) {
                requestId = "";
            }
            pairArr[8] = TuplesKt.to("request_id", requestId);
            ItemCardProductStruct itemCardProductStructLJFF3 = item.LJFF();
            if (itemCardProductStructLJFF3 != null && (recommendInfo = itemCardProductStructLJFF3.getRecommendInfo()) != null) {
                str2 = recommendInfo;
            }
            pairArr[9] = TuplesKt.to("recommend_info", str2);
            pairArr[10] = TuplesKt.to("outflow_order", Integer.valueOf(i));
            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.mapOf(pairArr);
            anchorV4TrackerImplLIZIZ.LIZ("click_ecom_dislike", true, "", false, null);
        }
    }
}
