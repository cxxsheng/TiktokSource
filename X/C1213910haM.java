package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.screenshot_panel.config.ScreenshotPanelConfig;
import com.ss.android.ugc.aweme.feed.screenshot_panel.framework.ScreenshotPopupItemKey;
import com.ss.android.ugc.aweme.feed.screenshot_panel.framework.ScreenshotSharePanelFragmentImpl;
import com.ss.android.ugc.aweme.feed.screenshot_panel.popup_item.base.ScreenshotPopupItemModel;
import com.ss.android.ugc.aweme.feed.screenshot_panel.popup_item.biz.SSPPublishItemModel$saveBitmap$1;
import com.ss.android.ugc.aweme.feed.screenshot_panel.utils.ScreenshotPanelTracker;
import com.ss.android.ugc.aweme.feed.search_picture.ab.VSearchTextConfigScreenShoot;
import com.ss.android.ugc.aweme.feed.search_picture.ab.VisionSearchLongPressTextStrategyForScreenshot;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.VisualSearchStructV3;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS6S1300100_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0haM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1213910haM {
    public static ScreenshotPopupItemModel LIZ(ScreenshotPanelConfig.ItemConfig item, final C1213760ha7 sContext) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        String key = item.getKey();
        if (Intrinsics.areEqual(key, ScreenshotPopupItemKey.SHARE.getKey())) {
            return new ScreenshotPopupItemModel(sContext) { // from class: X.0haG
                public final Drawable LJFF;

                @Override // com.ss.android.ugc.aweme.feed.screenshot_panel.popup_item.base.ScreenshotPopupItemModel
                public final Drawable LIZIZ() {
                    return this.LJFF;
                }

                @Override // com.ss.android.ugc.aweme.feed.screenshot_panel.popup_item.base.ScreenshotPopupItemModel
                public final void LIZLLL(C1213670hZy c1213670hZy) {
                    LIZ(new Runnable() { // from class: X.0haF
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            FragmentActivity fragmentActivity;
                            C1213850haG c1213850haG = this.a;
                            C1213760ha7 c1213760ha7 = c1213850haG.LIZ;
                            Activity activity = c1213760ha7.LIZ;
                            if (activity instanceof FragmentActivity) {
                                fragmentActivity = (FragmentActivity) activity;
                            } else {
                                fragmentActivity = null;
                            }
                            if (fragmentActivity != null) {
                                C1214000haV c1214000haV = ScreenshotSharePanelFragmentImpl.Companion;
                                String str = c1213760ha7.LIZIZ;
                                c1214000haV.getClass();
                                C1214000haV.LIZ(fragmentActivity, str, false);
                                ScreenshotPanelTracker screenshotPanelTracker = ScreenshotPanelTracker.INSTANCE;
                                Aweme aweme = c1213850haG.LJ;
                                C1213760ha7 c1213760ha72 = c1213850haG.LIZ;
                                ScreenshotPanelTracker.LIZJ(screenshotPanelTracker, aweme, c1213760ha72.LIZLLL, c1213760ha72.LJ, 16);
                            }
                            C1213760ha7 c1213760ha73 = this.a.LIZ;
                            c1213760ha73.LJII = false;
                            Function0<Unit> function0 = c1213760ha73.LJI;
                            if (function0 != null) {
                                function0.invoke();
                            }
                        }
                    });
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(sContext);
                    Intrinsics.checkNotNullParameter(sContext, "sContext");
                    this.LJFF = DrawableDslKt.tintDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZLLL, R.color.__res_0x7f0601ad), ContextCompat.getDrawable(this.LIZLLL, R.drawable.__res_0x7f082b0a));
                }
            };
        }
        if (Intrinsics.areEqual(key, ScreenshotPopupItemKey.SHARE_INSIDE.getKey())) {
            return new ScreenshotPopupItemModel(sContext) { // from class: X.0haD
                public final Drawable LJFF;

                @Override // com.ss.android.ugc.aweme.feed.screenshot_panel.popup_item.base.ScreenshotPopupItemModel
                public final Drawable LIZIZ() {
                    return this.LJFF;
                }

                @Override // com.ss.android.ugc.aweme.feed.screenshot_panel.popup_item.base.ScreenshotPopupItemModel
                public final void LIZLLL(C1213670hZy c1213670hZy) {
                    LIZ(new Runnable() { // from class: X.0haE
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            FragmentActivity fragmentActivity;
                            C1213820haD c1213820haD = this.a;
                            C1213760ha7 c1213760ha7 = c1213820haD.LIZ;
                            Activity activity = c1213760ha7.LIZ;
                            if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
                                C1214000haV c1214000haV = ScreenshotSharePanelFragmentImpl.Companion;
                                String str = c1213760ha7.LIZIZ;
                                c1214000haV.getClass();
                                C1214000haV.LIZ(fragmentActivity, str, true);
                                ScreenshotPanelTracker screenshotPanelTracker = ScreenshotPanelTracker.INSTANCE;
                                Aweme aweme = c1213820haD.LJ;
                                C1213760ha7 c1213760ha72 = c1213820haD.LIZ;
                                ScreenshotPanelTracker.LIZJ(screenshotPanelTracker, aweme, c1213760ha72.LIZLLL, c1213760ha72.LJ, 24);
                            }
                            C1213760ha7 c1213760ha73 = this.a.LIZ;
                            c1213760ha73.LJII = false;
                            Function0<Unit> function0 = c1213760ha73.LJI;
                            if (function0 != null) {
                                function0.invoke();
                            }
                        }
                    });
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(sContext);
                    Intrinsics.checkNotNullParameter(sContext, "sContext");
                    this.LJFF = DrawableDslKt.tintDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZLLL, R.color.__res_0x7f0601ad), ContextCompat.getDrawable(this.LIZLLL, R.drawable.__res_0x7f082b0a));
                }
            };
        }
        if (Intrinsics.areEqual(key, ScreenshotPopupItemKey.SEARCH.getKey())) {
            return new ScreenshotPopupItemModel(sContext) { // from class: X.0ha0
                public final Drawable LJFF;

                @Override // com.ss.android.ugc.aweme.feed.screenshot_panel.popup_item.base.ScreenshotPopupItemModel
                public final Drawable LIZIZ() {
                    return this.LJFF;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(sContext);
                    Intrinsics.checkNotNullParameter(sContext, "sContext");
                    this.LJFF = ContextCompat.getDrawable(this.LIZLLL, R.drawable.__res_0x7f08143a);
                }

                @Override // com.ss.android.ugc.aweme.feed.screenshot_panel.popup_item.base.ScreenshotPopupItemModel
                public final void LIZLLL(C1213670hZy c1213670hZy) {
                    Boolean boolValueOf;
                    String str;
                    String aid;
                    String str2;
                    String authorUid;
                    FragmentActivity fragmentActivity;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Context context = this.LIZLLL;
                    String str3 = null;
                    if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                        String str4 = this.LIZ.LIZJ;
                        AsyncService asyncServiceFrom = AsyncService.Companion.from(ISearchService.class);
                        asyncServiceFrom.withDialog(fragmentActivity);
                        asyncServiceFrom.execute(new ALambdaS6S1300100_26(c1213670hZy, fragmentActivity, this, jCurrentTimeMillis, str4, 0)).onFailure(AFLambdaS377S0000000_19.get$arr$(338));
                    }
                    ScreenshotPanelTracker screenshotPanelTracker = ScreenshotPanelTracker.INSTANCE;
                    Aweme aweme = this.LJ;
                    C1213760ha7 c1213760ha7 = this.LIZ;
                    String enterFrom = c1213760ha7.LIZLLL;
                    String enterMethod = c1213760ha7.LJ;
                    c1213760ha7.getClass();
                    if (c1213670hZy != null) {
                        boolValueOf = Boolean.valueOf(c1213670hZy.LIZ);
                        str = c1213670hZy.LIZIZ;
                        str3 = c1213670hZy.LIZJ;
                    } else {
                        boolValueOf = null;
                        str = null;
                    }
                    screenshotPanelTracker.getClass();
                    Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                    Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("enter_from", enterFrom);
                    String str5 = "";
                    if (aweme == null || (aid = aweme.getAid()) == null) {
                        aid = "";
                    }
                    linkedHashMap.put("group_id", aid);
                    if (aweme != null && (authorUid = aweme.getAuthorUid()) != null) {
                        str5 = authorUid;
                    }
                    linkedHashMap.put("author_id", str5);
                    linkedHashMap.put("enter_method", enterMethod);
                    linkedHashMap.put("panel_type", "screen_shot");
                    if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                        str2 = ProfileManager.VERSION;
                    } else {
                        str2 = "0";
                    }
                    linkedHashMap.put("is_click_pic", str2);
                    if (str != null) {
                        linkedHashMap.put("words_content", str);
                    }
                    if (str3 != null) {
                        linkedHashMap.put("words_intent", str3);
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("click_search_similar", linkedHashMap, "com.ss.android.ugc.aweme.feed.screenshot_panel.utils.ScreenshotPanelTracker", "com.ss.android.ugc.aweme.feed.screenshot_panel.utils.ScreenshotPanelTracker", "onSimilarProductClick", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "0");
                    Function0<Unit> function0 = this.LIZ.LJI;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            };
        }
        if (Intrinsics.areEqual(key, ScreenshotPopupItemKey.CUSTOMER_SERVICE.getKey())) {
            return new ScreenshotPopupItemModel(sContext) { // from class: X.0haB
                public final Drawable LJFF;

                @Override // com.ss.android.ugc.aweme.feed.screenshot_panel.popup_item.base.ScreenshotPopupItemModel
                public final Drawable LIZIZ() {
                    return this.LJFF;
                }

                @Override // com.ss.android.ugc.aweme.feed.screenshot_panel.popup_item.base.ScreenshotPopupItemModel
                public final void LIZLLL(C1213670hZy c1213670hZy) {
                    LIZ(new Runnable() { // from class: X.0haC
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws UnsupportedEncodingException {
                            String aid;
                            String authorUid;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("&from=screenshot&ss_key=");
                            sb.append(this.a.LIZ.LIZIZ);
                            String strEncode = URLEncoder.encode(StringBuilderCache.release(sb), "utf-8");
                            String strLIZ = ((C1213920haN) ScreenshotPanelConfig.LIZIZ.getValue()).LIZ();
                            if (strLIZ == null) {
                                strLIZ = "aweme://webview?hide_bar=1&hide_nav_bar=1&hide_back=1&hide_back_close=1&hide_back_button=1&bounce_disable=1&disable_bounce=1&disable_bounces=1&should_full_screen=1&url=https%3A%2F%2Flf3-csp.bytetos.com%2Fobj%2Fies-csp-resource%2Fies%2Fsummon_wap%2Fsummon_falcon%2Faweme%2Funite%2Fprod%2Findex.html%3Fapp_id%3D10001%26channel%3D1%26entrance%3DIM1128-487%26trans_status_bar%3D0";
                            }
                            StringBuilder sb2 = new StringBuilder(strLIZ);
                            sb2.insert(sb2.indexOf("?") + 1, "use_xbridge3=1&hybrid_sdk_version=bullet&");
                            sb2.append(strEncode);
                            String string = sb2.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            SmartRouter.buildRoute(this.a.LIZLLL, string).open();
                            ScreenshotPanelTracker screenshotPanelTracker = ScreenshotPanelTracker.INSTANCE;
                            C1213800haB c1213800haB = this.a;
                            Aweme aweme = c1213800haB.LJ;
                            C1213760ha7 c1213760ha7 = c1213800haB.LIZ;
                            String enterFrom = c1213760ha7.LIZLLL;
                            String enterMethod = c1213760ha7.LJ;
                            screenshotPanelTracker.getClass();
                            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put("enter_from", enterFrom);
                            String str = "";
                            if (aweme == null || (aid = aweme.getAid()) == null) {
                                aid = "";
                            }
                            linkedHashMap.put("group_id", aid);
                            if (aweme != null && (authorUid = aweme.getAuthorUid()) != null) {
                                str = authorUid;
                            }
                            linkedHashMap.put("author_id", str);
                            linkedHashMap.put("enter_method", enterMethod);
                            linkedHashMap.put("panel_type", "screen_shot");
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_feedback", linkedHashMap, "com.ss.android.ugc.aweme.feed.screenshot_panel.utils.ScreenshotPanelTracker", "com.ss.android.ugc.aweme.feed.screenshot_panel.utils.ScreenshotPanelTracker", "onFeedbackClick", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "0");
                            Function0<Unit> function0 = this.a.LIZ.LJI;
                            if (function0 != null) {
                                function0.invoke();
                            }
                        }
                    });
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(sContext);
                    Intrinsics.checkNotNullParameter(sContext, "sContext");
                    this.LJFF = DrawableDslKt.tintDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZLLL, R.color.__res_0x7f0601ad), ContextCompat.getDrawable(this.LIZLLL, R.drawable.__res_0x7f082d38));
                }
            };
        }
        if (Intrinsics.areEqual(key, ScreenshotPopupItemKey.REPORT.getKey())) {
            return new ScreenshotPopupItemModel(sContext) { // from class: X.15tF
                public final int LJFF;

                @Override // com.ss.android.ugc.aweme.feed.screenshot_panel.popup_item.base.ScreenshotPopupItemModel
                public final Integer LIZJ() {
                    return Integer.valueOf(this.LJFF);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(sContext);
                    Intrinsics.checkNotNullParameter(sContext, "sContext");
                    this.LJFF = R.drawable.__res_0x7f082c5d;
                }

                @Override // com.ss.android.ugc.aweme.feed.screenshot_panel.popup_item.base.ScreenshotPopupItemModel
                public final void LIZLLL(C1213670hZy c1213670hZy) {
                    Aweme aweme = this.LJ;
                    if (aweme == null) {
                        return;
                    }
                    AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                    if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.isReportEnable()) {
                        ComplianceServiceProvider.reportService().LJIIIZ(C1280360jJX.LIZIZ(this.LIZLLL), C20715515v4.LIZJ(aweme, "long_press", "ad"), aweme);
                    } else {
                        ShareDependService.LIZ.getClass();
                        C1081320e8V.LIZ().LJJL(this.LIZLLL, aweme, 0, "", "");
                    }
                }
            };
        }
        if (Intrinsics.areEqual(key, ScreenshotPopupItemKey.REPOST.getKey())) {
            return new ScreenshotPopupItemModel(sContext) { // from class: X.0ha5
                public final Drawable LJFF;

                @Override // com.ss.android.ugc.aweme.feed.screenshot_panel.popup_item.base.ScreenshotPopupItemModel
                public final Drawable LIZIZ() {
                    return this.LJFF;
                }

                @Override // com.ss.android.ugc.aweme.feed.screenshot_panel.popup_item.base.ScreenshotPopupItemModel
                public final void LIZLLL(C1213670hZy c1213670hZy) {
                    LIZ(new Runnable() { // from class: X.0ha4
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            FragmentActivity fragmentActivity;
                            Integer numValueOf;
                            String aid;
                            String authorUid;
                            C1213740ha5 c1213740ha5 = this.a;
                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(c1213740ha5.LIZ.LIZJ);
                            int statusBarHeight = UIUtils.getStatusBarHeight(c1213740ha5.LIZ.LIZ);
                            int navigationBarHeight = ScreenUtils.getNavigationBarHeight(c1213740ha5.LIZ.LIZ);
                            CommentService.LIZ.getClass();
                            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                            Activity activity = c1213740ha5.LIZ.LIZ;
                            if (activity instanceof FragmentActivity) {
                                fragmentActivity = (FragmentActivity) activity;
                            } else {
                                fragmentActivity = null;
                            }
                            ViewGroup viewGroupLLLI = commentServiceLLLL.LLLI(fragmentActivity);
                            if (viewGroupLLLI != null) {
                                numValueOf = Integer.valueOf(viewGroupLLLI.getHeight());
                            } else {
                                numValueOf = null;
                            }
                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, 0, statusBarHeight, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getWidth(), ((bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getHeight() - statusBarHeight) - navigationBarHeight) - C0G0D.LJI(numValueOf));
                            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.recycle();
                            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new SSPPublishItemModel$saveBitmap$1(c1213740ha5, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, null), 2, null);
                            ScreenshotPanelTracker screenshotPanelTracker = ScreenshotPanelTracker.INSTANCE;
                            C1213740ha5 c1213740ha52 = this.a;
                            Aweme aweme = c1213740ha52.LJ;
                            C1213760ha7 c1213760ha7 = c1213740ha52.LIZ;
                            String enterFrom = c1213760ha7.LIZLLL;
                            String enterMethod = c1213760ha7.LJ;
                            screenshotPanelTracker.getClass();
                            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put("enter_from", enterFrom);
                            String str = "";
                            if (aweme == null || (aid = aweme.getAid()) == null) {
                                aid = "";
                            }
                            linkedHashMap.put("group_id", aid);
                            if (aweme != null && (authorUid = aweme.getAuthorUid()) != null) {
                                str = authorUid;
                            }
                            linkedHashMap.put("author_id", str);
                            linkedHashMap.put("enter_method", enterMethod);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_publish_comment", linkedHashMap, "com.ss.android.ugc.aweme.feed.screenshot_panel.utils.ScreenshotPanelTracker", "com.ss.android.ugc.aweme.feed.screenshot_panel.utils.ScreenshotPanelTracker", "onPublishClick", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;)V", "0");
                            Function0<Unit> function0 = this.a.LIZ.LJI;
                            if (function0 != null) {
                                function0.invoke();
                            }
                        }
                    });
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(sContext);
                    Intrinsics.checkNotNullParameter(sContext, "sContext");
                    this.LJFF = DrawableDslKt.tintDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZLLL, R.color.__res_0x7f0601ad), ContextCompat.getDrawable(this.LIZLLL, R.drawable.__res_0x7f082ff7));
                }
            };
        }
        return null;
    }

    public static String LIZIZ(Context activity, Aweme aweme, String str) {
        C1214040haZ c1214040haZ;
        String strLIZ;
        VisualSearchStructV3 visualSearchStructV3;
        String strLIZIZ;
        String strLIZ2;
        String strLIZJ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        String strLIZIZ2 = VSearchTextConfigScreenShoot.LIZ.LIZIZ(aweme);
        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(strLIZIZ2)) {
            return strLIZIZ2;
        }
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        if ((commentServiceLLLL == null || !commentServiceLLLL.LLJZ(activity)) && (strLIZ = (c1214040haZ = (C1214040haZ) VisionSearchLongPressTextStrategyForScreenshot.LIZIZ.getValue()).LIZ()) != null && strLIZ.length() != 0) {
            if (!c1214040haZ.LIZJ()) {
                return c1214040haZ.LIZ();
            }
            if (aweme != null) {
                String desc = aweme.getDesc();
                if (desc != null) {
                    if (StringsKt__StringsKt.contains$default((CharSequence) desc, (CharSequence) "壁纸", false, 2, (Object) null)) {
                        C1214050haa c1214050haaLIZIZ = c1214040haZ.LIZIZ();
                        if (c1214050haaLIZIZ != null && (strLIZJ = c1214050haaLIZIZ.LIZJ()) != null) {
                            return strLIZJ;
                        }
                        return str;
                    }
                    if (StringsKt__StringsKt.contains$default((CharSequence) desc, (CharSequence) "头像", false, 2, (Object) null)) {
                        C1214050haa c1214050haaLIZIZ2 = c1214040haZ.LIZIZ();
                        if (c1214050haaLIZIZ2 != null && (strLIZ2 = c1214050haaLIZIZ2.LIZ()) != null) {
                            return strLIZ2;
                        }
                        return str;
                    }
                }
                if (aweme != null && (visualSearchStructV3 = aweme.visualSearchInfo) != null && visualSearchStructV3.isEcomImg) {
                    C1214050haa c1214050haaLIZIZ3 = c1214040haZ.LIZIZ();
                    if (c1214050haaLIZIZ3 != null && (strLIZIZ = c1214050haaLIZIZ3.LIZIZ()) != null) {
                        return strLIZIZ;
                    }
                    return str;
                }
            }
            return c1214040haZ.LIZ();
        }
        return str;
    }
}
