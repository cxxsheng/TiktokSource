package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.app.deprecated.AdsCommands;
import com.ss.android.ugc.aweme.app.experiment.LiveHandleUrlPluginOpt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0j4S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1271010j4S {
    public final List<AbstractC1271100j4b> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1271100j4b[]{new AbstractC1271100j4b() { // from class: X.0j4V
        public final C1271070j4Y LIZ = new C1271070j4Y();

        @Override // X.AbstractC1271100j4b
        public final String LIZJ() {
            return "FeedCommandV2";
        }

        @Override // X.AbstractC1271100j4b
        public final String LIZIZ(Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            return this.LIZ.enterTo(uri);
        }

        @Override // X.AbstractC1271100j4b
        public final boolean LJFF(Intent deeplinkIntent, Uri uri, String scheme, String host, String path) {
            Intrinsics.checkNotNullParameter(deeplinkIntent, "deeplinkIntent");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(scheme, "scheme");
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(path, "path");
            return this.LIZ.match(host, path);
        }

        @Override // X.AbstractC1271100j4b
        public final Intent LIZ(Context context, Intent deeplinkIntent, Uri uri, String host, String path, String fromTokenType, boolean z) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(deeplinkIntent, "deeplinkIntent");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(fromTokenType, "fromTokenType");
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_AdsCommandLancet_buildIntent(this.LIZ, context, uri, host, path, fromTokenType, z);
        }
    }, new AbstractC1271100j4b() { // from class: X.0j4Q
        public final C809290Vi8 LIZ = new C809290Vi8();

        @Override // X.AbstractC1271100j4b
        public final String LIZJ() {
            return "HandleUrlCommandV2";
        }

        @Override // X.AbstractC1271100j4b
        public final String LIZIZ(Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            return this.LIZ.enterTo(uri);
        }

        @Override // X.AbstractC1271100j4b
        public final boolean LJFF(Intent deeplinkIntent, Uri uri, String scheme, String host, String path) {
            Intrinsics.checkNotNullParameter(deeplinkIntent, "deeplinkIntent");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(scheme, "scheme");
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(path, "path");
            return this.LIZ.match(host, path);
        }

        @Override // X.AbstractC1271100j4b
        public final Intent LIZ(Context context, Intent deeplinkIntent, Uri uri, String host, String path, String fromTokenType, boolean z) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(deeplinkIntent, "deeplinkIntent");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(fromTokenType, "fromTokenType");
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_AdsCommandLancet_buildIntent(this.LIZ, context, uri, host, path, fromTokenType, z);
        }
    }, new AbstractC1271100j4b() { // from class: X.0j4R
        public final C1271490j5E LIZ = new C1271490j5E();

        @Override // X.AbstractC1271100j4b
        public final String LIZJ() {
            return "SearchCommandV2";
        }

        @Override // X.AbstractC1271100j4b
        public final String LIZIZ(Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            return this.LIZ.enterTo(uri);
        }

        @Override // X.AbstractC1271100j4b
        public final boolean LJFF(Intent deeplinkIntent, Uri uri, String scheme, String host, String path) {
            Intrinsics.checkNotNullParameter(deeplinkIntent, "deeplinkIntent");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(scheme, "scheme");
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(path, "path");
            return this.LIZ.match(host, path);
        }

        @Override // X.AbstractC1271100j4b
        public final Intent LIZ(Context context, Intent deeplinkIntent, Uri uri, String host, String path, String fromTokenType, boolean z) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(deeplinkIntent, "deeplinkIntent");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(fromTokenType, "fromTokenType");
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_AdsCommandLancet_buildIntent(this.LIZ, context, uri, host, path, fromTokenType, z);
        }
    }, new AbstractC1271100j4b() { // from class: X.0j4P
        public final C1271430j58 LIZ = new C1271430j58();

        @Override // X.AbstractC1271100j4b
        public final String LIZJ() {
            return "AwemeDetailCommandV2";
        }

        @Override // X.AbstractC1271100j4b
        public final String LIZIZ(Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            return this.LIZ.enterTo(uri);
        }

        @Override // X.AbstractC1271100j4b
        public final boolean LJFF(Intent deeplinkIntent, Uri uri, String scheme, String host, String path) {
            Intrinsics.checkNotNullParameter(deeplinkIntent, "deeplinkIntent");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(scheme, "scheme");
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(path, "path");
            return this.LIZ.match(host, path);
        }

        @Override // X.AbstractC1271100j4b
        public final Intent LIZ(Context context, Intent deeplinkIntent, Uri uri, String host, String path, String fromTokenType, boolean z) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(deeplinkIntent, "deeplinkIntent");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(fromTokenType, "fromTokenType");
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_AdsCommandLancet_buildIntent(new C1271430j58(), context, uri, host, path, fromTokenType, z);
        }
    }, new AbstractC1271100j4b() { // from class: X.0j4T
        public final C1271690j5Y LIZ = new C1271690j5Y();

        @Override // X.AbstractC1271100j4b
        public final String LIZJ() {
            return "DouyinDetailCommandV2";
        }

        @Override // X.AbstractC1271100j4b
        public final void LJI(String str) {
            this.LIZ.setPushBodyStr(str);
        }

        @Override // X.AbstractC1271100j4b
        public final String LIZIZ(Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.LIZ.getClass();
            return "detail";
        }

        @Override // X.AbstractC1271100j4b
        public final boolean LJFF(Intent deeplinkIntent, Uri uri, String scheme, String host, String path) {
            Intrinsics.checkNotNullParameter(deeplinkIntent, "deeplinkIntent");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(scheme, "scheme");
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(path, "path");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(host);
            sb.append(path);
            return StringsKt__StringsJVMKt.startsWith$default(StringBuilderCache.release(sb), "aweme/detail/", false, 2, null);
        }

        @Override // X.AbstractC1271100j4b
        public final Intent LIZ(Context context, Intent deeplinkIntent, Uri uri, String host, String path, String fromTokenType, boolean z) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(deeplinkIntent, "deeplinkIntent");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(fromTokenType, "fromTokenType");
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_AdsCommandLancet_buildIntent(this.LIZ, context, uri, host, path, fromTokenType, z);
        }
    }, new AbstractC1271100j4b() { // from class: X.0j4U
        public final C1271700j5Z LIZ = new C1271700j5Z();

        @Override // X.AbstractC1271100j4b
        public final String LIZJ() {
            return "TuwenDetailCommandV2";
        }

        @Override // X.AbstractC1271100j4b
        public final String LIZIZ(Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.LIZ.getClass();
            return "detail";
        }

        @Override // X.AbstractC1271100j4b
        public final boolean LJFF(Intent deeplinkIntent, Uri uri, String scheme, String host, String path) {
            Intrinsics.checkNotNullParameter(deeplinkIntent, "deeplinkIntent");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(scheme, "scheme");
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(path, "path");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(host);
            sb.append(path);
            return StringsKt__StringsJVMKt.startsWith$default(StringBuilderCache.release(sb), "tuwen/detail/", false, 2, null);
        }

        @Override // X.AbstractC1271100j4b
        public final Intent LIZ(Context context, Intent deeplinkIntent, Uri uri, String host, String path, String fromTokenType, boolean z) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(deeplinkIntent, "deeplinkIntent");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(fromTokenType, "fromTokenType");
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_AdsCommandLancet_buildIntent(this.LIZ, context, uri, host, path, fromTokenType, z);
        }
    }, new AbstractC1271100j4b() { // from class: X.0aPU
        @Override // X.AbstractC1271100j4b
        public final Intent LIZ(Context context, Intent deeplinkIntent, Uri uri, String host, String path, String fromTokenType, boolean z) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(deeplinkIntent, "deeplinkIntent");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(fromTokenType, "fromTokenType");
            return null;
        }

        @Override // X.AbstractC1271100j4b
        public final String LIZIZ(Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            return "widget_open";
        }

        @Override // X.AbstractC1271100j4b
        public final String LIZJ() {
            return "DesktopWidgetCommandV2";
        }

        @Override // X.AbstractC1271100j4b
        public final void LIZLLL(Context context, Uri uri, boolean z) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            super.LIZLLL(context, uri, z);
            try {
                String string = uri.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("snssdk");
                sb.append(AppContextManager.INSTANCE.getAppId());
                SmartRouter.buildRoute(context, StringsKt__StringsJVMKt.replaceFirst$default(string, StringBuilderCache.release(sb), "sslocal", false, 4, (Object) null)).open();
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ap.dep2.DesktopWidgetCommandV2", "huri", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }

        @Override // X.AbstractC1271100j4b
        public final boolean LJFF(Intent deeplinkIntent, Uri uri, String scheme, String host, String path) {
            Intrinsics.checkNotNullParameter(deeplinkIntent, "deeplinkIntent");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(scheme, "scheme");
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(path, "path");
            try {
                String queryParameter = uri.getQueryParameter("gd_label");
                if (queryParameter == null) {
                    return false;
                }
                ABManager aBManager = ABManager.getInstance();
                String[] strArr = C3081011g.LIZ;
                String[] strArr2 = (String[]) aBManager.getValueSafely(true, "ug_desktop_widget_crop_deeplink_exp", 31744, strArr);
                if (strArr2 != null) {
                    strArr = strArr2;
                }
                for (String str : strArr) {
                    if (StringsKt__StringsKt.contains$default((CharSequence) queryParameter, (CharSequence) str, false, 2, (Object) null)) {
                        return true;
                    }
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
                return false;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ap.dep2.DesktopWidgetCommandV2", "mat", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return false;
            }
        }
    }, new AbstractC1271100j4b() { // from class: X.0j4K
        @Override // X.AbstractC1271100j4b
        public final String LIZJ() {
            return "SmartRouteCommandV2";
        }

        @Override // X.AbstractC1271100j4b
        public final String LIZIZ(Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            if (TextUtils.isEmpty(uri.getHost())) {
                return "homepage_hot";
            }
            String host = uri.getHost();
            Intrinsics.checkNotNull(host);
            return host;
        }

        @Override // X.AbstractC1271100j4b
        public final boolean LJFF(Intent deeplinkIntent, Uri uri, String scheme, String host, String path) {
            Intrinsics.checkNotNullParameter(deeplinkIntent, "deeplinkIntent");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(scheme, "scheme");
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(path, "path");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(host);
            sb.append(path);
            String strRelease = StringBuilderCache.release(sb);
            if (!Intrinsics.areEqual(strRelease, "mall/xtab") && !Intrinsics.areEqual(strRelease, "land_tab")) {
                return false;
            }
            return true;
        }

        @Override // X.AbstractC1271100j4b
        public final Intent LIZ(Context context, Intent deeplinkIntent, Uri uri, String host, String path, String fromTokenType, boolean z) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(deeplinkIntent, "deeplinkIntent");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(fromTokenType, "fromTokenType");
            Bundle bundle = new Bundle();
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, uri.toString());
            smartRouteBuildRoute.withParam("is_from_push", z);
            smartRouteBuildRoute.withParam("token_request_id", deeplinkIntent.getStringExtra("token_request_id"));
            smartRouteBuildRoute.withParam("___route_in_monitor_session___", "");
            smartRouteBuildRoute.withParam("from_token_type", fromTokenType);
            smartRouteBuildRoute.withParam("from_notification", z);
            smartRouteBuildRoute.withParam("event_back_value", bundle);
            Intent intentBuildIntent = smartRouteBuildRoute.buildIntent();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SmartRouteCommandV2.buildIntent, intent = ");
            sb.append(intentBuildIntent);
            Log.d("SmartRouteCommandV2", StringBuilderCache.release(sb));
            return intentBuildIntent;
        }
    }, new AbstractC1271100j4b() { // from class: X.0aPT
        public final AdsCommands.WebLiveCommand LIZ = new AdsCommands.WebLiveCommand();

        @Override // X.AbstractC1271100j4b
        public final Intent LIZ(Context context, Intent deeplinkIntent, Uri uri, String host, String path, String fromTokenType, boolean z) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(deeplinkIntent, "deeplinkIntent");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(fromTokenType, "fromTokenType");
            return null;
        }

        @Override // X.AbstractC1271100j4b
        public final String LIZJ() {
            return "WebLiveCommandV2";
        }

        @Override // X.AbstractC1271100j4b
        public final boolean LJ() {
            return true;
        }

        @Override // X.AbstractC1271100j4b
        public final String LIZIZ(Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            return this.LIZ.enterTo(uri);
        }

        @Override // X.AbstractC1271100j4b
        public final void LIZLLL(Context context, Uri uri, boolean z) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.LIZ.handleUri(context, uri, z);
        }

        @Override // X.AbstractC1271100j4b
        public final boolean LJFF(Intent deeplinkIntent, Uri uri, String scheme, String host, String path) {
            Intrinsics.checkNotNullParameter(deeplinkIntent, "deeplinkIntent");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(scheme, "scheme");
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(path, "path");
            boolean zAreEqual = Intrinsics.areEqual(host, "webcast_room");
            if (zAreEqual) {
                LiveHandleUrlPluginOpt.LIZIZ = true;
            }
            return zAreEqual;
        }
    }, new AbstractC1271100j4b() { // from class: X.0j4N
        public final C809400ViJ LIZ = new C809400ViJ();

        @Override // X.AbstractC1271100j4b
        public final String LIZJ() {
            return "LynxPageCommandV2";
        }

        @Override // X.AbstractC1271100j4b
        public final boolean LJ() {
            return true;
        }

        @Override // X.AbstractC1271100j4b
        public final String LIZIZ(Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            return this.LIZ.enterTo(uri);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v12, types: [T, java.lang.Boolean] */
        @Override // X.AbstractC1271100j4b
        public final boolean LJFF(Intent deeplinkIntent, Uri uri, String scheme, String host, String path) {
            Intrinsics.checkNotNullParameter(deeplinkIntent, "deeplinkIntent");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(scheme, "scheme");
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(path, "path");
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.valueOf(this.LIZ.match(uri, scheme, host, path));
            }
            return ((Boolean) callScope.getCallResult().value).booleanValue();
        }

        @Override // X.AbstractC1271100j4b
        public final Intent LIZ(Context context, Intent deeplinkIntent, Uri uri, String host, String path, String fromTokenType, boolean z) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(deeplinkIntent, "deeplinkIntent");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(fromTokenType, "fromTokenType");
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_AdsCommandLancet_buildIntent(this.LIZ, context, uri, host, path, fromTokenType, z);
        }
    }, new AbstractC1271100j4b() { // from class: X.0j4X
        public final C1271410j56 LIZ = new C1271410j56();

        @Override // X.AbstractC1271100j4b
        public final Intent LIZ(Context context, Intent deeplinkIntent, Uri uri, String host, String path, String fromTokenType, boolean z) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(deeplinkIntent, "deeplinkIntent");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(fromTokenType, "fromTokenType");
            return null;
        }

        @Override // X.AbstractC1271100j4b
        public final String LIZJ() {
            return "OpenPlayLetVideoCommandV2";
        }

        @Override // X.AbstractC1271100j4b
        public final boolean LJ() {
            return true;
        }

        @Override // X.AbstractC1271100j4b
        public final String LIZIZ(Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            return this.LIZ.enterTo(uri);
        }

        @Override // X.AbstractC1271100j4b
        public final void LIZLLL(Context context, Uri uri, boolean z) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.LIZ.handleUri(context, uri, z);
        }

        @Override // X.AbstractC1271100j4b
        public final boolean LJFF(Intent deeplinkIntent, Uri uri, String scheme, String host, String path) {
            Intrinsics.checkNotNullParameter(deeplinkIntent, "deeplinkIntent");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(scheme, "scheme");
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(path, "path");
            return this.LIZ.match(host, path);
        }
    }, new AbstractC1271100j4b() { // from class: X.0j4W
        public final C19868512hk LIZ = new C19868512hk();

        @Override // X.AbstractC1271100j4b
        public final Intent LIZ(Context context, Intent deeplinkIntent, Uri uri, String host, String path, String fromTokenType, boolean z) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(deeplinkIntent, "deeplinkIntent");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(fromTokenType, "fromTokenType");
            return null;
        }

        @Override // X.AbstractC1271100j4b
        public final String LIZJ() {
            return "MicroappCommandV2";
        }

        @Override // X.AbstractC1271100j4b
        public final boolean LJ() {
            return true;
        }

        @Override // X.AbstractC1271100j4b
        public final String LIZIZ(Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            return this.LIZ.enterTo(uri);
        }

        @Override // X.AbstractC1271100j4b
        public final void LIZLLL(Context context, Uri uri, boolean z) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.LIZ.handleUri(context, uri, z);
        }

        @Override // X.AbstractC1271100j4b
        public final boolean LJFF(Intent deeplinkIntent, Uri uri, String scheme, String host, String path) {
            Intrinsics.checkNotNullParameter(deeplinkIntent, "deeplinkIntent");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(scheme, "scheme");
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(path, "path");
            return this.LIZ.match(host, path);
        }
    }});
    public AbstractC1271100j4b LIZIZ;
}
