package X;

import com.bytedance.android.ec.hybrid.list.ECHybridListItemType;
import com.bytedance.android.ec.hybrid.list.ECHybridListItemTypeKt;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListItemDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListSectionDTO;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NNf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C597080NNf {
    public static final String LIZ(int i, Object obj) {
        String jSONString = null;
        if (obj == null) {
            return null;
        }
        try {
            JsonObject jsonObject = (JsonObject) new Gson().fromJson(obj.toString(), JsonObject.class);
            if (jsonObject != null) {
                jsonObject.addProperty("layout_type", Integer.valueOf(i));
            } else {
                jsonObject = null;
            }
            jSONString = ECHybridGsonUtilKt.toJSONString(jsonObject);
            return jSONString;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hyb4.sho43", "ulylay", "java/lang/Exception", ProfileManager.VERSION);
            return jSONString;
        }
    }

    public static final void LIZIZ(ECHybridListSectionDTO eCHybridListSectionDTO, int i) {
        ArrayList<ECHybridListItemDTO> items;
        String itemData;
        Intrinsics.checkNotNullParameter(eCHybridListSectionDTO, "<this>");
        ArrayList<ECHybridListItemDTO> items2 = eCHybridListSectionDTO.getItems();
        if (items2 != null && !items2.isEmpty() && !Intrinsics.areEqual(eCHybridListSectionDTO.getSectionId(), "__PRODUCTS_SECTION__") && (items = eCHybridListSectionDTO.getItems()) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<ECHybridListItemDTO> it = items.iterator();
            while (it.hasNext()) {
                ECHybridListItemDTO next = it.next();
                if (ECHybridListItemTypeKt.isShopLynxCardType(next.getItemType())) {
                    arrayList.add(next);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ECHybridListItemDTO eCHybridListItemDTO = (ECHybridListItemDTO) it2.next();
                try {
                    JsonObject jsonObject = (JsonObject) new Gson().fromJson(String.valueOf(eCHybridListItemDTO.getItemData()), JsonObject.class);
                    if (jsonObject != null) {
                        jsonObject.addProperty("layout_type", Integer.valueOf(i));
                    } else {
                        jsonObject = null;
                    }
                    itemData = ECHybridGsonUtilKt.toJSONString(jsonObject);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hyb4.sho43", "ulylay", "java/lang/Exception", ProfileManager.VERSION);
                    itemData = eCHybridListItemDTO.getItemData();
                }
                eCHybridListItemDTO.setItemData(itemData);
            }
        }
    }

    public static final void LIZJ(ECHybridListSectionDTO eCHybridListSectionDTO, int i) {
        ArrayList<ECHybridListItemDTO> items;
        Intrinsics.checkNotNullParameter(eCHybridListSectionDTO, "<this>");
        if (Intrinsics.areEqual(eCHybridListSectionDTO.getSectionId(), "__PRODUCTS_SECTION__")) {
            ArrayList<ECHybridListItemDTO> items2 = eCHybridListSectionDTO.getItems();
            if (items2 != null) {
                Iterator<ECHybridListItemDTO> it = items2.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    ECHybridListItemDTO next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    ECHybridListItemDTO eCHybridListItemDTO = next;
                    eCHybridListItemDTO.setSpanSize(Integer.valueOf(2 - i));
                    if (ECHybridListItemTypeKt.isShopLynxCardType(eCHybridListItemDTO.getItemType())) {
                        eCHybridListItemDTO.setItemData(LIZ(i, eCHybridListItemDTO.getItemData()));
                    } else {
                        Integer itemType = eCHybridListItemDTO.getItemType();
                        ECHybridListItemType eCHybridListItemType = ECHybridListItemType.SHOP_MEMBER_CARD;
                        int type = eCHybridListItemType.getType();
                        if (itemType == null || itemType.intValue() != type) {
                            Integer itemType2 = eCHybridListItemDTO.getItemType();
                            int type2 = ECHybridListItemType.SHOP_MEMBER_CARD_SINGLE.getType();
                            if (itemType2 == null || itemType2.intValue() != type2) {
                                Integer itemType3 = eCHybridListItemDTO.getItemType();
                                ECHybridListItemType eCHybridListItemType2 = ECHybridListItemType.SHOP_SLICE_PRODUCT_CARD;
                                int type3 = eCHybridListItemType2.getType();
                                if (itemType3 != null && itemType3.intValue() == type3) {
                                    if (i == LayoutTypes.RECYCLER_VIEW_ITEM_SINGLE.getType()) {
                                        eCHybridListItemDTO.setItemType(Integer.valueOf(ECHybridListItemType.SHOP_SLICE_PRODUCT_CARD_SINGLE.getType()));
                                    } else {
                                        eCHybridListItemDTO.setItemType(Integer.valueOf(eCHybridListItemType2.getType()));
                                    }
                                } else {
                                    Integer itemType4 = eCHybridListItemDTO.getItemType();
                                    ECHybridListItemType eCHybridListItemType3 = ECHybridListItemType.SHOP_SLICE_PRODUCT_CARD_NEW;
                                    int type4 = eCHybridListItemType3.getType();
                                    if (itemType4 == null || itemType4.intValue() != type4) {
                                        Integer itemType5 = eCHybridListItemDTO.getItemType();
                                        int type5 = ECHybridListItemType.SHOP_SLICE_PRODUCT_CARD_SINGLE_NEW.getType();
                                        if (itemType5 == null || itemType5.intValue() != type5) {
                                            eCHybridListItemDTO.setOriginItemType(eCHybridListItemDTO.getItemType());
                                            if (i == LayoutTypes.RECYCLER_VIEW_ITEM_SINGLE.getType()) {
                                                eCHybridListItemDTO.setItemType(Integer.valueOf(ECHybridListItemType.SHOP_PRODUCT_LIST_PRODUCT_CARD_SINGLE.getType()));
                                            } else {
                                                eCHybridListItemDTO.setItemType(Integer.valueOf(ECHybridListItemType.SHOP_PRODUCT_LIST_PRODUCT_CARD.getType()));
                                            }
                                        }
                                    }
                                    if (i == LayoutTypes.RECYCLER_VIEW_ITEM_SINGLE.getType()) {
                                        eCHybridListItemDTO.setItemType(Integer.valueOf(ECHybridListItemType.SHOP_SLICE_PRODUCT_CARD_SINGLE_NEW.getType()));
                                    } else {
                                        eCHybridListItemDTO.setItemType(Integer.valueOf(eCHybridListItemType3.getType()));
                                    }
                                }
                            }
                        }
                        if (i == LayoutTypes.RECYCLER_VIEW_ITEM_SINGLE.getType()) {
                            eCHybridListItemDTO.setItemType(Integer.valueOf(ECHybridListItemType.SHOP_MEMBER_CARD_SINGLE.getType()));
                        } else {
                            eCHybridListItemDTO.setItemType(Integer.valueOf(eCHybridListItemType.getType()));
                        }
                    }
                }
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(eCHybridListSectionDTO.getSectionId(), "__GUESS_LIKE_PRODUCTS_CUR_STORE_SECTION__")) {
            ArrayList<ECHybridListItemDTO> items3 = eCHybridListSectionDTO.getItems();
            if (items3 != null) {
                Iterator<ECHybridListItemDTO> it2 = items3.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    ECHybridListItemDTO next2 = it2.next();
                    Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                    ECHybridListItemDTO eCHybridListItemDTO2 = next2;
                    eCHybridListItemDTO2.setSpanSize(Integer.valueOf(2 - i));
                    if (ECHybridListItemTypeKt.isShopLynxCardType(eCHybridListItemDTO2.getItemType())) {
                        eCHybridListItemDTO2.setItemData(LIZ(i, eCHybridListItemDTO2.getItemData()));
                    } else {
                        Integer itemType6 = eCHybridListItemDTO2.getItemType();
                        ECHybridListItemType eCHybridListItemType4 = ECHybridListItemType.SHOP_MEMBER_CARD;
                        int type6 = eCHybridListItemType4.getType();
                        if (itemType6 == null || itemType6.intValue() != type6) {
                            Integer itemType7 = eCHybridListItemDTO2.getItemType();
                            int type7 = ECHybridListItemType.SHOP_MEMBER_CARD_SINGLE.getType();
                            if (itemType7 == null || itemType7.intValue() != type7) {
                                Integer itemType8 = eCHybridListItemDTO2.getItemType();
                                ECHybridListItemType eCHybridListItemType5 = ECHybridListItemType.SHOP_SLICE_PRODUCT_CARD;
                                int type8 = eCHybridListItemType5.getType();
                                if (itemType8 != null && itemType8.intValue() == type8) {
                                    if (i == LayoutTypes.RECYCLER_VIEW_ITEM_SINGLE.getType()) {
                                        eCHybridListItemDTO2.setItemType(Integer.valueOf(ECHybridListItemType.SHOP_SLICE_PRODUCT_CARD_SINGLE.getType()));
                                    } else {
                                        eCHybridListItemDTO2.setItemType(Integer.valueOf(eCHybridListItemType5.getType()));
                                    }
                                } else {
                                    Integer itemType9 = eCHybridListItemDTO2.getItemType();
                                    ECHybridListItemType eCHybridListItemType6 = ECHybridListItemType.SHOP_SLICE_PRODUCT_CARD_NEW;
                                    int type9 = eCHybridListItemType6.getType();
                                    if (itemType9 == null || itemType9.intValue() != type9) {
                                        Integer itemType10 = eCHybridListItemDTO2.getItemType();
                                        int type10 = ECHybridListItemType.SHOP_SLICE_PRODUCT_CARD_SINGLE_NEW.getType();
                                        if (itemType10 == null || itemType10.intValue() != type10) {
                                            eCHybridListItemDTO2.setOriginItemType(eCHybridListItemDTO2.getItemType());
                                            if (i == LayoutTypes.RECYCLER_VIEW_ITEM_SINGLE.getType()) {
                                                eCHybridListItemDTO2.setItemType(Integer.valueOf(ECHybridListItemType.SHOP_PRODUCT_LIST_PRODUCT_CARD_CUR_STORE_GUESS_LIKE_SINGLE.getType()));
                                            } else {
                                                eCHybridListItemDTO2.setItemType(Integer.valueOf(ECHybridListItemType.SHOP_PRODUCT_LIST_PRODUCT_CARD_CUR_STORE_GUESS_LIKE.getType()));
                                            }
                                        }
                                    }
                                    if (i == LayoutTypes.RECYCLER_VIEW_ITEM_SINGLE.getType()) {
                                        eCHybridListItemDTO2.setItemType(Integer.valueOf(ECHybridListItemType.SHOP_SLICE_PRODUCT_CARD_SINGLE_NEW.getType()));
                                    } else {
                                        eCHybridListItemDTO2.setItemType(Integer.valueOf(eCHybridListItemType6.getType()));
                                    }
                                }
                            }
                        }
                        if (i == LayoutTypes.RECYCLER_VIEW_ITEM_SINGLE.getType()) {
                            eCHybridListItemDTO2.setItemType(Integer.valueOf(ECHybridListItemType.SHOP_MEMBER_CARD_SINGLE.getType()));
                        } else {
                            eCHybridListItemDTO2.setItemType(Integer.valueOf(eCHybridListItemType4.getType()));
                        }
                    }
                }
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(eCHybridListSectionDTO.getSectionId(), "__GUESS_LIKE_PRODUCTS_CROSS_SHOP_SECTION__") && (items = eCHybridListSectionDTO.getItems()) != null) {
            Iterator<ECHybridListItemDTO> it3 = items.iterator();
            Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
            while (it3.hasNext()) {
                ECHybridListItemDTO next3 = it3.next();
                Intrinsics.checkNotNullExpressionValue(next3, "next(...)");
                ECHybridListItemDTO eCHybridListItemDTO3 = next3;
                eCHybridListItemDTO3.setSpanSize(Integer.valueOf(2 - i));
                if (ECHybridListItemTypeKt.isShopLynxCardType(eCHybridListItemDTO3.getItemType())) {
                    eCHybridListItemDTO3.setItemData(LIZ(i, eCHybridListItemDTO3.getItemData()));
                } else {
                    Integer itemType11 = eCHybridListItemDTO3.getItemType();
                    ECHybridListItemType eCHybridListItemType7 = ECHybridListItemType.SHOP_MEMBER_CARD;
                    int type11 = eCHybridListItemType7.getType();
                    if (itemType11 == null || itemType11.intValue() != type11) {
                        Integer itemType12 = eCHybridListItemDTO3.getItemType();
                        int type12 = ECHybridListItemType.SHOP_MEMBER_CARD_SINGLE.getType();
                        if (itemType12 == null || itemType12.intValue() != type12) {
                            Integer itemType13 = eCHybridListItemDTO3.getItemType();
                            ECHybridListItemType eCHybridListItemType8 = ECHybridListItemType.SHOP_SLICE_PRODUCT_CARD;
                            int type13 = eCHybridListItemType8.getType();
                            if (itemType13 != null && itemType13.intValue() == type13) {
                                if (i == LayoutTypes.RECYCLER_VIEW_ITEM_SINGLE.getType()) {
                                    eCHybridListItemDTO3.setItemType(Integer.valueOf(ECHybridListItemType.SHOP_SLICE_PRODUCT_CARD_SINGLE.getType()));
                                } else {
                                    eCHybridListItemDTO3.setItemType(Integer.valueOf(eCHybridListItemType8.getType()));
                                }
                            } else {
                                Integer itemType14 = eCHybridListItemDTO3.getItemType();
                                ECHybridListItemType eCHybridListItemType9 = ECHybridListItemType.SHOP_SLICE_PRODUCT_CARD_NEW;
                                int type14 = eCHybridListItemType9.getType();
                                if (itemType14 == null || itemType14.intValue() != type14) {
                                    Integer itemType15 = eCHybridListItemDTO3.getItemType();
                                    int type15 = ECHybridListItemType.SHOP_SLICE_PRODUCT_CARD_SINGLE_NEW.getType();
                                    if (itemType15 == null || itemType15.intValue() != type15) {
                                        eCHybridListItemDTO3.setOriginItemType(eCHybridListItemDTO3.getItemType());
                                        if (i == LayoutTypes.RECYCLER_VIEW_ITEM_SINGLE.getType()) {
                                            eCHybridListItemDTO3.setItemType(Integer.valueOf(ECHybridListItemType.SHOP_PRODUCT_LIST_PRODUCT_CARD_GUESS_LIKE_SINGLE.getType()));
                                        } else {
                                            eCHybridListItemDTO3.setItemType(Integer.valueOf(ECHybridListItemType.SHOP_PRODUCT_LIST_PRODUCT_CARD_GUESS_LIKE.getType()));
                                        }
                                    }
                                }
                                if (i == LayoutTypes.RECYCLER_VIEW_ITEM_SINGLE.getType()) {
                                    eCHybridListItemDTO3.setItemType(Integer.valueOf(ECHybridListItemType.SHOP_SLICE_PRODUCT_CARD_SINGLE_NEW.getType()));
                                } else {
                                    eCHybridListItemDTO3.setItemType(Integer.valueOf(eCHybridListItemType9.getType()));
                                }
                            }
                        }
                    }
                    if (i == LayoutTypes.RECYCLER_VIEW_ITEM_SINGLE.getType()) {
                        eCHybridListItemDTO3.setItemType(Integer.valueOf(ECHybridListItemType.SHOP_MEMBER_CARD_SINGLE.getType()));
                    } else {
                        eCHybridListItemDTO3.setItemType(Integer.valueOf(eCHybridListItemType7.getType()));
                    }
                }
            }
        }
    }
}
