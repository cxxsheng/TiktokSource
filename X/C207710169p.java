package X;

import Y.AComparatorS73S0000000_20;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.poi.anchor.common.ui.MinorTag;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtils;
import com.ss.android.ugc.aweme.poi.model.PoiAnchorContentStruct;
import com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsCommentAnchorTags;
import com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeComment;
import com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeCommentAnchorSuffix;
import com.ss.android.ugc.aweme.utils.GsonUtil;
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

/* renamed from: X.169p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207710169p extends C207707169m {
    public final MutableLiveData<C16A5> j;
    public C16A5 k;
    public PoiTradeGoodsLifeComment l;

    /* renamed from: m, reason: collision with root package name */
    public JSONObject f4252m;

    public C207710169p() {
        this(QUIModuleBusinessScene.FEED);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C207710169p(QUIModuleBusinessScene scene) {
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
    public final C16A4 cl1(String str, PoiTradeGoodsLifeComment goodsInfo) {
        ?? EmptyList;
        boolean z;
        QUIModuleBusinessScene qUIModuleBusinessScene;
        List listSortedWith;
        String str2 = str;
        Intrinsics.checkNotNullParameter(goodsInfo, "goodsInfo");
        ArrayList arrayList = new ArrayList();
        List<PoiAnchorContentStruct> minorTags = goodsInfo.getMinorTags();
        if (minorTags != null && (listSortedWith = CollectionsKt___CollectionsKt.sortedWith(minorTags, new AComparatorS73S0000000_20(11))) != null) {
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

    @Override // X.C207707169m
    public final void bl1(Aweme aweme, String str, JSONObject jSONObject) {
        AnchorInfo anchorInfo;
        boolean z;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        String content;
        String logExtra;
        Object objCreateFailure;
        super.bl1(aweme, str, jSONObject);
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null) {
            String extra = anchorInfo.getExtra();
            boolean z2 = false;
            if (extra != null && extra.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                PoiMobUtils.LJJIIZI(str, 2140, aweme, "GoodsAnchorViewModel.update");
                return;
            }
            try {
                PoiTradeGoodsLifeComment poiTradeGoodsLifeComment = (PoiTradeGoodsLifeComment) GsonUtil.fromJson(extra, PoiTradeGoodsLifeComment.class);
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
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.an.goo.goo28", "u", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = null;
                        }
                        jSONObject3 = (JSONObject) objCreateFailure;
                    } else {
                        jSONObject3 = null;
                    }
                    this.f4252m = jSONObject3;
                    if (poiTradeGoodsLifeComment.getTradeGoodsCommentAnchorSuffix() != null) {
                        z2 = true;
                    }
                    PoiTradeGoodsLifeCommentAnchorSuffix tradeGoodsCommentAnchorSuffix = poiTradeGoodsLifeComment.getTradeGoodsCommentAnchorSuffix();
                    if (tradeGoodsCommentAnchorSuffix == null || (content = tradeGoodsCommentAnchorSuffix.getContent()) == null) {
                        content = "";
                    }
                    AnchorInfo anchorInfo2 = aweme.getAnchorInfo();
                    if (anchorInfo2 != null) {
                        String titleTag = anchorInfo2.getTitleTag();
                        Intrinsics.checkNotNullExpressionValue(titleTag, "getTitleTag(...)");
                        String title = anchorInfo2.getTitle();
                        Intrinsics.checkNotNullExpressionValue(title, "getTitle(...)");
                        UrlModel icon = anchorInfo2.getIcon();
                        Intrinsics.checkNotNullExpressionValue(icon, "getIcon(...)");
                        c16aj = new C16AJ(true, titleTag, title, icon, C399770FfA.LIZ(anchorInfo), 16);
                    }
                    C16A4 c16a4Cl1 = cl1(aweme.getAid(), poiTradeGoodsLifeComment);
                    if (c16aj != null) {
                        this.k = new C16A5(c16aj, c16a4Cl1, content, z2);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.goo.goo28", "u", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "poi suffix parse failed");
                PoiMobUtils.LJJIIZI(str, 2150, aweme, "GoodsAnchorViewModel.update");
                C16A5 c16a5 = C16A5.LJFF;
                C16A5 c16a5LIZ = C16A5.LIZ(C16AU.LIZ());
                this.k = c16a5LIZ;
                this.j.postValue(c16a5LIZ);
            }
        }
    }
}
