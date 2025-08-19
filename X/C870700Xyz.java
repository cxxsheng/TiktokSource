package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchUserGuide;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.search.SearchAnchorStruct;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.feed.model.search.SearchViewControlStruct;
import com.ss.android.ugc.aweme.framework.ITabFeed;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBottomBarShowSwitchAB;
import com.ss.android.ugc.aweme.search.smart.api.IFeatureCenter;
import com.ss.ugc.aweme.ChapterInfo;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xyz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C870700Xyz {
    public static final boolean LJIIIIZZ(Context context) {
        GlobalDoodleConfig globalDoodleConfigLJI = LJI(context);
        if (globalDoodleConfigLJI == null || globalDoodleConfigLJI.ugcChallengeScene != 1) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIJ(Aweme aweme) {
        if (aweme != null && aweme.getVideo() != null) {
            return true;
        }
        return false;
    }

    public static final boolean LJIIZILJ(Aweme aweme) {
        if (!LJIILJJIL(aweme) && !C870840XzD.LIZIZ(aweme)) {
            return false;
        }
        return true;
    }

    public static final boolean LJIJ(Aweme aweme) {
        if (!LJIILL(aweme) && !C870840XzD.LIZIZ(aweme)) {
            return false;
        }
        return true;
    }

    public static final String LJFF(Aweme aweme) {
        if (aweme == null) {
            return "";
        }
        if (LJIILL(aweme)) {
            return "video_chapter";
        }
        if (!C870840XzD.LIZIZ(aweme)) {
            return "";
        }
        return "video_notes_v2";
    }

    public static final IFeatureCenter LJII(FragmentActivity fragmentActivity) {
        TabFeedModel tabFeedModelW40;
        ITabFeed iTabFeedYk1;
        if (fragmentActivity != null && (tabFeedModelW40 = C1163990gHq.LIZ(fragmentActivity).w40("general")) != null && (iTabFeedYk1 = C1163990gHq.LIZ(fragmentActivity).Yk1(tabFeedModelW40)) != null) {
            return iTabFeedYk1.getTabFeatureCenter("general");
        }
        return null;
    }

    public static final String LJIIIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        if (aweme.isAd()) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null) {
                return awemeRawAdLIZIZ.getCreativeIdStr();
            }
            return null;
        }
        return aweme.getAid();
    }

    public static final List<ChapterInfo> LJ(Aweme aweme) {
        List<ChapterInfo> list;
        if (aweme != null && (list = aweme.chapterList) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!((ChapterInfo) obj).addByClient) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return null;
    }

    public static final boolean LJIILIIL(Context context) {
        SearchUserGuide searchUserGuide;
        GlobalDoodleConfig globalDoodleConfigLJI = LJI(context);
        if (globalDoodleConfigLJI != null) {
            searchUserGuide = globalDoodleConfigLJI.userGuide;
        } else {
            searchUserGuide = null;
        }
        if (searchUserGuide == null || !C0YWQ.LIZ().getBoolean("search_video_guide_show", true) || !searchUserGuide.showRespGuide) {
            return false;
        }
        return true;
    }

    public static final boolean LJIILJJIL(Aweme aweme) {
        Boolean boolValueOf;
        List<ChapterInfo> list;
        if (aweme != null && (list = aweme.chapterList) != null) {
            boolean z = false;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (AwemeRawAdExtensions.LJIIZILJ(((ChapterInfo) it.next()).searchDesc)) {
                        z = true;
                        break;
                    }
                }
            }
            boolValueOf = Boolean.valueOf(z);
        } else {
            boolValueOf = null;
        }
        return C0G0D.LIZLLL(boolValueOf);
    }

    public static final boolean LJIILL(Aweme aweme) {
        Boolean boolValueOf;
        List<ChapterInfo> listLJ;
        if (aweme != null && (listLJ = LJ(aweme)) != null) {
            boolean z = false;
            if (!listLJ.isEmpty()) {
                Iterator<ChapterInfo> it = listLJ.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (AwemeRawAdExtensions.LJIIZILJ(it.next().searchDesc)) {
                        z = true;
                        break;
                    }
                }
            }
            boolValueOf = Boolean.valueOf(z);
        } else {
            boolValueOf = null;
        }
        return C0G0D.LIZLLL(boolValueOf);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        if (r2 != null) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig LJI(android.content.Context r5) {
        /*
            r4 = 0
            if (r5 == 0) goto L52
            boolean r0 = r5 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L52
            r3 = r5
            androidx.fragment.app.FragmentActivity r3 = (androidx.fragment.app.FragmentActivity) r3
            if (r3 == 0) goto L36
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r3)
            java.lang.Class<X.0XuL> r0 = X.C867820XuL.class
            androidx.lifecycle.ViewModel r0 = r1.get(r0)
            X.0XuL r0 = (X.C867820XuL) r0
            java.lang.String r2 = r0.a
            if (r2 != 0) goto L39
            com.ss.android.ugc.aweme.framework.tabfeed.TabFeedManager r1 = X.C1163990gHq.LIZ(r3)
            X.0gfN r0 = X.C1178580gfN.LIZ
            com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider r0 = r0.LIZ()
            if (r0 == 0) goto L37
            int r0 = r0.LJJIJIIJIL()
        L2c:
            com.ss.android.ugc.aweme.framework.tab.TabFeedModel r0 = r1.al1(r0)
            if (r0 == 0) goto L36
            java.lang.String r2 = r0.tabName
            if (r2 != 0) goto L39
        L36:
            return r4
        L37:
            r0 = -1
            goto L2c
        L39:
            androidx.fragment.app.FragmentActivity r5 = (androidx.fragment.app.FragmentActivity) r5
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r5)
            java.lang.Class<com.ss.android.ugc.aweme.search.model.GlobalDoodleViewModel> r0 = com.ss.android.ugc.aweme.search.model.GlobalDoodleViewModel.class
            androidx.lifecycle.ViewModel r0 = r1.get(r2, r0)
            com.ss.android.ugc.aweme.search.model.GlobalDoodleViewModel r0 = (com.ss.android.ugc.aweme.search.model.GlobalDoodleViewModel) r0
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData r0 = r0.Yk1()
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig r0 = (com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig) r0
            return r0
        L52:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C870700Xyz.LJI(android.content.Context):com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig");
    }

    public static final boolean LJIILLIIL(Aweme aweme) {
        SearchExtraStruct searchExtraStruct;
        String schema;
        SearchAnchorStruct searchAnchorStruct;
        SearchAnchorStruct searchAnchorStruct2;
        SearchViewControlStruct searchViewControlStruct;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        if (!aweme.isEcomAweme()) {
            return false;
        }
        SearchExtraStruct searchExtraStruct2 = aweme.getSearchExtraStruct();
        if (searchExtraStruct2 != null && searchExtraStruct2.getSearchAnchorStruct() != null && ((searchExtraStruct = aweme.getSearchExtraStruct()) == null || (searchViewControlStruct = searchExtraStruct.getSearchViewControlStruct()) == null || !searchViewControlStruct.getHideAllAnchor())) {
            SearchExtraStruct searchExtraStruct3 = aweme.getSearchExtraStruct();
            String rawData = null;
            if (searchExtraStruct3 != null && (searchAnchorStruct2 = searchExtraStruct3.getSearchAnchorStruct()) != null) {
                schema = searchAnchorStruct2.getSchema();
            } else {
                schema = null;
            }
            if (!TextUtils.isEmpty(schema)) {
                SearchExtraStruct searchExtraStruct4 = aweme.getSearchExtraStruct();
                if (searchExtraStruct4 != null && (searchAnchorStruct = searchExtraStruct4.getSearchAnchorStruct()) != null) {
                    rawData = searchAnchorStruct.getRawData();
                }
                if (!TextUtils.isEmpty(rawData)) {
                    return false;
                }
            }
        }
        int i = C013G.LIZ;
        if (i != 2 && i != 3) {
            return false;
        }
        return true;
    }

    public static final void LIZIZ(float f, View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = (int) UIUtils.dip2Px(view.getContext(), f);
        marginLayoutParams.bottomMargin = (int) UIUtils.dip2Px(view.getContext(), 0.0f);
    }

    public static final boolean LJIIL(Aweme aweme, String eventType) {
        Integer num;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (!Intrinsics.areEqual(eventType, "playlet")) {
            if (SearchBottomBarShowSwitchAB.LIZ()) {
                SeriesStructV2 seriesStructV2 = aweme.seriesInfo;
                if (seriesStructV2 != null && ((num = seriesStructV2.disableDisplayBar) == null || num.intValue() != 1)) {
                    return true;
                }
            } else if (aweme.seriesInfo != null) {
                return true;
            }
        }
        return false;
    }

    public static final void LIZ(float f, float f2, View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.leftMargin = (int) UIUtils.dip2Px(view.getContext(), f);
        marginLayoutParams.rightMargin = (int) UIUtils.dip2Px(view.getContext(), f2);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJIIJJI(android.content.Context r5, com.ss.android.ugc.aweme.feed.model.Aweme r6, java.lang.String r7) {
        /*
            java.lang.String r0 = "eventType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r1 = r6.getSpotType()
            com.ss.android.ugc.aweme.base.utils.HotSpotRequestType r0 = com.ss.android.ugc.aweme.base.utils.HotSpotRequestType.NORMAL_VIDEO_LIST
            int r0 = r0.getValue()
            r4 = 1
            if (r1 == r0) goto L62
            int r1 = r6.getSpotType()
            com.ss.android.ugc.aweme.base.utils.HotSpotRequestType r0 = com.ss.android.ugc.aweme.base.utils.HotSpotRequestType.HIDDEN_VIDEO
            int r0 = r0.getValue()
            if (r1 == r0) goto L62
            boolean r0 = r6.isHotListAweme()
            if (r0 == 0) goto L62
            r3 = 1
        L25:
            java.lang.String r0 = "trending_detail_subpage"
            boolean r0 = android.text.TextUtils.equals(r7, r0)
            if (r0 == 0) goto L60
            boolean r0 = r6.isHotListAweme()
            if (r0 == 0) goto L60
            r2 = 1
        L34:
            if (r5 == 0) goto L5e
            X.16DV r0 = X.C16DV.LIZ
            r0.getClass()
            boolean r0 = X.C16DV.LJ(r5, r6, r4)
            if (r0 == 0) goto L5e
            r1 = 1
        L42:
            if (r3 == 0) goto L4e
            com.ss.android.ugc.aweme.profile.model.HotListStruct r0 = r6.getHotListStruct()
            if (r0 == 0) goto L5d
            int r0 = r0.disableDisplay
            if (r0 != r4) goto L5d
        L4e:
            if (r2 == 0) goto L5a
            com.ss.android.ugc.aweme.profile.model.HotListStruct r0 = r6.getHotListStruct()
            if (r0 == 0) goto L5d
            int r0 = r0.disableDisplay
            if (r0 != r4) goto L5d
        L5a:
            if (r1 != 0) goto L5d
            r4 = 0
        L5d:
            return r4
        L5e:
            r1 = 0
            goto L42
        L60:
            r2 = 0
            goto L34
        L62:
            r3 = 0
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C870700Xyz.LJIIJJI(android.content.Context, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):boolean");
    }

    public static final void LIZJ(View view, float f, float f2, float f3, float f4, float f5, float f6) {
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = (int) f2;
            layoutParams.height = (int) f;
            view.setPadding((int) f3, (int) f4, (int) f5, (int) f6);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }
}
