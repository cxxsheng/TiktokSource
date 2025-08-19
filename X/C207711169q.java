package X;

import Y.AComparatorS73S0000000_20;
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
import com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsCommentAnchorTags;
import com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeComment;
import com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeCommentAnchorSuffix;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.AnchorIconInfo;
import com.ss.ugc.aweme.AnchorTextInfo;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.169q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207711169q extends C207714169t {
    public final MutableLiveData<C16A5> j;
    public C16A5 k;
    public PoiTradeGoodsLifeComment l;

    public C207711169q() {
        this(QUIModuleBusinessScene.FEED);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C207711169q(QUIModuleBusinessScene scene) {
        super(scene);
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.j = new MutableLiveData<>();
        C16A5 c16a5 = C16A5.LJFF;
        this.k = C16AU.LIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    public final C16A4 bl1(String str, PoiTradeGoodsLifeComment goodsInfo) {
        ?? EmptyList;
        boolean z;
        QUIModuleBusinessScene qUIModuleBusinessScene;
        List listSortedWith;
        String str2 = str;
        Intrinsics.checkNotNullParameter(goodsInfo, "goodsInfo");
        ArrayList arrayList = new ArrayList();
        List<PoiAnchorContentStruct> minorTags = goodsInfo.getMinorTags();
        if (minorTags != null && (listSortedWith = CollectionsKt___CollectionsKt.sortedWith(minorTags, new AComparatorS73S0000000_20(4))) != null) {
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
        if ((!arrayList.isEmpty()) && (qUIModuleBusinessScene = this.a) != QUIModuleBusinessScene.FEED_LAYER_MASK && qUIModuleBusinessScene != QUIModuleBusinessScene.FEED_PLAYER_CTRL) {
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
        JSONObject jSONObject2;
        String content;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2;
        AnchorIconInfo anchorIconInfo;
        UrlModel urlModel;
        String str3;
        String str4;
        String logExtra;
        Object objCreateFailure;
        super.al1(aweme, str, jSONObject);
        if (aweme != null && (commonAnchorStruct = aweme.commonAnchor) != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null && (str2 = commonAnchorBasicInfoStruct.extra) != null) {
            boolean z2 = true;
            if (str2.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                PoiMobUtilsV2.LJIIL(str, 2140, aweme, "GoodsAnchorViewModel.update");
                return;
            }
            try {
                PoiTradeGoodsLifeComment poiTradeGoodsLifeComment = (PoiTradeGoodsLifeComment) GsonUtil.fromJson(str2, PoiTradeGoodsLifeComment.class);
                if (poiTradeGoodsLifeComment != null) {
                    String logExtra2 = poiTradeGoodsLifeComment.getLogExtra();
                    C16AJ c16aj = null;
                    if (logExtra2 != null) {
                        jSONObject2 = new JSONObject(logExtra2);
                    } else {
                        jSONObject2 = null;
                    }
                    this.c = jSONObject2;
                    PoiTradeGoodsCommentAnchorTags tradeGoodsCommentAnchorTags = poiTradeGoodsLifeComment.getTradeGoodsCommentAnchorTags();
                    if (tradeGoodsCommentAnchorTags != null && (logExtra = tradeGoodsCommentAnchorTags.getLogExtra()) != null) {
                        try {
                            objCreateFailure = new JSONObject(logExtra);
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.an.v2.goo.goo17", "u", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = null;
                        }
                    }
                    if (poiTradeGoodsLifeComment.getTradeGoodsCommentAnchorSuffix() == null) {
                        z2 = false;
                    }
                    PoiTradeGoodsLifeCommentAnchorSuffix tradeGoodsCommentAnchorSuffix = poiTradeGoodsLifeComment.getTradeGoodsCommentAnchorSuffix();
                    if (tradeGoodsCommentAnchorSuffix == null || (content = tradeGoodsCommentAnchorSuffix.getContent()) == null) {
                        content = "";
                    }
                    CommonAnchorStruct commonAnchorStruct2 = aweme.commonAnchor;
                    if (commonAnchorStruct2 != null && (commonAnchorBasicInfoStruct2 = commonAnchorStruct2.basicInfo) != null && (anchorIconInfo = commonAnchorBasicInfoStruct2.icon) != null && (urlModel = anchorIconInfo.iconUrl) != null) {
                        AnchorTextInfo anchorTextInfo = commonAnchorBasicInfoStruct2.title;
                        if (anchorTextInfo == null || (str3 = anchorTextInfo.content) == null) {
                            str3 = "";
                        }
                        AnchorTextInfo anchorTextInfo2 = commonAnchorBasicInfoStruct2.desc;
                        if (anchorTextInfo2 == null || (str4 = anchorTextInfo2.content) == null) {
                            str4 = "";
                        }
                        c16aj = new C16AJ(true, str3, str4, urlModel, (C1013310cMo) null, 48);
                    }
                    C16A4 c16a4Bl1 = bl1(aweme.getAid(), poiTradeGoodsLifeComment);
                    if (c16aj != null) {
                        this.k = new C16A5(c16aj, c16a4Bl1, content, z2);
                    }
                    this.j.postValue(this.k);
                    this.l = poiTradeGoodsLifeComment;
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("goods anchor info not ready, attach aweme is ");
                sb.append(aweme.getAid());
                throw new IllegalStateException(StringBuilderCache.release(sb));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.v2.goo.goo17", "u", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "poi suffix parse failed");
                PoiMobUtilsV2.LJIIL(str, 2150, aweme, "GoodsAnchorViewModel.update");
                C16A5 c16a5 = C16A5.LJFF;
                C16A5 c16a5LIZ = C16A5.LIZ(C16AU.LIZ());
                this.k = c16a5LIZ;
                this.j.postValue(c16a5LIZ);
            }
        }
    }
}
