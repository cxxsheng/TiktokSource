package X;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.closefriends.experiment.CloseFriendsFeatureExperiment;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.CompatTipStruct;
import com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams;
import com.ss.android.ugc.aweme.socialnotice.view.transmit.general.RouteType;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.1Civ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public class C2242381Civ {
    public final String LIZ = "InteractiveGeneralTransmit";
    public final String LIZIZ = "//user/profile";

    public void LIZ(BaseNotice baseNotice, RouteType routeType) {
        Intrinsics.checkNotNullParameter(routeType, "routeType");
    }

    public void LIZIZ(EventMapBuilder builder, BaseNotice notice) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(notice, "notice");
    }

    public void LJIIIZ(SmartRoute route, BaseNotice baseNotice, RouteType routeType) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(routeType, "routeType");
    }

    public String LJIIIIZZ() {
        return this.LIZ;
    }

    public void LIZLLL(BaseNotice notice, FragmentActivity fragmentActivity) {
        String strLIZIZ;
        Context applicationContext;
        C784430Uj8 c784430Uj8LJII;
        C784430Uj8 c784430Uj8LJII2;
        Intrinsics.checkNotNullParameter(notice, "notice");
        C2242301Cin c2242301Cin = notice.interactiveGeneralNoticeStruct;
        if (c2242301Cin != null && c2242301Cin.LJII() != null) {
            C2242301Cin c2242301Cin2 = notice.interactiveGeneralNoticeStruct;
            String strLIZIZ2 = null;
            if (c2242301Cin2 != null && (c784430Uj8LJII2 = c2242301Cin2.LJII()) != null) {
                strLIZIZ = c784430Uj8LJII2.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            if (!TextUtils.isEmpty(strLIZIZ)) {
                if (fragmentActivity != null) {
                    applicationContext = fragmentActivity;
                } else {
                    applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                }
                C2242301Cin c2242301Cin3 = notice.interactiveGeneralNoticeStruct;
                if (c2242301Cin3 != null && (c784430Uj8LJII = c2242301Cin3.LJII()) != null) {
                    strLIZIZ2 = c784430Uj8LJII.LIZIZ();
                }
                LJIIJ(fragmentActivity, SmartRouter.buildRoute(applicationContext, strLIZIZ2), notice, null, RouteType.BUTTON);
            }
        }
    }

    public static SmartRoute LIZJ(Activity activity, BaseNotice notice, String str) {
        Intrinsics.checkNotNullParameter(notice, "notice");
        if (str == null) {
            return null;
        }
        return C2243141Ck9.LIZ(str, activity, notice);
    }

    public static void LJFF(SmartRoute smartRoute, BaseNotice baseNotice, RouteType routeType) {
        List<User> listLJJIJL;
        StringBuilder sb = new StringBuilder();
        C2242301Cin c2242301Cin = baseNotice.interactiveGeneralNoticeStruct;
        if (c2242301Cin != null && (listLJJIJL = c2242301Cin.LJJIJL()) != null) {
            Iterator<T> it = listLJJIJL.iterator();
            while (it.hasNext()) {
                sb.append(((User) it.next()).getUid());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        if (smartRoute != null) {
            smartRoute.withParam("refer", "message");
            smartRoute.withParam("enter_method", "click_notification");
            if (sb.length() > 0) {
                sb.deleteCharAt(sb.length() - 1);
                smartRoute.withParam("collect_user_ids", sb.toString());
            }
            if (routeType != RouteType.COVER || !C967070bAE.LIZ(458)) {
                smartRoute.withParam("show_panel_tab", 12);
            }
        }
    }

    public void LJII(BaseNotice notice, FragmentActivity fragmentActivity, INoticeMobParams iNoticeMobParams) {
        String strLJ;
        Context applicationContext;
        String strLJ2;
        String avatarText;
        Intrinsics.checkNotNullParameter(notice, "notice");
        if (notice.interactiveGeneralNoticeStruct == null) {
            return;
        }
        CompatTipStruct compatTipStruct = notice.compatTipStruct;
        String strLJ3 = null;
        if (compatTipStruct != null && (avatarText = compatTipStruct.getAvatarText()) != null && avatarText.length() != 0 && fragmentActivity != null) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, fragmentActivity, avatarText, null, null, 0, false, null, false, 252, null);
            return;
        }
        C2242301Cin c2242301Cin = notice.interactiveGeneralNoticeStruct;
        if (c2242301Cin != null) {
            strLJ = c2242301Cin.LJ();
        } else {
            strLJ = null;
        }
        if (!TextUtils.isEmpty(strLJ)) {
            if (fragmentActivity != null) {
                applicationContext = fragmentActivity;
            } else {
                applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            }
            C2242301Cin c2242301Cin2 = notice.interactiveGeneralNoticeStruct;
            if (c2242301Cin2 != null) {
                strLJ2 = c2242301Cin2.LJ();
            } else {
                strLJ2 = null;
            }
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(applicationContext, strLJ2);
            C2242301Cin c2242301Cin3 = notice.interactiveGeneralNoticeStruct;
            if (c2242301Cin3 != null) {
                strLJ3 = c2242301Cin3.LJ();
            }
            LJIIJJI(strLJ3, notice, iNoticeMobParams);
            LJIIJ(fragmentActivity, smartRouteBuildRoute, notice, iNoticeMobParams, RouteType.HEAD);
        }
    }

    public void LJI(BaseNotice notice, Activity activity, INoticeMobParams iNoticeMobParams) {
        String toastText;
        String strLJIILJJIL;
        String strLJIILJJIL2;
        String strLJIILJJIL3;
        Intrinsics.checkNotNullParameter(notice, "notice");
        if (notice.interactiveGeneralNoticeStruct == null) {
            return;
        }
        CompatTipStruct compatTipStruct = notice.compatTipStruct;
        String previousPage = null;
        if (compatTipStruct != null) {
            toastText = compatTipStruct.getToastText();
        } else {
            toastText = null;
        }
        CompatTipStruct compatTipStruct2 = notice.compatTipStruct;
        if (compatTipStruct2 != null && compatTipStruct2.getShowCompatTip() && StringExtKt.isNotNullOrEmpty(toastText) && activity != null) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, activity, toastText, null, null, 0, false, null, false, 252, null);
            return;
        }
        C2242301Cin c2242301Cin = notice.interactiveGeneralNoticeStruct;
        if (c2242301Cin != null) {
            strLJIILJJIL = c2242301Cin.LJIILJJIL();
        } else {
            strLJIILJJIL = null;
        }
        if (!TextUtils.isEmpty(strLJIILJJIL)) {
            JSONObject jSONObjectPut = new JSONObject().put("account_type", C2241731Chs.LJ(notice));
            C2242301Cin c2242301Cin2 = notice.interactiveGeneralNoticeStruct;
            if (c2242301Cin2 != null) {
                strLJIILJJIL2 = c2242301Cin2.LJIILJJIL();
            } else {
                strLJIILJJIL2 = null;
            }
            SmartRoute smartRouteLIZJ = LIZJ(activity, notice, strLJIILJJIL2);
            if (smartRouteLIZJ != null) {
                smartRouteLIZJ.withParam("feed_param_log_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut));
            } else {
                smartRouteLIZJ = null;
            }
            if (notice.getType() == 514 && smartRouteLIZJ != null) {
                smartRouteLIZJ.withParam("enter_from", "message");
            }
            if (notice.getType() == 458) {
                LJFF(smartRouteLIZJ, notice, RouteType.COVER);
            }
            C2242301Cin c2242301Cin3 = notice.interactiveGeneralNoticeStruct;
            if (c2242301Cin3 != null && (strLJIILJJIL3 = c2242301Cin3.LJIILJJIL()) != null && StringsKt__StringsKt.contains$default((CharSequence) strLJIILJJIL3, (CharSequence) "aweme/detail", false, 2, (Object) null) && smartRouteLIZJ != null) {
                smartRouteLIZJ.withParam("origin_type_notice", "notice");
                if (iNoticeMobParams != null) {
                    previousPage = iNoticeMobParams.getPreviousPage();
                }
                smartRouteLIZJ.withParam("previous_page", previousPage);
            }
            LJIIJ(activity, smartRouteLIZJ, notice, iNoticeMobParams, RouteType.COVER);
        }
    }

    public final void LJIIJJI(String str, BaseNotice baseNotice, INoticeMobParams iNoticeMobParams) {
        String enterFrom;
        String enterMethod;
        String previousPage;
        String uid;
        String strLJJIJIL;
        String strLJJIJIL2;
        String uid2;
        User user;
        User user2;
        User user3;
        Aweme aweme = null;
        if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) this.LIZIZ, false, 2, (Object) null)) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (iNoticeMobParams != null) {
                enterFrom = iNoticeMobParams.getEnterFrom();
            } else {
                enterFrom = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
            if (iNoticeMobParams != null) {
                enterMethod = iNoticeMobParams.getEnterMethod();
            } else {
                enterMethod = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
            if (iNoticeMobParams != null) {
                previousPage = iNoticeMobParams.getPreviousPage();
            } else {
                previousPage = null;
            }
            eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
            C2242301Cin c2242301Cin = baseNotice.interactiveGeneralNoticeStruct;
            if (c2242301Cin != null && (user3 = c2242301Cin.getUser()) != null) {
                uid = user3.getUid();
            } else {
                uid = null;
            }
            eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
            eventMapBuilderNewBuilder.appendParam("account_type", C2241731Chs.LJ(baseNotice));
            C2242301Cin c2242301Cin2 = baseNotice.interactiveGeneralNoticeStruct;
            if (c2242301Cin2 != null) {
                strLJJIJIL = c2242301Cin2.LJJIJIL();
            } else {
                strLJJIJIL = null;
            }
            if (Intrinsics.areEqual("494_0", strLJJIJIL)) {
                eventMapBuilderNewBuilder.appendParam("gold_coins_enter_from", "all_message_cell");
            }
            C2242301Cin c2242301Cin3 = baseNotice.interactiveGeneralNoticeStruct;
            if (c2242301Cin3 != null) {
                strLJJIJIL2 = c2242301Cin3.LJJIJIL();
            } else {
                strLJJIJIL2 = null;
            }
            if (Intrinsics.areEqual("9006_0", strLJJIJIL2)) {
                eventMapBuilderNewBuilder.appendParam("action_type", "favorite_compilation");
            }
            C2242301Cin c2242301Cin4 = baseNotice.interactiveGeneralNoticeStruct;
            if (c2242301Cin4 != null && (user2 = c2242301Cin4.getUser()) != null) {
                eventMapBuilderNewBuilder.appendParam("relation_tag", user2.getFollowStatus());
            }
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            LIZIZ(eventMapBuilderNewBuilder, baseNotice);
            C2242301Cin c2242301Cin5 = baseNotice.interactiveGeneralNoticeStruct;
            if (c2242301Cin5 != null && (user = c2242301Cin5.getUser()) != null) {
                uid2 = user.getUid();
            } else {
                uid2 = null;
            }
            C2242301Cin c2242301Cin6 = baseNotice.interactiveGeneralNoticeStruct;
            if (c2242301Cin6 != null) {
                aweme = c2242301Cin6.getAweme();
            }
            TrackerAttributionWrapper.LJFF("enter_personal_detail", eventMapBuilderNewBuilder.builder(), CollectionsKt__CollectionsJVMKt.listOf(new C1056340dUD(uid2, aweme)), "com.ss.android.ugc.aweme.socialnotice.view.transmit.general.InteractiveGeneralTransmit", "com.ss.android.ugc.aweme.socialnotice.view.transmit.general.InteractiveGeneralTransmit", "tryMobEnterPersonalDetail", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/socialnotice/bean/BaseNotice;Lcom/ss/android/ugc/aweme/socialnotice/listener/INoticeMobParams;)V");
        }
    }

    public void LJ(BaseNotice notice, Activity activity, INoticeMobParams iNoticeMobParams) {
        String toastText;
        String strLJIIIIZZ;
        String strRelease;
        boolean z;
        String strLJIILJJIL;
        String previousPage;
        Intrinsics.checkNotNullParameter(notice, "notice");
        if (notice.interactiveGeneralNoticeStruct == null) {
            return;
        }
        CompatTipStruct compatTipStruct = notice.compatTipStruct;
        String strLJIIIIZZ2 = null;
        if (compatTipStruct != null) {
            toastText = compatTipStruct.getToastText();
        } else {
            toastText = null;
        }
        CompatTipStruct compatTipStruct2 = notice.compatTipStruct;
        if (compatTipStruct2 != null && compatTipStruct2.getShowCompatTip() && StringExtKt.isNotNullOrEmpty(toastText) && activity != null) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, activity, toastText, null, null, 0, false, null, false, 252, null);
            return;
        }
        C2242301Cin c2242301Cin = notice.interactiveGeneralNoticeStruct;
        if (c2242301Cin != null) {
            strLJIIIIZZ = c2242301Cin.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        if (!TextUtils.isEmpty(strLJIIIIZZ)) {
            JSONObject jSONObjectPut = new JSONObject().put("account_type", C2241731Chs.LJ(notice));
            C2242301Cin c2242301Cin2 = notice.interactiveGeneralNoticeStruct;
            if (c2242301Cin2 != null) {
                strRelease = c2242301Cin2.LJIIIIZZ();
            } else {
                strRelease = null;
            }
            Comment commentLIZJ = C2242311Cio.LIZJ(notice);
            if (commentLIZJ != null && commentLIZJ.getStatus() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z && strRelease != null && !StringsKt__StringsKt.contains$default((CharSequence) strRelease, (CharSequence) "comment_deleted", false, 2, (Object) null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append("&comment_deleted=1");
                strRelease = StringBuilderCache.release(sb);
            }
            SmartRoute smartRouteLIZJ = LIZJ(activity, notice, strRelease);
            if (smartRouteLIZJ != null) {
                smartRouteLIZJ.withParam("feed_param_log_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut));
                smartRouteLIZJ.withParam("notice_type", notice.getType());
            } else {
                smartRouteLIZJ = null;
            }
            if (notice.getType() == 514 && smartRouteLIZJ != null) {
                smartRouteLIZJ.withParam("enter_from", "message");
            }
            if (notice.getType() == 458) {
                LJFF(smartRouteLIZJ, notice, RouteType.CELL);
            }
            C2242301Cin c2242301Cin3 = notice.interactiveGeneralNoticeStruct;
            if (c2242301Cin3 != null && (strLJIILJJIL = c2242301Cin3.LJIILJJIL()) != null && StringsKt__StringsKt.contains$default((CharSequence) strLJIILJJIL, (CharSequence) "aweme/detail", false, 2, (Object) null) && smartRouteLIZJ != null) {
                smartRouteLIZJ.withParam("origin_type_notice", "notice");
                if (iNoticeMobParams != null) {
                    previousPage = iNoticeMobParams.getPreviousPage();
                } else {
                    previousPage = null;
                }
                smartRouteLIZJ.withParam("previous_page", previousPage);
            }
            if (strRelease != null && StringsKt__StringsKt.contains$default((CharSequence) strRelease, (CharSequence) "//notice/list/aggregate", false, 2, (Object) null)) {
                C159V.LIZ("notice_pss_total_duration").start();
            }
            LJIIJ(activity, smartRouteLIZJ, notice, iNoticeMobParams, RouteType.CELL);
            C2242301Cin c2242301Cin4 = notice.interactiveGeneralNoticeStruct;
            if (c2242301Cin4 != null) {
                strLJIIIIZZ2 = c2242301Cin4.LJIIIIZZ();
            }
            LJIIJJI(strLJIIIIZZ2, notice, iNoticeMobParams);
        }
    }

    public final void LJIIJ(Activity activity, SmartRoute smartRoute, BaseNotice baseNotice, INoticeMobParams iNoticeMobParams, RouteType routeType) {
        User user;
        int i;
        C2242301Cin c2242301Cin;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(routeType, "routeType");
        if (baseNotice != null && (baseNotice.getType() == 460 || ((c2242301Cin = baseNotice.interactiveGeneralNoticeStruct) != null && (aweme = c2242301Cin.getAweme()) != null && aweme.isCloseMoment()))) {
            C2242301Cin c2242301Cin2 = baseNotice.interactiveGeneralNoticeStruct;
            if (c2242301Cin2 != null) {
                user = c2242301Cin2.getUser();
            } else {
                user = null;
            }
            C194921117s.LIZIZ.LJIIIZ(user);
            if ((routeType == RouteType.CELL || routeType == RouteType.COVER) && !CloseFriendsFeatureExperiment.LIZ() && !C8284035j.LIZ()) {
                if (activity != null) {
                    if (AccountProxyService.userService().getCurUser().isBusinessAccount()) {
                        i = R.string.__res_0x7f112d6f;
                    } else {
                        i = R.string.__res_0x7f112d6e;
                    }
                    DmtToast.makeNeutralToast(activity, activity.getString(i)).show();
                    return;
                }
                return;
            }
        }
        if (smartRoute != null) {
            try {
                C1271580j5N.LIZ(smartRoute, activity);
                LJIIIZ(smartRoute, baseNotice, routeType);
                smartRoute.open();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.v.tra18.gen.int102", "oprou", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(LJIIIIZZ());
                sb.append(' ');
                sb.append(e);
                CrashlyticsWrapper.log(StringBuilderCache.release(sb));
                return;
            }
        }
        LIZ(baseNotice, routeType);
    }
}
