package X;

import Y.AComparatorS73S0000000_20;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.poi.anchor.common.ui.MinorTag;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtilsV2;
import com.ss.android.ugc.aweme.poi.model.PoiAnchorContentStruct;
import com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeComment;
import com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeCommentAnchorSuffix;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.AnchorAction;
import com.ss.ugc.aweme.AnchorIconInfo;
import com.ss.ugc.aweme.AnchorTextInfo;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.169o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207709169o extends C207714169t {
    public final MutableLiveData<C16A6> j;
    public C16A6 k;

    public C207709169o() {
        this(QUIModuleBusinessScene.FEED);
    }

    public final String cl1() {
        Aweme aweme = this.d;
        if (aweme == null) {
            return null;
        }
        String str = (String) ((HashMap) C0YR2.LIZLLL(aweme, "life_anchor_entrance_show", this.e)).get("search_params");
        if (TextUtils.equals(str, "") || !TextUtils.equals(this.e, "general_search")) {
            return null;
        }
        return str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C207709169o(QUIModuleBusinessScene scene) {
        super(scene);
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.j = new MutableLiveData<>();
        C16A6 c16a6 = C16A6.LJ;
        this.k = C16AT.LIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    public final C16A4 bl1(String str, PoiTradeGoodsLifeComment goodsInfo) {
        ?? EmptyList;
        boolean z;
        List listSortedWith;
        String str2 = str;
        Intrinsics.checkNotNullParameter(goodsInfo, "goodsInfo");
        ArrayList arrayList = new ArrayList();
        List<PoiAnchorContentStruct> minorTags = goodsInfo.getMinorTags();
        if (minorTags != null && (listSortedWith = CollectionsKt___CollectionsKt.sortedWith(minorTags, new AComparatorS73S0000000_20(3))) != null) {
            Iterator it = listSortedWith.iterator();
            while (it.hasNext()) {
                MinorTag minorTagLIZ = MinorTag.Companion.LIZ((PoiAnchorContentStruct) it.next());
                if (minorTagLIZ != null) {
                    arrayList.add(minorTagLIZ);
                }
            }
        }
        long minorExtendTime = goodsInfo.getMinorExtendTime();
        List<Integer> minorExtendActions = goodsInfo.getMinorExtendActions();
        if (minorExtendActions != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(minorExtendActions, 10));
            Iterator it2 = minorExtendActions.iterator();
            while (it2.hasNext()) {
                EmptyList.add(C16A8.LIZ(((Number) it2.next()).intValue()));
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if ((!arrayList.isEmpty()) && this.a != QUIModuleBusinessScene.FEED_LAYER_MASK) {
            z = true;
        } else {
            z = false;
        }
        if (str2 == null) {
            str2 = "";
        }
        return new C16A4(minorExtendTime, EmptyList, arrayList, str2, z);
    }

    @Override // X.C207714169t
    public final void al1(Aweme aweme, String str, JSONObject jSONObject) {
        CommonAnchorStruct commonAnchorStruct;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        String str2;
        boolean z;
        C16AJ c16aj;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2;
        AnchorAction anchorAction;
        String strCl1;
        String content;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct3;
        AnchorIconInfo anchorIconInfo;
        UrlModel urlModel;
        String str3;
        String str4;
        super.al1(aweme, str, jSONObject);
        if (aweme != null && (commonAnchorStruct = aweme.commonAnchor) != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null && (str2 = commonAnchorBasicInfoStruct.extra) != null) {
            boolean z2 = true;
            if (str2.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                PoiMobUtilsV2.LJIIL(str, 2170, aweme, "CategoryAnchor.update");
                return;
            }
            try {
                PoiTradeGoodsLifeComment poiTradeGoodsLifeComment = (PoiTradeGoodsLifeComment) GsonUtil.fromJson(str2, PoiTradeGoodsLifeComment.class);
                if (poiTradeGoodsLifeComment != null) {
                    CommonAnchorStruct commonAnchorStruct2 = aweme.commonAnchor;
                    String str5 = "";
                    if (commonAnchorStruct2 != null && (commonAnchorBasicInfoStruct3 = commonAnchorStruct2.basicInfo) != null && (anchorIconInfo = commonAnchorBasicInfoStruct3.icon) != null && (urlModel = anchorIconInfo.iconUrl) != null) {
                        AnchorTextInfo anchorTextInfo = commonAnchorBasicInfoStruct3.title;
                        if (anchorTextInfo == null || (str3 = anchorTextInfo.content) == null) {
                            str3 = "";
                        }
                        AnchorTextInfo anchorTextInfo2 = commonAnchorBasicInfoStruct3.desc;
                        if (anchorTextInfo2 == null || (str4 = anchorTextInfo2.content) == null) {
                            str4 = "";
                        }
                        c16aj = new C16AJ(true, str3, str4, urlModel, (C1013310cMo) null, 48);
                    } else {
                        c16aj = null;
                    }
                    C16A4 c16a4Bl1 = bl1(aweme.getAid(), poiTradeGoodsLifeComment);
                    if (poiTradeGoodsLifeComment.getTradeGoodsCommentAnchorSuffix() == null) {
                        z2 = false;
                    }
                    PoiTradeGoodsLifeCommentAnchorSuffix tradeGoodsCommentAnchorSuffix = poiTradeGoodsLifeComment.getTradeGoodsCommentAnchorSuffix();
                    if (tradeGoodsCommentAnchorSuffix != null && (content = tradeGoodsCommentAnchorSuffix.getContent()) != null) {
                        str5 = content;
                    }
                    if (c16aj != null) {
                        this.k = new C16A6(c16aj, c16a4Bl1, str5, z2);
                    }
                    this.j.postValue(this.k);
                    CommonAnchorStruct commonAnchorStruct3 = aweme.commonAnchor;
                    if (commonAnchorStruct3 != null && (commonAnchorBasicInfoStruct2 = commonAnchorStruct3.basicInfo) != null && (anchorAction = commonAnchorBasicInfoStruct2.action) != null && (strCl1 = cl1()) != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(anchorAction.schema);
                        sb.append("&search_params=");
                        sb.append(strCl1);
                        anchorAction.schema = StringBuilderCache.release(sb);
                        return;
                    }
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("goods anchor info not ready, attach aweme is ");
                sb2.append(aweme.getAid());
                throw new IllegalStateException(StringBuilderCache.release(sb2));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.v2.cat.cat3", "u", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "poi suffix parse failed");
                PoiMobUtilsV2.LJIIL(str, 2180, aweme, "CategoryAnchor.update");
                C16A6 c16a6 = C16A6.LJ;
                C16A6 c16a6LIZ = C16A6.LIZ(C16AT.LIZ());
                this.k = c16a6LIZ;
                this.j.postValue(c16a6LIZ);
            }
        }
    }
}
