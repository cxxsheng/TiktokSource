package com.bytedance.android.ec.model.promotion;

import X.C0OJO;
import X.C0OJP;
import X.C0ON6;
import X.C0ONV;
import X.C0OOL;
import X.C0OOQ;
import X.C0OP6;
import X.C0OQ5;
import X.C622520ONb;
import X.C622580ONh;
import X.C622600ONj;
import X.C622630ONm;
import X.C622860OOj;
import X.C622930OOq;
import X.C623060OPd;
import X.C623160OPn;
import X.C623180OPp;
import X.C623220OPt;
import android.text.TextUtils;
import com.bytedance.android.ec.model.response.BizExtendParam;
import com.bytedance.android.ec.model.response.ECBlockTagsDTO;
import com.bytedance.android.ec.model.response.ECCarouselData;
import com.bytedance.android.ec.model.response.ECHotAtmosphere;
import com.bytedance.android.ec.model.response.ECPromotionCartStepperInfo;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.ec.model.response.Product;
import com.bytedance.android.ec.model.response.PromotionBargainPrice;
import com.bytedance.android.ec.model.response.TrackEventType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public final class ECUIPromotionV2 extends C0OP6 implements Serializable {
    public long auctionV2EndTime;
    public PromotionBargainPrice bargainPrice;
    public C0OQ5 benefits;
    public BizExtendParam bizExtendParam;
    public C0OOQ blank;
    public final long currentTime;
    public C622630ONm extend;
    public C0ONV image;
    public C623060OPd price;
    public Product product;
    public C0OOL purchase;
    public C622930OOq title;
    public C0ON6 track;

    @Override // X.C0OP6
    public boolean isAuctionV2() {
        return false;
    }

    public final long getAuctionV2EndTime() {
        return this.auctionV2EndTime;
    }

    public final PromotionBargainPrice getBargainPrice() {
        return this.bargainPrice;
    }

    public final C0OQ5 getBenefits() {
        return this.benefits;
    }

    public final BizExtendParam getBizExtendParam() {
        return this.bizExtendParam;
    }

    public final C0OOQ getBlank() {
        return this.blank;
    }

    public final long getCurrentTime() {
        return this.currentTime;
    }

    public final C622630ONm getExtend() {
        return this.extend;
    }

    public final C0ONV getImage() {
        return this.image;
    }

    public final C623060OPd getPrice() {
        return this.price;
    }

    public final Product getProduct() {
        return this.product;
    }

    public final C0OOL getPurchase() {
        return this.purchase;
    }

    public final C622930OOq getTitle() {
        return this.title;
    }

    public final C0ON6 getTrack() {
        return this.track;
    }

    @Override // X.C0OP6
    public boolean canShowAddCart() {
        C0OOL c0ool = this.purchase;
        if (c0ool != null && c0ool.LIZ() != null) {
            return true;
        }
        return false;
    }

    @Override // X.C0OP6
    public String getCover() {
        String strLIZLLL;
        C0ONV c0onv = this.image;
        if (c0onv == null || (strLIZLLL = c0onv.LIZLLL()) == null) {
            return "";
        }
        return strLIZLLL;
    }

    @Override // X.C0OP6
    public ECPromotionCartStepperInfo getStepperInfo() {
        C0OOL c0ool = this.purchase;
        if (c0ool != null) {
            return c0ool.LIZJ();
        }
        return null;
    }

    @Override // X.C0OP6
    /* renamed from: getTitle, reason: collision with other method in class */
    public String mo264getTitle() {
        C622930OOq c622930OOq = this.title;
        if (c622930OOq != null) {
            return c622930OOq.LIZJ();
        }
        return null;
    }

    @Override // X.C0OP6
    public boolean isAuction() {
        Product product = this.product;
        if (product == null || !product.isAuction()) {
            return false;
        }
        return true;
    }

    @Override // X.C0OP6
    public Integer getCampainExtraType() {
        String str;
        Map<String, String> eventParams = getEventParams();
        if (eventParams != null && (str = eventParams.get("campaign_extra_type")) != null) {
            return Integer.valueOf(Integer.parseInt(str));
        }
        return null;
    }

    @Override // X.C0OP6
    public int getEcomGoodsStatus() {
        String str;
        Map<String, String> eventParams = getEventParams();
        if (eventParams != null && (str = eventParams.get("ecom_goods_status")) != null) {
            return Integer.parseInt(str);
        }
        return 0;
    }

    @Override // X.C0OP6
    /* renamed from: getPrice, reason: collision with other method in class */
    public String mo263getPrice() {
        Long lValueOf;
        C623160OPn c623160OPnLIZJ;
        C623220OPt c623220OPtLIZIZ;
        C623060OPd c623060OPd = this.price;
        if (c623060OPd != null && (c623160OPnLIZJ = c623060OPd.LIZJ()) != null && (c623220OPtLIZIZ = c623160OPnLIZJ.LIZIZ()) != null) {
            lValueOf = Long.valueOf(c623220OPtLIZIZ.LIZIZ());
        } else {
            lValueOf = null;
        }
        return String.valueOf(lValueOf);
    }

    public final String getUniqueNodeId() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getPromotionId());
        sb.append('_');
        sb.append(getIronIndex());
        return StringBuilderCache.release(sb);
    }

    @Override // X.C0OP6
    public boolean isCrossborderProduct() {
        String str;
        Map<String, String> eventParams = getEventParams();
        if (eventParams != null) {
            str = eventParams.get("is_crossborder_goods");
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, ProfileManager.VERSION);
    }

    @Override // X.C0OP6
    public boolean isFlash() {
        Map<String, String> eventParams = getEventParams();
        if (eventParams != null && eventParams.get("live_product_type") != null) {
            return true;
        }
        return false;
    }

    @Override // X.C0OP6
    public boolean isLottery() {
        TrackEventType trackEventTypeLIZIZ;
        C0ON6 c0on6 = this.track;
        if (c0on6 != null) {
            trackEventTypeLIZIZ = c0on6.LIZIZ();
        } else {
            trackEventTypeLIZIZ = null;
        }
        if (trackEventTypeLIZIZ == TrackEventType.UnRecProduct) {
            return true;
        }
        return false;
    }

    @Override // X.C0OP6
    public boolean isPreSale() {
        String str;
        Map<String, String> eventParams = getEventParams();
        if (eventParams != null) {
            str = eventParams.get("upfront_presell");
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, ProfileManager.VERSION);
    }

    @Override // X.C0OP6
    public String getLabelNameLive() {
        String str;
        List<C623180OPp> listLIZ;
        List<Map<String, String>> eventParams;
        Object obj;
        C622600ONj c622600ONjLIZ;
        List<ECCarouselData> listLIZIZ;
        String str2;
        List<C622520ONb> listLJFF;
        String liveLabelNameFromEventParams;
        List<C0OJO> listEmptyList;
        List<C0OJO> listEmptyList2;
        List<ECRitTag> list;
        List<ECRitTag> list2;
        List<ECRitTag> list3;
        HashSet hashSet = new HashSet();
        Map<String, List<ECRitTag>> ritTag = getRitTag();
        if (ritTag != null && (list3 = ritTag.get("live_room_good_list_user_right")) != null) {
            for (ECRitTag eCRitTag : list3) {
                if (!TextUtils.isEmpty(eCRitTag.getLabelName())) {
                    addTagToSet(hashSet, eCRitTag.getLabelName());
                }
            }
        }
        Map<String, List<ECRitTag>> ritTag2 = getRitTag();
        if (ritTag2 != null && (list2 = ritTag2.get("live_room_good_list_stimulate")) != null) {
            for (ECRitTag eCRitTag2 : list2) {
                if (!TextUtils.isEmpty(eCRitTag2.getLabelName())) {
                    addTagToSet(hashSet, eCRitTag2.getLabelName());
                }
            }
        }
        Map<String, List<ECRitTag>> ritTag3 = getRitTag();
        if (ritTag3 != null && (list = ritTag3.get("live_room_product_title_before")) != null) {
            for (ECRitTag eCRitTag3 : list) {
                if (!TextUtils.isEmpty(eCRitTag3.getLabelName())) {
                    addTagToSet(hashSet, eCRitTag3.getLabelName());
                }
            }
        }
        Map<String, C0OJP> blockTag = getBlockTag();
        if (blockTag != null) {
            ArrayList arrayList = new ArrayList();
            C0OJP c0ojp = blockTag.get("live_room_pop_biz_under");
            if (c0ojp == null || (listEmptyList = c0ojp.LIZ) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            arrayList.addAll(listEmptyList);
            C0OJP c0ojp2 = blockTag.get("live_room_product_title_before");
            if (c0ojp2 == null || (listEmptyList2 = c0ojp2.LIZ) == null) {
                listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
            }
            arrayList.addAll(listEmptyList2);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str3 = ((C0OJO) it.next()).LIZIZ;
                if (str3 != null && str3.length() > 0) {
                    addTagToSet(hashSet, str3);
                }
            }
        }
        if (getHasFlagShopTag()) {
            addTagToSet(hashSet, "flagship_shop");
        }
        List<String> promotionListHeaderLabelNames = getPromotionListHeaderLabelNames();
        if (promotionListHeaderLabelNames != null) {
            for (String str4 : promotionListHeaderLabelNames) {
                if (!TextUtils.isEmpty(str4)) {
                    addTagToSet(hashSet, str4);
                }
            }
        }
        if (!TextUtils.isEmpty(getLiveLabelNameFromEventParams()) && (liveLabelNameFromEventParams = getLiveLabelNameFromEventParams()) != null) {
            addTagToSet(hashSet, liveLabelNameFromEventParams);
        }
        C0ONV c0onv = this.image;
        if (c0onv != null && (listLJFF = c0onv.LJFF()) != null) {
            Iterator<T> it2 = listLJFF.iterator();
            while (it2.hasNext()) {
                String strLIZJ = ((C622520ONb) it2.next()).LIZJ();
                if (strLIZJ != null) {
                    hashSet.add(strLIZJ);
                }
            }
        }
        C0OQ5 c0oq5 = this.benefits;
        if (c0oq5 != null && (listLIZ = c0oq5.LIZ()) != null) {
            Iterator<T> it3 = listLIZ.iterator();
            while (it3.hasNext()) {
                List<C622860OOj> listLIZ2 = ((C623180OPp) it3.next()).LIZ();
                if (listLIZ2 != null) {
                    for (C622860OOj c622860OOj : listLIZ2) {
                        C622580ONh c622580ONhLJ = c622860OOj.LJ();
                        if (c622580ONhLJ != null && (c622600ONjLIZ = c622580ONhLJ.LIZ()) != null && (listLIZIZ = c622600ONjLIZ.LIZIZ()) != null) {
                            Iterator<T> it4 = listLIZIZ.iterator();
                            while (it4.hasNext()) {
                                Map<String, String> eventParam = ((ECCarouselData) it4.next()).getEventParam();
                                if (eventParam != null && (str2 = eventParam.get("label_name_live")) != null) {
                                    hashSet.add(str2);
                                }
                            }
                        }
                        ECBlockTagsDTO eCBlockTagsDTOLIZJ = c622860OOj.LIZJ();
                        if (eCBlockTagsDTOLIZJ != null && (eventParams = eCBlockTagsDTOLIZJ.getEventParams()) != null) {
                            Iterator<T> it5 = eventParams.iterator();
                            while (it5.hasNext()) {
                                Map map = (Map) it5.next();
                                if (map != null && (obj = map.get("label_name_live")) != null) {
                                    hashSet.add(obj);
                                }
                            }
                        }
                    }
                }
            }
        }
        Map<String, String> eventParams2 = getEventParams();
        if (eventParams2 != null && (str = eventParams2.get("label_name_live")) != null) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) StringsKt__StringsKt.removeSurrounding(str, (CharSequence) "[", (CharSequence) "]"), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listSplit$default) {
                if (((String) obj2).length() > 0) {
                    arrayList2.add(obj2);
                }
            }
            Iterator it6 = arrayList2.iterator();
            while (it6.hasNext()) {
                hashSet.add(it6.next());
            }
        }
        return tagSetToString(hashSet);
    }

    public final void setAuctionV2EndTime(long j) {
        this.auctionV2EndTime = j;
    }

    public final void setBargainPrice(PromotionBargainPrice promotionBargainPrice) {
        this.bargainPrice = promotionBargainPrice;
    }

    public final void setBenefits(C0OQ5 c0oq5) {
        this.benefits = c0oq5;
    }

    public final void setBizExtendParam(BizExtendParam bizExtendParam) {
        this.bizExtendParam = bizExtendParam;
    }

    public final void setBlank(C0OOQ c0ooq) {
        this.blank = c0ooq;
    }

    public final void setExtend(C622630ONm c622630ONm) {
        this.extend = c622630ONm;
    }

    public final void setImage(C0ONV c0onv) {
        this.image = c0onv;
    }

    public final void setPrice(C623060OPd c623060OPd) {
        this.price = c623060OPd;
    }

    public final void setProduct(Product product) {
        this.product = product;
    }

    public final void setPurchase(C0OOL c0ool) {
        this.purchase = c0ool;
    }

    public final void setTitle(C622930OOq c622930OOq) {
        this.title = c622930OOq;
    }

    public final void setTrack(C0ON6 c0on6) {
        this.track = c0on6;
    }

    public ECUIPromotionV2(long j) {
        this.currentTime = j;
    }

    @Override // X.C0OP6
    public void setTitle(String str) {
        C622930OOq c622930OOq = this.title;
        if (c622930OOq != null) {
            c622930OOq.LJ(str);
        }
    }

    @Override // X.C0OP6
    public void updateHotAtmosphere(ECHotAtmosphere eCHotAtmosphere) {
        C0ONV c0onv = this.image;
        if (c0onv != null) {
            c0onv.LJIIJ(eCHotAtmosphere);
        }
    }

    @Override // X.C0OP6
    public void setCover(String cover) {
        Intrinsics.checkNotNullParameter(cover, "cover");
        C0ONV c0onv = this.image;
        if (c0onv != null) {
            c0onv.LJIIIZ(cover);
        }
    }

    @Override // X.C0OP6
    public boolean containsIconTag(String tag) {
        List<C622520ONb> listLJFF;
        Intrinsics.checkNotNullParameter(tag, "tag");
        C0ONV c0onv = this.image;
        if (c0onv != null && (listLJFF = c0onv.LJFF()) != null && (!(listLJFF instanceof Collection) || !listLJFF.isEmpty())) {
            Iterator<T> it = listLJFF.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((C622520ONb) it.next()).LIZJ(), tag)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.C0OP6
    public void copyIconDataFromPromotion(C0OP6 promotion) {
        ECUIPromotionV2 eCUIPromotionV2;
        C0ONV c0onv;
        List<C622520ONb> listLJFF;
        C0ONV c0onv2;
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        if (isRelatedInfo() && (promotion instanceof ECUIPromotionV2) && (eCUIPromotionV2 = (ECUIPromotionV2) promotion) != null && (c0onv = eCUIPromotionV2.image) != null && (listLJFF = c0onv.LJFF()) != null && (c0onv2 = this.image) != null) {
            c0onv2.LJIIJJI(listLJFF);
        }
    }
}
