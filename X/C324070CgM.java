package X;

import X.C319280CWt;
import X.C324070CgM;
import X.C324160CgV;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.shopping.anchorv3.view.AnchorV3RecInShopBoxView;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextElement;
import com.bytedance.android.shopping.anchorv4.log.VisibleLogManager;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.base.components.LongContentLabelComponentView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.components.TagsScrollBoxComponentView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextElementView;
import com.bytedance.android.shopping.anchorv4.voavhs.shop.AnchorV4ShopAndStoreBusinessMeta;
import com.bytedance.android.shopping.anchorv4.voavhs.shop.AnchorV4ShopAndStoreDisplay;
import com.bytedance.android.shopping.anchorv4.voavhs.shop.AnchorV4ShopAndStoreMeta;
import com.bytedance.android.shopping.anchorv4.voavhs.shop.AnchorV4ShopAndStoreView;
import com.google.gson.internal.LinkedTreeMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0CgM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C324070CgM extends C0D60<C319280CWt> implements InterfaceC327120ClH, InterfaceC319430CXi {
    public final ViewGroup b;
    public final VisibleLogManager c;
    public final Context d;
    public final AnchorV4VM e;
    public C319280CWt f;
    public final Lazy g;

    @Override // X.InterfaceC319430CXi
    public final void G(Action action, Object obj) {
    }

    @Override // X.InterfaceC319430CXi
    public final Function0<Unit> I(Action action) {
        return null;
    }

    @Override // X.C0D60, com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC327120ClH
    public final void onVisible() {
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x051e  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x056a  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0586  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x05ab  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x05b1  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x05cc  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x05db  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x05e5  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x05ed  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x05f7  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x05ff  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x060c  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x065e  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0660  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0662  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0671  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0674  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0677  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x067a  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x068e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0690  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0694  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x069c  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x06bc  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x06c4  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x06da  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x06e2  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x071b  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0723  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0748  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0750  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0772  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x077e  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0784  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x07a3  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x07b3  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x07c4  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x07d6  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x0881 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:461:0x0887  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x0892  */
    /* JADX WARN: Removed duplicated region for block: B:467:0x089a  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x08a6  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x08b2  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x08c9  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x08d5  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x08e5  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x08f9  */
    /* JADX WARN: Removed duplicated region for block: B:490:0x0908  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x0930  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x0933  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x093b  */
    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(java.lang.Object r37) throws java.lang.IllegalAccessException, org.json.JSONException, java.lang.NoSuchMethodException, java.lang.InstantiationException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 2372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C324070CgM.onBind(java.lang.Object):void");
    }

    @Override // X.InterfaceC327120ClH
    public final View LJJIIZ() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    @Override // X.InterfaceC327120ClH
    public final int c0() {
        return C357840Dtj.LIZIZ(60);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC327120ClH
    public final void onScan() {
        boolean z;
        Object obj;
        int iAreEqual;
        AnchorV4ShopAndStoreBusinessMeta businessMeta;
        LinkedTreeMap<String, Object> trackMeta;
        AnchorV4ShopAndStoreMeta anchorV4ShopAndStoreMeta;
        AnchorV4ShopAndStoreBusinessMeta businessMeta2;
        List<Long> shopCouponType;
        List<String> shopCouponEntranceLocation;
        AnchorV4ShopAndStoreBusinessMeta businessMeta3;
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ;
        AnchorV4ShopAndStoreBusinessMeta businessMeta4;
        List<Long> shopCouponType2;
        List<String> shopCouponEntranceLocation2;
        AnchorV4ShopAndStoreBusinessMeta businessMeta5;
        AnchorV4ShopAndStoreBusinessMeta businessMeta6;
        List<Long> shopCouponType3;
        List<String> shopCouponEntranceLocation3;
        AnchorV4ShopAndStoreBusinessMeta businessMeta7;
        LinkedTreeMap<String, Object> trackMeta2;
        Set<Map.Entry<String, Object>> setEntrySet;
        LinkedTreeMap<String, Object> trackMeta3;
        AnchorV4ShopAndStoreBusinessMeta businessMeta8;
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.voavhs.shop.AnchorV4ShopAndStoreView");
        AnchorV4ShopAndStoreView anchorV4ShopAndStoreView = (AnchorV4ShopAndStoreView) view;
        AnchorV4ShopAndStoreDisplay anchorV4ShopAndStoreDisplay = ((C319280CWt) getItem()).b;
        if (anchorV4ShopAndStoreDisplay == null) {
            anchorV4ShopAndStoreView.getClass();
            return;
        }
        AnchorV4ShopAndStoreMeta anchorV4ShopAndStoreMeta2 = anchorV4ShopAndStoreView.T;
        if (anchorV4ShopAndStoreMeta2 != null && (businessMeta8 = anchorV4ShopAndStoreMeta2.getBusinessMeta()) != null && businessMeta8.isStore()) {
            z = true;
        } else {
            z = false;
        }
        String str = "shop";
        if (z) {
            obj = "shop";
        } else {
            obj = "window";
        }
        AnchorV4ShopAndStoreMeta anchorV4ShopAndStoreMeta3 = anchorV4ShopAndStoreView.T;
        if (anchorV4ShopAndStoreMeta3 != null && (trackMeta3 = anchorV4ShopAndStoreMeta3.getTrackMeta()) != null) {
            iAreEqual = Intrinsics.areEqual(trackMeta3.get("is_exist_follow"), Boolean.TRUE);
        } else {
            iAreEqual = 0;
        }
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder("a1.b8094.c4307.d3324", Boolean.FALSE);
        btmItemBuilder.withView(anchorV4ShopAndStoreView);
        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("entrance_location", "product_detail_card"), TuplesKt.to("store_type", obj), TuplesKt.to("is_exist_follow", Integer.valueOf(iAreEqual)), TuplesKt.to("btm_id", btmItemBuilder.createBtmId()));
        AnchorV4ShopAndStoreMeta anchorV4ShopAndStoreMeta4 = anchorV4ShopAndStoreView.T;
        if (anchorV4ShopAndStoreMeta4 != null && (trackMeta2 = anchorV4ShopAndStoreMeta4.getTrackMeta()) != null && (setEntrySet = trackMeta2.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!mapMutableMapOf.containsKey(entry.getKey())) {
                    mapMutableMapOf.put(entry.getKey(), entry.getValue());
                }
            }
        }
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VM = anchorV4ShopAndStoreView.K;
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ2 = C326810Ckm.LIZIZ(anchorV4VM);
        if (anchorV4TrackerImplLIZIZ2 != null && C0D1R.LIZ(anchorV4ShopAndStoreView)) {
            anchorV4TrackerImplLIZIZ2.LIZLLL = mapMutableMapOf;
            anchorV4TrackerImplLIZIZ2.LIZ("show_store_entrance", false, "product_detail_card", false, null);
        }
        AnchorV4ShopAndStoreMeta anchorV4ShopAndStoreMeta5 = anchorV4ShopAndStoreView.T;
        if (anchorV4ShopAndStoreMeta5 != null && (businessMeta6 = anchorV4ShopAndStoreMeta5.getBusinessMeta()) != null && (shopCouponType3 = businessMeta6.getShopCouponType()) != null && shopCouponType3.contains(3L)) {
            C324110CgQ c324110CgQ = C324160CgV.d;
            AnchorV4ShopAndStoreMeta anchorV4ShopAndStoreMeta6 = anchorV4ShopAndStoreView.T;
            if (anchorV4ShopAndStoreMeta6 != null && (businessMeta7 = anchorV4ShopAndStoreMeta6.getBusinessMeta()) != null) {
                shopCouponEntranceLocation3 = businessMeta7.getShopCouponEntranceLocation();
            } else {
                shopCouponEntranceLocation3 = null;
            }
            c324110CgQ.getClass();
            String strLIZ = C324110CgQ.LIZ(3L, shopCouponEntranceLocation3);
            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ3 = C326810Ckm.LIZIZ(anchorV4ShopAndStoreView.K);
            if (anchorV4TrackerImplLIZIZ3 != null && C0D1R.LIZ(anchorV4ShopAndStoreView)) {
                anchorV4TrackerImplLIZIZ3.LIZLLL = MapsKt__MapsKt.mapOf(TuplesKt.to("entrance_location", strLIZ), TuplesKt.to("store_type", obj), TuplesKt.to("is_exist_follow", Integer.valueOf(iAreEqual)));
                anchorV4TrackerImplLIZIZ3.LIZ("show_store_entrance", false, strLIZ, false, null);
            }
        }
        AnchorV4ShopAndStoreMeta anchorV4ShopAndStoreMeta7 = anchorV4ShopAndStoreView.T;
        long j = 4;
        if (anchorV4ShopAndStoreMeta7 != null && (businessMeta4 = anchorV4ShopAndStoreMeta7.getBusinessMeta()) != null && (shopCouponType2 = businessMeta4.getShopCouponType()) != null && shopCouponType2.contains(4L)) {
            C324110CgQ c324110CgQ2 = C324160CgV.d;
            AnchorV4ShopAndStoreMeta anchorV4ShopAndStoreMeta8 = anchorV4ShopAndStoreView.T;
            if (anchorV4ShopAndStoreMeta8 != null && (businessMeta5 = anchorV4ShopAndStoreMeta8.getBusinessMeta()) != null) {
                shopCouponEntranceLocation2 = businessMeta5.getShopCouponEntranceLocation();
            } else {
                shopCouponEntranceLocation2 = null;
            }
            c324110CgQ2.getClass();
            String strLIZ2 = C324110CgQ.LIZ(4L, shopCouponEntranceLocation2);
            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ4 = C326810Ckm.LIZIZ(anchorV4ShopAndStoreView.K);
            if (anchorV4TrackerImplLIZIZ4 != null && C0D1R.LIZ(anchorV4ShopAndStoreView)) {
                anchorV4TrackerImplLIZIZ4.LIZLLL = MapsKt__MapsKt.mapOf(TuplesKt.to("entrance_location", strLIZ2), TuplesKt.to("store_type", obj), TuplesKt.to("is_exist_follow", Integer.valueOf(iAreEqual)));
                anchorV4TrackerImplLIZIZ4.LIZ("show_store_entrance", false, strLIZ2, false, null);
            }
        }
        TextElement ratingScore = anchorV4ShopAndStoreDisplay.getRatingScore();
        if (ratingScore != null && ratingScore.getText() != null && (anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4ShopAndStoreView.K)) != null) {
            TextElementView textElementView = anchorV4ShopAndStoreView.r;
            if (textElementView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvShopScore");
                textElementView = null;
            }
            if (C0D1R.LIZ(textElementView)) {
                anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("score", Long.valueOf(C337620D5h.LJIJJLI(0L, ratingScore.getText()))));
                anchorV4TrackerImplLIZIZ.LIZ("author_sell_score_show", false, "", false, null);
            }
        }
        if (anchorV4ShopAndStoreDisplay.getShopPromotionInfo() != null) {
            LongContentLabelComponentView longContentLabelComponentView = anchorV4ShopAndStoreView.v;
            if (longContentLabelComponentView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shopCouponView");
                longContentLabelComponentView = null;
            }
            if (C0D1R.LIZ(longContentLabelComponentView) && (anchorV4ShopAndStoreMeta = anchorV4ShopAndStoreView.T) != null && (businessMeta2 = anchorV4ShopAndStoreMeta.getBusinessMeta()) != null && (shopCouponType = businessMeta2.getShopCouponType()) != null) {
                Iterator<T> it2 = shopCouponType.iterator();
                while (it2.hasNext()) {
                    long jLongValue = ((Number) it2.next()).longValue();
                    if (jLongValue == 2 || jLongValue == 3 || jLongValue == j) {
                        C324110CgQ c324110CgQ3 = C324160CgV.d;
                        AnchorV4ShopAndStoreMeta anchorV4ShopAndStoreMeta9 = anchorV4ShopAndStoreView.T;
                        if (anchorV4ShopAndStoreMeta9 != null && (businessMeta3 = anchorV4ShopAndStoreMeta9.getBusinessMeta()) != null) {
                            shopCouponEntranceLocation = businessMeta3.getShopCouponEntranceLocation();
                        } else {
                            shopCouponEntranceLocation = null;
                        }
                        c324110CgQ3.getClass();
                        String strLIZ3 = C324110CgQ.LIZ(jLongValue, shopCouponEntranceLocation);
                        C326810Ckm c326810Ckm2 = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM2 = anchorV4ShopAndStoreView.K;
                        c326810Ckm2.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ5 = C326810Ckm.LIZIZ(anchorV4VM2);
                        if (anchorV4TrackerImplLIZIZ5 != null) {
                            anchorV4TrackerImplLIZIZ5.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("entrance_location", strLIZ3));
                            anchorV4TrackerImplLIZIZ5.LIZ("show_member_entrance", false, "", false, null);
                        }
                        j = 4;
                    }
                }
            }
        }
        if (anchorV4ShopAndStoreDisplay.getRankBanner() != null) {
            C326810Ckm c326810Ckm3 = C326810Ckm.LIZ;
            AnchorV4VM anchorV4VM3 = anchorV4ShopAndStoreView.K;
            c326810Ckm3.getClass();
            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ6 = C326810Ckm.LIZIZ(anchorV4VM3);
            if (anchorV4TrackerImplLIZIZ6 != null) {
                LongContentLabelComponentView longContentLabelComponentView2 = anchorV4ShopAndStoreView.B;
                if (longContentLabelComponentView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("shopRankListView");
                    longContentLabelComponentView2 = null;
                }
                if (C0D1R.LIZ(longContentLabelComponentView2)) {
                    AnchorV4ShopAndStoreMeta anchorV4ShopAndStoreMeta10 = anchorV4ShopAndStoreView.T;
                    if (anchorV4ShopAndStoreMeta10 != null) {
                        trackMeta = anchorV4ShopAndStoreMeta10.getTrackMeta();
                    } else {
                        trackMeta = null;
                    }
                    anchorV4TrackerImplLIZIZ6.LIZLLL = trackMeta;
                    anchorV4TrackerImplLIZIZ6.LIZ("shop_list_entrance_show", false, "", false, null);
                }
            }
        }
        AnchorV3RecInShopBoxView anchorV3RecInShopBoxView = anchorV4ShopAndStoreView.y;
        if (anchorV3RecInShopBoxView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bvRecInShop");
            anchorV3RecInShopBoxView = null;
        }
        Iterator it3 = ((ArrayList) anchorV3RecInShopBoxView.c).iterator();
        int i = 0;
        while (it3.hasNext()) {
            Object next = it3.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Function1<? super Integer, Unit> function1 = ((C2218308fq) next).c;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(i));
            }
            i = i2;
        }
        if (anchorV4ShopAndStoreDisplay.getReputationIconsAndFans() == null) {
            return;
        }
        C326810Ckm c326810Ckm4 = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VM4 = anchorV4ShopAndStoreView.K;
        c326810Ckm4.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ7 = C326810Ckm.LIZIZ(anchorV4VM4);
        if (anchorV4TrackerImplLIZIZ7 == null) {
            return;
        }
        TagsScrollBoxComponentView tagsScrollBoxComponentView = anchorV4ShopAndStoreView.C;
        if (tagsScrollBoxComponentView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iconsAndFans");
            tagsScrollBoxComponentView = null;
        }
        if (!C0D1R.LIZ(tagsScrollBoxComponentView)) {
            return;
        }
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("entrance_location", "102");
        AnchorV4ShopAndStoreMeta anchorV4ShopAndStoreMeta11 = anchorV4ShopAndStoreView.T;
        if (anchorV4ShopAndStoreMeta11 == null || (businessMeta = anchorV4ShopAndStoreMeta11.getBusinessMeta()) == null || !businessMeta.isStore()) {
            str = "window";
        }
        pairArr[1] = TuplesKt.to("store_type", str);
        anchorV4TrackerImplLIZIZ7.LIZLLL = MapsKt__MapsKt.mapOf(pairArr);
        anchorV4TrackerImplLIZIZ7.LIZ("shop_level_info_explain_page_show", false, "", false, null);
    }

    @Override // X.InterfaceC319430CXi
    public final void h0(View view, Action action, Object obj) throws JSONException, NumberFormatException {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(action, "action");
        ((C324160CgV) this.g.getValue()).h0(view, action, obj);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C324070CgM(ViewGroup viewGroup, VisibleLogManager logManager, FragmentActivity context, AnchorV4VM viewModel) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(logManager, "logManager");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Context context2 = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        super(new AnchorV4ShopAndStoreView(context2), true);
        this.b = viewGroup;
        this.c = logManager;
        this.d = context;
        this.e = viewModel;
        this.g = LazyKt__LazyJVMKt.lazy(new Function0<C324160CgV>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.shop.AnchorV4ShopAndStoreVH$clickHandler$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C324160CgV invoke() {
                AnchorV4ShopAndStoreMeta anchorV4ShopAndStoreMeta;
                C324070CgM c324070CgM = this.this$0;
                AnchorV4VM anchorV4VM = c324070CgM.e;
                Context context3 = c324070CgM.d;
                C319280CWt c319280CWt = c324070CgM.f;
                if (c319280CWt != null) {
                    anchorV4ShopAndStoreMeta = c319280CWt.c;
                } else {
                    anchorV4ShopAndStoreMeta = null;
                }
                return new C324160CgV(anchorV4VM, context3, anchorV4ShopAndStoreMeta);
            }
        });
    }
}
