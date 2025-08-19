package X;

import Y.AComparatorS58S0000000_4;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.service.PadPIPServiceImpl;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeLayoutStrategyExp;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeSupportPiPExp;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.ChapterInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08vS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2315108vS {
    public static final int LIZJ(Boolean bool) {
        return Intrinsics.areEqual(bool, Boolean.TRUE) ? 1 : 0;
    }

    public static final boolean LJFF(Aweme aweme) {
        if (!C1699130uCy.LJIILIIL(aweme) && !C1699130uCy.LJIL(aweme)) {
            return false;
        }
        return true;
    }

    public static final boolean LIZLLL(Aweme aweme) {
        boolean z;
        List<ChapterInfo> moreChapterList;
        if (aweme != null && (moreChapterList = aweme.getMoreChapterList()) != null && !moreChapterList.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public static final boolean LJ(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        Aweme aweme;
        if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null && (aweme = landscapeFeedItem.getAweme()) != null) {
            return aweme.isCopyRightLongVideo();
        }
        return false;
    }

    public static final boolean LJI(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        Aweme aweme;
        if (!LandscapeSupportPiPExp.LIZ() || !(qModel instanceof LandscapeFeedItem) || (landscapeFeedItem = (LandscapeFeedItem) qModel) == null || (aweme = landscapeFeedItem.getAweme()) == null) {
            return false;
        }
        return PadPIPServiceImpl.LIZIZ().LJIJI(aweme);
    }

    public static final boolean LJIIIIZZ(QModel qModel) {
        if (((C2294708sA) LandscapeLayoutStrategyExp.LIZIZ.getValue()).LIZJ() && !LJ(qModel)) {
            return true;
        }
        return false;
    }

    public static final List<ChapterInfo> LIZIZ(Aweme aweme) {
        List<ChapterInfo> moreChapterList;
        if (aweme != null && (moreChapterList = aweme.getMoreChapterList()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : moreChapterList) {
                ChapterInfo chapterInfo = (ChapterInfo) obj;
                if (chapterInfo != null && chapterInfo.timestamp >= 0 && StringUtilsKt.isNonNullOrEmpty(chapterInfo.desc)) {
                    arrayList.add(obj);
                }
            }
            return CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS58S0000000_4(4));
        }
        return null;
    }

    public static final boolean LJII(QModel qModel) {
        if (!(qModel instanceof LandscapeFeedItem)) {
            return false;
        }
        Aweme aweme = ((LandscapeFeedItem) qModel).getAweme();
        if (aweme != null) {
            if (!aweme.isCopyRightLongVideo() && !aweme.isLive() && !C21629519e6.LJJJIL(aweme)) {
                C1697760uAl c1697760uAl = C1697760uAl.LIZIZ;
                if (!c1697760uAl.LJIIL(aweme) || !c1697760uAl.LJI(aweme)) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r8, boolean r9) {
        /*
            java.lang.String r1 = ""
            if (r8 != 0) goto L5
            return r1
        L5:
            r7 = 0
            if (r9 == 0) goto L46
            java.lang.String r2 = r8.getDesc()
            if (r2 == 0) goto L25
            java.lang.String r3 = "\n"
            java.lang.String r4 = ""
            r5 = 0
            r6 = 4
            java.lang.String r0 = kotlin.text.StringsKt.replace$default(r2, r3, r4, r5, r6, r7)
            if (r0 == 0) goto L25
            java.lang.CharSequence r0 = kotlin.text.StringsKt.trim(r0)
            java.lang.String r0 = r0.toString()
        L22:
            if (r0 == 0) goto L25
            r1 = r0
        L25:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto L45
            com.ss.android.ugc.aweme.profile.model.User r0 = r8.getAuthor()
            if (r0 == 0) goto L45
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r0.getNickname()
            r1.append(r0)
            java.lang.String r0 = "的视频"
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L45:
            return r1
        L46:
            java.lang.String r0 = r8.getDesc()
            if (r0 == 0) goto L25
            java.lang.CharSequence r0 = kotlin.text.StringsKt.trim(r0)
            java.lang.String r0 = r0.toString()
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2315108vS.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, boolean):java.lang.String");
    }
}
