package X;

import com.bytedance.android.ec.common.api.jump.model.AbsBaseParams;
import com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt;
import com.bytedance.android.ec.model.PromotionBenefitLabel;
import com.bytedance.android.ec.model.RightTagEventParam;
import com.bytedance.android.ec.model.RitTagTrack;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.promotion.ECUIPromotionV2;
import com.bytedance.android.ec.model.response.ECCurrentPromotion;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0OP1, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OP1 {
    public static final /* synthetic */ int LIZ = 0;

    public static Pair LIZ(C0OP6 promotion) {
        Map<String, String> eventParams;
        String str;
        String strRemoveSurrounding;
        List listSplit$default;
        RitTagTrack ritTagTrack;
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        if (!EComABUtils.isRitTagBuryingOptEnable()) {
            return new Pair(new ArrayList(), new ArrayList());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Map<String, List<ECRitTag>> ritTag = promotion.getRitTag();
        if (ritTag != null) {
            for (Map.Entry<String, List<ECRitTag>> entry : ritTag.entrySet()) {
                entry.getKey();
                Iterator<ECRitTag> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    RitTagTrack tagTrack = it.next().getTagTrack();
                    if (tagTrack != null) {
                        LIZIZ(tagTrack, arrayList, arrayList2);
                    }
                }
            }
        }
        List<PromotionBenefitLabel> benefitLabels = promotion.getBenefitLabels();
        if (benefitLabels != null) {
            Iterator<PromotionBenefitLabel> it2 = benefitLabels.iterator();
            while (it2.hasNext()) {
                RitTagTrack tagTrack2 = it2.next().getTagTrack();
                if (tagTrack2 != null) {
                    LIZIZ(tagTrack2, arrayList, arrayList2);
                }
            }
        }
        RitTagTrack upIconTagTrack = promotion.getUpIconTagTrack();
        if (upIconTagTrack != null) {
            LIZIZ(upIconTagTrack, arrayList, arrayList2);
        }
        ECCurrentPromotion.PopBackground background = promotion.getBackground();
        if (background != null && (ritTagTrack = background.tagTrack) != null) {
            LIZIZ(ritTagTrack, arrayList, arrayList2);
        }
        if (promotion instanceof ECUIPromotion) {
            Map<String, C0OJP> blockTag = promotion.getBlockTag();
            if (blockTag != null) {
                Iterator<Map.Entry<String, C0OJP>> it3 = blockTag.entrySet().iterator();
                while (it3.hasNext()) {
                    Iterator<T> it4 = it3.next().getValue().LIZ.iterator();
                    while (it4.hasNext()) {
                        String str2 = ((C0OJO) it4.next()).LIZJ;
                        if (str2 != null) {
                            arrayList.add(str2);
                        }
                    }
                }
            }
        } else if ((promotion instanceof ECUIPromotionV2) && (eventParams = promotion.getEventParams()) != null && (str = eventParams.get("tag_code_list")) != null && (strRemoveSurrounding = StringsKt__StringsKt.removeSurrounding(str, (CharSequence) "[", (CharSequence) "]")) != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strRemoveSurrounding, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : listSplit$default) {
                if (((String) obj).length() > 0) {
                    arrayList3.add(obj);
                }
            }
            Iterator it5 = arrayList3.iterator();
            while (it5.hasNext()) {
                arrayList.add(it5.next());
            }
        }
        return new Pair(arrayList, arrayList2);
    }

    public static void LIZIZ(RitTagTrack ritTagTrack, ArrayList arrayList, ArrayList arrayList2) {
        String tagCode;
        String productTagText;
        if (ritTagTrack.getVisibile() && (tagCode = ritTagTrack.getTagCode()) != null) {
            arrayList.add(tagCode);
            RightTagEventParam eventParam = ritTagTrack.getEventParam();
            if (eventParam == null || (productTagText = eventParam.getProductTagText()) == null) {
                productTagText = "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(tagCode);
            sb.append(':');
            sb.append(productTagText);
            arrayList2.add(StringBuilderCache.release(sb));
        }
    }

    public static void LIZJ(final C0OP6 promotion, final AbsBaseParams promotionParams, final String tagShowPagePosition, final String str, final String str2) {
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        Intrinsics.checkNotNullParameter(tagShowPagePosition, "tagShowPagePosition");
        if (!EComABUtils.isRitTagBuryingOptEnable()) {
            return;
        }
        AsyncTaskKt.asyncEventWithoutLibra("reportPromotionProductTagShow", new Runnable() { // from class: X.0OP0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RitTagTrack ritTagTrack;
                C0OP6 c0op6 = promotion;
                AbsBaseParams absBaseParams = promotionParams;
                String str3 = tagShowPagePosition;
                String str4 = str;
                String str5 = str2;
                Map<String, List<ECRitTag>> ritTag = c0op6.getRitTag();
                if (ritTag != null) {
                    for (Map.Entry<String, List<ECRitTag>> entry : ritTag.entrySet()) {
                        entry.getKey();
                        Iterator<ECRitTag> it = entry.getValue().iterator();
                        while (it.hasNext()) {
                            RitTagTrack tagTrack = it.next().getTagTrack();
                            if (tagTrack != null && tagTrack.getVisibile()) {
                                C0OP1.LIZLLL(absBaseParams, tagTrack, c0op6, str3, str4, str5);
                            }
                        }
                    }
                }
                List<PromotionBenefitLabel> benefitLabels = c0op6.getBenefitLabels();
                if (benefitLabels != null) {
                    Iterator<PromotionBenefitLabel> it2 = benefitLabels.iterator();
                    while (it2.hasNext()) {
                        RitTagTrack tagTrack2 = it2.next().getTagTrack();
                        if (tagTrack2 != null && tagTrack2.getVisibile()) {
                            C0OP1.LIZLLL(absBaseParams, tagTrack2, c0op6, str3, str4, str5);
                        }
                    }
                }
                RitTagTrack upIconTagTrack = c0op6.getUpIconTagTrack();
                if (upIconTagTrack != null && upIconTagTrack.getVisibile()) {
                    C0OP1.LIZLLL(absBaseParams, upIconTagTrack, c0op6, str3, str4, str5);
                }
                ECCurrentPromotion.PopBackground background = c0op6.getBackground();
                if (background != null && (ritTagTrack = background.tagTrack) != null && ritTagTrack.getVisibile()) {
                    C0OP1.LIZLLL(absBaseParams, ritTagTrack, c0op6, str3, str4, str5);
                }
            }
        });
    }

    public static void LIZLLL(final AbsBaseParams promotionParams, final RitTagTrack tagTrack, final C0OP6 c0op6, final String tagShowPagePosition, final String str, final String str2) {
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        Intrinsics.checkNotNullParameter(tagShowPagePosition, "tagShowPagePosition");
        Intrinsics.checkNotNullParameter(tagTrack, "tagTrack");
        if (!EComABUtils.isRitTagBuryingOptEnable()) {
            return;
        }
        AsyncTaskKt.asyncEventWithoutLibra("sendProductTagShowEvent", new Runnable() { // from class: X.0OP4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String productTag;
                String productId;
                String productTagText;
                C622230OLy c622230OLy = new C622230OLy("product_tag_show", promotionParams);
                String str3 = tagShowPagePosition;
                RitTagTrack ritTagTrack = tagTrack;
                C0OP6 c0op62 = c0op6;
                c622230OLy.LIZJ("tag_show_scene", "live");
                c622230OLy.LIZJ("tag_show_page_position", str3);
                RightTagEventParam eventParam = ritTagTrack.getEventParam();
                String str4 = "";
                if (eventParam == null || (productTag = eventParam.getProductTag()) == null) {
                    productTag = "";
                }
                c622230OLy.LIZJ("product_tag", productTag);
                if (c0op62 == null || (productId = c0op62.getProductId()) == null) {
                    productId = "";
                }
                c622230OLy.LIZJ("product_id", productId);
                RightTagEventParam eventParam2 = ritTagTrack.getEventParam();
                if (eventParam2 != null && (productTagText = eventParam2.getProductTagText()) != null) {
                    str4 = productTagText;
                }
                c622230OLy.LIZJ("product_tag_text", str4);
                c622230OLy.LJIIIIZZ(str, str2);
            }
        });
    }
}
