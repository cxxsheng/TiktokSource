package X;

import com.bytedance.android.shopping.mall.homepage.card.headercard.model.BtmData;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ChannelCID;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ChannelVO;
import com.bytedance.android.shopping.mall.homepage.card.headercard.util.BtmPositionResult;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N5N, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N5N {
    public final C590830Mze LIZ;

    public C0N5N(C590830Mze mallContext) {
        Intrinsics.checkNotNullParameter(mallContext, "mallContext");
        this.LIZ = mallContext;
    }

    public static Map LIZ(ChannelVO channel, Map globalProps) {
        int iIntValue;
        String string;
        String string2;
        String str;
        Map mapMapOf;
        String string3;
        int i;
        Object obj;
        Object obj2;
        String string4;
        Integer hSpan;
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(globalProps, "globalProps");
        String componentId = channel.getComponentId();
        String str2 = "";
        if (componentId == null) {
            componentId = "";
        }
        String name = channel.getName();
        ChannelVO.Layout layout = channel.getLayout();
        if (layout != null && (hSpan = layout.getHSpan()) != null) {
            iIntValue = hSpan.intValue();
        } else {
            iIntValue = 0;
        }
        Object obj3 = globalProps.get("page_name");
        if (obj3 == null || (string = obj3.toString()) == null) {
            string = "";
        }
        Object obj4 = globalProps.get("enter_from");
        if (obj4 == null || (string2 = obj4.toString()) == null) {
            string2 = "";
        }
        if (iIntValue != 2) {
            if (iIntValue != 4) {
                str = "single";
            } else {
                str = "big_card";
            }
        } else {
            str = "double";
        }
        String componentId2 = channel.getComponentId();
        if (Intrinsics.areEqual(componentId2, ChannelCID.SUBSIDE.getValue())) {
            mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("module_name", "百亿补贴"), TuplesKt.to("activity_name", "explosive_subsidy"), TuplesKt.to("resource_id", channel.getResourceId()), TuplesKt.to("component_id", channel.getComponentId()));
        } else if (Intrinsics.areEqual(componentId2, ChannelCID.BRAND.getValue())) {
            mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("module_name", "大牌精选"), TuplesKt.to("activity_name", "ecom_brand_channel"), TuplesKt.to("resource_id", channel.getResourceId()), TuplesKt.to("component_id", channel.getComponentId()));
        } else if (Intrinsics.areEqual(componentId2, ChannelCID.SECKILL.getValue())) {
            mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("module_name", "秒杀频道"), TuplesKt.to("activity_name", "limited_offer"), TuplesKt.to("resource_id", channel.getResourceId()), TuplesKt.to("component_id", channel.getComponentId()));
        } else if (Intrinsics.areEqual(componentId2, ChannelCID.LIVE_SQUARE.getValue())) {
            mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("module_name", "抖音直播"), TuplesKt.to("activity_name", "ecom_live_channel"), TuplesKt.to("resource_id", channel.getResourceId()), TuplesKt.to("component_id", channel.getComponentId()));
        } else if (Intrinsics.areEqual(componentId2, ChannelCID.NEW_COIN_CHANNEL.getValue())) {
            mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("activity_name", "gold_coin_channel_new"), TuplesKt.to("resource_id", channel.getResourceId()), TuplesKt.to("component_id", channel.getComponentId()));
        } else if (Intrinsics.areEqual(componentId2, ChannelCID.DAY_DAY_BUY.getValue())) {
            mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("module_name", "天天抄底"), TuplesKt.to("activity_name", "daily_bargain_hunting"), TuplesKt.to("resource_id", channel.getResourceId()), TuplesKt.to("component_id", channel.getComponentId()));
        } else {
            mapMapOf = null;
        }
        Pair[] pairArr = new Pair[11];
        pairArr[0] = TuplesKt.to("page_name", string);
        pairArr[1] = TuplesKt.to("previous_page", string2);
        if (mapMapOf != null && (obj2 = mapMapOf.get("module_name")) != null && (string4 = obj2.toString()) != null) {
            name = string4;
        } else if (name == null) {
            name = "";
        }
        pairArr[2] = TuplesKt.to("module_name", name);
        if (mapMapOf == null || (obj = mapMapOf.get("activity_name")) == null || (string3 = obj.toString()) == null) {
            string3 = componentId;
        }
        pairArr[3] = TuplesKt.to("activity_name", string3);
        pairArr[4] = TuplesKt.to("component_id", componentId);
        String resourceId = channel.getResourceId();
        if (resourceId != null) {
            str2 = resourceId;
        }
        pairArr[5] = TuplesKt.to("resource_id", str2);
        pairArr[6] = TuplesKt.to("module_id", "activity_list");
        ChannelVO.Data data = channel.getData();
        if (data != null && data.getAnimation() != null) {
            i = 1;
        } else {
            i = 0;
        }
        pairArr[7] = TuplesKt.to("is_need_carousel", Integer.valueOf(i));
        pairArr[8] = TuplesKt.to("number_of_pictures", Integer.valueOf(iIntValue));
        pairArr[9] = TuplesKt.to("is_new_layout", 1);
        pairArr[10] = TuplesKt.to("product_type", str);
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.bytedance.android.shopping.mall.homepage.card.headercard.model.ChannelVO r31, com.bytedance.android.shopping.mall.homepage.card.headercard.util.BtmPositionResult r32, int r33, java.util.Map<java.lang.String, ? extends java.lang.Object> r34, java.util.Map<java.lang.String, ? extends java.lang.Object> r35) {
        /*
            Method dump skipped, instructions count: 444
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0N5N.LIZIZ(com.bytedance.android.shopping.mall.homepage.card.headercard.model.ChannelVO, com.bytedance.android.shopping.mall.homepage.card.headercard.util.BtmPositionResult, int, java.util.Map, java.util.Map):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0166  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.bytedance.android.shopping.mall.homepage.card.headercard.model.ChannelVO r18, com.bytedance.android.shopping.mall.homepage.card.headercard.util.BtmPositionResult r19, int r20, java.util.Map<java.lang.String, ? extends java.lang.Object> r21, java.util.Map<java.lang.String, ? extends java.lang.Object> r22) {
        /*
            Method dump skipped, instructions count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0N5N.LIZJ(com.bytedance.android.shopping.mall.homepage.card.headercard.model.ChannelVO, com.bytedance.android.shopping.mall.homepage.card.headercard.util.BtmPositionResult, int, java.util.Map, java.util.Map):void");
    }

    public static void LIZLLL(C0N5N c0n5n, ChannelVO channel, Map params, boolean z, BtmData btmData, Map globalProps) {
        int iIntValue;
        Map<String, Object> extra;
        String str;
        String btm;
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(globalProps, "globalProps");
        String componentId = channel.getComponentId();
        if (componentId != null) {
            Map mapLIZ = LIZ(channel, globalProps);
            Integer originChannelCardFIndex = channel.getOriginChannelCardFIndex();
            if (originChannelCardFIndex != null) {
                iIntValue = originChannelCardFIndex.intValue();
            } else {
                iIntValue = 1;
            }
            BtmPositionResult btmPositionResultLIZ = C0N42.LIZ(btmData, false, iIntValue - 1, 0, componentId, 5);
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("name", channel.getName());
            if (btmPositionResultLIZ != null) {
                extra = btmPositionResultLIZ.getExtra();
            } else {
                extra = null;
            }
            pairArr[1] = TuplesKt.to(MiPushMessage.KEY_EXTRA, extra);
            Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
            if (z) {
                str = "coupon_animation_click";
            } else {
                str = "coupon_animation_show";
            }
            C590830Mze c590830Mze = c0n5n.LIZ;
            if (btmPositionResultLIZ == null || (btm = btmPositionResultLIZ.getBtm()) == null) {
                btm = "";
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(mapLIZ);
            linkedHashMap.put("animation_type", "channel");
            linkedHashMap.put("is_need_carousel", 1);
            if (z) {
                linkedHashMap.put("click_area", "icon");
            }
            linkedHashMap.putAll(params);
            linkedHashMap.put("bcm_description", mapMapOf);
            C588530Mvw.LIZ(str, btm, linkedHashMap, c590830Mze, globalProps, null);
        }
    }
}
