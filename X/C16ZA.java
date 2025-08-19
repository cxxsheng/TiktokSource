package X;

import com.facebook.common.util.UriUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.poi.PoiCreateInstanceImpl;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.16ZA, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16ZA {
    public static UrlModel LIZ(AnchorTransData anchorTransData) {
        Object next;
        UrlModel urlModelLIZ;
        if (anchorTransData.getBusinessType() == AnchorBusinessType.POI_TRADE_GOODS_ANCHOR.getTYPE()) {
            UrlModel anchorIcon = anchorTransData.getAnchorIcon();
            if (anchorIcon == null) {
                return LIZIZ(Integer.valueOf(anchorTransData.getBusinessType()));
            }
            return anchorIcon;
        }
        if (anchorTransData.getBusinessType() == AnchorBusinessType.EC_MARK_ANCHOR.getTYPE()) {
            UrlModel anchorIcon2 = anchorTransData.getAnchorIcon();
            if (anchorIcon2 != null) {
                return anchorIcon2;
            }
            return LIZIZ(Integer.valueOf(anchorTransData.getBusinessType()));
        }
        Iterator<T> it = C20846016b1.LIZIZ.getAnchorList().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((AnchorPublishStruct) next).getType() == anchorTransData.getBusinessType()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        AnchorPublishStruct anchorPublishStruct = (AnchorPublishStruct) next;
        if (anchorPublishStruct != null && (urlModelLIZ = anchorPublishStruct.LIZ()) != null) {
            return urlModelLIZ;
        }
        UrlModel anchorIcon3 = anchorTransData.getAnchorIcon();
        if (anchorIcon3 != null) {
            return anchorIcon3;
        }
        return LIZIZ(Integer.valueOf(anchorTransData.getBusinessType()));
    }

    public static UrlModel LIZIZ(Integer num) {
        int type;
        int iIntValue;
        UrlModel urlModel = new UrlModel();
        ArrayList arrayList = new ArrayList();
        int type2 = AnchorBusinessType.ARTICLE.getTYPE();
        if (num != null && num.intValue() == type2) {
            iIntValue = R.drawable.__res_0x7f0825f3;
        } else {
            int type3 = AnchorBusinessType.POI.getTYPE();
            if (num != null && num.intValue() == type3) {
                iIntValue = R.drawable.__res_0x7f082607;
            } else {
                int type4 = AnchorBusinessType.SHOP.getTYPE();
                if (num != null && num.intValue() == type4) {
                    iIntValue = R.drawable.__res_0x7f08260a;
                } else {
                    int type5 = AnchorBusinessType.MICRO_APP.getTYPE();
                    if (num != null && num.intValue() == type5) {
                        iIntValue = R.drawable.__res_0x7f0825fd;
                    } else {
                        int type6 = AnchorBusinessType.MICRO_GAME.getTYPE();
                        if (num != null && num.intValue() == type6) {
                            iIntValue = R.drawable.icon_micro_game_comment;
                        } else {
                            int type7 = AnchorBusinessType.DOUYIN_INTEREST.getTYPE();
                            if (num != null && num.intValue() == type7) {
                                iIntValue = R.drawable.__res_0x7f082781;
                            } else {
                                int type8 = AnchorBusinessType.GAME.getTYPE();
                                if (num != null && num.intValue() == type8) {
                                    iIntValue = R.drawable.__res_0x7f0825f8;
                                } else {
                                    int type9 = AnchorBusinessType.MEDIUM.getTYPE();
                                    if (num != null && num.intValue() == type9) {
                                        iIntValue = R.drawable.__res_0x7f0825fc;
                                    } else {
                                        int type10 = AnchorBusinessType.SEEDING.getTYPE();
                                        if (num != null && num.intValue() == type10) {
                                            iIntValue = R.drawable.__res_0x7f082609;
                                        } else {
                                            int type11 = AnchorBusinessType.COUPON.getTYPE();
                                            if (num != null && num.intValue() == type11) {
                                                iIntValue = R.drawable.__res_0x7f0825f5;
                                            } else {
                                                int type12 = AnchorBusinessType.BRAND_WIKI.getTYPE();
                                                if (num != null && num.intValue() == type12) {
                                                    iIntValue = R.drawable.__res_0x7f0825f4;
                                                } else {
                                                    int type13 = AnchorBusinessType.IDOL.getTYPE();
                                                    if (num != null && num.intValue() == type13) {
                                                        iIntValue = R.drawable.__res_0x7f0825f9;
                                                    } else {
                                                        int type14 = AnchorBusinessType.LIVE_RESERVATION.getTYPE();
                                                        if (num != null && num.intValue() == type14) {
                                                            iIntValue = R.drawable.__res_0x7f08438d;
                                                        } else {
                                                            int type15 = AnchorBusinessType.POI_TRADE_GOODS_ANCHOR.getTYPE();
                                                            if (num != null && num.intValue() == type15) {
                                                                PoiCreateInstanceImpl.LJJJJIZL().LJJJJI();
                                                                iIntValue = R.drawable.__res_0x7f0833e9;
                                                            } else {
                                                                int type16 = AnchorBusinessType.MUSIC_PLAYLIST.getTYPE();
                                                                if (num != null && num.intValue() == type16) {
                                                                    iIntValue = R.drawable.__res_0x7f0825fe;
                                                                } else {
                                                                    int type17 = AnchorBusinessType.LUNA_MUSIC.getTYPE();
                                                                    if (num != null && num.intValue() == type17) {
                                                                        iIntValue = R.drawable.__res_0x7f0825fb;
                                                                    } else {
                                                                        int type18 = AnchorBusinessType.STICKER.getTYPE();
                                                                        if (num != null && num.intValue() == type18) {
                                                                            iIntValue = R.drawable.__res_0x7f08260b;
                                                                        } else {
                                                                            int type19 = AnchorBusinessType.MV.getTYPE();
                                                                            if (num != null && num.intValue() == type19) {
                                                                                iIntValue = R.drawable.__res_0x7f08260c;
                                                                            } else {
                                                                                int type20 = AnchorBusinessType.DUET.getTYPE();
                                                                                if (num != null && num.intValue() == type20) {
                                                                                    iIntValue = R.drawable.__res_0x7f0825f6;
                                                                                } else {
                                                                                    int type21 = AnchorBusinessType.KESONG_SHOOT_POSITION_ANCHOR.getTYPE();
                                                                                    if (num != null && num.intValue() == type21) {
                                                                                        iIntValue = R.drawable.__res_0x7f0828bd;
                                                                                    } else {
                                                                                        ICommerceService iCommerceServiceCreateICommerceServicebyMonsterPlugin = CommerceService.createICommerceServicebyMonsterPlugin(false);
                                                                                        if (num != null) {
                                                                                            type = num.intValue();
                                                                                        } else {
                                                                                            type = AnchorBusinessType.NO_TYPE.getTYPE();
                                                                                        }
                                                                                        Integer numValueOf = Integer.valueOf(iCommerceServiceCreateICommerceServicebyMonsterPlugin.getTagAnchorDefaultDrawable(type));
                                                                                        if (numValueOf.intValue() > 0) {
                                                                                            iIntValue = numValueOf.intValue();
                                                                                        } else {
                                                                                            iIntValue = R.drawable.__res_0x7f08324f;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        arrayList.add(UriUtil.getUriForResourceId(iIntValue).toString());
        urlModel.setUrlList(arrayList);
        urlModel.setWidth(Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W));
        urlModel.setHeight(Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W));
        return urlModel;
    }
}
