package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.NullValueException;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kqW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1339250kqW {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ() {
        try {
            String schema = C01Z8.LIZIZ.LIZ.getFeConfigCollection().getMovieDetail().getSchema();
            Intrinsics.checkNotNull(schema);
            return schema;
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.med49", "gur", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            return "aweme://lynxview/?surl=https%3A%2F%2Ftosv.byted.org%2Fobj%2Fgecko-internal%2Fies%2Fdouyin%2Ffe_app_lynx%2Ffe_app_lynx%2Fpages%2Fmovie_detail%2Ftemplate.js&channel=fe_app_lynx&bundle=pages/movie_detail/template.js&use_gecko_first=1&use_bdx=1&status_bar_color=00000000&hide_nav_bar=1";
        }
    }

    public static void LIZJ(Context context) {
        if (context != null) {
            if (ABManager.getInstance().getIntValue(true, "publish_medium_select_anchor_page", 31744, 0) == 1) {
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "aweme://medium/moreelements");
                if (context instanceof Activity) {
                    smartRouteBuildRoute.withAnimation(R.anim.__res_0x7f0101d4, R.anim.__res_0x7f0101d6);
                }
                smartRouteBuildRoute.open();
                return;
            }
            SmartRouter.buildRoute(context, "sslocal://webcast_redirect?entry=vs_entertainment_anchor_selection").open();
        }
    }

    public static void LJ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "video_post_page");
        eventMapBuilderNewBuilder.appendParam("entertainment_id", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_entertainment_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.shortvideo.util.MediumAnchorHelper", "com.ss.android.ugc.aweme.shortvideo.util.MediumAnchorHelper", "sendEnterEntertainmentDetailEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static String LIZ(Context context, Integer num) {
        if (num != null) {
            if (num.intValue() == 1) {
                if (context != null) {
                    return context.getString(R.string.__res_0x7f11b43b);
                }
                return null;
            }
            if (num.intValue() == 2) {
                if (context != null) {
                    return context.getString(R.string.__res_0x7f1105f4);
                }
                return null;
            }
            if (num.intValue() == 3) {
                if (context != null) {
                    return context.getString(R.string.__res_0x7f115e65);
                }
                return null;
            }
            if (num.intValue() == 4) {
                if (context != null) {
                    return context.getString(R.string.__res_0x7f11b64b);
                }
                return null;
            }
            if (num.intValue() == 5) {
                if (context != null) {
                    return context.getString(R.string.__res_0x7f1162de);
                }
                return null;
            }
            if (num.intValue() == 6) {
                if (context != null) {
                    return context.getString(R.string.__res_0x7f115f90);
                }
                return null;
            }
            if (num.intValue() == 7) {
                if (context != null) {
                    return context.getString(R.string.__res_0x7f11850d);
                }
                return null;
            }
            if (num.intValue() == 8) {
                if (context != null) {
                    return context.getString(R.string.__res_0x7f112578);
                }
                return null;
            }
            if (num.intValue() == 9) {
                if (context != null) {
                    return context.getString(R.string.__res_0x7f111362);
                }
                return null;
            }
            if (num.intValue() == 10) {
                if (context != null) {
                    return context.getString(R.string.__res_0x7f11343b);
                }
                return null;
            }
            if (num.intValue() == 11) {
                if (context != null) {
                    return context.getString(R.string.__res_0x7f11859f);
                }
                return null;
            }
            if (num.intValue() == 16 && context != null) {
                return context.getString(R.string.__res_0x7f1185a0);
            }
            return null;
        }
        return null;
    }

    public static void LIZLLL(String openUrl, String id, String from) {
        Intrinsics.checkNotNullParameter(openUrl, "openUrl");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(from, "from");
        Uri.Builder builderAppendQueryParameter = Uri.parse(openUrl).buildUpon().appendQueryParameter("id_str", id).appendQueryParameter("from", from);
        if (builderAppendQueryParameter != null) {
            C2249061Cth.LIZLLL();
            C2249061Cth.LJFF.LJIIIZ(builderAppendQueryParameter.toString());
        }
    }

    public static void LJFF(String str, String str2, String str3, String str4) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("entertainment_id", str2);
        if (str3 == null) {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("type", str3);
        if (str4 == null) {
            str4 = "";
        }
        eventMapBuilderNewBuilder.appendParam("order", str4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_enter", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.shortvideo.util.MediumAnchorHelper", "com.ss.android.ugc.aweme.shortvideo.util.MediumAnchorHelper", "sendFeedEnterEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
