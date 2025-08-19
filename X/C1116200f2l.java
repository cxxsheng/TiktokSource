package X;

import Y.AConsumerS112S0100000_25;
import Y.AFunctionS458S0100000_25;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.RemoteViews;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.following.model.FollowWidgetUpdateResponse;
import com.ss.android.ugc.aweme.following.model.WidgetUserInfo;
import com.ss.android.ugc.aweme.following.ui.widget.FollowUpdateSmallAction;
import com.ss.android.ugc.aweme.following.utils.FollowUpdateWidgetManager;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f2l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1116200f2l extends BaseDesktopWidgetAction {
    public static final C1116200f2l f = new C1116200f2l();
    public static final AppWidgetKey g = AppWidgetKey.HOMEPAGE_FOLLOW_BIG_WIDGET;
    public static final List<Integer> h = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.id.q), Integer.valueOf(R.id.r), Integer.valueOf(R.id.t), Integer.valueOf(R.id.u)});
    public static final List<Integer> i = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.id.dz), Integer.valueOf(R.id.d0), Integer.valueOf(R.id.d1), Integer.valueOf(R.id.d2)});
    public static final C1116250f2q j = new C398180Fcb() { // from class: X.0f2q
        {
            C1116200f2l c1116200f2l = C1116200f2l.f;
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void onReceive(Context context, Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            FollowUpdateWidgetManager.LIZ.LJ(intent, false);
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LIZJ(Context context, int i2, Bundle bundle) {
            Intrinsics.checkNotNullParameter(context, "context");
            super.LIZJ(context, i2, bundle);
            Keva keva = C1117110f4E.LIZ;
            C1117110f4E.LIZ(CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(i2)));
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LJIIIZ(Context context, Bundle bundle, int[] widgetIds) {
            String string;
            FollowWidgetUpdateResponse followWidgetUpdateResponse;
            List<WidgetUserInfo> userList;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
            if (bundle != null && (string = bundle.getString("operation")) != null) {
                int i2 = 0;
                switch (string.hashCode()) {
                    case -1039745817:
                        if (string.equals(LiveAudienceAvatarConfig.DEFAULT)) {
                            Object obj = bundle.get("follow_widget_update_response");
                            if (obj instanceof FollowWidgetUpdateResponse) {
                                followWidgetUpdateResponse = (FollowWidgetUpdateResponse) obj;
                            } else {
                                followWidgetUpdateResponse = null;
                            }
                            C1116200f2l.f.getClass();
                            if (followWidgetUpdateResponse != null && (userList = followWidgetUpdateResponse.getUserList()) != null) {
                                ArrayList arrayList = new ArrayList();
                                for (Object obj2 : userList) {
                                    if (((WidgetUserInfo) obj2).getAvatarThumb() != null) {
                                        arrayList.add(obj2);
                                    }
                                }
                                ArrayList arrayList2 = new ArrayList();
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    UrlModel avatarThumb = ((WidgetUserInfo) it.next()).getAvatarThumb();
                                    if (avatarThumb != null) {
                                        arrayList2.add(avatarThumb);
                                    }
                                }
                                int i3 = C1098004Bb.LIZ;
                                Observable observableZip = Observable.zip(FollowUpdateWidgetManager.LIZIZ(i3, i3, arrayList2), new AFunctionS458S0100000_25(new ALambdaS498S0200000_25((List) arrayList, (List<WidgetUserInfo>) followWidgetUpdateResponse, (FollowWidgetUpdateResponse) 19), 4));
                                Intrinsics.checkNotNullExpressionValue(observableZip, "zip(...)");
                                C0G0B.LIZ(observableZip).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS498S0200000_25(context, widgetIds, 20), 48));
                                break;
                            }
                        }
                        break;
                    case -892246040:
                        if (string.equals("teen_mode")) {
                            C1116200f2l.f.getClass();
                            int length = widgetIds.length;
                            while (i2 < length) {
                                int i4 = widgetIds[i2];
                                AppContextManager appContextManager = AppContextManager.INSTANCE;
                                RemoteViews remoteViews = new RemoteViews(appContextManager.getApplicationContext().getPackageName(), R.layout.__res_0x7f0d0019);
                                remoteViews.setOnClickPendingIntent(R.id.bl, C1116200f2l.f.LJJIJL(appContextManager.getApplicationContext(), i4, R.id.bl, "", "other", "", ""));
                                C464620I3t.LJ(i4, remoteViews, null);
                                i2++;
                            }
                            break;
                        }
                        break;
                    case -585545149:
                        if (string.equals("un_login")) {
                            C1116200f2l.f.getClass();
                            int length2 = widgetIds.length;
                            while (i2 < length2) {
                                int i5 = widgetIds[i2];
                                AppContextManager appContextManager2 = AppContextManager.INSTANCE;
                                RemoteViews remoteViews2 = new RemoteViews(appContextManager2.getApplicationContext().getPackageName(), R.layout.__res_0x7f0d001a);
                                remoteViews2.setInt(R.id.content, "setText", R.string.__res_0x7f110020);
                                remoteViews2.setInt(R.id.button, "setText", R.string.__res_0x7f11001f);
                                remoteViews2.setOnClickPendingIntent(R.id.bi, C1116200f2l.f.LJJIJL(appContextManager2.getApplicationContext(), i5, R.id.bi, "", "other", "", ""));
                                C464620I3t.LJ(i5, remoteViews2, null);
                                i2++;
                            }
                            break;
                        }
                        break;
                    case -321547549:
                        if (string.equals("empty_follow")) {
                            C1116200f2l.f.getClass();
                            int length3 = widgetIds.length;
                            while (i2 < length3) {
                                int i6 = widgetIds[i2];
                                AppContextManager appContextManager3 = AppContextManager.INSTANCE;
                                RemoteViews remoteViews3 = new RemoteViews(appContextManager3.getApplicationContext().getPackageName(), R.layout.__res_0x7f0d001a);
                                remoteViews3.setInt(R.id.content, "setText", R.string.__res_0x7f11001b);
                                remoteViews3.setInt(R.id.button, "setText", R.string.__res_0x7f11001a);
                                remoteViews3.setOnClickPendingIntent(R.id.bi, C1116200f2l.f.LJJIJL(appContextManager3.getApplicationContext(), i6, R.id.bi, "", "other", "", ""));
                                C464620I3t.LJ(i6, remoteViews3, null);
                                i2++;
                            }
                            break;
                        }
                        break;
                }
            }
        }
    };

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final long LJIJJLI() {
        return 1800000L;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final InterfaceC464590I3q LJIILL() {
        return j;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
    public final AppWidgetKey LJJIIZ() {
        return AppWidgetKey.HOMEPAGE_FOLLOW_BIG_WIDGET;
    }

    public final PendingIntent LJJIJL(Context context, int i2, int i3, String str, String str2, String str3, String str4) {
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//aweme/follow_relation/widget_splash");
        smartRouteBuildRoute.withParam("pushIds", str);
        smartRouteBuildRoute.withParam("click_area", str2);
        smartRouteBuildRoute.withParam("author_id", str3);
        smartRouteBuildRoute.withParam("widget_num", str4);
        Intent intentAddFlags = smartRouteBuildRoute.buildIntent().setFlags(268435456).addFlags(67108864);
        Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
        if (C464600I3r.LIZ()) {
            AppWidgetKey appWidgetKey = g;
            FollowUpdateSmallAction.f.getClass();
            LJIILIIL(i2, intentAddFlags, appWidgetKey, str2, "widget", FollowUpdateSmallAction.i.invoke());
        }
        PendingIntent pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(context, (((str2.hashCode() * 31) + i3) * 31) + i2, intentAddFlags, 201326592);
        Intrinsics.checkNotNullExpressionValue(pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity, "getActivity(...)");
        return pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity;
    }
}
