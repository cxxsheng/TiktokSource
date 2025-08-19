package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.CommonInfo;
import com.ss.android.ugc.aweme.discover.model.DoubleCommonInfo;
import com.ss.android.ugc.aweme.discover.model.MainPictureRegion;
import com.ss.android.ugc.aweme.discover.model.ProductRecommendInfo;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.TagLabel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.common.ECSearchFragment;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.vision.PhotoSearchActivity;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YNF, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YNF {
    public static boolean LJFF(Context context) {
        String searchEntrance;
        PhotoEnterModel photoEnterModel;
        if (C1178790gfi.LIZLLL(context)) {
            C1189180gwT c1189180gwTLIZ = C0YNI.LIZ(context);
            if (c1189180gwTLIZ != null && (photoEnterModel = c1189180gwTLIZ.a) != null) {
                searchEntrance = photoEnterModel.getSearchEntrance();
            } else {
                searchEntrance = null;
            }
            return Intrinsics.areEqual(searchEntrance, "shop_photo_search");
        }
        return false;
    }

    @JvmStatic
    public static String LJII(Context context) {
        SearchEnterParam searchEnterParamLJJJZ;
        String previousPage;
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ == null || (searchEnterParamLJJJZ = iSearchBusinessServiceLIZIZ.LJJJZ(context)) == null || (previousPage = searchEnterParamLJJJZ.getPreviousPage()) == null) {
            return "";
        }
        return previousPage;
    }

    public static String LJIILJJIL(Context context) {
        C1189180gwT c1189180gwTLIZ;
        PhotoEnterModel photoEnterModel;
        if (LJFF(context) && (c1189180gwTLIZ = C0YNI.LIZ(context)) != null && (photoEnterModel = c1189180gwTLIZ.a) != null) {
            return photoEnterModel.getShopId();
        }
        return null;
    }

    @JvmStatic
    public static String LIZIZ(SearchAggregateCommodity searchAggregateCommodity) {
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        String creativeIdStr;
        AwemeRawAd awemeRawAd;
        String creativeIdStr2;
        if (!LJIIZILJ(searchAggregateCommodity) && !LJIJJ(searchAggregateCommodity)) {
            if (!LJIILLIIL(searchAggregateCommodity) || searchAggregateCommodity == null || (awemeRawAd = searchAggregateCommodity.getAwemeRawAd()) == null || (creativeIdStr2 = awemeRawAd.getCreativeIdStr()) == null) {
                return "";
            }
            return creativeIdStr2;
        }
        if (searchAggregateCommodity == null || (aweme = searchAggregateCommodity.getAweme()) == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) == null) {
            return "";
        }
        return creativeIdStr;
    }

    @JvmStatic
    public static String LJIIJ(Context context) {
        String enterSearchFrom;
        if (!C1178790gfi.LIZ(context) && !C1178790gfi.LIZLLL(context)) {
            return "ecommerce";
        }
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null) {
            if (!(context instanceof FragmentActivity)) {
                context = null;
            }
            SearchEnterParam searchEnterParamLJJJZ = iSearchBusinessServiceLIZIZ.LJJJZ(context);
            if (searchEnterParamLJJJZ != null && (enterSearchFrom = searchEnterParamLJJJZ.getEnterSearchFrom()) != null) {
                return enterSearchFrom;
            }
            return "";
        }
        return "";
    }

    @JvmStatic
    public static String LJIIJJI(Context context) {
        Fragment fragment;
        if (!C1178790gfi.LIZ(context)) {
            LinkedList<WeakReference<Fragment>> linkedList = C0YVE.LIZ;
            linkedList.peekLast();
            WeakReference<Fragment> weakReferencePeekLast = linkedList.peekLast();
            if (weakReferencePeekLast != null) {
                fragment = weakReferencePeekLast.get();
                if (fragment != null && fragment.isDetached()) {
                    return "ecom_search_except_search_order_center_shop";
                }
            } else {
                fragment = null;
            }
            if (!(fragment instanceof ECSearchFragment)) {
                return "ecom_search_except_search_order_center_shop";
            }
            return "search_order_center_tab_shop";
        }
        return "search_order_center_tab_shop";
    }

    @JvmStatic
    public static boolean LJIILLIIL(SearchAggregateCommodity searchAggregateCommodity) {
        AwemeRawAd awemeRawAd;
        AwemeRawAd awemeRawAd2;
        if (searchAggregateCommodity != null) {
            awemeRawAd = searchAggregateCommodity.getAwemeRawAd();
        } else {
            awemeRawAd = null;
        }
        if (awemeRawAd == null || searchAggregateCommodity == null || (awemeRawAd2 = searchAggregateCommodity.getAwemeRawAd()) == null || awemeRawAd2.getAdStyleType() != 29 || !C861680XkR.LIZ()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static boolean LJIIZILJ(SearchAggregateCommodity searchAggregateCommodity) {
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ2;
        Aweme aweme2;
        if (searchAggregateCommodity != null && (aweme2 = searchAggregateCommodity.getAweme()) != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
        } else {
            awemeRawAdLIZIZ = null;
        }
        if (awemeRawAdLIZIZ == null || searchAggregateCommodity == null || (aweme = searchAggregateCommodity.getAweme()) == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ2.getAdStyleType() != 26 || !C861680XkR.LIZ()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static boolean LJIJ(SearchAggregateCommodity searchAggregateCommodity) {
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ2;
        Aweme aweme2;
        if (searchAggregateCommodity != null && (aweme2 = searchAggregateCommodity.getAweme()) != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
        } else {
            awemeRawAdLIZIZ = null;
        }
        if (awemeRawAdLIZIZ == null || searchAggregateCommodity == null || (aweme = searchAggregateCommodity.getAweme()) == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ2.getAdStyleType() != 25 || !C861680XkR.LIZ()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static boolean LJIJI(SearchAggregateCommodity searchAggregateCommodity) {
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ2;
        Aweme aweme2;
        if (searchAggregateCommodity != null && (aweme2 = searchAggregateCommodity.getAweme()) != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
        } else {
            awemeRawAdLIZIZ = null;
        }
        if (awemeRawAdLIZIZ == null || searchAggregateCommodity == null || (aweme = searchAggregateCommodity.getAweme()) == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ2.getAdStyleType() != 27 || !C861680XkR.LIZ()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static String LJIJJLI(ProductRecommendInfo productRecommendInfo) {
        DoubleCommonInfo doubleCommonInfos;
        Integer pointType;
        CommonInfo commonInfo;
        Integer pointType2;
        String strValueOf = null;
        if (productRecommendInfo != null && productRecommendInfo.getCommonInfo() != null && productRecommendInfo != null && (commonInfo = productRecommendInfo.getCommonInfo()) != null && (pointType2 = commonInfo.getPointType()) != null) {
            strValueOf = String.valueOf(pointType2.intValue());
        } else if (productRecommendInfo == null) {
            return null;
        }
        if (productRecommendInfo.getDoubleCommonInfos() != null && productRecommendInfo != null && (doubleCommonInfos = productRecommendInfo.getDoubleCommonInfos()) != null && (pointType = doubleCommonInfos.getPointType()) != null) {
            return String.valueOf(pointType.intValue());
        }
        return strValueOf;
    }

    @JvmStatic
    public static String LJIL(ProductRecommendInfo productRecommendInfo) {
        String sellingPtInfo;
        DoubleCommonInfo doubleCommonInfos;
        CommonInfo commonInfo;
        if (productRecommendInfo != null && productRecommendInfo.getCommonInfo() != null && productRecommendInfo != null && (commonInfo = productRecommendInfo.getCommonInfo()) != null) {
            sellingPtInfo = commonInfo.getSellingPtInfo();
        } else {
            sellingPtInfo = null;
            if (productRecommendInfo != null) {
            }
            return sellingPtInfo;
        }
        if (productRecommendInfo.getDoubleCommonInfos() != null) {
            if (productRecommendInfo == null || (doubleCommonInfos = productRecommendInfo.getDoubleCommonInfos()) == null) {
                return null;
            }
            return doubleCommonInfos.getSellingPtInfo();
        }
        return sellingPtInfo;
    }

    @JvmStatic
    public static String LIZ(SearchAggregateCommodity searchAggregateCommodity) {
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        String logExtra;
        AwemeRawAd awemeRawAd;
        String logExtra2;
        Integer resultType;
        if (!LJIIZILJ(searchAggregateCommodity) && !LJIJJ(searchAggregateCommodity)) {
            if ((!LJIILLIIL(searchAggregateCommodity) && (searchAggregateCommodity == null || searchAggregateCommodity.getAwemeRawAd() == null || searchAggregateCommodity == null || (resultType = searchAggregateCommodity.getResultType()) == null || resultType.intValue() != 9 || !C861680XkR.LIZ())) || searchAggregateCommodity == null || (awemeRawAd = searchAggregateCommodity.getAwemeRawAd()) == null || (logExtra2 = awemeRawAd.getLogExtra()) == null) {
                return "";
            }
            return logExtra2;
        }
        if (searchAggregateCommodity == null || (aweme = searchAggregateCommodity.getAweme()) == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (logExtra = awemeRawAdLIZIZ.getLogExtra()) == null) {
            return "";
        }
        return logExtra;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZJ(android.content.Context r4) {
        /*
            com.ss.android.ugc.aweme.settings.SearchTabIndexRollbackSwitchSettings r0 = com.ss.android.ugc.aweme.settings.SearchTabIndexRollbackSwitchSettings.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.settings.SearchTabIndexRollbackSwitchConfig r0 = com.ss.android.ugc.aweme.settings.SearchTabIndexRollbackSwitchSettings.LIZ()
            boolean r0 = r0.getEnable()
            r3 = 0
            if (r0 == 0) goto L5f
            boolean r0 = r4 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L6c
            r1 = r4
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
            if (r1 == 0) goto L6c
            com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel$Companion r0 = com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel r0 = com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel.Companion.LIZIZ(r1)
            if (r0 == 0) goto L6c
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData r0 = r0.tl1()
            if (r0 == 0) goto L6c
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L6c
            int r2 = r0.intValue()
        L36:
            boolean r0 = r4 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L5a
            r1 = r4
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
            if (r1 == 0) goto L5a
            X.0YMq r0 = com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService r0 = X.C877210YMq.LIZIZ()
            if (r0 == 0) goto L5a
            com.ss.android.ugc.aweme.framework.tabfeed.TabFeedManager r0 = r0.LJJJI(r1)
            if (r0 == 0) goto L5a
            com.ss.android.ugc.aweme.framework.tab.TabFeedModel r0 = r0.Zk1(r2)
            if (r0 == 0) goto L5a
            java.lang.String r3 = r0.getTabType()
        L5a:
            java.lang.String r0 = LJJ(r4, r3)
            return r0
        L5f:
            X.0gfN r0 = X.C1178580gfN.LIZ
            com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider r0 = r0.LIZ()
            if (r0 == 0) goto L6c
            int r2 = r0.LJJIJIIJIL()
            goto L36
        L6c:
            r2 = 0
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0YNF.LIZJ(android.content.Context):java.lang.String");
    }

    @JvmStatic
    public static String LJI(SearchAggregateCommodity searchAggregateCommodity) {
        Commodity commodity;
        MainPictureRegion mainPictureRegion;
        List<TagLabel> mainPictureLabels;
        if (searchAggregateCommodity != null && (commodity = searchAggregateCommodity.getCommodity()) != null && (mainPictureRegion = commodity.getMainPictureRegion()) != null && (mainPictureLabels = mainPictureRegion.getMainPictureLabels()) != null) {
            StringBuilder sb = new StringBuilder();
            Iterator<TagLabel> it = mainPictureLabels.iterator();
            while (it.hasNext()) {
                String mainPictureLabel = it.next().getMainPictureLabel();
                if (mainPictureLabel != null) {
                    sb.append(mainPictureLabel);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            if (sb.length() > 0) {
                return sb.substring(0, sb.length() - 1);
            }
            return null;
        }
        return null;
    }

    @JvmStatic
    public static String LJIIIZ(Context context) {
        String enterSearchFrom;
        String enterSearchFrom2;
        PhotoEnterModel photoEnterModel;
        String searchType;
        if (!C1178790gfi.LIZ(context) && !C1178790gfi.LIZLLL(context)) {
            return "ecommerce";
        }
        Context context2 = null;
        if (context instanceof PhotoSearchActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) context;
            C1189180gwT c1189180gwTLIZIZ = C0YNI.LIZIZ(fragmentActivity);
            if (c1189180gwTLIZIZ != null && (photoEnterModel = c1189180gwTLIZIZ.a) != null && (searchType = photoEnterModel.getSearchType()) != null) {
                return searchType;
            }
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ != null) {
                if (!(context instanceof FragmentActivity)) {
                    fragmentActivity = null;
                }
                SearchEnterParam searchEnterParamLJJJZ = iSearchBusinessServiceLIZIZ.LJJJZ(fragmentActivity);
                if (searchEnterParamLJJJZ != null && (enterSearchFrom2 = searchEnterParamLJJJZ.getEnterSearchFrom()) != null) {
                    return enterSearchFrom2;
                }
                return "";
            }
            return "";
        }
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ2 = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ2 == null) {
            return "";
        }
        if (context instanceof FragmentActivity) {
            context2 = context;
        }
        SearchEnterParam searchEnterParamLJJJZ2 = iSearchBusinessServiceLIZIZ2.LJJJZ(context2);
        if (searchEnterParamLJJJZ2 != null && (enterSearchFrom = searchEnterParamLJJJZ2.getEnterSearchFrom()) != null) {
            return enterSearchFrom;
        }
        return "";
    }

    @JvmStatic
    public static String LJIILL(SearchAggregateCommodity searchAggregateCommodity) {
        Integer resultType;
        if (searchAggregateCommodity != null && (resultType = searchAggregateCommodity.getResultType()) != null) {
            if (resultType.intValue() == 1) {
                return "commodity";
            }
            if (resultType.intValue() == 2) {
                return UGCMonitor.TYPE_VIDEO;
            }
            if (resultType.intValue() == 3) {
                return "ec_video";
            }
            if (resultType.intValue() == 4) {
                return "ec_seed";
            }
            if (resultType.intValue() == 5) {
                return "ec_hastag";
            }
            if (resultType.intValue() == 6) {
                return "live_ing";
            }
            if (resultType.intValue() == 8) {
                return "my_order";
            }
            if (resultType.intValue() == 21) {
                return "live_replay";
            }
            if (resultType.intValue() == 41) {
                return "aweme_image";
            }
            return "";
        }
        return "";
    }

    @JvmStatic
    public static boolean LJIJJ(SearchAggregateCommodity searchAggregateCommodity) {
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        Aweme aweme2;
        if (searchAggregateCommodity != null && (aweme2 = searchAggregateCommodity.getAweme()) != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
        } else {
            awemeRawAdLIZIZ = null;
        }
        if (awemeRawAdLIZIZ == null || searchAggregateCommodity == null) {
            return false;
        }
        Aweme aweme3 = searchAggregateCommodity.getAweme();
        if (((aweme3 == null || (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme3)) == null || awemeRawAdLIZIZ3.getAdStyleType() != 25) && ((aweme = searchAggregateCommodity.getAweme()) == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ2.getAdStyleType() != 27)) || !C861680XkR.LIZ()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c0 A[RETURN] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZLLL(android.content.Context r5) {
        /*
            java.lang.Class<com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService> r0 = com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService.class
            java.lang.Object r0 = com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt.getOrNull(r0)
            com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService r0 = (com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService) r0
            r2 = 0
            if (r0 == 0) goto Lbd
            com.ss.android.ugc.aweme.search.model.SearchEnterParam r1 = r0.LJJJZ(r5)
        Lf:
            boolean r0 = X.C1178790gfi.LIZIZ(r1)
            r4 = 1
            r3 = 0
            if (r0 == 0) goto L2a
            if (r1 == 0) goto L28
            java.lang.String r1 = r1.getEnterSearchFrom()
        L1d:
            java.lang.String r0 = "hot_search_ecom_full_board"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L2a
            java.lang.String r0 = "search_order_center"
        L27:
            return r0
        L28:
            r1 = r2
            goto L1d
        L2a:
            boolean r0 = X.C1178790gfi.LIZLLL(r5)
            if (r0 == 0) goto L45
            X.0gwT r0 = X.C0YNI.LIZ(r5)
            if (r0 == 0) goto L40
            com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel r0 = r0.a
            if (r0 == 0) goto L40
            java.lang.String r0 = r0.getEnterFrom()
            if (r0 != 0) goto L27
        L40:
            java.lang.String r0 = LIZJ(r5)
            return r0
        L45:
            java.util.LinkedList<java.lang.ref.WeakReference<androidx.fragment.app.Fragment>> r0 = X.C0YVE.LIZ
            r0.peekLast()
            java.lang.Object r0 = r0.peekLast()
            java.lang.ref.Reference r0 = (java.lang.ref.Reference) r0
            if (r0 == 0) goto L7b
            java.lang.Object r1 = r0.get()
            androidx.fragment.app.Fragment r1 = (androidx.fragment.app.Fragment) r1
            if (r1 == 0) goto L7c
            boolean r0 = r1.isDetached()
            if (r0 != r4) goto L7c
        L60:
            boolean r0 = X.C1178790gfi.LIZ(r5)
            if (r0 == 0) goto Lc0
            X.0gwT r0 = X.C0YNI.LIZ(r5)
            if (r0 == 0) goto L76
            com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel r0 = r0.a
            if (r0 == 0) goto L76
            java.lang.String r0 = r0.getEnterFrom()
            if (r0 != 0) goto L27
        L76:
            java.lang.String r0 = LIZJ(r5)
            return r0
        L7b:
            r1 = r2
        L7c:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.search.common.ECSearchFragment
            if (r0 == 0) goto L60
            boolean r0 = r5 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto Lc3
            if (r5 == 0) goto Lc3
            androidx.fragment.app.Fragment r0 = X.C1174180gYH.LIZIZ()
            com.ss.android.ugc.aweme.search.common.tab.ECSearchTabViewModel r0 = X.C2038507rw.LIZ(r0)
            if (r0 == 0) goto La2
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData r0 = r0.Yk1()
            if (r0 == 0) goto La2
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto La2
            int r3 = r0.intValue()
        La2:
            androidx.fragment.app.Fragment r0 = X.C1174180gYH.LIZIZ()
            com.ss.android.ugc.aweme.search.common.tab.ECTabFeedManager r0 = X.C0YNH.LIZ(r0)
            if (r0 == 0) goto Lbb
            com.ss.android.ugc.aweme.framework.tab.TabFeedModel r0 = r0.Yk1(r3)
        Lb0:
            if (r0 == 0) goto Lb6
            java.lang.String r2 = r0.getTabType()
        Lb6:
            java.lang.String r0 = LJJ(r5, r2)
            return r0
        Lbb:
            r0 = r2
            goto Lb0
        Lbd:
            r1 = r2
            goto Lf
        Lc0:
            java.lang.String r0 = "search_ecommerce"
            return r0
        Lc3:
            java.lang.String r0 = ""
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0YNF.LIZLLL(android.content.Context):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x00f5 A[PHI: r0
      0x00f5: PHI (r0v31 java.lang.String) = 
      (r0v16 java.lang.String)
      (r0v18 java.lang.String)
      (r0v20 java.lang.String)
      (r0v22 java.lang.String)
      (r0v24 java.lang.String)
      (r0v26 java.lang.String)
      (r0v28 java.lang.String)
      (r0v30 java.lang.String)
      (r0v33 java.lang.String)
     binds: [B:88:0x00f2, B:80:0x00db, B:72:0x00c4, B:64:0x00ad, B:56:0x0097, B:48:0x0081, B:40:0x006b, B:32:0x0055, B:24:0x003f] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJIIIIZZ(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r4) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0YNF.LJIIIIZZ(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity):java.lang.String");
    }

    public static String LJ(Context context, SearchAggregateCommodity searchAggregateCommodity) {
        PhotoEnterModel photoEnterModel;
        String productId;
        Commodity commodity;
        String gid = null;
        if (!C1178790gfi.LIZLLL(context)) {
            return null;
        }
        C1189180gwT c1189180gwTLIZ = C0YNI.LIZ(context);
        if (c1189180gwTLIZ != null && (photoEnterModel = c1189180gwTLIZ.a) != null && (productId = photoEnterModel.getProductId()) != null) {
            if (searchAggregateCommodity != null && (commodity = searchAggregateCommodity.getCommodity()) != null) {
                gid = commodity.getGid();
            }
            if (Intrinsics.areEqual(gid, productId)) {
                return ProfileManager.VERSION;
            }
            return "0";
        }
        return "0";
    }

    @JvmStatic
    public static String LJIIL(Context context, SearchAggregateCommodity searchAggregateCommodity) {
        String shopId;
        Commodity commodity;
        PhotoEnterModel photoEnterModel;
        if (LJFF(context)) {
            C1189180gwT c1189180gwTLIZ = C0YNI.LIZ(context);
            String shopId2 = null;
            if (c1189180gwTLIZ != null && (photoEnterModel = c1189180gwTLIZ.a) != null) {
                shopId = photoEnterModel.getShopId();
            } else {
                shopId = null;
            }
            if (searchAggregateCommodity != null && (commodity = searchAggregateCommodity.getCommodity()) != null) {
                shopId2 = commodity.getShopId();
            }
            if (Intrinsics.areEqual(shopId, shopId2)) {
                return ProfileManager.VERSION;
            }
            return "0";
        }
        return "0";
    }

    @JvmStatic
    public static String LJIILIIL(Context context, SearchAggregateCommodity searchAggregateCommodity) {
        String shopId;
        Commodity commodity;
        PhotoEnterModel photoEnterModel;
        if (LJFF(context)) {
            C1189180gwT c1189180gwTLIZ = C0YNI.LIZ(context);
            String shopId2 = null;
            if (c1189180gwTLIZ != null && (photoEnterModel = c1189180gwTLIZ.a) != null) {
                shopId = photoEnterModel.getShopId();
            } else {
                shopId = null;
            }
            if (searchAggregateCommodity != null && (commodity = searchAggregateCommodity.getCommodity()) != null) {
                shopId2 = commodity.getShopId();
            }
            if (Intrinsics.areEqual(shopId, shopId2)) {
                return "ec_shop";
            }
            return "ec_more";
        }
        return "ec_more";
    }

    public static String LJJ(Context context, String str) {
        String enterSearchFrom;
        if (Intrinsics.areEqual(str, "shop")) {
            return "search_order_center_tab_shop";
        }
        if (Intrinsics.areEqual(str, "ecom_live")) {
            return "search_order_center_tab_live";
        }
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null) {
            if (!(context instanceof FragmentActivity)) {
                context = null;
            }
            SearchEnterParam searchEnterParamLJJJZ = iSearchBusinessServiceLIZIZ.LJJJZ(context);
            if (searchEnterParamLJJJZ != null && (enterSearchFrom = searchEnterParamLJJJZ.getEnterSearchFrom()) != null) {
                return enterSearchFrom;
            }
            return "";
        }
        return "";
    }
}
