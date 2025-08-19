package X;

import android.content.Context;
import android.os.Build;
import android.widget.RemoteViews;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.experiment.SearchWidgetStyleV2DefaultData;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.signal.config.DesktopSignal;
import com.example.ug.explore.api.widget.signal.config.SignalInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchWidgetDefaultInstallStyleExp;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchWidgetSmartCardAlasrcPlaylet;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchWidgetSmartCardAlasrcSettings;
import com.ss.android.ugc.aweme.search.api.appwidget.SearchWidgetKevaHelper;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f6T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1118500f6T {
    public static boolean LIZ;

    public static C1118610f6e LIZIZ() {
        String leftToolData;
        String midToolData;
        String rightToolData;
        DesktopSignal[] desktopSignalArr = new DesktopSignal[3];
        SearchWidgetStyleV2DefaultData searchWidgetStyleV2DefaultData = C1118700f6n.LIZ;
        SearchWidgetStyleV2DefaultData.ToolEntrance toolEntrance = searchWidgetStyleV2DefaultData.getToolEntrance();
        if (toolEntrance == null || (leftToolData = toolEntrance.getLeftToolData()) == null) {
            leftToolData = "{\"name\":\"photo_search\",\"widget_shown_icon\":\"https://lf3-static.bytednsdoc.com/obj/eden-cn/zkyvd_azlnnbz/ljhwZthlaukjlkulzlp/widget/photo_search.png\",\"widget_shown_title\":\"拍照搜索\",\"landing_page_params\":{\"authority\":\"scan\"}}";
        }
        desktopSignalArr[0] = new DesktopSignal("search_business", new SignalInfo("default", leftToolData));
        SearchWidgetStyleV2DefaultData.ToolEntrance toolEntrance2 = searchWidgetStyleV2DefaultData.getToolEntrance();
        if (toolEntrance2 == null || (midToolData = toolEntrance2.getMidToolData()) == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                midToolData = "{\"name\":\"voice_search\",\"widget_shown_icon\":\"https://lf3-static.bytednsdoc.com/obj/eden-cn/zkyvd_azlnnbz/ljhwZthlaukjlkulzlp/widget/widget_transfer_voice_search.png\",\"widget_shown_title\":\"语音搜索\",\"widget_shown_desc\":\"智能识别语音，便捷搜索\",\"landing_page_params\":{\"authority\":\"voice_search\"}}";
            } else {
                midToolData = "{\"name\":\"translation\",\"widget_shown_icon\":\"https://lf3-static.bytednsdoc.com/obj/eden-cn/zkyvd_azlnnbz/ljhwZthlaukjlkulzlp/widget/translation.png\",\"widget_shown_title\":\"词典翻译\",\"landing_page_params\":{\"authority\":\"search\",\"query\":\"翻译\"},\"bind_alasrc\":\"translate\"}";
            }
        }
        desktopSignalArr[1] = new DesktopSignal("search_business", new SignalInfo("default", midToolData));
        SearchWidgetStyleV2DefaultData.ToolEntrance toolEntrance3 = searchWidgetStyleV2DefaultData.getToolEntrance();
        if (toolEntrance3 == null || (rightToolData = toolEntrance3.getRightToolData()) == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                rightToolData = "{\"name\":\"ai_search\",\"widget_shown_icon\":\"https://lf3-static.bytednsdoc.com/obj/eden-cn/zkyvd_azlnnbz/ljhwZthlaukjlkulzlp/widget/ai_search.png\",\"widget_shown_title\":\"AI搜索\",\"widget_shown_desc\":\"AI智能对话，极致搜索体验\",\"landing_page_params\":{\"authority\":\"aigc\"}}";
            } else {
                rightToolData = "{\"name\":\"message\",\"widget_shown_icon\":\"https://lf3-static.bytednsdoc.com/obj/eden-cn/zkyvd_azlnnbz/ljhwZthlaukjlkulzlp/widget/message_detail_tips.png\",\"widget_shown_title\":\"消息\",\"landing_page_params\":{\"authority\":\"notification\"}}";
            }
        }
        desktopSignalArr[2] = new DesktopSignal("search_business", new SignalInfo("default", rightToolData));
        return new C1118610f6e(CollectionsKt__CollectionsKt.listOf((Object[]) desktopSignalArr), AppWidgetKey.SEARCH_WORD_WITH_TOOLS_WIDGET_V2.getValue());
    }

    public static int LIZ(C1118540f6X c1118540f6X) {
        String strLIZ;
        C1118680f6l c1118680f6lLIZJ;
        String strLIZIZ;
        C1118680f6l c1118680f6lLIZJ2 = c1118540f6X.LIZJ();
        if (c1118680f6lLIZJ2 == null || (strLIZ = c1118680f6lLIZJ2.LIZ()) == null) {
            return -1;
        }
        switch (strLIZ.hashCode()) {
            case -906336856:
                if (!strLIZ.equals("search") || (c1118680f6lLIZJ = c1118540f6X.LIZJ()) == null || (strLIZIZ = c1118680f6lLIZJ.LIZIZ()) == null) {
                    return -1;
                }
                switch (strLIZIZ.hashCode()) {
                    case 735243:
                        if (!strLIZIZ.equals("天气")) {
                            return -1;
                        }
                        return R.drawable.__res_0x7f085715;
                    case 972826:
                        if (!strLIZIZ.equals("短剧")) {
                            return -1;
                        }
                        return R.drawable.__res_0x7f0801ab;
                    case 1051446:
                        if (!strLIZIZ.equals("翻译")) {
                            return -1;
                        }
                        return R.drawable.__res_0x7f085714;
                    case 21680285:
                        if (!strLIZIZ.equals("双色球")) {
                            return -1;
                        }
                        return R.drawable.__res_0x7f085711;
                    case 22591270:
                        if (!strLIZIZ.equals("大乐透")) {
                            return -1;
                        }
                        return R.drawable.__res_0x7f085713;
                    case 23547686:
                        if (!strLIZIZ.equals("小游戏")) {
                            return -1;
                        }
                        return R.drawable.__res_0x7f085712;
                    default:
                        return -1;
                }
            case 2993924:
                if (!strLIZ.equals("aigc")) {
                    return -1;
                }
                return R.drawable.__res_0x7f0801a8;
            case 3524221:
                if (!strLIZ.equals("scan")) {
                    return -1;
                }
                return R.drawable.__res_0x7f0801aa;
            case 182658389:
                if (!strLIZ.equals("voice_search")) {
                    return -1;
                }
                return R.drawable.__res_0x7f0801a9;
            case 595233003:
                if (!strLIZ.equals("notification")) {
                    return -1;
                }
                return R.drawable.__res_0x7f08013e;
            default:
                return -1;
        }
    }

    public static boolean LIZJ(int i, Context context) {
        int iLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (i <= 0) {
            return false;
        }
        if (AppContextManager.INSTANCE.getApplicationContext().getResources().getConfiguration().orientation == 1) {
            iLIZ = C1118490f6S.LIZ(i, context, "appWidgetMaxHeight");
        } else {
            iLIZ = C1118490f6S.LIZ(i, context, "appWidgetMinHeight");
        }
        if (iLIZ < 130) {
            return false;
        }
        return true;
    }

    public static boolean LJ(C1118540f6X c1118540f6X, String str, boolean z) {
        boolean zAreEqual;
        boolean z2 = false;
        if (LIZ && z) {
            return false;
        }
        String curUserId = AccountProxyService.userService().getCurUserId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c1118540f6X.LIZ());
        sb.append('_');
        sb.append(curUserId);
        sb.append('_');
        sb.append(c1118540f6X.LIZIZ());
        String strRelease = StringBuilderCache.release(sb);
        int i = SearchWidgetKevaHelper.LIZ().getInt(strRelease, 0);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append("_timestamp");
        String strRelease2 = StringBuilderCache.release(sb2);
        long jCurrentTimeMillis = System.currentTimeMillis() - SearchWidgetKevaHelper.LIZ().getLong(strRelease2, 0L);
        C776910USw c776910USw = C776920USx.LIZ;
        if (jCurrentTimeMillis > c776910USw.LIZJ() * 24 * 3600 * 1000) {
            SearchWidgetKevaHelper.LIZ().storeInt(strRelease, 0);
            SearchWidgetKevaHelper.LIZ().storeLong(strRelease2, System.currentTimeMillis());
        }
        if (z && SearchWidgetDefaultInstallStyleExp.LIZ() && Intrinsics.areEqual(str, "from_search_page_net")) {
            Set<String> set = SearchWidgetSmartCardAlasrcSettings.LIZ;
            zAreEqual = SearchWidgetSmartCardAlasrcSettings.LIZ(c1118540f6X.LIZ());
        } else {
            zAreEqual = Intrinsics.areEqual(c1118540f6X.LIZ(), SearchWidgetSmartCardAlasrcPlaylet.LIZ.getValue());
        }
        if (zAreEqual && i < c776910USw.LIZIZ()) {
            z2 = true;
        }
        if (!z) {
            LIZ = z2;
        }
        return z2;
    }

    public static boolean LIZLLL(C1118540f6X c1118540f6X, RemoteViews remoteViews, int i, int i2) {
        try {
            int iLIZ = LIZ(c1118540f6X);
            if (iLIZ > -1) {
                remoteViews.setImageViewResource(i2, iLIZ);
                C464620I3t.LJ(i, remoteViews, null);
                return true;
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.w.h.sea425", "seimres4ifexi5", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }
}
