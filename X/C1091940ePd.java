package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.ab.DouPlusEntryConfigData;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeAdStatus;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;

/* renamed from: X.0ePd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1091940ePd implements SheetAction, InterfaceC1091910ePa {
    public static final String j = ChannelKey.douShop.getValue();
    public final Activity a;
    public final Aweme b;
    public final String c;
    public final boolean d;
    public String e;
    public long f;
    public final Lazy g;
    public final Lazy h;
    public final C1091960ePf i;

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
    public final int labelId() {
        return R.string.__res_0x7f1125b5;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String labelText() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String key() {
        return j;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int thinIconId() {
        return iconId();
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int iconId() {
        if (C1083510eC2.LIZ) {
            return R.drawable.__res_0x7f0859c2;
        }
        return R.drawable.__res_0x7f085927;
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
    public final void setLabel(TextView textView) {
        String douShopTitle;
        Intrinsics.checkNotNullParameter(textView, "textView");
        try {
            douShopTitle = ((DouPlusEntryConfigData) SettingsManager.getInstance().getValue("dou_plus_config_client", DouPlusEntryConfigData.class)).getDouShopTitle();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.ab.dou9", "gdousho1tit", "java/lang/Throwable", ProfileManager.VERSION);
            douShopTitle = C1092000ePj.LIZ.getDouShopTitle();
            if (douShopTitle == null) {
            }
        }
        if (douShopTitle == null) {
            douShopTitle = "小店随心推";
        }
        textView.setText(douShopTitle);
    }

    @Override // X.InterfaceC1091910ePa
    public final void k71(AwemeAdStatus awemeAdStatus) {
        String string;
        if (awemeAdStatus != null) {
            Uri uri = Uri.parse(awemeAdStatus.LJJLJ());
            String str = "pop-breathe";
            String str2 = "share_own_video";
            if (Intrinsics.areEqual(uri.getScheme(), "aweme") && Intrinsics.areEqual(uri.getHost(), "webview")) {
                String queryParameter = uri.getQueryParameter("url");
                String queryParameter2 = uri.getQueryParameter("rn_schema");
                if (!TextUtils.equals(this.b.getAuthorUid(), AccountProxyService.userService().getCurUserId())) {
                    str2 = "share_other_video";
                }
                if (!this.d) {
                    str = "";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("\n                ");
                sb.append(queryParameter);
                sb.append("&from=");
                sb.append(this.c);
                sb.append("&shop_source=douyin&shop_sub_source=origin_entrance&shop_medium=");
                sb.append(str2);
                sb.append("\n                &utm_source=qianchuan-origin-entrance&utm_medium=douyin&utm_campaign=");
                sb.append((String) this.g.getValue());
                sb.append("&utm_term=");
                sb.append(str);
                sb.append("&click_icon_time=");
                sb.append(this.f);
                sb.append("\n            ");
                String strTrimIndent = StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(queryParameter2);
                sb2.append("&from=");
                sb2.append(this.c);
                sb2.append("&shop_source=douyin&shop_sub_source=origin_entrance&shop_medium=");
                sb2.append(str2);
                String strRelease = StringBuilderCache.release(sb2);
                Bundle bundle = new Bundle();
                bundle.putBoolean("hide_nav_bar", true);
                bundle.putInt("bundle_webview_background", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(AppContextManager.INSTANCE.getApplicationContext().getResources(), R.color.__res_0x7f060005));
                if (TextUtils.equals("MX4 Pro", Build.MODEL)) {
                    String BRAND = Build.BRAND;
                    Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
                    String lowerCase = BRAND.toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (TextUtils.equals("meizu", lowerCase)) {
                        bundle.putBoolean("is_adjust_pan", true);
                        bundle.putBoolean("bundle_fix_webview", false);
                    }
                }
                try {
                    String queryParameter3 = uri.getQueryParameter("url");
                    if (queryParameter3 != null) {
                        bundle.putString("dou_plus_fail_monitor_url", queryParameter3);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.re.dou.sha.imp.act1.dou11.dou12", "endousho1ordpag", "java/lang/Throwable", ProfileManager.VERSION);
                }
                Activity activity = this.a;
                Intrinsics.checkNotNull(uri);
                try {
                    Set<String> queryParameterNames = uri.getQueryParameterNames();
                    Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
                    for (String str3 : queryParameterNames) {
                        if (Intrinsics.areEqual(str3, "url")) {
                            builderClearQuery.appendQueryParameter("url", strTrimIndent);
                        } else if (Intrinsics.areEqual(str3, "rn_schema")) {
                            builderClearQuery.appendQueryParameter("rn_schema", strRelease);
                        } else {
                            builderClearQuery.appendQueryParameter(str3, uri.getQueryParameter(str3));
                        }
                    }
                    string = builderClearQuery.build().toString();
                    Intrinsics.checkNotNull(string);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.re.dou.sha.imp.act1.dou11.dou12", "apenftsch", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.log("enter dou+ failed, error srcUri: " + uri);
                    string = uri.toString();
                    Intrinsics.checkNotNull(string);
                }
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, string);
                smartRouteBuildRoute.withParam(bundle);
                smartRouteBuildRoute.open();
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(Api.LIZIZ);
            sb3.append(awemeAdStatus.LJJLJ());
            sb3.append("&from=");
            sb3.append(this.c);
            Uri.Builder builderBuildUpon = Uri.parse(StringBuilderCache.release(sb3)).buildUpon();
            builderBuildUpon.appendQueryParameter("shop_source", "douyin").appendQueryParameter("shop_sub_source", "origin_entrance");
            if (TextUtils.equals(this.b.getAuthorUid(), AccountProxyService.userService().getCurUserId())) {
                builderBuildUpon.appendQueryParameter("shop_medium", "share_own_video");
            } else {
                builderBuildUpon.appendQueryParameter("shop_medium", "share_other_video");
            }
            builderBuildUpon.appendQueryParameter("utm_source", "qianchuan-origin-entrance");
            builderBuildUpon.appendQueryParameter("utm_medium", "douyin");
            builderBuildUpon.appendQueryParameter("click_icon_time", String.valueOf(this.f));
            builderBuildUpon.appendQueryParameter("utm_campaign", (String) this.g.getValue());
            if (!this.d) {
                str = "";
            }
            builderBuildUpon.appendQueryParameter("utm_term", str);
            String string2 = builderBuildUpon.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            Intent intent = new Intent();
            intent.setData(Uri.parse(string2));
            intent.putExtra("hide_nav_bar", true);
            intent.putExtra("bundle_webview_background", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(AppContextManager.INSTANCE.getApplicationContext().getResources(), R.color.__res_0x7f060005));
            if (TextUtils.equals("MX4 Pro", Build.MODEL)) {
                String BRAND2 = Build.BRAND;
                Intrinsics.checkNotNullExpressionValue(BRAND2, "BRAND");
                String lowerCase2 = BRAND2.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (TextUtils.equals("meizu", lowerCase2)) {
                    intent.putExtra("is_adjust_pan", true);
                    intent.putExtra("bundle_fix_webview", false);
                }
            }
            intent.putExtra("dou_plus_fail_monitor_url", string2);
            AppBaseUtils.LIZJ(this.a, intent);
        }
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void execute(Context context, SharePackage sharePackage) {
        final int i;
        int i2;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (!C1085920eFv.LIZ(this, context, this.b, this.c)) {
            return;
        }
        if (C1975607hn.LIZJ(this.b) && C21629519e6.LJJJJLL(this.b)) {
            DmtToast.makeNeutralToast(context, R.string.__res_0x7f110f8f).show();
            return;
        }
        String string = sharePackage.getExtras().getString("enter_method", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.e = string;
        this.f = System.currentTimeMillis();
        bindModel(new C1091970ePg());
        LJJ(this);
        if (this.b.isMultiImage()) {
            i = 3;
        } else {
            i = 1;
        }
        if (!AccountProxyService.userService().isLogin()) {
            AccountProxyService.showLogin(context, "", "", null, new AccountProxyService.OnLoginCallback() { // from class: X.0ePe
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultCancelled(Bundle bundle) {
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    int i3;
                    if (AccountProxyService.userService().getCurUser().getUid() == null) {
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    C1091940ePd c1091940ePd = this.a;
                    c1091940ePd.i.sendRequest(c1091940ePd.b.getAid(), Integer.valueOf(i3), Integer.valueOf(i));
                }
            });
        } else {
            if (AccountProxyService.userService().getCurUser().getUid() == null) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            sendRequest(this.b.getAid(), Integer.valueOf(i2), Integer.valueOf(i));
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.c);
        eventMapBuilderNewBuilder.appendParam("group_id", this.b.getAid());
        eventMapBuilderNewBuilder.appendParam("author_id", this.b.getAuthorUid());
        if (this.d) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_breathing", str);
        eventMapBuilderNewBuilder.appendParam("enter_method", this.e);
        eventMapBuilderNewBuilder.appendParam("share_position", sharePackage.getExtras().getInt("share_position", 0));
        eventMapBuilderNewBuilder.appendParam("original_position", sharePackage.getExtras().getInt("original_position", 0));
        eventMapBuilderNewBuilder.appendParam("is_move", Boolean.valueOf(sharePackage.getExtras().getBoolean("is_move", false)));
        eventMapBuilderNewBuilder.appendParam("source_type", (String) this.h.getValue());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_shop_promote", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.refactor.douyin.share.improve.action.doushopshareaction.DouShopShareAction", "com.ss.android.ugc.aweme.refactor.douyin.share.improve.action.doushopshareaction.DouShopShareAction", "execute", "(Landroid/content/Context;Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;)V", "0");
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0ePf] */
    public C1091940ePd(final Aweme aweme, Activity activity, boolean z, String enterFrom) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.a = activity;
        this.b = aweme;
        this.c = enterFrom;
        this.d = z;
        this.e = "";
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 675));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 676));
        this.i = new C2244551CmQ<C1091970ePg, InterfaceC1091910ePa>(aweme) { // from class: X.0ePf
            public final Aweme a;

            @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onSuccess() {
                super.onSuccess();
                InterfaceC1091910ePa interfaceC1091910ePa = (InterfaceC1091910ePa) this.mView;
                if (interfaceC1091910ePa != null) {
                    AwemeAdStatus data = getModel().getData();
                    getModel();
                    interfaceC1091910ePa.k71(data);
                }
            }

            {
                this.a = aweme;
            }

            @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onFailed(Exception exc) {
                super.onFailed(exc);
                InterfaceC1091910ePa interfaceC1091910ePa = (InterfaceC1091910ePa) this.mView;
                if (interfaceC1091910ePa != null) {
                    interfaceC1091910ePa.hs0(exc, getModel().getData(), getModel().a, this.a);
                }
            }
        };
    }

    @Override // X.InterfaceC1091910ePa
    public final void hs0(Exception exc, AwemeAdStatus awemeAdStatus, String str, Aweme aweme) {
        String authorUid;
        if (exc instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) exc;
            DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), apiServerException.getErrorMsg()).show();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", this.c);
            eventMapBuilderNewBuilder.appendParam("group_id", str);
            if (aweme == null) {
                authorUid = "";
            } else {
                authorUid = aweme.getAuthorUid();
            }
            eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("dou_promote_layer_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.refactor.douyin.share.improve.action.doushopshareaction.DouShopShareAction", "com.ss.android.ugc.aweme.refactor.douyin.share.improve.action.doushopshareaction.DouShopShareAction", "onCheckAwemeAdStatusFail", "(Ljava/lang/Exception;Lcom/ss/android/ugc/aweme/feed/model/AwemeAdStatus;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
            if (apiServerException.getErrorCode() == 2352) {
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("enter_from", this.c);
                eventMapBuilderNewBuilder2.appendParam(MiPushMessage.KEY_CONTENT, "gd_promoted");
                eventMapBuilderNewBuilder2.appendParam("group_id", str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("promote_layer_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.refactor.douyin.share.improve.action.doushopshareaction.DouShopShareAction", "com.ss.android.ugc.aweme.refactor.douyin.share.improve.action.doushopshareaction.DouShopShareAction", "onCheckAwemeAdStatusFail", "(Ljava/lang/Exception;Lcom/ss/android/ugc/aweme/feed/model/AwemeAdStatus;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
                return;
            }
            return;
        }
        if (!(exc instanceof CronetIOException)) {
            return;
        }
        DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f1125af).show();
    }
}
