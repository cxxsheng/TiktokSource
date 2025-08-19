package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeAdStatus;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.services.IMainService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.share.ShareDependServiceImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ePX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1091880ePX implements InterfaceC1091910ePa {
    public static final List<? extends InterfaceC1082590eAY> g = CollectionsKt__CollectionsKt.listOf((Object[]) new SceneType[]{SceneType.isprivate, SceneType.others, SceneType.privacyAwemeOrAuthor});
    public final Context a;
    public final Aweme b;
    public final String c;
    public final String d;
    public C1091900ePZ e;
    public long f;

    public final void LIZJ() {
        Context context;
        int i;
        String str;
        String str2;
        AnchorInfo anchorInfo;
        Integer type;
        Aweme aweme = this.b;
        if (aweme == null || (context = this.a) == null) {
            return;
        }
        String str3 = this.c;
        String str4 = "";
        int iIntValue = 0;
        if (CommonAdDataBaseUtils.LJJIL(aweme)) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", str3);
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("dou_promote_layer_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.DouPlusActionExecutor", "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.DouPlusActionExecutor", "checkAdxStatus", "(Landroid/content/Context;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)Z", "0");
            DmtToast.makeNegativeToast(context, R.string.__res_0x7f110288).show();
            return;
        }
        if (C1975607hn.LIZJ(aweme) && C21629519e6.LJJJJLL(aweme)) {
            DmtToast.makeNeutralToast(context, R.string.__res_0x7f110f8e).show();
            return;
        }
        if (this.e == null) {
            this.e = new C1091900ePZ(aweme);
        }
        C1091900ePZ c1091900ePZ = this.e;
        if (c1091900ePZ != null) {
            c1091900ePZ.bindModel(new C1091920ePb());
        }
        C1091900ePZ c1091900ePZ2 = this.e;
        if (c1091900ePZ2 != null) {
            c1091900ePZ2.LJJ(this);
        }
        EnterpriseServiceImpl.LJJJJLL().LJJJJIZL();
        if (AccountProxyService.userService().getCurUser().getUid() == null) {
            i = 1;
        } else {
            i = 0;
        }
        this.f = System.currentTimeMillis();
        C1091900ePZ c1091900ePZ3 = this.e;
        if (c1091900ePZ3 != null) {
            c1091900ePZ3.sendRequest(aweme.getAid(), Integer.valueOf(i));
        }
        MobClick mobClickObtain = MobClick.obtain();
        mobClickObtain.setEventName("click_dou_plus");
        mobClickObtain.setLabelName(this.c);
        String aid2 = aweme.getAid();
        if (aid2 == null) {
            aid2 = "";
        }
        mobClickObtain.setValue(aid2);
        MobClickHelper.onEvent(mobClickObtain);
        IMainService iMainServiceCreateIMainServicebyMonsterPlugin = MainServiceImpl.createIMainServicebyMonsterPlugin(false);
        if (iMainServiceCreateIMainServicebyMonsterPlugin != null && iMainServiceCreateIMainServicebyMonsterPlugin.getAnchorType(context, aweme, this.c) != 0 && (anchorInfo = aweme.getAnchorInfo()) != null && (type = anchorInfo.getType()) != null) {
            iIntValue = type.intValue();
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_from", this.c);
        eventMapBuilderNewBuilder2.appendParam("enter_method", this.d);
        String aid3 = aweme.getAid();
        if (aid3 != null) {
            str4 = aid3;
        }
        eventMapBuilderNewBuilder2.appendParam("group_id", str4);
        eventMapBuilderNewBuilder2.appendParam("author_id", aweme.getAuthorUid());
        eventMapBuilderNewBuilder2.appendParam("aweme_type", aweme.getAwemeType());
        if (C21629519e6.LJJJJLL(aweme)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder2.appendParam("is_self", str);
        eventMapBuilderNewBuilder2.appendParam("anchor_type", iIntValue);
        eventMapBuilderNewBuilder2.appendParam("is_photo", aweme.isMultiImage() ? 1 : 0);
        eventMapBuilderNewBuilder2.appendParam("target_step", 1);
        eventMapBuilderNewBuilder2.appendParam("dou_plus_medium", LIZ(this.d));
        eventMapBuilderNewBuilder2.appendParam("dou_plus_entrance_type", 1);
        eventMapBuilderNewBuilder2.appendParam("dou_plus_entrance_level", 2);
        eventMapBuilderNewBuilder2.appendParam("dou_plus_referer", this.c);
        if (C21629519e6.LJJJJLL(aweme)) {
            str2 = "my_group";
        } else {
            str2 = "other_group";
        }
        eventMapBuilderNewBuilder2.appendParam("dou_plus_serving_type", str2);
        eventMapBuilderNewBuilder2.appendParam("dou_plus_order_type", LIZIZ(aweme));
        eventMapBuilderNewBuilder2.appendParam("is_slides", Boolean.valueOf(C1660490tCe.LJIIJJI(aweme)));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_dou_plus", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.DouPlusActionExecutor", "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.DouPlusActionExecutor", "onClick", "()V", "0");
    }

    public static String LIZ(String str) {
        if (Intrinsics.areEqual(str, "long_press")) {
            return "press_panel";
        }
        return "share_panel";
    }

    public static String LIZIZ(Aweme aweme) {
        Integer numValueOf;
        if (aweme != null && (numValueOf = Integer.valueOf(aweme.getAwemeType())) != null) {
            if (numValueOf.intValue() == 0) {
                return UGCMonitor.TYPE_VIDEO;
            }
            if (numValueOf.intValue() == 68) {
                return UGCMonitor.TYPE_PHOTO;
            }
            return "undefine";
        }
        return "undefine";
    }

    public final void LIZLLL(SharePackage sharePackage) {
        Context context;
        int iIntValue;
        String str;
        String str2;
        Bundle extras;
        AnchorInfo anchorInfo;
        Integer type;
        Aweme aweme = this.b;
        if (aweme == null || (context = this.a) == null) {
            return;
        }
        IMainService iMainServiceCreateIMainServicebyMonsterPlugin = MainServiceImpl.createIMainServicebyMonsterPlugin(false);
        if (iMainServiceCreateIMainServicebyMonsterPlugin != null && iMainServiceCreateIMainServicebyMonsterPlugin.getAnchorType(context, aweme, this.c) != 0 && (anchorInfo = aweme.getAnchorInfo()) != null && (type = anchorInfo.getType()) != null) {
            iIntValue = type.intValue();
        } else {
            iIntValue = 0;
        }
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null && extras.getBoolean("main_architecture")) {
            str = "show_dou_plus";
        } else {
            str = "show_presspanel_douplus";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.c);
        eventMapBuilderNewBuilder.appendParam("enter_method", this.d);
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
        eventMapBuilderNewBuilder.appendParam("aweme_type", aweme.getAwemeType());
        eventMapBuilderNewBuilder.appendParam("anchor_type", iIntValue);
        eventMapBuilderNewBuilder.appendParam("is_photo", aweme.isMultiImage() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("target_step", 1);
        eventMapBuilderNewBuilder.appendParam("dou_plus_medium", LIZ(this.d));
        eventMapBuilderNewBuilder.appendParam("dou_plus_entrance_type", 1);
        eventMapBuilderNewBuilder.appendParam("dou_plus_entrance_level", 2);
        eventMapBuilderNewBuilder.appendParam("dou_plus_referer", this.c);
        if (C21629519e6.LJJJJLL(aweme)) {
            str2 = "my_group";
        } else {
            str2 = "other_group";
        }
        eventMapBuilderNewBuilder.appendParam("dou_plus_serving_type", str2);
        eventMapBuilderNewBuilder.appendParam("dou_plus_order_type", LIZIZ(aweme));
        eventMapBuilderNewBuilder.appendParam("is_slides", Boolean.valueOf(C1660490tCe.LJIIJJI(aweme)));
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.DouPlusActionExecutor", "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.DouPlusActionExecutor", "onShow", "(Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v108, types: [T, java.lang.Boolean] */
    @Override // X.InterfaceC1091910ePa
    public final void k71(AwemeAdStatus awemeAdStatus) {
        long jCurrentTimeMillis;
        Context context;
        String strLJJLJ;
        String strLJJLIIIJLLLLLLLZ;
        String strLJJLJ2;
        String authorUid;
        String str;
        String strRelease;
        String string;
        if (this.f == -1) {
            jCurrentTimeMillis = -1;
        } else {
            jCurrentTimeMillis = System.currentTimeMillis() - this.f;
        }
        this.f = -1L;
        LJ(awemeAdStatus, null, jCurrentTimeMillis);
        if (awemeAdStatus != null && (context = this.a) != null) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.FALSE;
            }
            boolean zBooleanValue = ((Boolean) callScope.getCallResult().value).booleanValue();
            if (zBooleanValue) {
                strLJJLJ = awemeAdStatus.LJJLIIJ();
            } else {
                strLJJLJ = awemeAdStatus.LJJLJ();
            }
            Uri uri = Uri.parse(strLJJLJ);
            String str2 = this.c;
            String str3 = this.d;
            String str4 = "my_group";
            String str5 = "douyin_lite";
            if (Intrinsics.areEqual(uri.getScheme(), "aweme") && Intrinsics.areEqual(uri.getHost(), "webview")) {
                String queryParameter = uri.getQueryParameter("url");
                String queryParameter2 = uri.getQueryParameter("rn_schema");
                Aweme aweme = this.b;
                if (aweme != null) {
                    authorUid = aweme.getAuthorUid();
                } else {
                    authorUid = null;
                }
                if (TextUtils.equals(authorUid, AccountProxyService.userService().getCurUserId())) {
                    str = "share_own_video";
                } else {
                    str = "share_other_video";
                }
                if (!zBooleanValue) {
                    str5 = "douyin";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(queryParameter);
                sb.append("&from=");
                sb.append(str2);
                sb.append("&dou_plus_source=");
                sb.append(str5);
                sb.append("&dou_plus_sub_source=origin_entrance");
                String strRelease2 = "";
                if (!zBooleanValue) {
                    strRelease = "";
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("&dou_plus_medium=");
                    sb2.append(str);
                    strRelease = StringBuilderCache.release(sb2);
                }
                sb.append(strRelease);
                String strRelease3 = StringBuilderCache.release(sb);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(queryParameter2);
                sb3.append("&from=");
                sb3.append(str2);
                sb3.append("&dou_plus_source=");
                sb3.append(str5);
                sb3.append("&dou_plus_sub_source=origin_entrance");
                if (zBooleanValue) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("&dou_plus_medium=");
                    sb4.append(str);
                    strRelease2 = StringBuilderCache.release(sb4);
                }
                sb3.append(strRelease2);
                String strRelease4 = StringBuilderCache.release(sb3);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("&target_step=1&dou_plus_medium=");
                sb5.append(LIZ(str3));
                sb5.append("&dou_plus_entrance_type=1&dou_plus_entrance_level=2&dou_plus_referer=");
                sb5.append(str2);
                sb5.append("&dou_plus_serving_type=");
                if (!C21629519e6.LJJJJLL(this.b)) {
                    str4 = "other_group";
                }
                sb5.append(str4);
                sb5.append("&dou_plus_order_type=");
                sb5.append(LIZIZ(this.b));
                String strLJJJI = EnterpriseServiceImpl.LJJJJLL().LJJJI(StringBuilderCache.release(sb5));
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(strRelease3);
                sb6.append(strLJJJI);
                String strRelease5 = StringBuilderCache.release(sb6);
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(strRelease4);
                sb7.append(strLJJJI);
                String strRelease6 = StringBuilderCache.release(sb7);
                Bundle bundle = new Bundle();
                bundle.putBoolean("hide_nav_bar", true);
                bundle.putInt("bundle_webview_background", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(AppContextManager.INSTANCE.getApplicationContext().getResources(), R.color.__res_0x7f060005));
                if (TextUtils.equals("MX4 Pro", Build.MODEL)) {
                    String BRAND = Build.BRAND;
                    Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
                    Locale ROOT = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                    String lowerCase = BRAND.toLowerCase(ROOT);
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
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ui.mas1.act1.dou20", "endouplu1ordpag", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
                if (!zBooleanValue) {
                    ShareDependServiceImpl.LJJLIIIJ().LJJII();
                }
                Intrinsics.checkNotNull(uri);
                try {
                    Set<String> queryParameterNames = uri.getQueryParameterNames();
                    Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
                    for (String str6 : queryParameterNames) {
                        if (Intrinsics.areEqual(str6, "url")) {
                            builderClearQuery.appendQueryParameter("url", strRelease5);
                        } else if (Intrinsics.areEqual(str6, "rn_schema")) {
                            builderClearQuery.appendQueryParameter("rn_schema", strRelease6);
                        } else {
                            builderClearQuery.appendQueryParameter(str6, uri.getQueryParameter(str6));
                        }
                    }
                    string = builderClearQuery.build().toString();
                    Intrinsics.checkNotNull(string);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.mas1.act1.dou20", "apenftsch", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.log("enter dou+ failed, error srcUri: " + uri);
                    string = uri.toString();
                    Intrinsics.checkNotNull(string);
                }
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, string);
                smartRouteBuildRoute.withParam(bundle);
                smartRouteBuildRoute.open();
                return;
            }
            if (zBooleanValue || (strLJJLIIIJLLLLLLLZ = awemeAdStatus.LJJLIIIJLLLLLLLZ()) == null || (strLJJLIIIJLLLLLLLZ.length() == 0 && (strLJJLIIIJLLLLLLLZ = Api.LIZIZ) == null)) {
                strLJJLIIIJLLLLLLLZ = Api.LIZIZ;
            }
            StringBuilder sb8 = new StringBuilder();
            sb8.append(strLJJLIIIJLLLLLLLZ);
            if (zBooleanValue) {
                strLJJLJ2 = awemeAdStatus.LJJLIIJ();
            } else {
                strLJJLJ2 = awemeAdStatus.LJJLJ();
            }
            sb8.append(strLJJLJ2);
            sb8.append("&from=");
            sb8.append(str2);
            sb8.append("&hide_status_bar=0&status_bar_color=ffffff");
            Uri.Builder builderBuildUpon = Uri.parse(EnterpriseServiceImpl.LJJJJLL().LJJJI(sb8.toString())).buildUpon();
            if (!zBooleanValue) {
                str5 = "douyin";
            }
            Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("dou_plus_source", str5).appendQueryParameter("dou_plus_sub_source", "origin_entrance").appendQueryParameter("target_step", ProfileManager.VERSION).appendQueryParameter("dou_plus_medium", LIZ(str3)).appendQueryParameter("dou_plus_entrance_type", ProfileManager.VERSION).appendQueryParameter("dou_plus_entrance_level", "2").appendQueryParameter("dou_plus_referer", str2);
            if (!C21629519e6.LJJJJLL(this.b)) {
                str4 = "other_group";
            }
            builderAppendQueryParameter.appendQueryParameter("dou_plus_serving_type", str4).appendQueryParameter("dou_plus_order_type", LIZIZ(this.b));
            String string2 = builderBuildUpon.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            Intent intent = new Intent();
            intent.setData(Uri.parse(string2));
            intent.putExtra("hide_nav_bar", true);
            intent.putExtra("bundle_webview_background", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(AppContextManager.INSTANCE.getApplicationContext().getResources(), R.color.__res_0x7f060005));
            if (TextUtils.equals("MX4 Pro", Build.MODEL)) {
                String BRAND2 = Build.BRAND;
                Intrinsics.checkNotNullExpressionValue(BRAND2, "BRAND");
                Locale ROOT2 = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT2, "ROOT");
                String lowerCase2 = BRAND2.toLowerCase(ROOT2);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (TextUtils.equals("meizu", lowerCase2)) {
                    intent.putExtra("is_adjust_pan", true);
                    intent.putExtra("bundle_fix_webview", false);
                }
            }
            if (!zBooleanValue) {
                ShareDependServiceImpl.LJJLIIIJ().LJJII();
            }
            intent.putExtra("dou_plus_fail_monitor_url", string2);
            AppBaseUtils.LIZJ(context, intent);
        }
    }

    public final void LJ(AwemeAdStatus awemeAdStatus, Exception exc, long j) {
        ShareDependService shareDependServiceLJJLIIIJ = ShareDependServiceImpl.LJJLIIIJ();
        Aweme aweme = this.b;
        String str = this.c;
        String str2 = this.d;
        shareDependServiceLJJLIIIJ.LJJIIJ(aweme, awemeAdStatus, exc, str, str2, LIZ(str2), LIZIZ(this.b), j, false);
    }

    public C1091880ePX(Context context, Aweme aweme, String enterFrom, String enterMethod) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.a = context;
        this.b = aweme;
        this.c = enterFrom;
        this.d = enterMethod;
        this.f = -1L;
    }

    @Override // X.InterfaceC1091910ePa
    public final void hs0(Exception exc, AwemeAdStatus awemeAdStatus, String str, Aweme aweme) {
        long jCurrentTimeMillis;
        String authorUid;
        if (this.f == -1) {
            jCurrentTimeMillis = -1;
        } else {
            jCurrentTimeMillis = System.currentTimeMillis() - this.f;
        }
        this.f = -1L;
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
            TrackerAttributionWrapper.mobClickHelperOnEventV3("dou_promote_layer_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.DouPlusActionExecutor", "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.DouPlusActionExecutor", "onCheckAwemeAdStatusFail", "(Ljava/lang/Exception;Lcom/ss/android/ugc/aweme/feed/model/AwemeAdStatus;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
            if (apiServerException.getErrorCode() == 2352) {
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("enter_from", this.c);
                eventMapBuilderNewBuilder2.appendParam(MiPushMessage.KEY_CONTENT, "gd_promoted");
                eventMapBuilderNewBuilder2.appendParam("group_id", str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("promote_layer_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.DouPlusActionExecutor", "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.DouPlusActionExecutor", "onCheckAwemeAdStatusFail", "(Ljava/lang/Exception;Lcom/ss/android/ugc/aweme/feed/model/AwemeAdStatus;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
            }
            LJ(awemeAdStatus, exc, jCurrentTimeMillis);
            return;
        }
        if (!(exc instanceof CronetIOException)) {
            return;
        }
        DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f1125af).show();
    }
}
