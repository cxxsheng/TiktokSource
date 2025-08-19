package X;

import Y.AComparatorS73S0000000_20;
import android.text.TextUtils;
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
import com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeComment;
import com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeCommentAnchorSuffix;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.169n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207708169n extends C207707169m {
    public final MutableLiveData<C16A6> j;
    public C16A6 k;

    public C207708169n() {
        this(QUIModuleBusinessScene.FEED);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String dl1() {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.d
            r5 = 0
            if (r0 == 0) goto L3e
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r0.getAnchorInfo()
            if (r0 == 0) goto L3e
            java.lang.String r0 = r0.getExtra()
            if (r0 == 0) goto L3e
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L2b
            r1.<init>(r0)     // Catch: java.lang.Exception -> L2b
            java.lang.String r0 = "poi_combo_url"
            java.lang.String r1 = r1.optString(r0)     // Catch: java.lang.Exception -> L2b
            if (r1 == 0) goto L26
            int r0 = r1.length()     // Catch: java.lang.Exception -> L2b
            if (r0 == 0) goto L26
            r0 = 0
            goto L27
        L26:
            r0 = 1
        L27:
            if (r0 == 0) goto L2a
            return r5
        L2a:
            return r1
        L2b:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.p.an.cat.cat5"
            java.lang.String r0 = "gcom15ur"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r1 = "CategoryAnchor"
            java.lang.String r0 = "fetch combo url failed"
            com.ss.android.agilelogger.ALog.e(r1, r0, r4)
        L3e:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C207708169n.dl1():java.lang.String");
    }

    public final String el1() {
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
    public C207708169n(QUIModuleBusinessScene scene) {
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
    public final C16A4 cl1(String str, PoiTradeGoodsLifeComment goodsInfo) {
        ?? EmptyList;
        boolean z;
        List listSortedWith;
        String str2 = str;
        Intrinsics.checkNotNullParameter(goodsInfo, "goodsInfo");
        ArrayList arrayList = new ArrayList();
        List<PoiAnchorContentStruct> minorTags = goodsInfo.getMinorTags();
        if (minorTags != null && (listSortedWith = CollectionsKt___CollectionsKt.sortedWith(minorTags, new AComparatorS73S0000000_20(0))) != null) {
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

    @Override // X.C207707169m
    public final void bl1(Aweme aweme, String str, JSONObject jSONObject) {
        AnchorInfo anchorInfo;
        boolean z;
        C16AJ c16aj;
        String content;
        String strEl1;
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
                PoiMobUtils.LJJIIZI(str, 2170, aweme, "CategoryAnchor.update");
                return;
            }
            try {
                PoiTradeGoodsLifeComment poiTradeGoodsLifeComment = (PoiTradeGoodsLifeComment) GsonUtil.fromJson(extra, PoiTradeGoodsLifeComment.class);
                if (poiTradeGoodsLifeComment != null) {
                    AnchorInfo anchorInfo2 = aweme.getAnchorInfo();
                    if (anchorInfo2 != null) {
                        String titleTag = anchorInfo2.getTitleTag();
                        Intrinsics.checkNotNullExpressionValue(titleTag, "getTitleTag(...)");
                        String title = anchorInfo2.getTitle();
                        Intrinsics.checkNotNullExpressionValue(title, "getTitle(...)");
                        UrlModel icon = anchorInfo2.getIcon();
                        Intrinsics.checkNotNullExpressionValue(icon, "getIcon(...)");
                        c16aj = new C16AJ(true, titleTag, title, icon, C399770FfA.LIZ(anchorInfo), 16);
                    } else {
                        c16aj = null;
                    }
                    C16A4 c16a4Cl1 = cl1(aweme.getAid(), poiTradeGoodsLifeComment);
                    if (poiTradeGoodsLifeComment.getTradeGoodsCommentAnchorSuffix() != null) {
                        z2 = true;
                    }
                    PoiTradeGoodsLifeCommentAnchorSuffix tradeGoodsCommentAnchorSuffix = poiTradeGoodsLifeComment.getTradeGoodsCommentAnchorSuffix();
                    if (tradeGoodsCommentAnchorSuffix == null || (content = tradeGoodsCommentAnchorSuffix.getContent()) == null) {
                        content = "";
                    }
                    if (c16aj != null) {
                        this.k = new C16A6(c16aj, c16a4Cl1, content, z2);
                    }
                    this.j.postValue(this.k);
                    AnchorInfo anchorInfo3 = aweme.getAnchorInfo();
                    if (anchorInfo3 != null && (strEl1 = el1()) != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(anchorInfo3.getOpenUrl());
                        sb.append("&search_params=");
                        sb.append(strEl1);
                        anchorInfo3.setOpenUrl(StringBuilderCache.release(sb));
                        return;
                    }
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("goods anchor info not ready, attach aweme is ");
                sb2.append(aweme.getAid());
                throw new IllegalStateException(StringBuilderCache.release(sb2));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.cat.cat5", "u", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "poi suffix parse failed");
                PoiMobUtils.LJJIIZI(str, 2180, aweme, "CategoryAnchor.update");
                C16A6 c16a6 = C16A6.LJ;
                C16A6 c16a6LIZ = C16A6.LIZ(C16AT.LIZ());
                this.k = c16a6LIZ;
                this.j.postValue(c16a6LIZ);
            }
        }
    }
}
