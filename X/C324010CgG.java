package X;

import X.C319100CWb;
import X.C324010CgG;
import X.C324020CgH;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.components.LongContentLabelComponent;
import com.bytedance.android.shopping.anchorv4.dto.components.MediaScrollBoxComponent;
import com.bytedance.android.shopping.anchorv4.dto.components.TagsScrollBoxComponent;
import com.bytedance.android.shopping.anchorv4.dto.elements.KolReviewElement;
import com.bytedance.android.shopping.anchorv4.dto.elements.MediaBoxElement;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.log.AdLogUtils;
import com.bytedance.android.shopping.anchorv4.log.VisibleLogManager;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.base.extensions.ExtensionsKt;
import com.bytedance.android.shopping.anchorv4.voavhs.comment.AnchorV4CommentBusinessMeta;
import com.bytedance.android.shopping.anchorv4.voavhs.comment.AnchorV4CommentDisplay;
import com.bytedance.android.shopping.anchorv4.voavhs.comment.AnchorV4CommentMeta;
import com.bytedance.android.shopping.anchorv4.voavhs.comment.MultiCommentComponent;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0CgG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C324010CgG extends C0D60<C319100CWb> implements InterfaceC327120ClH, InterfaceC319430CXi {
    public final ViewGroup b;
    public final VisibleLogManager c;
    public final Context d;
    public final AnchorV4VM e;
    public C319100CWb f;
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

    @Override // X.InterfaceC327120ClH
    public final void onScan() {
        Object orNull;
        Object orNull2;
        Object orNull3;
        String meta;
        JSONObject jSONObjectLJIJI;
        C324040CgJ trackMeta;
        AnchorV4CommentBusinessMeta businessMeta;
        List<String> kolVideoTypeList;
        AnchorV4CommentBusinessMeta businessMeta2;
        List<String> kolAuthorIdList;
        AnchorV4CommentBusinessMeta businessMeta3;
        List<String> kolAwemeIdList;
        C324040CgJ trackMeta2;
        C324040CgJ trackMeta3;
        AnchorV4CommentBusinessMeta businessMeta4;
        List<String> kolAwemeIdList2;
        String meta2;
        JSONObject jSONObjectLJIJI2;
        CommonMeta commonMetaBl1;
        C324040CgJ trackMeta4;
        List<Long> listLJIIJJI;
        Action action;
        String meta3;
        JSONObject jSONObjectLJIJI3;
        CommonMeta commonMetaBl12;
        C324040CgJ trackMeta5;
        String kolReviewVideoId;
        AnchorV4CommentBusinessMeta businessMeta5;
        AnchorV4CommentBusinessMeta businessMeta6;
        List<TextWithOneIconElement> buttonList;
        List<TextWithOneIconElement> buttonList2;
        C324040CgJ trackMeta6;
        List<String> listLJIIZILJ;
        C324040CgJ trackMeta7;
        List<String> listLJIILL;
        C324040CgJ trackMeta8;
        List<String> listLJIILJJIL;
        C324040CgJ trackMeta9;
        C324040CgJ trackMeta10;
        C324040CgJ trackMeta11;
        List<String> listLJII;
        C324040CgJ trackMeta12;
        List<String> listLJFF;
        C324040CgJ trackMeta13;
        List<String> listLJ;
        C324040CgJ trackMeta14;
        List<TextWithOneIconElement> buttonList3;
        C324040CgJ trackMeta15;
        C324040CgJ trackMeta16;
        C324040CgJ trackMeta17;
        C324040CgJ trackMeta18;
        C324040CgJ trackMeta19;
        C324040CgJ trackMeta20;
        C324040CgJ trackMeta21;
        C324040CgJ trackMeta22;
        AnchorV4CommentBusinessMeta businessMeta7;
        AnchorV4VM anchorV4VM;
        CommonMeta commonMetaBl13;
        String strLIZIZ;
        CommonMeta commonMetaBl14;
        CommonMeta commonMetaBl15;
        MediaScrollBoxComponent buyersShowMedias;
        List<MediaBoxElement> medias;
        C324040CgJ trackMeta23;
        List<String> listLIZIZ;
        AnchorV4CommentBusinessMeta businessMeta8;
        List<MediaBoxElement> medias2;
        List<MediaBoxElement> medias3;
        Integer numValueOf;
        Integer numValueOf2;
        MediaScrollBoxComponent commentMedias;
        List<MediaBoxElement> medias4;
        MediaScrollBoxComponent commentMedias2;
        List<MediaBoxElement> medias5;
        C324040CgJ trackMeta24;
        C324040CgJ trackMeta25;
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.voavhs.comment.AnchorV4CommentView");
        C324000CgF c324000CgF = (C324000CgF) view;
        AnchorV4CommentDisplay anchorV4CommentDisplay = ((C319100CWb) getItem()).b;
        AnchorV4CommentMeta anchorV4CommentMeta = ((C319100CWb) getItem()).c;
        if (anchorV4CommentDisplay == null) {
            c324000CgF.getClass();
            return;
        }
        AnchorV4CommentMeta anchorV4CommentMeta2 = c324000CgF.C;
        char c = 0;
        if (anchorV4CommentMeta2 != null && (businessMeta8 = anchorV4CommentMeta2.getBusinessMeta()) != null && businessMeta8.getHasProductComment()) {
            Integer numValueOf3 = null;
            if (1 != 0) {
                AnchorV4CommentMeta anchorV4CommentMeta3 = c324000CgF.C;
                boolean z = (anchorV4CommentMeta3 == null || (trackMeta25 = anchorV4CommentMeta3.getTrackMeta()) == null || trackMeta25.LIZ() < 4) ? false : true;
                AnchorV4CommentMeta anchorV4CommentMeta4 = c324000CgF.C;
                Long lLJIJI = (anchorV4CommentMeta4 == null || (trackMeta24 = anchorV4CommentMeta4.getTrackMeta()) == null) ? null : trackMeta24.LJIJI();
                List<MultiCommentComponent> multiComments = anchorV4CommentDisplay.getMultiComments();
                if (multiComments != null) {
                    for (MultiCommentComponent multiCommentComponent : multiComments) {
                        if (multiCommentComponent == null || (commentMedias2 = multiCommentComponent.getCommentMedias()) == null || (medias5 = commentMedias2.getMedias()) == null) {
                            numValueOf = null;
                        } else {
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : medias5) {
                                if (((MediaBoxElement) obj).getType() == 0) {
                                    arrayList.add(obj);
                                }
                            }
                            numValueOf = Integer.valueOf(arrayList.size());
                        }
                        int iLJI = C337620D5h.LJI(numValueOf);
                        if (multiCommentComponent == null || (commentMedias = multiCommentComponent.getCommentMedias()) == null || (medias4 = commentMedias.getMedias()) == null) {
                            numValueOf2 = null;
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj2 : medias4) {
                                if (((MediaBoxElement) obj2).getType() == 1) {
                                    arrayList2.add(obj2);
                                }
                            }
                            numValueOf2 = Integer.valueOf(arrayList2.size());
                        }
                        c324000CgF.LIZIZ(iLJI, C337620D5h.LJI(numValueOf2), z, lLJIJI, c324000CgF.h);
                    }
                } else {
                    Integer numValueOf4 = null;
                    MediaScrollBoxComponent commentMedias3 = anchorV4CommentDisplay.getCommentMedias();
                    if (commentMedias3 != null && (medias3 = commentMedias3.getMedias()) != null) {
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj3 : medias3) {
                            if (((MediaBoxElement) obj3).getType() == 0) {
                                arrayList3.add(obj3);
                            }
                        }
                        numValueOf3 = Integer.valueOf(arrayList3.size());
                    }
                    int iLJI2 = C337620D5h.LJI(numValueOf3);
                    MediaScrollBoxComponent commentMedias4 = anchorV4CommentDisplay.getCommentMedias();
                    if (commentMedias4 != null && (medias2 = commentMedias4.getMedias()) != null) {
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj4 : medias2) {
                            if (((MediaBoxElement) obj4).getType() == 1) {
                                arrayList4.add(obj4);
                            }
                        }
                        numValueOf4 = Integer.valueOf(arrayList4.size());
                    }
                    c324000CgF.LIZIZ(iLJI2, C337620D5h.LJI(numValueOf4), z, lLJIJI, c324000CgF.e);
                }
            }
        }
        int i = 4;
        if (anchorV4CommentDisplay.getBuyersShowTitle() != null && (buyersShowMedias = anchorV4CommentDisplay.getBuyersShowMedias()) != null && (medias = buyersShowMedias.getMedias()) != null) {
            Iterator<T> it = medias.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                it.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                AnchorV4VM anchorV4VM2 = c324000CgF.B;
                c326810Ckm.getClass();
                AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM2);
                if (anchorV4TrackerImplLIZIZ != null && C0D1R.LIZ(c324000CgF.k)) {
                    Pair[] pairArr = new Pair[i];
                    pairArr[c] = TuplesKt.to("comment_module", "selected_comment");
                    pairArr[1] = TuplesKt.to("comment_entrance", "comment_region");
                    pairArr[2] = TuplesKt.to("comment_rank", Integer.valueOf(i3));
                    AnchorV4CommentMeta anchorV4CommentMeta5 = c324000CgF.C;
                    pairArr[3] = TuplesKt.to("comment_id", C337620D5h.LJIIIZ((anchorV4CommentMeta5 == null || (trackMeta23 = anchorV4CommentMeta5.getTrackMeta()) == null || (listLIZIZ = trackMeta23.LIZIZ()) == null) ? null : (String) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ, i2)));
                    anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.mapOf(pairArr);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("buyers_show_");
                    sb.append(i2);
                    anchorV4TrackerImplLIZIZ.LIZ("single_comment_show", false, StringBuilderCache.release(sb), false, null);
                }
                i2 = i3;
                i = 4;
                c = 0;
            }
        }
        if (!c324000CgF.D && C0D1R.LIZ(c324000CgF) && (anchorV4VM = c324000CgF.B) != null && (commonMetaBl13 = anchorV4VM.bl1()) != null && (strLIZIZ = C328180Cmz.LIZIZ(commonMetaBl13)) != null) {
            AdLogUtils adLogUtils = AdLogUtils.LIZ;
            AnchorV4VM anchorV4VM3 = c324000CgF.B;
            Map<String, ? extends Object> mapLIZ = (anchorV4VM3 == null || (commonMetaBl15 = anchorV4VM3.bl1()) == null) ? null : C328180Cmz.LIZ(commonMetaBl15);
            AnchorV4VM anchorV4VM4 = c324000CgF.B;
            String strLIZJ = (anchorV4VM4 == null || (commonMetaBl14 = anchorV4VM4.bl1()) == null) ? null : C328180Cmz.LIZJ(commonMetaBl14);
            adLogUtils.getClass();
            if (strLIZIZ.length() != 0) {
                ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
                if (eCAppInfoService.isSaas() || eCAppInfoService.isTobSaas()) {
                    AdLogUtils.LIZ().logAdTrack("show_comment_card", null, Long.valueOf(Long.parseLong(strLIZIZ)), strLIZJ);
                } else {
                    IEShoppingHostService iEShoppingHostService = AdLogUtils.LIZIZ;
                    if (iEShoppingHostService != null) {
                        iEShoppingHostService.postAdEvent("product_detail_ad", "show_comment_card", "recommend", strLIZIZ, strLIZJ, mapLIZ, null, "umeng");
                    }
                }
            }
            c324000CgF.D = true;
        }
        AnchorV4CommentMeta anchorV4CommentMeta6 = c324000CgF.C;
        if ((anchorV4CommentMeta6 == null || (businessMeta7 = anchorV4CommentMeta6.getBusinessMeta()) == null || !businessMeta7.getHasProductComment()) ? false : true) {
            AnchorV4CommentMeta anchorV4CommentMeta7 = c324000CgF.C;
            boolean z2 = (anchorV4CommentMeta7 == null || (trackMeta22 = anchorV4CommentMeta7.getTrackMeta()) == null || trackMeta22.LIZ() < 4) ? false : true;
            C326810Ckm c326810Ckm2 = C326810Ckm.LIZ;
            AnchorV4VM anchorV4VM5 = c324000CgF.B;
            c326810Ckm2.getClass();
            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ2 = C326810Ckm.LIZIZ(anchorV4VM5);
            if (anchorV4TrackerImplLIZIZ2 != null && C0D1R.LIZ(c324000CgF)) {
                Pair[] pairArr2 = new Pair[6];
                pairArr2[0] = TuplesKt.to("comment_entrance", "comment_detail");
                AnchorV4CommentMeta anchorV4CommentMeta8 = c324000CgF.C;
                pairArr2[1] = TuplesKt.to("comment_module", (anchorV4CommentMeta8 == null || (trackMeta21 = anchorV4CommentMeta8.getTrackMeta()) == null) ? null : trackMeta21.LJIIJ());
                AnchorV4CommentMeta anchorV4CommentMeta9 = c324000CgF.C;
                pairArr2[2] = TuplesKt.to("with_same_comment", (anchorV4CommentMeta9 == null || (trackMeta20 = anchorV4CommentMeta9.getTrackMeta()) == null) ? null : trackMeta20.LJIJJLI());
                AnchorV4CommentMeta anchorV4CommentMeta10 = c324000CgF.C;
                pairArr2[3] = TuplesKt.to("key_word_num", Long.valueOf(C337620D5h.LJII((anchorV4CommentMeta10 == null || (trackMeta19 = anchorV4CommentMeta10.getTrackMeta()) == null) ? null : Long.valueOf(trackMeta19.LJIIIIZZ()))));
                AnchorV4CommentMeta anchorV4CommentMeta11 = c324000CgF.C;
                pairArr2[4] = TuplesKt.to("comment_num", Long.valueOf(C337620D5h.LJII((anchorV4CommentMeta11 == null || (trackMeta18 = anchorV4CommentMeta11.getTrackMeta()) == null) ? null : Long.valueOf(trackMeta18.LIZJ()))));
                pairArr2[5] = TuplesKt.to("show_selected_comment", z2 ? ProfileManager.VERSION : "0");
                anchorV4TrackerImplLIZIZ2.LIZLLL = MapsKt__MapsKt.mapOf(pairArr2);
                anchorV4TrackerImplLIZIZ2.LIZ("show_comment_card", false, "product_comment", false, null);
            }
        }
        if (anchorV4CommentDisplay.getOtherGoodsReviewTitle() != null) {
            C326810Ckm c326810Ckm3 = C326810Ckm.LIZ;
            AnchorV4VM anchorV4VM6 = c324000CgF.B;
            c326810Ckm3.getClass();
            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ3 = C326810Ckm.LIZIZ(anchorV4VM6);
            if (anchorV4TrackerImplLIZIZ3 != null && C0D1R.LIZ(c324000CgF.p)) {
                Pair[] pairArr3 = new Pair[4];
                pairArr3[0] = TuplesKt.to("comment_entrance", "comment_region");
                pairArr3[1] = TuplesKt.to("comment_module", "shop_comment");
                AnchorV4CommentMeta anchorV4CommentMeta12 = c324000CgF.C;
                pairArr3[2] = TuplesKt.to("word_num", Long.valueOf(C337620D5h.LJII((anchorV4CommentMeta12 == null || (trackMeta17 = anchorV4CommentMeta12.getTrackMeta()) == null) ? null : Long.valueOf(trackMeta17.LJIJ()))));
                AnchorV4CommentMeta anchorV4CommentMeta13 = c324000CgF.C;
                pairArr3[3] = TuplesKt.to("comment_num", Long.valueOf(C337620D5h.LJII((anchorV4CommentMeta13 == null || (trackMeta16 = anchorV4CommentMeta13.getTrackMeta()) == null) ? null : Long.valueOf(trackMeta16.LJIILIIL()))));
                anchorV4TrackerImplLIZIZ3.LIZLLL = MapsKt__MapsKt.mapOf(pairArr3);
                anchorV4TrackerImplLIZIZ3.LIZ("show_comment_card", false, "other_goods_comments", false, null);
            }
        }
        if (anchorV4CommentDisplay.getBuyersShowTitle() != null) {
            C326810Ckm c326810Ckm4 = C326810Ckm.LIZ;
            AnchorV4VM anchorV4VM7 = c324000CgF.B;
            c326810Ckm4.getClass();
            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ4 = C326810Ckm.LIZIZ(anchorV4VM7);
            if (anchorV4TrackerImplLIZIZ4 != null && C0D1R.LIZ(c324000CgF.j)) {
                Pair[] pairArr4 = new Pair[4];
                pairArr4[0] = TuplesKt.to("comment_entrance", "comment_region");
                pairArr4[1] = TuplesKt.to("comment_module", "selected_comment");
                pairArr4[2] = TuplesKt.to("key_word_num", 0);
                AnchorV4CommentMeta anchorV4CommentMeta14 = c324000CgF.C;
                pairArr4[3] = TuplesKt.to("comment_num", Long.valueOf(C337620D5h.LJII((anchorV4CommentMeta14 == null || (trackMeta15 = anchorV4CommentMeta14.getTrackMeta()) == null) ? null : Long.valueOf(trackMeta15.LIZ()))));
                anchorV4TrackerImplLIZIZ4.LIZLLL = MapsKt__MapsKt.mapOf(pairArr4);
                anchorV4TrackerImplLIZIZ4.LIZ("show_comment_card", false, "selected_comments", false, null);
            }
        }
        TagsScrollBoxComponent commentTags = anchorV4CommentDisplay.getCommentTags();
        if ((commentTags == null || (buttonList3 = commentTags.getButtonList()) == null || !(buttonList3.isEmpty() ^ true)) ? false : true) {
            AnchorV4CommentMeta anchorV4CommentMeta15 = c324000CgF.C;
            Long lLJIJI2 = (anchorV4CommentMeta15 == null || (trackMeta14 = anchorV4CommentMeta15.getTrackMeta()) == null) ? null : trackMeta14.LJIJI();
            List<TextWithOneIconElement> buttonList4 = anchorV4CommentDisplay.getCommentTags().getButtonList();
            if (buttonList4 != null) {
                Iterator<T> it2 = buttonList4.iterator();
                int i4 = 0;
                while (it2.hasNext()) {
                    it2.next();
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    C326810Ckm c326810Ckm5 = C326810Ckm.LIZ;
                    AnchorV4VM anchorV4VM8 = c324000CgF.B;
                    c326810Ckm5.getClass();
                    AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ5 = C326810Ckm.LIZIZ(anchorV4VM8);
                    if (anchorV4TrackerImplLIZIZ5 != null && C0D1R.LIZ(c324000CgF.d)) {
                        Pair[] pairArr5 = new Pair[8];
                        pairArr5[0] = TuplesKt.to("page_name", "product_detail");
                        AnchorV4CommentMeta anchorV4CommentMeta16 = c324000CgF.C;
                        pairArr5[1] = TuplesKt.to("word_name", C337620D5h.LJIIIZ((anchorV4CommentMeta16 == null || (trackMeta13 = anchorV4CommentMeta16.getTrackMeta()) == null || (listLJ = trackMeta13.LJ()) == null) ? null : listLJ.get(i4)));
                        pairArr5[2] = TuplesKt.to("word_order", String.valueOf(i4));
                        AnchorV4CommentMeta anchorV4CommentMeta17 = c324000CgF.C;
                        pairArr5[3] = TuplesKt.to("comment_num", C337620D5h.LJIIIZ((anchorV4CommentMeta17 == null || (trackMeta12 = anchorV4CommentMeta17.getTrackMeta()) == null || (listLJFF = trackMeta12.LJFF()) == null) ? null : listLJFF.get(i4)));
                        AnchorV4CommentMeta anchorV4CommentMeta18 = c324000CgF.C;
                        pairArr5[4] = TuplesKt.to("if_positive", C337620D5h.LJIIIZ((anchorV4CommentMeta18 == null || (trackMeta11 = anchorV4CommentMeta18.getTrackMeta()) == null || (listLJII = trackMeta11.LJII()) == null) ? null : listLJII.get(i4)));
                        pairArr5[5] = TuplesKt.to("user_comment_level", lLJIJI2);
                        AnchorV4CommentMeta anchorV4CommentMeta19 = c324000CgF.C;
                        pairArr5[6] = TuplesKt.to("comment_module", (anchorV4CommentMeta19 == null || (trackMeta10 = anchorV4CommentMeta19.getTrackMeta()) == null) ? null : trackMeta10.LJIIJ());
                        AnchorV4CommentMeta anchorV4CommentMeta20 = c324000CgF.C;
                        pairArr5[7] = TuplesKt.to("with_same_comment", (anchorV4CommentMeta20 == null || (trackMeta9 = anchorV4CommentMeta20.getTrackMeta()) == null) ? null : trackMeta9.LJIJJLI());
                        anchorV4TrackerImplLIZIZ5.LIZLLL = MapsKt__MapsKt.mapOf(pairArr5);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("comment_tags_");
                        sb2.append(i4);
                        anchorV4TrackerImplLIZIZ5.LIZ("comment_key_word_show", false, StringBuilderCache.release(sb2), false, null);
                    }
                    i4 = i5;
                }
            }
        }
        TagsScrollBoxComponent otherGoodsReviewTags = anchorV4CommentDisplay.getOtherGoodsReviewTags();
        if (otherGoodsReviewTags != null && (buttonList = otherGoodsReviewTags.getButtonList()) != null && (!buttonList.isEmpty()) && (buttonList2 = anchorV4CommentDisplay.getOtherGoodsReviewTags().getButtonList()) != null) {
            Iterator<T> it3 = buttonList2.iterator();
            int i6 = 0;
            while (it3.hasNext()) {
                it3.next();
                int i7 = i6 + 1;
                if (i6 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C326810Ckm c326810Ckm6 = C326810Ckm.LIZ;
                AnchorV4VM anchorV4VM9 = c324000CgF.B;
                c326810Ckm6.getClass();
                AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ6 = C326810Ckm.LIZIZ(anchorV4VM9);
                if (anchorV4TrackerImplLIZIZ6 != null && C0D1R.LIZ(c324000CgF.q)) {
                    Pair[] pairArr6 = new Pair[5];
                    pairArr6[0] = TuplesKt.to("page_name", "product_detail");
                    AnchorV4CommentMeta anchorV4CommentMeta21 = c324000CgF.C;
                    pairArr6[1] = TuplesKt.to("word_name", C337620D5h.LJIIIZ((anchorV4CommentMeta21 == null || (trackMeta8 = anchorV4CommentMeta21.getTrackMeta()) == null || (listLJIILJJIL = trackMeta8.LJIILJJIL()) == null) ? null : listLJIILJJIL.get(i6)));
                    pairArr6[2] = TuplesKt.to("word_order", String.valueOf(i6));
                    AnchorV4CommentMeta anchorV4CommentMeta22 = c324000CgF.C;
                    pairArr6[3] = TuplesKt.to("comment_num", C337620D5h.LJIIIZ((anchorV4CommentMeta22 == null || (trackMeta7 = anchorV4CommentMeta22.getTrackMeta()) == null || (listLJIILL = trackMeta7.LJIILL()) == null) ? null : listLJIILL.get(i6)));
                    AnchorV4CommentMeta anchorV4CommentMeta23 = c324000CgF.C;
                    pairArr6[4] = TuplesKt.to("if_positive", C337620D5h.LJIIIZ((anchorV4CommentMeta23 == null || (trackMeta6 = anchorV4CommentMeta23.getTrackMeta()) == null || (listLJIIZILJ = trackMeta6.LJIIZILJ()) == null) ? null : listLJIIZILJ.get(i6)));
                    anchorV4TrackerImplLIZIZ6.LIZLLL = MapsKt__MapsKt.mapOf(pairArr6);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("other_goods_review_tags_");
                    sb3.append(i6);
                    anchorV4TrackerImplLIZIZ6.LIZ("comment_key_word_show", false, StringBuilderCache.release(sb3), false, null);
                }
                i6 = i7;
            }
        }
        if (anchorV4CommentDisplay.getKolReviewTitle() != null) {
            C326810Ckm c326810Ckm7 = C326810Ckm.LIZ;
            AnchorV4VM anchorV4VM10 = c324000CgF.B;
            c326810Ckm7.getClass();
            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ7 = C326810Ckm.LIZIZ(anchorV4VM10);
            if (anchorV4TrackerImplLIZIZ7 != null && C0D1R.LIZ(c324000CgF.u)) {
                Pair[] pairArr7 = new Pair[2];
                AnchorV4CommentMeta anchorV4CommentMeta24 = c324000CgF.C;
                if (anchorV4CommentMeta24 == null || (businessMeta6 = anchorV4CommentMeta24.getBusinessMeta()) == null || (kolReviewVideoId = businessMeta6.getKolReviewVideoId()) == null) {
                    kolReviewVideoId = "";
                }
                pairArr7[0] = TuplesKt.to("video_id", kolReviewVideoId);
                AnchorV4CommentMeta anchorV4CommentMeta25 = c324000CgF.C;
                pairArr7[1] = TuplesKt.to("goods_author_id", String.valueOf((anchorV4CommentMeta25 == null || (businessMeta5 = anchorV4CommentMeta25.getBusinessMeta()) == null) ? null : Long.valueOf(businessMeta5.getKolReviewAuthorId())));
                anchorV4TrackerImplLIZIZ7.LIZLLL = MapsKt__MapsKt.mapOf(pairArr7);
                anchorV4TrackerImplLIZIZ7.LIZ("goods_video_entrance_show", false, "", false, null);
            }
        }
        if (anchorV4CommentDisplay.getAskAroundTitle() != null) {
            C326810Ckm c326810Ckm8 = C326810Ckm.LIZ;
            AnchorV4VM anchorV4VM11 = c324000CgF.B;
            c326810Ckm8.getClass();
            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ8 = C326810Ckm.LIZIZ(anchorV4VM11);
            if (anchorV4TrackerImplLIZIZ8 != null && C0D1R.LIZ(c324000CgF.l)) {
                Pair[] pairArr8 = new Pair[4];
                pairArr8[0] = TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI");
                pairArr8[1] = TuplesKt.to("page_name", "product_detail");
                AnchorV4CommentMeta anchorV4CommentMeta26 = c324000CgF.C;
                pairArr8[2] = TuplesKt.to("question_num", Integer.valueOf(C337620D5h.LJI((anchorV4CommentMeta26 == null || (trackMeta5 = anchorV4CommentMeta26.getTrackMeta()) == null) ? null : Integer.valueOf(trackMeta5.LJIIL()))));
                AnchorV4VM anchorV4VM12 = c324000CgF.B;
                pairArr8[3] = TuplesKt.to("product_id", C337620D5h.LJIIIZ((anchorV4VM12 == null || (commonMetaBl12 = anchorV4VM12.bl1()) == null) ? null : commonMetaBl12.getProductId()));
                anchorV4TrackerImplLIZIZ8.LIZLLL = MapsKt__MapsKt.mapOf(pairArr8);
                anchorV4TrackerImplLIZIZ8.LIZ("show_askaround_module", false, "", false, null);
            }
        }
        List<LongContentLabelComponent> askAroundItems = anchorV4CommentDisplay.getAskAroundItems();
        if ((askAroundItems == null || askAroundItems.isEmpty()) ? false : true) {
            LongContentLabelComponent longContentLabelComponent = (LongContentLabelComponent) CollectionsKt___CollectionsKt.firstOrNull((List) anchorV4CommentDisplay.getAskAroundItems());
            if (!Intrinsics.areEqual((longContentLabelComponent == null || (action = longContentLabelComponent.getAction()) == null || (meta3 = action.getMeta()) == null || (jSONObjectLJIJI3 = C337620D5h.LJIJI(meta3)) == null) ? null : jSONObjectLJIJI3.optString("index"), "askaround")) {
                int i8 = 0;
                for (Object obj5 : anchorV4CommentDisplay.getAskAroundItems()) {
                    int i9 = i8 + 1;
                    if (i8 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    LongContentLabelComponent longContentLabelComponent2 = (LongContentLabelComponent) obj5;
                    C326810Ckm c326810Ckm9 = C326810Ckm.LIZ;
                    AnchorV4VM anchorV4VM13 = c324000CgF.B;
                    c326810Ckm9.getClass();
                    AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ9 = C326810Ckm.LIZIZ(anchorV4VM13);
                    if (anchorV4TrackerImplLIZIZ9 != null && C0D1R.LIZ(c324000CgF.f1462m)) {
                        Pair[] pairArr9 = new Pair[6];
                        pairArr9[0] = TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI");
                        pairArr9[1] = TuplesKt.to("page_name", "product_detail");
                        pairArr9[2] = TuplesKt.to("askaround_module", "question");
                        AnchorV4CommentMeta anchorV4CommentMeta27 = c324000CgF.C;
                        pairArr9[3] = TuplesKt.to("question_id", Long.valueOf(C337620D5h.LJII((anchorV4CommentMeta27 == null || (trackMeta4 = anchorV4CommentMeta27.getTrackMeta()) == null || (listLJIIJJI = trackMeta4.LJIIJJI()) == null) ? null : (Long) CollectionsKt___CollectionsKt.getOrNull(listLJIIJJI, i8))));
                        AnchorV4VM anchorV4VM14 = c324000CgF.B;
                        pairArr9[4] = TuplesKt.to("product_id", C337620D5h.LJIIIZ((anchorV4VM14 == null || (commonMetaBl1 = anchorV4VM14.bl1()) == null) ? null : commonMetaBl1.getProductId()));
                        pairArr9[5] = TuplesKt.to("question_rank", Integer.valueOf(i9));
                        anchorV4TrackerImplLIZIZ9.LIZLLL = MapsKt__MapsKt.mapOf(pairArr9);
                        Action action2 = longContentLabelComponent2.getAction();
                        anchorV4TrackerImplLIZIZ9.LIZ("single_askaround_show", false, (action2 == null || (meta2 = action2.getMeta()) == null || (jSONObjectLJIJI2 = C337620D5h.LJIJI(meta2)) == null) ? null : jSONObjectLJIJI2.optString("index"), false, null);
                    }
                    i8 = i9;
                }
            }
        }
        List<KolReviewElement> kolReviewList = anchorV4CommentDisplay.getKolReviewList();
        if ((kolReviewList == null || kolReviewList.isEmpty()) ? false : true) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (anchorV4CommentMeta != null && (businessMeta4 = anchorV4CommentMeta.getBusinessMeta()) != null && (kolAwemeIdList2 = businessMeta4.getKolAwemeIdList()) != null) {
                int i10 = 0;
                for (Object obj6 : kolAwemeIdList2) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    linkedHashMap.put(String.valueOf(i11), obj6);
                    i10 = i11;
                }
            }
            C326810Ckm c326810Ckm10 = C326810Ckm.LIZ;
            AnchorV4VM anchorV4VM15 = c324000CgF.B;
            c326810Ckm10.getClass();
            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ10 = C326810Ckm.LIZIZ(anchorV4VM15);
            if (anchorV4TrackerImplLIZIZ10 != null && C0D1R.LIZ(c324000CgF.z)) {
                Pair[] pairArr10 = new Pair[4];
                pairArr10[0] = TuplesKt.to("video_info", linkedHashMap);
                pairArr10[1] = TuplesKt.to("kol_video_cnt", Integer.valueOf(C337620D5h.LJI(Integer.valueOf(anchorV4CommentDisplay.getKolReviewList().size()))));
                pairArr10[2] = TuplesKt.to("kol_all_video_cnt", Integer.valueOf(C337620D5h.LJI((anchorV4CommentMeta == null || (trackMeta3 = anchorV4CommentMeta.getTrackMeta()) == null) ? null : Integer.valueOf(trackMeta3.LJIIIZ()))));
                pairArr10[3] = TuplesKt.to("video_group_type", (anchorV4CommentMeta == null || (trackMeta2 = anchorV4CommentMeta.getTrackMeta()) == null) ? null : trackMeta2.LJIJJ());
                anchorV4TrackerImplLIZIZ10.LIZLLL = MapsKt__MapsKt.mapOf(pairArr10);
                anchorV4TrackerImplLIZIZ10.LIZ("kol_video_group_show", false, "", false, null);
            }
        }
        List<KolReviewElement> kolReviewList2 = anchorV4CommentDisplay.getKolReviewList();
        if (kolReviewList2 == null || kolReviewList2.isEmpty()) {
            return;
        }
        int i12 = 0;
        for (Object obj7 : anchorV4CommentDisplay.getKolReviewList()) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            KolReviewElement kolReviewElement = (KolReviewElement) obj7;
            if (anchorV4CommentMeta == null || (businessMeta3 = anchorV4CommentMeta.getBusinessMeta()) == null || (kolAwemeIdList = businessMeta3.getKolAwemeIdList()) == null || (orNull = CollectionsKt___CollectionsKt.getOrNull(kolAwemeIdList, i12)) == null) {
                orNull = "";
            }
            if (anchorV4CommentMeta == null || (businessMeta2 = anchorV4CommentMeta.getBusinessMeta()) == null || (kolAuthorIdList = businessMeta2.getKolAuthorIdList()) == null || (orNull2 = CollectionsKt___CollectionsKt.getOrNull(kolAuthorIdList, i12)) == null) {
                orNull2 = "";
            }
            if (anchorV4CommentMeta == null || (businessMeta = anchorV4CommentMeta.getBusinessMeta()) == null || (kolVideoTypeList = businessMeta.getKolVideoTypeList()) == null || (orNull3 = CollectionsKt___CollectionsKt.getOrNull(kolVideoTypeList, i12)) == null) {
                orNull3 = "";
            }
            String elementType = kolReviewElement.getElementType();
            C326810Ckm c326810Ckm11 = C326810Ckm.LIZ;
            AnchorV4VM anchorV4VM16 = c324000CgF.B;
            c326810Ckm11.getClass();
            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ11 = C326810Ckm.LIZIZ(anchorV4VM16);
            if (anchorV4TrackerImplLIZIZ11 != null && C0D1R.LIZ(c324000CgF.f1463t)) {
                Pair[] pairArr11 = new Pair[6];
                pairArr11[0] = TuplesKt.to("kol_video_id", orNull);
                pairArr11[1] = TuplesKt.to("kol_video_rank", Integer.valueOf(i13));
                pairArr11[2] = TuplesKt.to("kol_author_id", orNull2);
                pairArr11[3] = TuplesKt.to("kol_video_type", elementType);
                pairArr11[4] = TuplesKt.to("kol_all_video_cnt", Integer.valueOf(C337620D5h.LJI((anchorV4CommentMeta == null || (trackMeta = anchorV4CommentMeta.getTrackMeta()) == null) ? null : Integer.valueOf(trackMeta.LJIIIZ()))));
                pairArr11[5] = TuplesKt.to("video_type", orNull3);
                anchorV4TrackerImplLIZIZ11.LIZLLL = MapsKt__MapsKt.mapOf(pairArr11);
                Action action3 = kolReviewElement.getAction();
                anchorV4TrackerImplLIZIZ11.LIZ("kol_video_show", false, (action3 == null || (meta = action3.getMeta()) == null || (jSONObjectLJIJI = C337620D5h.LJIJI(meta)) == null) ? null : jSONObjectLJIJI.optString("index"), false, null);
            }
            i12 = i13;
        }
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

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder
    public final void onDestroy() {
        C324000CgF c324000CgF;
        View view = this.itemView;
        if ((view instanceof C324000CgF) && (c324000CgF = (C324000CgF) view) != null) {
            c324000CgF.g.getClass();
        }
        super.onDestroy();
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder
    public final void onPause() {
        C324000CgF c324000CgF;
        View view = this.itemView;
        if ((view instanceof C324000CgF) && (c324000CgF = (C324000CgF) view) != null) {
            c324000CgF.g.getClass();
        }
        super.onPause();
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder
    public final void onResume() {
        C324000CgF c324000CgF;
        super.onResume();
        View view = this.itemView;
        if ((view instanceof C324000CgF) && (c324000CgF = (C324000CgF) view) != null) {
            if (c324000CgF.g.getLocalVisibleRect(new Rect())) {
                if (NetworkUtils.isNetworkAvailable(c324000CgF.getContext())) {
                    c324000CgF.g.getClass();
                    return;
                }
                return;
            }
            c324000CgF.g.getClass();
        }
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(Object obj) {
        C319100CWb item = (C319100CWb) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        this.f = item;
        VisibleLogManager.LIZ(this.c, this, item);
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.voavhs.comment.AnchorV4CommentView");
        ((C324000CgF) view).setActionHub(this);
        View view2 = this.itemView;
        Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.voavhs.comment.AnchorV4CommentView");
        ((C324000CgF) view2).LIZ(item.b, this.e, item.c);
        View view3 = this.itemView;
        Intrinsics.checkNotNull(view3, "null cannot be cast to non-null type android.view.ViewGroup");
        ExtensionsKt.LJ((ViewGroup) view3, this);
    }

    @Override // X.InterfaceC319430CXi
    public final void h0(View view, Action action, Object obj) throws JSONException {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(action, "action");
        ((C324020CgH) this.g.getValue()).h0(view, action, obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C324010CgG(ViewGroup viewGroup, VisibleLogManager logManager, FragmentActivity context, AnchorV4VM viewModel) {
        super(new C324000CgF(viewGroup.getContext()), true);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(logManager, "logManager");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.b = viewGroup;
        this.c = logManager;
        this.d = context;
        this.e = viewModel;
        this.g = LazyKt__LazyJVMKt.lazy(new Function0<C324020CgH>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.comment.AnchorV4CommentVH$clickHandler$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C324020CgH invoke() {
                AnchorV4CommentDisplay anchorV4CommentDisplay;
                C324010CgG c324010CgG = this.this$0;
                AnchorV4VM anchorV4VM = c324010CgG.e;
                C319100CWb c319100CWb = c324010CgG.f;
                AnchorV4CommentMeta anchorV4CommentMeta = null;
                if (c319100CWb != null) {
                    anchorV4CommentDisplay = c319100CWb.b;
                    anchorV4CommentMeta = c319100CWb.c;
                } else {
                    anchorV4CommentDisplay = null;
                }
                return new C324020CgH(anchorV4VM, anchorV4CommentDisplay, anchorV4CommentMeta, c324010CgG.d, anchorV4VM.o);
            }
        });
    }
}
