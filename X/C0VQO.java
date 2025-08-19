package X;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.account.api.ICommonRequestApi;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsDataManager;
import com.ss.android.ugc.aweme.account.business.multiaccounts.ebusiness.EBusinessMultiAccountsManagerActivity;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.0VQO, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VQO {
    public static String LIZ = "";
    public static Uri LIZIZ;
    public static final C0VPZ LIZJ;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0VPZ] */
    static {
        Uri uri = Uri.parse("");
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        LIZIZ = uri;
        LIZJ = new IAccountService.ILoginOrLogoutListener() { // from class: X.0VPZ
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "EBusinessAccountHelper";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (i == 1 && z) {
                    C0VQO.LIZ(C0VQO.LIZIZ, C0VQO.LIZ);
                }
            }
        };
    }

    public static Uri LJ(Uri uri) {
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.clearQuery();
        for (String str : uri.getQueryParameterNames()) {
            if (!Intrinsics.areEqual(str, "open_id")) {
                Iterator<String> it = uri.getQueryParameters(str).iterator();
                while (it.hasNext()) {
                    builderBuildUpon.appendQueryParameter(str, it.next());
                }
            } else {
                builderBuildUpon.appendQueryParameter(str, "");
            }
        }
        return builderBuildUpon.build();
    }

    public static void LIZ(final Uri uri, String str) {
        AccountProxyService.get().removeLoginOrLogoutListener(LIZJ);
        if (!AccountProxyService.get().userService().isLogin()) {
            return;
        }
        ICommonRequestApi commonRequestProxy = BDAccountDelegate.getCommonRequestProxy();
        String str2 = "";
        String curSecUserId = "";
        String strRelease = "";
        for (C801500VPl c801500VPl : SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.filterNotNull(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(MultiAccountsDataManager.LIZLLL()), AFLambdaS377S0000000_19.get$arr$(BalanceExecutionNormalLow.ID))))) {
            if (StringUtilsKt.isNonNullOrEmpty(c801500VPl.LJII())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(curSecUserId);
                sb.append(c801500VPl.LJII());
                sb.append('|');
                curSecUserId = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(c801500VPl.LJIIIZ());
                sb2.append('|');
                strRelease = StringBuilderCache.release(sb2);
            }
        }
        if (Intrinsics.areEqual(curSecUserId, "") || Intrinsics.areEqual(curSecUserId, "|")) {
            curSecUserId = AccountProxyService.get().userService().getCurSecUserId();
            Intrinsics.checkNotNullExpressionValue(curSecUserId, "getCurSecUserId(...)");
        }
        if (StringsKt__StringsJVMKt.endsWith$default(curSecUserId, "|", false, 2, null)) {
            curSecUserId = curSecUserId.substring(0, curSecUserId.length() - 1);
            Intrinsics.checkNotNullExpressionValue(curSecUserId, "substring(...)");
        }
        String queryParameter = uri.getQueryParameter("client_key");
        if (queryParameter != null) {
            str2 = queryParameter;
        }
        commonRequestProxy.LIZIZ("/user/switch_account/filter_user/", MapsKt__MapsKt.mapOf(TuplesKt.to("mix_mode", ProfileManager.VERSION), TuplesKt.to("open_id", str), TuplesKt.to("client_key", str2), TuplesKt.to("sec_multi_uids", curSecUserId)), new AbsApiCall<CommonRequestResponse>() { // from class: X.0VQP
            @Override // com.bytedance.sdk.account.api.call.AbsApiCall
            public final void onResponse(BaseApiResponse baseApiResponse) {
                CommonRequestResponse commonRequestResponse = (CommonRequestResponse) baseApiResponse;
                if (commonRequestResponse != null) {
                    Uri uri2 = uri;
                    boolean z = commonRequestResponse.success;
                    if (z) {
                        String str3 = C0VQO.LIZ;
                        JSONObject data = commonRequestResponse.data;
                        Intrinsics.checkNotNullExpressionValue(data, "data");
                        C0VQO.LIZJ(uri2, data, true);
                        return;
                    }
                    if (!z) {
                        if (commonRequestResponse.error == 1323) {
                            String str4 = C0VQO.LIZ;
                            JSONObject data2 = commonRequestResponse.data;
                            Intrinsics.checkNotNullExpressionValue(data2, "data");
                            C0VQO.LIZJ(uri2, data2, false);
                            return;
                        }
                        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                        if (currentActivity != null) {
                            DmtToast.makeNeutralToast(currentActivity, commonRequestResponse.mDetailErrorMsg).show();
                        }
                        C0VQO.LIZIZ(uri2, false);
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
            }
        });
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(android.net.Uri r9, boolean r10) {
        /*
            if (r9 != 0) goto L3
            return
        L3:
            java.lang.String r0 = "next"
            java.lang.String r5 = r9.getQueryParameter(r0)
            if (r5 != 0) goto Lc
            return
        Lc:
            java.lang.String r0 = "saas_ecom_scene"
            java.lang.String r1 = r9.getQueryParameter(r0)
            java.lang.String r0 = "saas_internal_anchor"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            java.lang.String r4 = "c.s.a.u.aw.ac.bu.mul16.eb.ebu"
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            if (r0 == 0) goto L91
            java.lang.String r0 = "target_host"
            java.lang.String r1 = r9.getQueryParameter(r0)
            if (r1 == 0) goto L2f
            int r0 = r1.hashCode()
            switch(r0) {
                case 49: goto L38;
                case 50: goto L41;
                case 51: goto L4c;
                case 52: goto L57;
                default: goto L2f;
            }
        L2f:
            java.lang.String r1 = ""
        L31:
            int r0 = r1.length()
            if (r0 != 0) goto L62
            return
        L38:
            boolean r0 = r1.equals(r2)
            if (r0 == 0) goto L2f
            java.lang.String r1 = "sslocal://webcast_webview?"
            goto L31
        L41:
            java.lang.String r0 = "2"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L2f
            java.lang.String r1 = "sslocal://webcast_lynxview?"
            goto L31
        L4c:
            java.lang.String r0 = "3"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L2f
            java.lang.String r1 = "aweme://webview/?"
            goto L31
        L57:
            java.lang.String r0 = "4"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L2f
            java.lang.String r1 = "aweme://lynxview/?"
            goto L31
        L62:
            java.lang.String r1 = r1.concat(r5)
            if (r10 != 0) goto L79
            android.net.Uri r1 = android.net.Uri.parse(r1)     // Catch: java.lang.Exception -> L87
            java.lang.String r0 = "parse(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L87
            android.net.Uri r0 = LJ(r1)     // Catch: java.lang.Exception -> L87
            java.lang.String r1 = java.lang.String.valueOf(r0)     // Catch: java.lang.Exception -> L87
        L79:
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE     // Catch: java.lang.Exception -> L87
            android.app.Activity r0 = r0.getCurrentActivity()     // Catch: java.lang.Exception -> L87
            com.bytedance.router.SmartRoute r0 = com.bytedance.router.SmartRouter.buildRoute(r0, r1)     // Catch: java.lang.Exception -> L87
            r0.open()     // Catch: java.lang.Exception -> L87
            return
        L87:
            r1 = move-exception
            java.lang.String r0 = "ennexpag"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r0, r3, r2)
            r1.getMessage()
            return
        L91:
            boolean r0 = kotlin.text.StringsKt.isBlank(r5)
            if (r0 != 0) goto Lcb
            if (r10 != 0) goto La4
            java.lang.String r6 = "%22show_law%22%3A0"
            java.lang.String r7 = "%22show_law%22%3A1"
            r8 = 0
            r9 = 4
            r10 = 0
            java.lang.String r5 = kotlin.text.StringsKt.replace$default(r5, r6, r7, r8, r9, r10)
        La4:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "sslocal://webcast_room/?"
            r1.append(r0)
            r1.append(r5)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE     // Catch: java.lang.Exception -> Lc2
            android.app.Activity r0 = r0.getCurrentActivity()     // Catch: java.lang.Exception -> Lc2
            com.bytedance.router.SmartRoute r0 = com.bytedance.router.SmartRouter.buildRoute(r0, r1)     // Catch: java.lang.Exception -> Lc2
            r0.open()     // Catch: java.lang.Exception -> Lc2
            return
        Lc2:
            r1 = move-exception
            java.lang.String r0 = "enlivro"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r0, r3, r2)
            r1.getMessage()
        Lcb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0VQO.LIZIZ(android.net.Uri, boolean):void");
    }

    public static void LIZJ(Uri uri, JSONObject data, boolean z) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(uri, "uri");
        String strOptString = data.optString("sec_user_id");
        if (strOptString == null) {
            strOptString = "";
        }
        if (z) {
            if (Intrinsics.areEqual(AccountProxyService.get().userService().getCurSecUserId(), strOptString)) {
                LIZIZ(uri, true);
                return;
            } else {
                LIZLLL(uri, strOptString, true);
                return;
            }
        }
        if (!z) {
            LIZLLL(uri, "", false);
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static void LIZLLL(Uri uri, String str, boolean z) {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("isLoginDouyin", z);
            String queryParameter = uri.getQueryParameter("app_name");
            String str2 = "";
            if (queryParameter == null) {
                queryParameter = "";
            }
            bundle.putString("app_name", queryParameter);
            String queryParameter2 = uri.getQueryParameter("nick_name");
            if (queryParameter2 == null) {
                queryParameter2 = "";
            }
            bundle.putString("nick_name", queryParameter2);
            bundle.putString("sec_user_id", str);
            String queryParameter3 = uri.getQueryParameter("next");
            if (queryParameter3 == null) {
                queryParameter3 = "";
            }
            bundle.putString("after_switch_account_next_enter_live_room_uri", queryParameter3);
            bundle.putString("uri", uri.toString());
            String queryParameter4 = uri.getQueryParameter("saas_ecom_scene");
            if (queryParameter4 != null) {
                str2 = queryParameter4;
            }
            bundle.putString(Scene.SCENE_SERVICE, str2);
            Intent intent = new Intent(currentActivity, (Class<?>) EBusinessMultiAccountsManagerActivity.class);
            intent.putExtras(bundle);
            intent.putExtra("enter_from", "outside_app");
            intent.putExtra("enter_method", "switch_account");
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(currentActivity, intent);
        }
    }
}
