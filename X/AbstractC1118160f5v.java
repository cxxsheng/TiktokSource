package X;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.RemoteViews;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction;
import com.example.ug.explore.api.widget.template.BaseAppWidgetAction;
import com.example.ug.explore.api.widget.utils.AppWidgetMappingsUtil;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.search.api.appwidget.mob.SearchWidgetMobEvent;
import com.ss.android.ugc.aweme.search.widget.experiment.SearchWidgetScanAuthorityFixSettings;
import com.ss.android.ugc.aweme.search.widget.experiment.SearchWidgetUGRefactorMobFixSettings;
import com.ss.android.ugc.aweme.search.widget.helper.AbsSearchWidgetHelper;
import com.ss.android.ugc.aweme.search.widget.helper.SearchWidgetUtils;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f5v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1118160f5v extends BaseDesktopWidgetAction {
    public volatile boolean f;

    public String LJJIJL(String str, String str2) {
        return null;
    }

    public abstract int LJJJ();

    public InterfaceC464590I3q LJJJIL() {
        return null;
    }

    public String LJJJJ() {
        return LiveAudienceAvatarConfig.DEFAULT;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final InterfaceC464590I3q LJIILL() {
        return new InterfaceC464590I3q() { // from class: X.0f5y
            @Override // X.InterfaceC464590I3q
            public final void LJIIJJI(Context context, Bundle bundle) {
                Intrinsics.checkNotNullParameter(context, "context");
                InterfaceC464590I3q interfaceC464590I3qLJJJIL = this.a.LJJJIL();
                if (interfaceC464590I3qLJJJIL != null) {
                    interfaceC464590I3qLJJJIL.LJIIJJI(context, bundle);
                }
            }

            /* JADX WARN: Type inference failed for: r0v47, types: [T, java.lang.Integer] */
            @Override // X.InterfaceC464590I3q
            public final void LJIIJ(Context context, Bundle bundle) throws NumberFormatException {
                String queryParameter;
                Intrinsics.checkNotNullParameter(context, "context");
                String string = bundle.getString("click_target");
                InterfaceC464590I3q interfaceC464590I3qLJJJIL = this.a.LJJJIL();
                if (interfaceC464590I3qLJJJIL != null) {
                    interfaceC464590I3qLJJJIL.LJIIJ(context, bundle);
                }
                try {
                    String string2 = bundle.getString("origin_schema");
                    if (string2 != null) {
                        AbstractC1118160f5v abstractC1118160f5v = this.a;
                        Uri uri = Uri.parse(string2);
                        if (uri != null && (queryParameter = uri.getQueryParameter("search_widget_extras")) != null) {
                            HashMap map = (HashMap) GsonUtil.fromJson(queryParameter, (Class) new HashMap().getClass());
                            Bundle bundle2 = new Bundle();
                            if (map != null) {
                                for (Map.Entry entry : map.entrySet()) {
                                    FragmentBundleDataDelegateKt.put(bundle2, (String) entry.getKey(), entry.getValue());
                                }
                            }
                            Lazy lazy = SearchWidgetUGRefactorMobFixSettings.LIZ;
                            if (((Boolean) lazy.getValue()).booleanValue()) {
                                C1118480f6R.LIZLLL(abstractC1118160f5v.LJJIIZ(), bundle2);
                            }
                            if (string != null) {
                                switch (string.hashCode()) {
                                    case -1008311216:
                                        if (!string.equals("click_message")) {
                                            return;
                                        }
                                        break;
                                    case -842821457:
                                        if (!string.equals("click_watch_hottop")) {
                                            return;
                                        }
                                        break;
                                    case -776933676:
                                        if (!string.equals("click_scan")) {
                                            return;
                                        }
                                        break;
                                    case 341068703:
                                        if (!string.equals("click_default_word")) {
                                            return;
                                        }
                                        break;
                                    case 387783807:
                                        if (!string.equals("click_hottop")) {
                                            return;
                                        }
                                        break;
                                    case 1501392159:
                                        if (!string.equals("click_recom_word1")) {
                                            return;
                                        }
                                        break;
                                    case 1501392160:
                                        if (!string.equals("click_recom_word2")) {
                                            return;
                                        }
                                        break;
                                    case 1645796146:
                                        if (!string.equals("click_search_button")) {
                                            return;
                                        }
                                        break;
                                    case 1687811844:
                                        if (!string.equals("click_video")) {
                                            return;
                                        }
                                        break;
                                    default:
                                        return;
                                }
                                C1118510f6U.LIZIZ(bundle2);
                                if (!((Boolean) lazy.getValue()).booleanValue()) {
                                    C1118480f6R.LIZLLL(abstractC1118160f5v.LJJIIZ(), bundle2);
                                }
                                C1118480f6R.LIZIZ((String) map.get("group_id"), (String) map.get("key_word"), (String) map.get("impr_id"), (String) map.get("words_position"), (String) map.get("request_id"), (String) map.get("widget_id"), (String) map.get("widget_hot_pos"), (String) map.get("widget_red_point_pos"), (String) map.get("widget_words_reason"));
                                String str = (String) map.get("widget_id");
                                if (str != null && str.length() != 0) {
                                    AppWidgetKey appWidgetKeyLJJIIZ = abstractC1118160f5v.LJJIIZ();
                                    int i = Integer.parseInt(str);
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putString(MiPushCommandMessage.KEY_REASON, "click");
                                    abstractC1118160f5v.LJIJJ(context, appWidgetKeyLJJIIZ, i, bundle3);
                                }
                                if (((Boolean) SearchWidgetScanAuthorityFixSettings.LIZ.getValue()).booleanValue()) {
                                    CallScope callScope = new CallScope();
                                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                                    if (!callScope.getHasMatched()) {
                                        callScope.getCallResult().value = 0;
                                    }
                                    callScope.getCallResult();
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.w.app3.act6.BaseSearchDesktopWidgetAction$appWidgetStatusListener$1", "ocl", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e, "search widget onclick parse error");
                }
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @Override // X.InterfaceC464590I3q
            public final void onReceive(Context context, Intent intent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                C383510Eu2.LIZIZ(context, intent);
                InterfaceC464590I3q interfaceC464590I3qLJJJIL = this.a.LJJJIL();
                if (interfaceC464590I3qLJJJIL != null) {
                    interfaceC464590I3qLJJJIL.onReceive(context, intent);
                }
                String action = intent.getAction();
                if (action != null) {
                    int i = 0;
                    switch (action.hashCode()) {
                        case -1806091578:
                            if (action.equals("com.ss.android.ugc.aweme.search.widget.APPWIDGET_CLICK")) {
                                C1119160f7X.LIZ(3);
                                break;
                            }
                            break;
                        case -689938766:
                            if (action.equals("android.appwidget.action.APPWIDGET_UPDATE_OPTIONS")) {
                                try {
                                    Bundle extras = intent.getExtras();
                                    if (extras != null) {
                                        i = extras.getInt("appWidgetId", 0);
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.w.app3.act6.BaseSearchDesktopWidgetAction$appWidgetStatusListener$1", "orec1", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                if (!C1118500f6T.LIZJ(i, context)) {
                                    C1118200f5z.LIZIZ(context, intent, this.a.LJJJJI(), this.a.LJJJJ());
                                    break;
                                }
                            }
                            break;
                        case -225264301:
                            if (action.equals("com.ss.android.ugc.aweme.search.widget.NOTIFICATION")) {
                                AppWidgetUtils.LIZ.getClass();
                                InstallStatusUtil installStatusUtilLIZIZ = AppWidgetUtils.LIZIZ();
                                AppWidgetKey appWidgetKeyLJJIIZ = this.a.LJJIIZ();
                                installStatusUtilLIZIZ.getClass();
                                int[] iArrLJ = InstallStatusUtil.LJ(context, appWidgetKeyLJJIIZ);
                                if (iArrLJ != null) {
                                    AbstractC1118160f5v abstractC1118160f5v = this.a;
                                    for (int i2 : iArrLJ) {
                                        abstractC1118160f5v.LJJJJIZL(i2, intent.getIntExtra("count", 0), context);
                                    }
                                    break;
                                }
                            }
                            break;
                        case 1758894591:
                            if (action.equals("com.ss.android.ugc.aweme.search.widget.APPWIDGET_RESET_ALARM")) {
                                AppWidgetUtils.LIZ.getClass();
                                AppWidgetMappingsUtil appWidgetMappingsUtilLIZLLL = AppWidgetUtils.LIZLLL();
                                AppWidgetKey appWidgetKeyLJJIIZ2 = this.a.LJJIIZ();
                                appWidgetMappingsUtilLIZLLL.getClass();
                                Class clsLIZIZ = AppWidgetMappingsUtil.LIZIZ(appWidgetKeyLJJIIZ2);
                                if (clsLIZIZ != null) {
                                    C1118200f5z.LIZJ(context, clsLIZIZ);
                                }
                                InstallStatusUtil installStatusUtilLIZIZ2 = AppWidgetUtils.LIZIZ();
                                AppWidgetKey appWidgetKeyLJJIIZ3 = this.a.LJJIIZ();
                                installStatusUtilLIZIZ2.getClass();
                                int[] iArrLJ2 = InstallStatusUtil.LJ(context, appWidgetKeyLJJIIZ3);
                                if (iArrLJ2 != null) {
                                    AbstractC1118160f5v abstractC1118160f5v2 = this.a;
                                    for (int i3 : iArrLJ2) {
                                        abstractC1118160f5v2.LJJJJIZL(i3, intent.getIntExtra("count", 0), context);
                                    }
                                    break;
                                }
                            }
                            break;
                        case 1858709452:
                            if (action.equals("com.ss.android.ugc.aweme.search.widget.APPWIDGET_PERMISSION_INSTALLED")) {
                                C1118200f5z.LIZ = "permission";
                                DuxToast.showText(context, R.string.__res_0x7f117a2b, 0);
                                break;
                            }
                            break;
                        case 1929827768:
                            if (action.equals("com.ss.android.ugc.aweme.search.widget.APPWIDGET_INSTALLED")) {
                                C1118200f5z.LIZ = "page_button";
                                DuxToast.showText(context, R.string.__res_0x7f117a2b, 0);
                                break;
                            }
                            break;
                    }
                }
            }

            @Override // X.InterfaceC464590I3q
            public final void LIZIZ(Context context, Bundle bundle, int[] widgetIds) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
                C383510Eu2.LIZ(context, widgetIds);
                InterfaceC464590I3q interfaceC464590I3qLJJJIL = this.a.LJJJIL();
                if (interfaceC464590I3qLJJJIL != null) {
                    interfaceC464590I3qLJJJIL.LIZIZ(context, bundle, widgetIds);
                }
            }

            @Override // X.InterfaceC464590I3q
            public final void LIZJ(Context context, int i, Bundle bundle) {
                Intrinsics.checkNotNullParameter(context, "context");
                InterfaceC464590I3q interfaceC464590I3qLJJJIL = this.a.LJJJIL();
                if (interfaceC464590I3qLJJJIL != null) {
                    interfaceC464590I3qLJJJIL.LIZJ(context, i, bundle);
                }
                BaseAppWidgetAction.Companion companion = BaseAppWidgetAction.Companion;
                companion.getClass();
                String str = BaseAppWidgetAction.b;
                if (str == null) {
                    if (!companion.isFromAddButton()) {
                        str = "auto_add";
                    } else {
                        str = "auth_pop";
                    }
                }
                if (Intrinsics.areEqual(str, "auto_add")) {
                    str = "manual";
                }
                SearchWidgetMobEvent searchWidgetMobEvent = new SearchWidgetMobEvent();
                searchWidgetMobEvent.appendCustomParams("event_type", "search_widget_delete");
                searchWidgetMobEvent.appendCustomParams("widget_id", String.valueOf(i));
                searchWidgetMobEvent.appendCustomParams("widget_type", this.a.LJJJJI());
                searchWidgetMobEvent.appendCustomParams("widget_tool_type", this.a.LJJJJ());
                searchWidgetMobEvent.appendCustomParams("add_widget_type", str);
                searchWidgetMobEvent.appendCustomParams("add_widget_from_token_type", this.a.LJJIJL(String.valueOf(i), ""));
                searchWidgetMobEvent.post();
            }

            @Override // X.InterfaceC464590I3q
            public final void LJIIIZ(Context context, Bundle bundle, int[] widgetIds) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
                C383510Eu2.LIZJ(context, widgetIds);
                InterfaceC464590I3q interfaceC464590I3qLJJJIL = this.a.LJJJIL();
                if (interfaceC464590I3qLJJJIL != null) {
                    interfaceC464590I3qLJJJIL.LJIIIZ(context, bundle, widgetIds);
                }
                C1118380f6H.LJFF.getClass();
                if (AbsSearchWidgetHelper.LJFF() && !SearchWidgetUtils.LIZJ(bundle)) {
                    AppWidgetUtils.LIZ.getClass();
                    AppWidgetMappingsUtil appWidgetMappingsUtilLIZLLL = AppWidgetUtils.LIZLLL();
                    AppWidgetKey appWidgetKeyLJJIIZ = this.a.LJJIIZ();
                    appWidgetMappingsUtilLIZLLL.getClass();
                    Class clsLIZIZ = AppWidgetMappingsUtil.LIZIZ(appWidgetKeyLJJIIZ);
                    if (clsLIZIZ != null) {
                        C1118200f5z.LIZJ(context, clsLIZIZ);
                    }
                }
            }

            @Override // X.InterfaceC464590I3q
            public final void LJIIIIZZ(int i, Context context, Bundle bundle, String addWidgetType) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(addWidgetType, "addWidgetType");
                InterfaceC464590I3q interfaceC464590I3qLJJJIL = this.a.LJJJIL();
                if (interfaceC464590I3qLJJJIL != null) {
                    interfaceC464590I3qLJJJIL.LJIIIIZZ(i, context, bundle, addWidgetType);
                }
                SearchWidgetMobEvent searchWidgetMobEvent = new SearchWidgetMobEvent();
                searchWidgetMobEvent.appendCustomParams("event_type", "search_widget_create");
                searchWidgetMobEvent.appendCustomParams("widget_type", this.a.LJJJJI());
                searchWidgetMobEvent.appendCustomParams("widget_id", String.valueOf(i));
                searchWidgetMobEvent.appendCustomParams("widget_tool_type", this.a.LJJJJ());
                searchWidgetMobEvent.appendCustomParams("add_widget_type", this.a.LJJIL(String.valueOf(i), "manual"));
                searchWidgetMobEvent.appendCustomParams("add_widget_from_token_type", this.a.LJJIJL(String.valueOf(i), ""));
                searchWidgetMobEvent.post();
            }
        };
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final long LJIJJLI() {
        return C464660I3x.LIZ(LJJIIZ());
    }

    public final String LJJJJI() {
        return LJJIIZ().getValue();
    }

    public String LJJIL(String str, String str2) {
        BaseAppWidgetAction.Companion companion = BaseAppWidgetAction.Companion;
        companion.getClass();
        String str3 = BaseAppWidgetAction.b;
        if (str3 == null) {
            if (!companion.isFromAddButton()) {
                str3 = "auto_add";
            } else {
                str3 = "auth_pop";
            }
        }
        if (Intrinsics.areEqual(str3, "auto_add")) {
            return "manual";
        }
        return str3;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final List<AbstractC464630I3u> LJIL(AppWidgetKey key, Bundle bundle) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.f = false;
        List<AbstractC464630I3u> listLJJIIJZLJL = LJJIIJZLJL(key, bundle, new InterfaceC1116160f2h() { // from class: X.0f5w
            @Override // X.InterfaceC1116160f2h
            public final void LIZ(Bundle bundle2) {
            }

            @Override // X.InterfaceC1116160f2h
            public final void LIZIZ(Bundle bundle2) {
            }

            @Override // X.InterfaceC1116160f2h
            public final void onCancel() {
            }

            @Override // X.InterfaceC1116160f2h
            public final void onClickClose() {
            }

            @Override // X.InterfaceC1116160f2h
            public final void LIZJ(Bundle bundle2) {
                this.LIZ.f = true;
            }
        });
        if (!listLJJIIJZLJL.isEmpty()) {
            return listLJJIIJZLJL;
        }
        C1112940exV c1112940exV = new C1112940exV();
        c1112940exV.LIZ(key);
        c1112940exV.LIZIZ = new InterfaceC1117050f48() { // from class: X.0f5u
            @Override // X.InterfaceC1117050f48
            public final void LIZ(Bundle bundle2) {
                this.a.LJJIJIIJI("click", "add_pop", "close", null, null, null);
            }

            @Override // X.InterfaceC1117050f48
            public final void LIZIZ(Bundle bundle2) {
                this.a.LJJIJIIJI("show", "add_pop", "", null, null, null);
            }

            @Override // X.InterfaceC1117050f48
            public final void LIZJ(Bundle bundle2) {
                this.a.LJJIJIIJI("click", "add_pop", "confirm", null, null, null);
            }
        };
        return CollectionsKt__CollectionsJVMKt.listOf(new C1117000f43(new C1113350eyA(c1112940exV)));
    }

    public final Map LJJJI(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("widget_type", LJJJJI());
        linkedHashMap.put("add_widget_type", LJJIL(String.valueOf(i), "manual"));
        linkedHashMap.put("widget_tool_type", LJJJJ());
        return linkedHashMap;
    }

    public final void LJJJJIZL(int i, int i2, Context context) {
        int i3;
        Intrinsics.checkNotNullParameter(context, "context");
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), LJJJ());
        if (i2 > 0) {
            i3 = 0;
        } else {
            i3 = 4;
        }
        remoteViews.setViewVisibility(R.id.gn, i3);
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
        if (appWidgetManager != null) {
            appWidgetManager.partiallyUpdateAppWidget(i, remoteViews);
        }
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public RemoteViews LJIJJ(Context context, AppWidgetKey key, int i, Bundle bundle) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getNewRefreshView: key: ");
        sb.append(key);
        sb.append(", widgetId: ");
        sb.append(i);
        C1181130gjU.LIZJ("BaseDesktopWidgetAction", StringBuilderCache.release(sb));
        String str = "unknow";
        if (bundle != null && (string = bundle.getString(MiPushCommandMessage.KEY_REASON, "unknow")) != null) {
            str = string;
        }
        C1118380f6H.LJFF.LJIIIIZZ(context, i, LJJJ(), LJJJI(i, context), str);
        return null;
    }
}
