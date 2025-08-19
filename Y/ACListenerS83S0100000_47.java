package Y;

import X.C0XNL;
import X.C1380105Lo;
import X.C2218071Bko;
import X.C2218291BlA;
import X.C2218311BlC;
import X.C2218641Blj;
import X.InterfaceC1087550eIY;
import X.InterfaceC1093650eSO;
import Y.ACListenerS29S0200000_16;
import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.android.ClipboardCompat;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.selection.DuxMultiSelectionPanelView;
import com.bytedance.dux.selection.DuxSelectionPanelItemView;
import com.bytedance.dux.selection.DuxSelectionPanelView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.bullet.SearchNovelPanelFix;
import com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity;
import com.ss.android.ugc.aweme.bullet.VideoTranscodeHelper;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeLog;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeScc;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.CommonShareDialog;
import com.ss.android.ugc.aweme.search.abtest.experiment.NovelTranscodeDefaultEnable;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchLandingPageOptimize;
import com.ss.android.ugc.aweme.search.model.FeedbackItem;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePanelConfig;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class ACListenerS83S0100000_47 implements View.OnClickListener {
    public final int $t;
    public Object l0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
        }
    }

    public ACListenerS83S0100000_47(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$0(ACListenerS83S0100000_47 aCListenerS83S0100000_47, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS83S0100000_47, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS83S0100000_47.class.getName());
            LIZ$0(aCListenerS83S0100000_47, view);
        }
    }

    public static final void onClick$1(ACListenerS83S0100000_47 aCListenerS83S0100000_47, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS83S0100000_47, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS83S0100000_47.class.getName());
            LIZ$1(aCListenerS83S0100000_47, view);
        }
    }

    public static final void onClick$2(ACListenerS83S0100000_47 aCListenerS83S0100000_47, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS83S0100000_47, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS83S0100000_47.class.getName());
            LIZ$2(aCListenerS83S0100000_47, view);
        }
    }

    public static final void onClick$3(ACListenerS83S0100000_47 aCListenerS83S0100000_47, View view) throws Throwable {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS83S0100000_47, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS83S0100000_47.class.getName());
            LIZ$3(aCListenerS83S0100000_47, view);
        }
    }

    public static void LIZ$0(ACListenerS83S0100000_47 aCListenerS83S0100000_47, View view) {
        String strFlattenToShortString;
        SearchView searchView = (SearchView) aCListenerS83S0100000_47.l0;
        String simpleName = null;
        if (view == searchView.e) {
            searchView.LJIILJJIL(false);
            searchView.a.requestFocus();
            searchView.a.setImeVisibility(true);
            View.OnClickListener onClickListener = searchView.w;
            if (onClickListener != null) {
                onClickListener.onClick(searchView);
            }
        } else if (view == searchView.g) {
            searchView.LJ();
        } else if (view == searchView.f) {
            searchView.LJIIIIZZ();
        } else if (view == searchView.h) {
            SearchableInfo searchableInfo = searchView.f5055J;
            if (searchableInfo != null) {
                try {
                    if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                        Intent intent = new Intent(searchView.s);
                        ComponentName searchActivity = searchableInfo.getSearchActivity();
                        if (searchActivity == null) {
                            strFlattenToShortString = null;
                        } else {
                            strFlattenToShortString = searchActivity.flattenToShortString();
                        }
                        intent.putExtra("calling_package", strFlattenToShortString);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(searchView.getContext(), intent);
                    } else if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(searchView.getContext(), searchView.LIZJ(searchView.f5057t, searchableInfo));
                    }
                } catch (ActivityNotFoundException unused) {
                }
            }
        } else if (view == searchView.a) {
            searchView.LIZLLL();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS83S0100000_47.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(StringBuilderCache.release(sb));
            }
        } catch (Exception unused2) {
        }
    }

    public static void LIZ$2(ACListenerS83S0100000_47 aCListenerS83S0100000_47, View view) {
        String simpleName;
        WebView webViewLJI;
        String strLIZLLL = ((SearchSynthesisBulletActivity) aCListenerS83S0100000_47.l0).d.LIZLLL();
        TranscodeScc.LIZ.getClass();
        if (strLIZLLL != null) {
            TranscodeScc.LIZIZ.remove(strLIZLLL);
            BulletContainerView bulletContainerViewN4 = ((SearchSynthesisBulletActivity) aCListenerS83S0100000_47.l0).n4();
            if (bulletContainerViewN4 != null && (webViewLJI = C2218071Bko.LJI(bulletContainerViewN4)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webViewLJI, strLIZLLL);
            }
            C1380105Lo c1380105Lo = ((SearchSynthesisBulletActivity) aCListenerS83S0100000_47.l0).s;
            if (c1380105Lo != null) {
                c1380105Lo.setVisibility(8);
            }
            BulletContainerView bulletContainerViewN42 = ((SearchSynthesisBulletActivity) aCListenerS83S0100000_47.l0).n4();
            if (bulletContainerViewN42 != null) {
                bulletContainerViewN42.setVisibility(0);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS83S0100000_47.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.SearchSynthesisBulletActivity$onCreate$1", "com_ss_android_ugc_aweme_bullet_SearchSynthesisBulletActivity$onCreate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$1(Y.ACListenerS83S0100000_47 r14, android.view.View r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS83S0100000_47.LIZ$1(Y.ACListenerS83S0100000_47, android.view.View):void");
    }

    public static void LIZ$3(ACListenerS83S0100000_47 aCListenerS83S0100000_47, View view) throws Throwable {
        View viewRealView;
        WebView webView;
        String url;
        IKitViewService kitView;
        View viewRealView2;
        final String url2;
        ISchemaData schemaData;
        ISchemaData schemaData2;
        SheetAction sheetAction;
        SheetAction sheetAction2;
        WebView webView2;
        IKitViewService kitView2;
        View viewRealView3;
        WebView webView3;
        String url3;
        IKitViewService kitView3;
        aCListenerS83S0100000_47.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            String str = "";
            if (((SearchSynthesisBulletActivity) aCListenerS83S0100000_47.l0).c.LIZ.isVideo()) {
                SearchSynthesisBulletActivity searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) aCListenerS83S0100000_47.l0;
                BulletContainerView bulletContainerView = searchSynthesisBulletActivity.getBulletContainerView();
                if (bulletContainerView != null && (kitView3 = bulletContainerView.getKitView()) != null) {
                    viewRealView3 = kitView3.realView();
                } else {
                    viewRealView3 = null;
                }
                if ((viewRealView3 instanceof WebView) && (webView3 = (WebView) viewRealView3) != null && (url3 = webView3.getUrl()) != null) {
                    str = url3;
                }
                searchSynthesisBulletActivity.m5(str);
                C2218641Blj.LIZLLL(((SearchSynthesisBulletActivity) aCListenerS83S0100000_47.l0).d.LJIIIZ);
                VideoTranscodeHelper videoTranscodeHelperT4 = ((SearchSynthesisBulletActivity) aCListenerS83S0100000_47.l0).t4();
                if (videoTranscodeHelperT4 != null) {
                    videoTranscodeHelperT4.LJIIIIZZ("click_more");
                }
            } else if (SearchLandingPageOptimize.LIZ()) {
                final SearchSynthesisBulletActivity searchSynthesisBulletActivity2 = (SearchSynthesisBulletActivity) aCListenerS83S0100000_47.l0;
                BulletContainerView bulletContainerView2 = searchSynthesisBulletActivity2.getBulletContainerView();
                if (bulletContainerView2 != null && (kitView2 = bulletContainerView2.getKitView()) != null) {
                    viewRealView2 = kitView2.realView();
                } else {
                    viewRealView2 = null;
                }
                if (!(viewRealView2 instanceof WebView) || (webView2 = (WebView) viewRealView2) == null || (url2 = webView2.getUrl()) == null) {
                    url2 = "";
                }
                SharePackage.Builder builder = new SharePackage.Builder();
                builder.itemType("web");
                builder.LIZIZ = "web";
                String strLIZJ = searchSynthesisBulletActivity2.d.LIZJ();
                if (strLIZJ == null) {
                    strLIZJ = "";
                }
                builder.LIZJ = strLIZJ;
                builder.LIZLLL = "";
                builder.LJ = url2;
                SharePackage sharePackage = new SharePackage(builder);
                SharePanelConfig.Builder builder2 = new SharePanelConfig.Builder();
                builder2.setSchemeType(11);
                builder2.sharePackage(sharePackage);
                builder2.shareTitle(R.string.__res_0x7f11799d);
                builder2.cancelTitle(R.string.__res_0x7f110cca);
                if (searchSynthesisBulletActivity2.d.LJIL) {
                    if (((Boolean) SearchNovelPanelFix.LIZ.getValue()).booleanValue() && NovelTranscodeDefaultEnable.LIZ() && searchSynthesisBulletActivity2.d.LJIILLIIL == 1) {
                        String curUserId = searchSynthesisBulletActivity2.r4().getCurUserId();
                        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
                        if (C2218311BlC.LIZ(curUserId) && searchSynthesisBulletActivity2.r4().isLogin() && !searchSynthesisBulletActivity2.d.LJIIL && !searchSynthesisBulletActivity2.f5(url2)) {
                            sheetAction2 = new SheetAction() { // from class: X.1BlR
                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final boolean badge() {
                                    return false;
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final boolean dismissForDisableAction() {
                                    return false;
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final boolean enable() {
                                    return true;
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final int iconId() {
                                    return R.drawable.__res_0x7f083066;
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final String key() {
                                    return "close_read_mode";
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final int labelId() {
                                    return R.string.__res_0x7f117999;
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final String labelText() {
                                    return "";
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final int thinIconId() {
                                    return R.drawable.__res_0x7f083066;
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final void setLabel(TextView textView) {
                                    C0M60.LIZ(this, textView);
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final void onFirstVisibleToUser(Context context) {
                                    Intrinsics.checkNotNullParameter(context, "context");
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final void onIconViewAttachedToWindow(ImageView iconView) {
                                    Intrinsics.checkNotNullParameter(iconView, "iconView");
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final void execute(Context context, SharePackage sharePackage2) {
                                    Intrinsics.checkNotNullParameter(context, "context");
                                    Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                                    searchSynthesisBulletActivity2.g5();
                                    C2218641Blj.LJFF(searchSynthesisBulletActivity2.d.LJIIIZ);
                                }
                            };
                        } else {
                            sheetAction2 = new SheetAction() { // from class: X.1Blu
                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final boolean badge() {
                                    return false;
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final boolean dismissForDisableAction() {
                                    return false;
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final boolean enable() {
                                    return true;
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final int iconId() {
                                    return R.drawable.__res_0x7f083066;
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final String key() {
                                    return "open_read_mode";
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final int labelId() {
                                    return R.string.__res_0x7f11799a;
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final String labelText() {
                                    return "";
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final int thinIconId() {
                                    return R.drawable.__res_0x7f083066;
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final void setLabel(TextView textView) {
                                    C0M60.LIZ(this, textView);
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final void onFirstVisibleToUser(Context context) {
                                    Intrinsics.checkNotNullParameter(context, "context");
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final void onIconViewAttachedToWindow(ImageView iconView) {
                                    Intrinsics.checkNotNullParameter(iconView, "iconView");
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final void execute(Context context, SharePackage sharePackage2) {
                                    Intrinsics.checkNotNullParameter(context, "context");
                                    Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                                    C2218641Blj.LJIIJ(searchSynthesisBulletActivity2.d.LJIIIZ);
                                    if (!searchSynthesisBulletActivity2.r4().isLogin()) {
                                        final SearchSynthesisBulletActivity searchSynthesisBulletActivity3 = searchSynthesisBulletActivity2;
                                        AccountProxyService.showLogin(searchSynthesisBulletActivity3, "search", "search_", null, new AccountProxyService.OnLoginCallback() { // from class: X.1Blz
                                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                                            public final void onResultCancelled(Bundle bundle) {
                                            }

                                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                                            public final void onResultOK() {
                                                searchSynthesisBulletActivity3.B4();
                                            }
                                        });
                                    } else {
                                        searchSynthesisBulletActivity2.B4();
                                    }
                                }
                            };
                        }
                        builder2.addSheetAction(sheetAction2);
                    } else {
                        String curUserId2 = searchSynthesisBulletActivity2.r4().getCurUserId();
                        Intrinsics.checkNotNullExpressionValue(curUserId2, "getCurUserId(...)");
                        if (C2218311BlC.LIZIZ(curUserId2) && searchSynthesisBulletActivity2.r4().isLogin() && !searchSynthesisBulletActivity2.d.LJIIL && !searchSynthesisBulletActivity2.f5(url2)) {
                            sheetAction = new SheetAction() { // from class: X.1BlS
                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final boolean badge() {
                                    return false;
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final boolean dismissForDisableAction() {
                                    return false;
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final boolean enable() {
                                    return true;
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final int iconId() {
                                    return R.drawable.__res_0x7f083066;
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final String key() {
                                    return "close_read_mode";
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final int labelId() {
                                    return R.string.__res_0x7f117999;
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final String labelText() {
                                    return "";
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final int thinIconId() {
                                    return R.drawable.__res_0x7f083066;
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final void setLabel(TextView textView) {
                                    C0M60.LIZ(this, textView);
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final void onFirstVisibleToUser(Context context) {
                                    Intrinsics.checkNotNullParameter(context, "context");
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final void onIconViewAttachedToWindow(ImageView iconView) {
                                    Intrinsics.checkNotNullParameter(iconView, "iconView");
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final void execute(Context context, SharePackage sharePackage2) {
                                    Intrinsics.checkNotNullParameter(context, "context");
                                    Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                                    searchSynthesisBulletActivity2.o5();
                                    C2218641Blj.LJFF(searchSynthesisBulletActivity2.d.LJIIIZ);
                                }
                            };
                        } else {
                            sheetAction = new SheetAction() { // from class: X.1Blv
                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final boolean badge() {
                                    return false;
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final boolean dismissForDisableAction() {
                                    return false;
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final boolean enable() {
                                    return true;
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final int iconId() {
                                    return R.drawable.__res_0x7f083066;
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final String key() {
                                    return "open_read_mode";
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final int labelId() {
                                    return R.string.__res_0x7f11799a;
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final String labelText() {
                                    return "";
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final int thinIconId() {
                                    return R.drawable.__res_0x7f083066;
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final void setLabel(TextView textView) {
                                    C0M60.LIZ(this, textView);
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final void onFirstVisibleToUser(Context context) {
                                    Intrinsics.checkNotNullParameter(context, "context");
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final void onIconViewAttachedToWindow(ImageView iconView) {
                                    Intrinsics.checkNotNullParameter(iconView, "iconView");
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final void execute(Context context, SharePackage sharePackage2) {
                                    Intrinsics.checkNotNullParameter(context, "context");
                                    Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                                    C2218641Blj.LJIIJ(searchSynthesisBulletActivity2.d.LJIIIZ);
                                    if (!searchSynthesisBulletActivity2.r4().isLogin()) {
                                        final SearchSynthesisBulletActivity searchSynthesisBulletActivity3 = searchSynthesisBulletActivity2;
                                        AccountProxyService.showLogin(searchSynthesisBulletActivity3, "search", "search_", null, new AccountProxyService.OnLoginCallback() { // from class: X.1Bm0
                                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                                            public final void onResultCancelled(Bundle bundle) {
                                            }

                                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                                            public final void onResultOK() {
                                                searchSynthesisBulletActivity3.E4();
                                            }
                                        });
                                    } else {
                                        searchSynthesisBulletActivity2.E4();
                                    }
                                }
                            };
                        }
                        builder2.addSheetAction(sheetAction);
                    }
                }
                builder2.addSheetAction(new SheetAction() { // from class: X.0qrb
                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final boolean badge() {
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final boolean dismissForDisableAction() {
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final boolean enable() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final int iconId() {
                        return R.drawable.__res_0x7f083065;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final String key() {
                        return "copy";
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final int labelId() {
                        return R.string.__res_0x7f117998;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final String labelText() {
                        return "";
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final int thinIconId() {
                        return R.drawable.__res_0x7f083065;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final void setLabel(TextView textView) {
                        C0M60.LIZ(this, textView);
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final void onFirstVisibleToUser(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final void onIconViewAttachedToWindow(ImageView iconView) {
                        Intrinsics.checkNotNullParameter(iconView, "iconView");
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final void execute(Context context, SharePackage sharePackage2) throws JSONException {
                        ISchemaData schemaData3;
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                        ClipboardCompat.setText(searchSynthesisBulletActivity2, "", url2);
                        DuxToast.showText(searchSynthesisBulletActivity2, R.string.__res_0x7f118c02);
                        SearchSynthesisBulletActivity searchSynthesisBulletActivity3 = searchSynthesisBulletActivity2;
                        C2218291BlA c2218291BlA = searchSynthesisBulletActivity3.e;
                        BulletContext bulletContext = searchSynthesisBulletActivity3.getBulletContext();
                        if (bulletContext != null) {
                            schemaData3 = bulletContext.getSchemaData();
                        } else {
                            schemaData3 = null;
                        }
                        c2218291BlA.getClass();
                        C2218291BlA.LJIILIIL(schemaData3, "url:copy");
                    }
                });
                builder2.addSheetAction(new SheetAction() { // from class: X.1BlH
                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final boolean badge() {
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final boolean dismissForDisableAction() {
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final boolean enable() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final int iconId() {
                        return R.drawable.__res_0x7f08306a;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final String key() {
                        return "refresh";
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final int labelId() {
                        return R.string.__res_0x7f11799b;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final String labelText() {
                        return "";
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final int thinIconId() {
                        return R.drawable.__res_0x7f08306a;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final void setLabel(TextView textView) {
                        C0M60.LIZ(this, textView);
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final void onFirstVisibleToUser(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final void onIconViewAttachedToWindow(ImageView iconView) {
                        Intrinsics.checkNotNullParameter(iconView, "iconView");
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final void execute(Context context, SharePackage sharePackage2) throws JSONException {
                        View viewRealView4;
                        WebView webView4;
                        IKitViewService kitView4;
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                        BulletContainerView bulletContainerView3 = searchSynthesisBulletActivity2.getBulletContainerView();
                        ISchemaData schemaData3 = null;
                        if (bulletContainerView3 != null && (kitView4 = bulletContainerView3.getKitView()) != null) {
                            viewRealView4 = kitView4.realView();
                        } else {
                            viewRealView4 = null;
                        }
                        if ((viewRealView4 instanceof WebView) && (webView4 = (WebView) viewRealView4) != null) {
                            webView4.reload();
                        }
                        SearchSynthesisBulletActivity searchSynthesisBulletActivity3 = searchSynthesisBulletActivity2;
                        C2218291BlA c2218291BlA = searchSynthesisBulletActivity3.e;
                        BulletContext bulletContext = searchSynthesisBulletActivity3.getBulletContext();
                        if (bulletContext != null) {
                            schemaData3 = bulletContext.getSchemaData();
                        }
                        c2218291BlA.getClass();
                        C2218291BlA.LJIILIIL(schemaData3, "refresh");
                        SearchSynthesisBulletActivity searchSynthesisBulletActivity4 = searchSynthesisBulletActivity2;
                        C2218281Bl9 c2218281Bl9 = searchSynthesisBulletActivity4.d;
                        String str2 = c2218281Bl9.LJ;
                        if (str2 != null) {
                            searchSynthesisBulletActivity4.e.getClass();
                            C2218291BlA.LJIIIIZZ(c2218281Bl9, str2, "refresh_page");
                        }
                    }
                });
                builder2.addSheetAction(new SheetAction() { // from class: X.0kz4
                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final boolean badge() {
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final boolean dismissForDisableAction() {
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final boolean enable() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final int iconId() {
                        return R.drawable.__res_0x7f08306c;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final String key() {
                        return "report";
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final int labelId() {
                        return R.string.__res_0x7f11799c;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final String labelText() {
                        return "";
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final int thinIconId() {
                        return R.drawable.__res_0x7f08306c;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final void setLabel(TextView textView) {
                        C0M60.LIZ(this, textView);
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final void onFirstVisibleToUser(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final void onIconViewAttachedToWindow(ImageView iconView) {
                        Intrinsics.checkNotNullParameter(iconView, "iconView");
                    }

                    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.util.List] */
                    /* JADX WARN: Type inference failed for: r2v5, types: [T, androidx.fragment.app.DialogFragment, com.bytedance.dux.panel.DuxBasicPanel] */
                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final void execute(Context context, SharePackage sharePackage2) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                        C2218641Blj.LJ(searchSynthesisBulletActivity2.d.LJIIIZ);
                        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                        objectRef2.element = CollectionsKt__CollectionsKt.emptyList();
                        DuxMultiSelectionPanelView duxMultiSelectionPanelView = new DuxMultiSelectionPanelView(searchSynthesisBulletActivity2);
                        final SearchSynthesisBulletActivity searchSynthesisBulletActivity3 = searchSynthesisBulletActivity2;
                        final ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(new FeedbackItem(1, "虚假宣传"), new FeedbackItem(2, "低俗色情"), new FeedbackItem(3, "违法信息"), new FeedbackItem(4, "不良导向"), new FeedbackItem(5, "页面显示异常"), new FeedbackItem(6, "涉及侵权（知识产权等合法权益）"));
                        ArrayList arrayList = new ArrayList();
                        Iterator it = arrayListArrayListOf.iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                        while (it.hasNext()) {
                            Object next = it.next();
                            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                            arrayList.add(new DuxSelectionPanelView.SelectionItemData(null, ((FeedbackItem) next).getText(), null, 13));
                        }
                        duxMultiSelectionPanelView.showDividers(true);
                        duxMultiSelectionPanelView.setPadding((int) C850710XIs.LIZIZ(12), 0, (int) C850710XIs.LIZIZ(12), 0);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(duxMultiSelectionPanelView, R.id.jqf);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding((int) C850710XIs.LIZIZ(16), 0, 0, 0);
                        }
                        duxMultiSelectionPanelView.setItems(arrayList);
                        Context context2 = duxMultiSelectionPanelView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        C08S6 c08s6 = new C08S6(context2);
                        c08s6.getBtnNegative().setText("取消");
                        c08s6.getBtnPositive().setText("确认");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c08s6.getBtnNegative(), new ACListenerS29S0200000_16(searchSynthesisBulletActivity3, objectRef, 27));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c08s6.getBtnPositive(), new View.OnClickListener() { // from class: X.0qre
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) throws JSONException {
                                ViewEventTracker.onViewClick(view2);
                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                    LIZ(this, view2);
                                } else {
                                    OperateMonitor.onClick(view2, ViewOnClickListenerC1570590qre.class.getName());
                                    LIZ(this, view2);
                                }
                            }

                            public static void LIZ(ViewOnClickListenerC1570590qre viewOnClickListenerC1570590qre, View view2) throws JSONException {
                                ISchemaData schemaData3;
                                searchSynthesisBulletActivity3.W4(objectRef2.element, arrayListArrayListOf, objectRef.element);
                                SearchSynthesisBulletActivity searchSynthesisBulletActivity4 = searchSynthesisBulletActivity3;
                                C2218291BlA c2218291BlA = searchSynthesisBulletActivity4.e;
                                BulletContext bulletContext = searchSynthesisBulletActivity4.getBulletContext();
                                String simpleName2 = null;
                                if (bulletContext != null) {
                                    schemaData3 = bulletContext.getSchemaData();
                                } else {
                                    schemaData3 = null;
                                }
                                c2218291BlA.getClass();
                                C2218291BlA.LJIILIIL(schemaData3, "feedback");
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        String strLIZ = v2.LIZ();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(System.currentTimeMillis());
                                        sb.append(",2,");
                                        sb.append(viewOnClickListenerC1570590qre.toString());
                                        sb.append(',');
                                        if (view2 != null) {
                                            simpleName2 = view2.getClass().getSimpleName();
                                        }
                                        sb.append(simpleName2);
                                        sb.append(',');
                                        sb.append(strLIZ);
                                        C0XNL.LIZJ.LIZ(sb.toString());
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.SearchSynthesisBulletActivity$createReportShareAction$1$execute$singleSelectionPanelView$1$1$2", "com_ss_android_ugc_aweme_bullet_SearchSynthesisBulletActivity$createReportShareAction$1$execute$singleSelectionPanelView$1$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        });
                        DuxSelectionPanelView.LIZIZ(duxMultiSelectionPanelView, c08s6);
                        duxMultiSelectionPanelView.setOnMultiItemSelectListener(new InterfaceC839320WpT() { // from class: X.0Wpb
                            @Override // X.InterfaceC839320WpT
                            public final void LIZIZ() {
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // X.InterfaceC839320WpT
                            public final void LIZ(List<? extends DuxSelectionPanelItemView> views, List<Integer> positions) {
                                Intrinsics.checkNotNullParameter(views, "views");
                                Intrinsics.checkNotNullParameter(positions, "positions");
                                objectRef2.element = positions;
                            }
                        });
                        DuxBasicPanel.Builder builder3 = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
                        BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(searchSynthesisBulletActivity2, null, null, false, false, 30, null);
                        SearchSynthesisBulletActivity searchSynthesisBulletActivity4 = searchSynthesisBulletActivity2;
                        BasicPanelDefaultHeader.setTitle$default(basicPanelDefaultHeader, "投诉举报", null, null, 6, null);
                        basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS29S0200000_16(searchSynthesisBulletActivity4, objectRef, 26));
                        builder3.header(basicPanelDefaultHeader);
                        builder3.content(duxMultiSelectionPanelView);
                        builder3.useToneBg(true);
                        builder3.LJJIII = true;
                        ?? Build = builder3.build();
                        objectRef.element = Build;
                        Build.show(searchSynthesisBulletActivity2.getSupportFragmentManager(), "");
                        C2218641Blj.LJIIL(searchSynthesisBulletActivity2.d.LJIIIZ);
                    }
                });
                builder2.addSheetAction(new SheetAction() { // from class: X.0qrc
                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final boolean badge() {
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final boolean dismissForDisableAction() {
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final boolean enable() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final int iconId() {
                        return R.drawable.__res_0x7f083063;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final String key() {
                        return "browser";
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final int labelId() {
                        return R.string.__res_0x7f117997;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final String labelText() {
                        return "";
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final int thinIconId() {
                        return R.drawable.__res_0x7f083063;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final void setLabel(TextView textView) {
                        C0M60.LIZ(this, textView);
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final void onFirstVisibleToUser(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final void onIconViewAttachedToWindow(ImageView iconView) {
                        Intrinsics.checkNotNullParameter(iconView, "iconView");
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final void execute(Context context, SharePackage sharePackage2) throws JSONException {
                        ISchemaData schemaData3;
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                        Intent intent = new Intent();
                        intent.setAction("android.intent.action.VIEW");
                        intent.setData(Uri.parse(sharePackage2.getUrl()));
                        if (context.getPackageManager().resolveActivity(intent, 0) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                        }
                        SearchSynthesisBulletActivity searchSynthesisBulletActivity3 = searchSynthesisBulletActivity2;
                        C2218291BlA c2218291BlA = searchSynthesisBulletActivity3.e;
                        BulletContext bulletContext = searchSynthesisBulletActivity3.getBulletContext();
                        if (bulletContext != null) {
                            schemaData3 = bulletContext.getSchemaData();
                        } else {
                            schemaData3 = null;
                        }
                        c2218291BlA.getClass();
                        C2218291BlA.LJIILIIL(schemaData3, "open_with_web");
                    }
                });
                Lazy lazy = TranscodeLog.LIZ;
                if (TranscodeLog.LIZ()) {
                    builder2.addSheetAction(new SheetAction() { // from class: X.1BlU
                        @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final boolean badge() {
                            return false;
                        }

                        @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final boolean dismissForDisableAction() {
                            return false;
                        }

                        @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final boolean enable() {
                            return true;
                        }

                        @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final int iconId() {
                            return R.drawable.__res_0x7f083063;
                        }

                        @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final String key() {
                            return "上报日志";
                        }

                        @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final int labelId() {
                            return R.string.__res_0x7f1179a1;
                        }

                        @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final String labelText() {
                            return "";
                        }

                        @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final int thinIconId() {
                            return R.drawable.__res_0x7f083063;
                        }

                        @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final void setLabel(TextView textView) {
                            C0M60.LIZ(this, textView);
                        }

                        @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final void onFirstVisibleToUser(Context context) {
                            Intrinsics.checkNotNullParameter(context, "context");
                        }

                        @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final void onIconViewAttachedToWindow(ImageView iconView) {
                            Intrinsics.checkNotNullParameter(iconView, "iconView");
                        }

                        @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final void execute(Context context, SharePackage sharePackage2) throws JSONException, UnsupportedEncodingException {
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                            C2218321BlD c2218321BlD = SearchSynthesisBulletActivity.D;
                            C2218281Bl9 c2218281Bl9 = searchSynthesisBulletActivity2.d;
                            c2218321BlD.getClass();
                            C2218321BlD.LIZLLL(c2218281Bl9);
                        }
                    });
                }
                builder2.imHooker(new InterfaceC1087550eIY() { // from class: X.15r7
                    @Override // X.InterfaceC1087550eIY
                    public final void LIZJ(boolean z) {
                    }

                    @Override // X.InterfaceC1087550eIY
                    @Deprecated(message = "建议使用 onShareSuccessWithUser")
                    public final void LIZ(SharePackage sharePackage2) {
                        Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                    }

                    @Override // X.InterfaceC1087550eIY
                    public final void onShareCancel(SharePackage sharePackage2) {
                        Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                    }

                    @Override // X.InterfaceC1087550eIY
                    @Deprecated(message = "建议使用 onShareFailedWithUser")
                    public final void onShareFailed(SharePackage sharePackage2) {
                        Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                    }

                    @Override // X.InterfaceC1087550eIY
                    public final boolean onPreShare(SharePackage sharePackage2) throws JSONException {
                        ISchemaData schemaData3;
                        Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                        SearchSynthesisBulletActivity searchSynthesisBulletActivity3 = searchSynthesisBulletActivity2;
                        C2218291BlA c2218291BlA = searchSynthesisBulletActivity3.e;
                        BulletContext bulletContext = searchSynthesisBulletActivity3.getBulletContext();
                        if (bulletContext != null) {
                            schemaData3 = bulletContext.getSchemaData();
                        } else {
                            schemaData3 = null;
                        }
                        c2218291BlA.getClass();
                        C2218291BlA.LJIILIIL(schemaData3, "share");
                        return true;
                    }

                    @Override // X.InterfaceC1087550eIY
                    public final void LIZIZ(SharePackage sharePackage2, List<? extends Object> list) {
                        C1087630eIg.LIZJ(this, sharePackage2, list);
                    }

                    @Override // X.InterfaceC1087550eIY
                    public final void onChannelShare(String str2, SharePackage sharePackage2) {
                        C1087630eIg.LIZ(str2, sharePackage2);
                    }

                    @Override // X.InterfaceC1087550eIY
                    public final void onDataNotReady(SharePackage sharePackage2, Function1<? super SharePackage, Unit> function1) {
                        C1087630eIg.LIZIZ(sharePackage2, function1);
                    }

                    @Override // X.InterfaceC1087550eIY
                    public final void onShareSuccessWithUser(SharePackage sharePackage2, List<? extends Object> list) {
                        C1087630eIg.LIZLLL(this, sharePackage2, list);
                    }
                });
                builder2.listener(new InterfaceC1093650eSO() { // from class: X.0qrd
                    @Override // X.InterfaceC1093650eSO
                    public final void LIZIZ(Context context, SharePackage sharePackage2) {
                        Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                        Intrinsics.checkNotNullParameter(context, "context");
                    }

                    @Override // X.InterfaceC1093650eSO
                    public final void LIZ(Context context, SharePackage sharePackage2) throws JSONException {
                        ISchemaData schemaData3;
                        Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                        Intrinsics.checkNotNullParameter(context, "context");
                        SearchSynthesisBulletActivity searchSynthesisBulletActivity3 = searchSynthesisBulletActivity2;
                        C2218291BlA c2218291BlA = searchSynthesisBulletActivity3.e;
                        BulletContext bulletContext = searchSynthesisBulletActivity3.getBulletContext();
                        if (bulletContext != null) {
                            schemaData3 = bulletContext.getSchemaData();
                        } else {
                            schemaData3 = null;
                        }
                        c2218291BlA.getClass();
                        C2218291BlA.LJIILIIL(schemaData3, "click_cancel");
                    }

                    @Override // X.InterfaceC1093650eSO
                    public final void LIZLLL(SheetAction action, SharePackage sharePackage2, Context context) {
                        Intrinsics.checkNotNullParameter(action, "action");
                        Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                        Intrinsics.checkNotNullParameter(context, "context");
                    }

                    @Override // X.InterfaceC1093660eSP
                    public final void LIZJ(InterfaceC1094210eTI interfaceC1094210eTI, boolean z, SharePackage sharePackage2, Context context) {
                        C1553570qQC.LIZ(interfaceC1094210eTI, context);
                    }
                });
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new CommonShareDialog(searchSynthesisBulletActivity2, builder2.build(), R.style.__res_0x7f120718));
                C2218291BlA c2218291BlA = searchSynthesisBulletActivity2.e;
                BulletContext bulletContext = searchSynthesisBulletActivity2.getBulletContext();
                if (bulletContext != null) {
                    schemaData = bulletContext.getSchemaData();
                } else {
                    schemaData = null;
                }
                c2218291BlA.getClass();
                final EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                C2218291BlA.LIZJ(schemaData, eventMapBuilderNewBuilder);
                Task.call(new Callable() { // from class: X.02J8
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_page_panel_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper", "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper$mobSearchPagePanelShow$1", "call", "()V", "0");
                        return Unit.INSTANCE;
                    }
                }, ThreadPoolHelper.getBackgroundExecutor());
                SearchSynthesisBulletActivity searchSynthesisBulletActivity3 = (SearchSynthesisBulletActivity) aCListenerS83S0100000_47.l0;
                C2218291BlA c2218291BlA2 = searchSynthesisBulletActivity3.e;
                BulletContext bulletContext2 = searchSynthesisBulletActivity3.getBulletContext();
                if (bulletContext2 != null) {
                    schemaData2 = bulletContext2.getSchemaData();
                } else {
                    schemaData2 = null;
                }
                c2218291BlA2.getClass();
                C2218291BlA.LJIIL(schemaData2, "click_more");
            } else {
                SearchSynthesisBulletActivity searchSynthesisBulletActivity4 = (SearchSynthesisBulletActivity) aCListenerS83S0100000_47.l0;
                BulletContainerView bulletContainerView3 = searchSynthesisBulletActivity4.getBulletContainerView();
                if (bulletContainerView3 != null && (kitView = bulletContainerView3.getKitView()) != null) {
                    viewRealView = kitView.realView();
                } else {
                    viewRealView = null;
                }
                if ((viewRealView instanceof WebView) && (webView = (WebView) viewRealView) != null && (url = webView.getUrl()) != null) {
                    str = url;
                }
                searchSynthesisBulletActivity4.m5(str);
                C2218641Blj.LIZLLL(((SearchSynthesisBulletActivity) aCListenerS83S0100000_47.l0).d.LJIIIZ);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS83S0100000_47.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.SearchSynthesisBulletActivity$normalSetMoreOptionsClickListener$1", "com_ss_android_ugc_aweme_bullet_SearchSynthesisBulletActivity$normalSetMoreOptionsClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
