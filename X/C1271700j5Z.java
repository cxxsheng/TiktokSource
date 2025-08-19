package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.app.DeepLinkHandlerActivity;
import com.ss.android.ugc.aweme.legou.biz.api.LegouBizServiceDefault;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl;
import com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0j5Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1271700j5Z extends AbstractC1270940j4L {
    public final String LIZ = "click_push_videoat";
    public final String LIZIZ = "follow_card_push_publish";

    @Override // X.AbstractC1270940j4L
    public final String enterTo(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return "detail";
    }

    @Override // X.AbstractC1270940j4L
    public String name() {
        return "DetailCommand";
    }

    public static boolean LIZLLL() {
        Activity[] activityStack = ActivityStack.getActivityStack();
        Intrinsics.checkNotNull(activityStack);
        Iterator<Integer> it = ArraysKt___ArraysKt.getIndices(activityStack).iterator();
        Integer num = null;
        while (it.hasNext()) {
            Integer next = it.next();
            int iIntValue = next.intValue();
            Activity activity = activityStack[iIntValue];
            if (!(activity instanceof DeepLinkHandlerActivity)) {
                String className = activity.getComponentName().getClassName();
                Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
                if (!Intrinsics.areEqual(CollectionsKt___CollectionsKt.last(StringsKt__StringsKt.split$default((CharSequence) className, new String[]{"."}, false, 0, 6, (Object) null)), "PushActivity")) {
                    String className2 = activityStack[iIntValue].getComponentName().getClassName();
                    Intrinsics.checkNotNullExpressionValue(className2, "getClassName(...)");
                    if (!Intrinsics.areEqual(CollectionsKt___CollectionsKt.last(StringsKt__StringsKt.split$default((CharSequence) className2, new String[]{"."}, false, 0, 6, (Object) null)), "NotificationClickedActivity")) {
                        num = next;
                    }
                }
            }
        }
        Integer num2 = num;
        if (num2 == null) {
            return false;
        }
        num2.intValue();
        Activity activity2 = activityStack[num2.intValue()];
        if ((activity2 instanceof IMainActivity) && !MainActivityTabServiceImpl.LJI().LJFF(activity2)) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(String str) {
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"HOME", "FOLLOW", "FAMILIAR"});
        if (!TextUtils.isEmpty(str) && CollectionsKt___CollectionsKt.contains(listListOf, str)) {
            return true;
        }
        return false;
    }

    public static boolean LJ(Context context) {
        if (context instanceof Activity) {
            return ((Activity) context).isTaskRoot();
        }
        Activity[] activityStack = ActivityStack.getActivityStack();
        Intrinsics.checkNotNullExpressionValue(activityStack, "getActivityStack(...)");
        if (activityStack.length == 0) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1270940j4L
    public final boolean match(String host, String path) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(path, "path");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(host);
        sb.append(path);
        if (!StringsKt__StringsJVMKt.startsWith$default(StringBuilderCache.release(sb), "aweme/detail/", false, 2, null)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(host);
            sb2.append(path);
            if (!StringsKt__StringsJVMKt.startsWith$default(StringBuilderCache.release(sb2), "tuwen/detail/", false, 2, null)) {
                return false;
            }
        }
        return true;
    }

    public static Intent LIZJ(Context context, Uri uri, String str) {
        Intent mainActivityIntent = HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).getMainActivityIntent(context);
        mainActivityIntent.putExtra("id", uri.getLastPathSegment());
        mainActivityIntent.putExtra("refer", uri.getQueryParameter("label"));
        mainActivityIntent.putExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB", str);
        mainActivityIntent.putExtra("gd_label", uri.getQueryParameter("gd_label"));
        LegouBizServiceDefault.LJJIJLIJ().LJJIIJ();
        return mainActivityIntent;
    }

    @Override // X.AbstractC1270940j4L
    public Intent buildIntent(Activity activity, Uri uri, String host, String path, String fromTokenType, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(fromTokenType, "fromTokenType");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_AdsCommandLancet_buildIntent((AbstractC1270940j4L) this, (Context) activity, uri, host, path, fromTokenType, z);
    }

    /* JADX WARN: Type inference failed for: r0v22, types: [T, kotlin.Unit] */
    public final Intent LIZIZ(Context context, Uri uri, String str, String str2, boolean z, boolean z2) {
        int i;
        Intent intentBuildIntent = SmartRouter.buildRoute(context, "//detail").buildIntent();
        String queryParameter = uri.getQueryParameter("gd_label");
        String queryParameter2 = uri.getQueryParameter("push_id");
        String queryParameter3 = uri.getQueryParameter("from");
        boolean zAreEqual = Intrinsics.areEqual(uri.getQueryParameter("is_story"), ProfileManager.VERSION);
        if (TextUtils.isEmpty(str)) {
            str = str2;
        }
        if (!TextUtils.isEmpty(queryParameter3)) {
            str = "mp_page";
        }
        intentBuildIntent.putExtra("life_share_ext", uri.getQueryParameter("life_share_ext"));
        intentBuildIntent.putExtra("from_micro_app", queryParameter3);
        intentBuildIntent.putExtra("from_adsapp_activity", true);
        intentBuildIntent.putExtra("refer", str);
        intentBuildIntent.putExtra("id", uri.getLastPathSegment());
        intentBuildIntent.putExtra("from_uid", uri.getQueryParameter("from_uid"));
        intentBuildIntent.putExtra("is_story", zAreEqual);
        intentBuildIntent.putExtra("ecom_share_track_params", uri.getQueryParameter("ecom_share_track_params"));
        if (TextUtils.equals(str, this.LIZIZ)) {
            intentBuildIntent.putExtra("from_recommend_card", 1);
        }
        if (Intrinsics.areEqual(uri.getQueryParameter("pop_type"), "share_panel")) {
            i = 3;
        } else {
            i = 0;
        }
        intentBuildIntent.putExtra("task_type", i);
        handleFlavorDiff(1, uri, intentBuildIntent, z);
        if (z2 && C1270020j2r.LIZ().LIZ) {
            intentBuildIntent.putExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB", "FOLLOW");
            intentBuildIntent.putExtra("extra_story_is_friend", 1);
        }
        if (TextUtils.equals(queryParameter, "click_push_offline_friend_post")) {
            intentBuildIntent.putExtra("gd_label", queryParameter);
            intentBuildIntent.putExtra("is_outer_push", true);
            intentBuildIntent.putExtra("push_id", queryParameter2);
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        return intentBuildIntent;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0433  */
    /* JADX WARN: Type inference failed for: r0v56, types: [T, java.lang.Boolean] */
    @Override // X.AbstractC1270940j4L
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.content.Intent buildIntent(android.content.Context r54, android.net.Uri r55, java.lang.String r56, java.lang.String r57, java.lang.String r58, boolean r59) {
        /*
            Method dump skipped, instructions count: 1470
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1271700j5Z.buildIntent(android.content.Context, android.net.Uri, java.lang.String, java.lang.String, java.lang.String, boolean):android.content.Intent");
    }
}
