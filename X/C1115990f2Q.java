package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.widget.RemoteViews;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.example.ug.explore.api.widget.utils.RomStatusUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0f2Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1115990f2Q extends BaseDesktopWidgetAction {
    public static final C1115990f2Q f = new C1115990f2Q();
    public static final C1113870ez0 g;
    public static final C1113890ez2 h;

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final RemoteViews LJIJJ(Context context, AppWidgetKey key, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        return null;
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final long LJIJJLI() {
        return Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final InterfaceC464590I3q LJIILL() {
        return h;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
    public final AppWidgetKey LJJIIZ() {
        return AppWidgetKey.LIVE_MEDIUM_APP_WIDGET;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0ez2] */
    static {
        ComplianceServiceProvider.teenModeService().addTeenModeStatusListener(new TeenModeStatusListener() { // from class: X.0ez3
            @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
            public final void onTeenModeStatusChange(boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
            public final void onReceiveServerStatus(boolean z) {
                C464620I3t.LIZJ(AppContextManager.INSTANCE.getApplicationContext(), null, AppWidgetKey.LIVE_MEDIUM_APP_WIDGET);
            }
        }, true);
        AppWidgetKey key = AppWidgetKey.LIVE_MEDIUM_APP_WIDGET;
        Intrinsics.checkNotNullParameter(key, "key");
        C1113870ez0 c1113870ez0 = new C1113870ez0(key, false);
        g = c1113870ez0;
        AccountProxyService.get().addLoginOrLogoutListener(c1113870ez0);
        h = new C398180Fcb() { // from class: X.0ez2
            {
                C1115990f2Q c1115990f2Q = C1115990f2Q.f;
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void LJIIIZ(Context context, Bundle bundle, int[] widgetIds) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
                C1113850eyy.LIZIZ(context, false, false, widgetIds);
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void LIZJ(Context context, int i, Bundle bundle) {
                C1113870ez0 c1113870ez02;
                Intrinsics.checkNotNullParameter(context, "context");
                super.LIZJ(context, i, bundle);
                AppWidgetUtils.LIZ.getClass();
                InstallStatusUtil installStatusUtilLIZIZ = AppWidgetUtils.LIZIZ();
                AppWidgetKey appWidgetKey = AppWidgetKey.LIVE_MEDIUM_APP_WIDGET;
                installStatusUtilLIZIZ.getClass();
                if (!InstallStatusUtil.LJIIIIZZ(appWidgetKey) && (c1113870ez02 = C1115990f2Q.g) != null) {
                    AccountProxyService.get().removeLoginOrLogoutListener(c1113870ez02);
                }
            }
        };
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final void LJJI(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.LJJI(context, uri);
        if (StringsKt__StringsJVMKt.equals$default(uri.getQueryParameter("need_live_track"), "true", false, 2, null)) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("button_type", uri.getQueryParameter("button_type"));
            eventMapBuilderNewBuilder.appendParam("guide_text_tag", uri.getQueryParameter("guide_text_tag"));
            eventMapBuilderNewBuilder.appendParam("install_name", uri.getQueryParameter("install_name"));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_widget_live_take_button_click", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.expore.widget.live.LiveMediumWidgetAction", "com.bytedance.android.ug.expore.widget.live.LiveMediumWidgetAction", "mobWidgetClick", "(Landroid/net/Uri;)V", "0");
        }
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final List<AbstractC464630I3u> LJIL(final AppWidgetKey key, Bundle bundle) {
        boolean z;
        int i;
        Intrinsics.checkNotNullParameter(key, "key");
        if (ABManager.getInstance().getBooleanValue(true, "widget_strategy_enable", 31744, true)) {
            return super.LJIL(key, bundle);
        }
        if (bundle == null || !bundle.getBoolean("is_from_jsb")) {
            AppWidgetUtils.LIZ.getClass();
            InstallStatusUtil installStatusUtilLIZIZ = AppWidgetUtils.LIZIZ();
            AppWidgetKey appWidgetKey = AppWidgetKey.LIVE_SMALL_APP_WIDGET;
            installStatusUtilLIZIZ.getClass();
            if (InstallStatusUtil.LJIIIIZZ(appWidgetKey)) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
        }
        AppWidgetUtils.LIZ.getRomStatus().getClass();
        if (RomStatusUtil.LJI()) {
            C1112940exV c1112940exV = new C1112940exV();
            c1112940exV.LIZ(key);
            c1112940exV.LIZIZ = new InterfaceC1117050f48() { // from class: X.0f2K
                @Override // X.InterfaceC1117050f48
                public final void LIZ(Bundle bundle2) {
                    C1115990f2Q.f.LJJIJIIJI("click", "add_pop", "close", null, null, null);
                }

                @Override // X.InterfaceC1117050f48
                public final void LIZIZ(Bundle bundle2) {
                    C1115990f2Q.f.LJJIJIIJI("show", "add_pop", "", null, null, null);
                }

                @Override // X.InterfaceC1117050f48
                public final void LIZJ(Bundle bundle2) {
                    Activity topActivity = ActivityStack.getTopActivity();
                    if (topActivity == null || !(!DeepLinkServiceImpl.LIZ().isDeeplinkHandlerActivity(topActivity.getClass().getName()))) {
                        topActivity = ActivityStack.getPreviousActivity();
                    }
                    DmtToast.makeNeutralToast(topActivity, "添加成功，可到桌面查看", 1).show();
                    C1115990f2Q.f.LJJIJIIJI("click", "add_pop", "confirm", null, null, null);
                }
            };
            return CollectionsKt__CollectionsJVMKt.listOf(new C1117000f43(new C1113350eyA(c1112940exV)));
        }
        if (bundle != null) {
            z = bundle.getBoolean("is_landscape", false);
            if (z) {
                i = R.style.__res_0x7f120ce5;
            }
            C1116050f2W c1116050f2W = new C1116050f2W();
            c1116050f2W.LIZ(key);
            c1116050f2W.LIZIZ = z;
            List<C1116760f3f> showResources = CollectionsKt__CollectionsKt.mutableListOf(new C1116760f3f(R.drawable.__res_0x7f084096, 56, null, "返回桌面，长按空白区", "在桌面长按空白区，直到底部出现添加工具", null), new C1116760f3f(R.drawable.__res_0x7f084097, 56, null, "点击“添加工具", "点击屏幕下方的“添加工具”按钮", null), new C1116760f3f(R.drawable.__res_0x7f0840c4, 56, null, "找到“关注的直播”", ResUtilKt.getString(R.string.__res_0x7f11b469), null));
            Intrinsics.checkNotNullParameter(showResources, "showResources");
            c1116050f2W.LIZJ = showResources;
            c1116050f2W.LIZLLL = i;
            c1116050f2W.LJ = new InterfaceC288470BCg() { // from class: X.0f2T
                @Override // X.InterfaceC288470BCg
                public final void LIZLLL(int i2, int i3) {
                }

                @Override // X.InterfaceC288470BCg
                public final void LJFF(int i2, Bundle bundle2) {
                }

                @Override // X.InterfaceC288470BCg
                public final void LIZ(int i2) {
                    C1115990f2Q.f.LJJIJIIJI("click", "multi_pic_teach", "next", null, null, null);
                }

                @Override // X.InterfaceC288470BCg
                public final void LIZJ(Bundle bundle2) {
                    C1115990f2Q.f.LJJIJIIJI("show", "multi_pic_teach", "", null, null, null);
                }

                @Override // X.InterfaceC288470BCg
                public final void LJ(int i2, Bundle bundle2) {
                    C1115990f2Q.f.LJJIJIIJI("click", "multi_pic_teach", "close", null, null, null);
                }

                @Override // X.InterfaceC288470BCg
                public final void LIZIZ(int i2, Bundle bundle2) {
                    Activity validTopActivity = ActivityStack.getValidTopActivity();
                    if (validTopActivity != null) {
                        C1116340f2z.LIZIZ(validTopActivity, key);
                    }
                    C1115990f2Q.f.LJJIJIIJI("click", "multi_pic_teach", "finish", null, null, null);
                }
            };
            return CollectionsKt__CollectionsJVMKt.listOf(new C1116010f2S(new C1116040f2V(c1116050f2W)));
        }
        z = false;
        i = R.style.__res_0x7f120ce4;
        C1116050f2W c1116050f2W2 = new C1116050f2W();
        c1116050f2W2.LIZ(key);
        c1116050f2W2.LIZIZ = z;
        List<C1116760f3f> showResources2 = CollectionsKt__CollectionsKt.mutableListOf(new C1116760f3f(R.drawable.__res_0x7f084096, 56, null, "返回桌面，长按空白区", "在桌面长按空白区，直到底部出现添加工具", null), new C1116760f3f(R.drawable.__res_0x7f084097, 56, null, "点击“添加工具", "点击屏幕下方的“添加工具”按钮", null), new C1116760f3f(R.drawable.__res_0x7f0840c4, 56, null, "找到“关注的直播”", ResUtilKt.getString(R.string.__res_0x7f11b469), null));
        Intrinsics.checkNotNullParameter(showResources2, "showResources");
        c1116050f2W2.LIZJ = showResources2;
        c1116050f2W2.LIZLLL = i;
        c1116050f2W2.LJ = new InterfaceC288470BCg() { // from class: X.0f2T
            @Override // X.InterfaceC288470BCg
            public final void LIZLLL(int i2, int i3) {
            }

            @Override // X.InterfaceC288470BCg
            public final void LJFF(int i2, Bundle bundle2) {
            }

            @Override // X.InterfaceC288470BCg
            public final void LIZ(int i2) {
                C1115990f2Q.f.LJJIJIIJI("click", "multi_pic_teach", "next", null, null, null);
            }

            @Override // X.InterfaceC288470BCg
            public final void LIZJ(Bundle bundle2) {
                C1115990f2Q.f.LJJIJIIJI("show", "multi_pic_teach", "", null, null, null);
            }

            @Override // X.InterfaceC288470BCg
            public final void LJ(int i2, Bundle bundle2) {
                C1115990f2Q.f.LJJIJIIJI("click", "multi_pic_teach", "close", null, null, null);
            }

            @Override // X.InterfaceC288470BCg
            public final void LIZIZ(int i2, Bundle bundle2) {
                Activity validTopActivity = ActivityStack.getValidTopActivity();
                if (validTopActivity != null) {
                    C1116340f2z.LIZIZ(validTopActivity, key);
                }
                C1115990f2Q.f.LJJIJIIJI("click", "multi_pic_teach", "finish", null, null, null);
            }
        };
        return CollectionsKt__CollectionsJVMKt.listOf(new C1116010f2S(new C1116040f2V(c1116050f2W2)));
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final Bundle LJIJ(int i, Bundle bundle, Uri uri) {
        int i2;
        String string;
        Bundle bundle2 = new Bundle();
        String str = "";
        if (bundle != null && (string = bundle.getString("show_from", "")) != null) {
            str = string;
        }
        bundle2.putString("shor_from", str);
        if (bundle != null) {
            i2 = bundle.getInt("enter_from");
        } else {
            i2 = 9;
        }
        bundle2.putInt("enter_from", i2);
        return bundle2;
    }
}
