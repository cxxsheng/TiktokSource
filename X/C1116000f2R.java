package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.widget.RemoteViews;
import com.bytedance.android.ug.expore.widget.live.LiveSmallWidgetCarouselExp;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.example.ug.explore.api.widget.utils.RomStatusUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f2R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1116000f2R extends BaseDesktopWidgetAction {
    public static final C1116000f2R f = new C1116000f2R();
    public static final C1113870ez0 g;
    public static final C1113880ez1 h;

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
        return AppWidgetKey.LIVE_SMALL_APP_WIDGET;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0ez1] */
    static {
        ComplianceServiceProvider.teenModeService().addTeenModeStatusListener(new TeenModeStatusListener() { // from class: X.0I42
            @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
            public final void onTeenModeStatusChange(boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
            public final void onReceiveServerStatus(boolean z) {
                C464620I3t.LIZJ(AppContextManager.INSTANCE.getApplicationContext(), null, AppWidgetKey.LIVE_SMALL_APP_WIDGET);
            }
        }, true);
        AppWidgetKey key = AppWidgetKey.LIVE_SMALL_APP_WIDGET;
        Intrinsics.checkNotNullParameter(key, "key");
        C1113870ez0 c1113870ez0 = new C1113870ez0(key, true);
        g = c1113870ez0;
        AccountProxyService.get().addLoginOrLogoutListener(c1113870ez0);
        h = new C398180Fcb() { // from class: X.0ez1
            {
                C1116000f2R c1116000f2R = C1116000f2R.f;
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void LIZJ(Context context, int i, Bundle bundle) {
                C1113870ez0 c1113870ez02;
                Intrinsics.checkNotNullParameter(context, "context");
                super.LIZJ(context, i, bundle);
                AppWidgetUtils.LIZ.getClass();
                InstallStatusUtil installStatusUtilLIZIZ = AppWidgetUtils.LIZIZ();
                AppWidgetKey appWidgetKey = AppWidgetKey.LIVE_SMALL_APP_WIDGET;
                installStatusUtilLIZIZ.getClass();
                if (!InstallStatusUtil.LJIIIIZZ(appWidgetKey) && (c1113870ez02 = C1116000f2R.g) != null) {
                    AccountProxyService.get().removeLoginOrLogoutListener(c1113870ez02);
                }
                ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                if (iLiveOuterServiceLLLLLLIL != null) {
                    iLiveOuterServiceLLLLLLIL.LLLILZ();
                }
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void LJIIIZ(Context context, Bundle bundle, int[] widgetIds) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
                if (((C403480Fl9) LiveSmallWidgetCarouselExp.LIZIZ.getValue()).LIZIZ() && !DeviceUtils.isVivo()) {
                    for (int i : widgetIds) {
                        C1113860eyz.LIZ(i, context);
                    }
                    return;
                }
                C1113850eyy.LIZIZ(context, false, true, widgetIds);
            }
        };
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final List<AbstractC464630I3u> LJIL(final AppWidgetKey key, Bundle bundle) {
        boolean z;
        int i;
        Intrinsics.checkNotNullParameter(key, "key");
        List<AbstractC464630I3u> listLJIL = super.LJIL(key, bundle);
        if (!listLJIL.isEmpty()) {
            return listLJIL;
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
            c1112940exV.LIZIZ = new InterfaceC1117050f48() { // from class: X.0f2L
                @Override // X.InterfaceC1117050f48
                public final void LIZ(Bundle bundle2) {
                    C1116000f2R.f.LJJIJIIJI("click", "add_pop", "close", null, null, null);
                }

                @Override // X.InterfaceC1117050f48
                public final void LIZIZ(Bundle bundle2) {
                    C1116000f2R.f.LJJIJIIJI("show", "add_pop", "", null, null, null);
                }

                @Override // X.InterfaceC1117050f48
                public final void LIZJ(Bundle bundle2) {
                    Activity topActivity = ActivityStack.getTopActivity();
                    if (topActivity == null || !(!DeepLinkServiceImpl.LIZ().isDeeplinkHandlerActivity(topActivity.getClass().getName()))) {
                        topActivity = ActivityStack.getPreviousActivity();
                    }
                    DmtToast.makeNeutralToast(topActivity, "添加成功，可到桌面查看", 1).show();
                    C1116000f2R.f.LJJIJIIJI("click", "add_pop", "confirm", null, null, null);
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
            c1116050f2W.LJ = new InterfaceC288470BCg() { // from class: X.0f2U
                @Override // X.InterfaceC288470BCg
                public final void LIZLLL(int i2, int i3) {
                }

                @Override // X.InterfaceC288470BCg
                public final void LJFF(int i2, Bundle bundle2) {
                }

                @Override // X.InterfaceC288470BCg
                public final void LIZ(int i2) {
                    C1116000f2R.f.LJJIJIIJI("click", "multi_pic_teach", "next", null, null, null);
                }

                @Override // X.InterfaceC288470BCg
                public final void LIZJ(Bundle bundle2) {
                    C1116000f2R.f.LJJIJIIJI("show", "multi_pic_teach", "", null, null, null);
                }

                @Override // X.InterfaceC288470BCg
                public final void LJ(int i2, Bundle bundle2) {
                    C1116000f2R.f.LJJIJIIJI("click", "multi_pic_teach", "close", null, null, null);
                }

                @Override // X.InterfaceC288470BCg
                public final void LIZIZ(int i2, Bundle bundle2) {
                    Activity validTopActivity = ActivityStack.getValidTopActivity();
                    if (validTopActivity != null) {
                        C1116340f2z.LIZIZ(validTopActivity, key);
                    }
                    C1116000f2R.f.LJJIJIIJI("click", "multi_pic_teach", "finish", null, null, null);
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
        c1116050f2W2.LJ = new InterfaceC288470BCg() { // from class: X.0f2U
            @Override // X.InterfaceC288470BCg
            public final void LIZLLL(int i2, int i3) {
            }

            @Override // X.InterfaceC288470BCg
            public final void LJFF(int i2, Bundle bundle2) {
            }

            @Override // X.InterfaceC288470BCg
            public final void LIZ(int i2) {
                C1116000f2R.f.LJJIJIIJI("click", "multi_pic_teach", "next", null, null, null);
            }

            @Override // X.InterfaceC288470BCg
            public final void LIZJ(Bundle bundle2) {
                C1116000f2R.f.LJJIJIIJI("show", "multi_pic_teach", "", null, null, null);
            }

            @Override // X.InterfaceC288470BCg
            public final void LJ(int i2, Bundle bundle2) {
                C1116000f2R.f.LJJIJIIJI("click", "multi_pic_teach", "close", null, null, null);
            }

            @Override // X.InterfaceC288470BCg
            public final void LIZIZ(int i2, Bundle bundle2) {
                Activity validTopActivity = ActivityStack.getValidTopActivity();
                if (validTopActivity != null) {
                    C1116340f2z.LIZIZ(validTopActivity, key);
                }
                C1116000f2R.f.LJJIJIIJI("click", "multi_pic_teach", "finish", null, null, null);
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
            i2 = 0;
        }
        bundle2.putInt("enter_from", i2);
        bundle2.putString("is_desktop_app_carousel", C1113860eyz.LIZ);
        return bundle2;
    }
}
