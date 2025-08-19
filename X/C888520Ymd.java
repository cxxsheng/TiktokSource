package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.settings.SearchVsCardNameSettings;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ymd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C888520Ymd {
    public static List LIZJ(List list) {
        if (LiveOuterService.LLLLLLIL().isLiveAvailable()) {
            return list;
        }
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                SearchAggregateCommodity searchAggregateCommodity = (SearchAggregateCommodity) obj;
                Integer resultType = searchAggregateCommodity.getResultType();
                if (resultType == null || resultType.intValue() != 6) {
                    Integer resultType2 = searchAggregateCommodity.getResultType();
                    if (resultType2 == null || resultType2.intValue() != 9) {
                        arrayList.add(obj);
                    }
                }
            }
            return arrayList;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007b  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed r2, java.util.Iterator r3) {
        /*
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "iterator"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.ss.android.ugc.aweme.live.ILiveOuterService r0 = com.ss.android.ugc.aweme.live.LiveOuterService.LLLLLLIL()
            boolean r1 = r0.isLiveAvailable()
            r0 = 1
            if (r1 == 0) goto L16
            return r0
        L16:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.getAweme()
            if (r0 == 0) goto L3e
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.getAweme()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isLive()
            if (r0 != 0) goto L36
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.getAweme()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isVS()
            if (r0 == 0) goto L39
        L36:
            r3.remove()
        L39:
            boolean r0 = r3.hasNext()
            return r0
        L3e:
            int r1 = r2.getFeedType()
            r0 = 29
            if (r1 == r0) goto L7b
            r0 = 40
            if (r1 == r0) goto L7b
            r0 = 46
            if (r1 == r0) goto L7b
            r0 = 61
            if (r1 == r0) goto L7b
            r0 = 70
            if (r1 == r0) goto L7b
            r0 = 100
            if (r1 == r0) goto L7b
            r0 = 65514(0xffea, float:9.1805E-41)
            if (r1 == r0) goto L77
            r0 = 67
            if (r1 == r0) goto L7b
            r0 = 68
            if (r1 == r0) goto L7b
            int r1 = r2.getFeedType()
            r0 = 16777216(0x1000000, float:2.3509887E-38)
            if (r1 <= r0) goto L39
            r0 = 33554432(0x2000000, float:9.403955E-38)
            if (r1 >= r0) goto L39
            LIZ(r2, r3)
            goto L39
        L77:
            LIZ(r2, r3)
            goto L39
        L7b:
            r3.remove()
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C888520Ymd.LIZIZ(com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed, java.util.Iterator):boolean");
    }

    public static void LIZ(SearchMixFeed data, Iterator iterator) {
        String cardTypeName;
        String cardTypeName2;
        String cardTypeName3;
        String cardTypeName4;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(iterator, "iterator");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("feed type : ");
        sb.append(data.getFeedType());
        sb.append(" , card type : ");
        SearchDynamicPatch dynamicPatch = data.getDynamicPatch();
        String cardTypeName5 = null;
        if (dynamicPatch != null) {
            cardTypeName = dynamicPatch.getCardTypeName();
        } else {
            cardTypeName = null;
        }
        sb.append(cardTypeName);
        StringBuilderCache.release(sb);
        SearchDynamicPatch dynamicPatch2 = data.getDynamicPatch();
        if (dynamicPatch2 != null) {
            cardTypeName2 = dynamicPatch2.getCardTypeName();
        } else {
            cardTypeName2 = null;
        }
        if (!Intrinsics.areEqual(cardTypeName2, "aweme_live_lynx")) {
            SearchDynamicPatch dynamicPatch3 = data.getDynamicPatch();
            if (dynamicPatch3 != null) {
                cardTypeName3 = dynamicPatch3.getCardTypeName();
            } else {
                cardTypeName3 = null;
            }
            if (!Intrinsics.areEqual(cardTypeName3, "dyhuodong_sport_live")) {
                SearchDynamicPatch dynamicPatch4 = data.getDynamicPatch();
                if (dynamicPatch4 != null) {
                    cardTypeName4 = dynamicPatch4.getCardTypeName();
                } else {
                    cardTypeName4 = null;
                }
                if (!Intrinsics.areEqual(cardTypeName4, "dyhuodong_sport_playback")) {
                    Object[] objArr = (Object[]) SearchVsCardNameSettings.LIZIZ.getValue();
                    SearchDynamicPatch dynamicPatch5 = data.getDynamicPatch();
                    if (dynamicPatch5 != null) {
                        cardTypeName5 = dynamicPatch5.getCardTypeName();
                    }
                    if (!ArraysKt___ArraysKt.contains((String[]) objArr, cardTypeName5)) {
                        return;
                    }
                }
            }
        }
        iterator.remove();
    }
}
