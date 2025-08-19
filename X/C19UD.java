package X;

import android.content.Context;
import android.content.DialogInterface;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.chapter.experiment.ChapterAIAutoApplyEnable;
import com.ss.android.ugc.aweme.feed.chapter.experiment.SyncSmartChapterAutoApplyExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.ChapterInfo;
import com.ss.ugc.aweme.ChapterPoint;
import com.ss.ugc.aweme.RecommendChapterInfo;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.19UD, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19UD {
    public static final C19UD LIZ = new C19UD();

    public static boolean LIZ() {
        if (LIZJ() && C855730Xaq.LIZJ.LIZ(-1, "chapter_auto_apply") == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        if (ChapterAIAutoApplyEnable.LIZ() && C855730Xaq.LIZJ.LIZ(-1, "chapter_auto_apply") != -1) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL() {
        if (((Boolean) SyncSmartChapterAutoApplyExperiment.LIZ.getValue()).booleanValue() && C855730Xaq.LIZJ.LIZ(-1, "chapter_auto_apply") != -1) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        if ((ChapterAIAutoApplyEnable.LIZ() || ((Boolean) SyncSmartChapterAutoApplyExperiment.LIZ.getValue()).booleanValue()) && C855730Xaq.LIZJ.LIZ(-1, "chapter_auto_apply") != -1) {
            return true;
        }
        return false;
    }

    public static boolean LJFF(Aweme aweme) {
        String uid;
        User author;
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        return iAccountUserServiceUserService.isMe(uid);
    }

    public static boolean LJI(Aweme aweme) {
        RecommendChapterInfo recommendChapterInfo;
        RecommendChapterInfo recommendChapterInfo2;
        if (aweme != null && (recommendChapterInfo = aweme.recommendChapterInfo) != null && recommendChapterInfo.chapterRecommendType == 1 && (recommendChapterInfo2 = aweme.recommendChapterInfo) != null && recommendChapterInfo2.chapterRecommendSource == 2) {
            return true;
        }
        return false;
    }

    public static boolean LJIIIZ(Aweme aweme) {
        if ((LJFF(aweme) && LJII(aweme)) || ABManager.getInstance().getIntValue(true, "chapter_points_show", 31744, 0) == 1) {
            return true;
        }
        return false;
    }

    public static boolean LJII(Aweme aweme) {
        List<ChapterInfo> listLIZ;
        if (aweme != null && (listLIZ = C19UE.LIZ(aweme)) != null) {
            Iterator<T> it = listLIZ.iterator();
            while (it.hasNext()) {
                List<ChapterPoint> list = ((ChapterInfo) it.next()).points;
                if (list != null && !list.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean LJ(Aweme aweme) {
        List<ChapterInfo> listLIZ;
        int length;
        int i;
        int length2;
        int length3;
        if (aweme == null || (listLIZ = C19UE.LIZ(aweme)) == null) {
            return false;
        }
        int i2 = 0;
        for (ChapterInfo chapterInfo : listLIZ) {
            String str = chapterInfo.desc;
            if (str != null) {
                length = str.length();
            } else {
                length = 0;
            }
            List<ChapterPoint> list = chapterInfo.points;
            if (list != null) {
                i = 0;
                for (ChapterPoint chapterPoint : list) {
                    String str2 = chapterPoint.desc;
                    if (str2 != null) {
                        length2 = str2.length();
                    } else {
                        length2 = 0;
                    }
                    String str3 = chapterPoint.detail;
                    if (str3 != null) {
                        length3 = str3.length();
                    } else {
                        length3 = 0;
                    }
                    i += length2 + length3;
                }
            } else {
                i = 0;
            }
            i2 += length + i;
        }
        if (i2 <= 450 || LJFF(aweme)) {
            return false;
        }
        return true;
    }

    public static void LJIIIIZZ(final Context context, final Aweme aweme, final String str, boolean z, final Runnable runnable) {
        int i;
        int i2;
        int i3;
        if (aweme == null || context == null) {
            return;
        }
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
        if (z) {
            i = R.string.__res_0x7f111175;
        } else {
            i = R.string.__res_0x7f11117d;
        }
        duxAlertDialogBuilder.title(i);
        DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, R.string.__res_0x7f111172, new DialogInterface.OnClickListener() { // from class: X.08vd
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i4) {
                String aid;
                String authorUid;
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
                C21588019Tv c21588019Tv = C21588019Tv.LIZ;
                String str2 = str;
                Aweme aweme2 = aweme;
                c21588019Tv.getClass();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                eventMapBuilderNewBuilder.appendParam("enter_from", str2);
                if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                    aid = "";
                }
                eventMapBuilderNewBuilder.appendParam("group_id", aid);
                if (aweme2 != null && (authorUid = aweme2.getAuthorUid()) != null) {
                    str3 = authorUid;
                }
                eventMapBuilderNewBuilder.appendParam("author_id", str3);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("ai_chapter_auto_application_authorization_popup_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "mobChapterAIAutoApplyGrantDialogClick", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
            }
        }, (ButtonStyleController.TextColorType) null, 4, (Object) null);
        DialogInterface.OnShowListener onShowListener = new DialogInterface.OnShowListener() { // from class: X.08ve
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                String aid;
                String authorUid;
                C21588019Tv c21588019Tv = C21588019Tv.LIZ;
                String str2 = str;
                Aweme aweme2 = aweme;
                c21588019Tv.getClass();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                eventMapBuilderNewBuilder.appendParam("enter_from", str2);
                if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                    aid = "";
                }
                eventMapBuilderNewBuilder.appendParam("group_id", aid);
                if (aweme2 != null && (authorUid = aweme2.getAuthorUid()) != null) {
                    str3 = authorUid;
                }
                eventMapBuilderNewBuilder.appendParam("author_id", str3);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("ai_chapter_auto_application_authorization_popup_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "mobChapterAIAutoApplyGrantDialogShow", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
            }
        };
        duxAlertDialogBuilder.getClass();
        duxAlertDialogBuilder.LIZIZ = onShowListener;
        DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
        if (z) {
            i2 = R.string.__res_0x7f111173;
        } else {
            i2 = R.string.__res_0x7f11117b;
        }
        String string = context.getString(i2);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (z) {
            i3 = R.string.__res_0x7f111174;
        } else {
            i3 = R.string.__res_0x7f11117c;
        }
        String string2 = context.getString(i3);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) string, string2, 0, false, 6, (Object) null);
        int length = string2.length() + iIndexOf$default;
        SpannableString spannableString = new SpannableString(string);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.0531
            @Override // android.text.style.ClickableSpan
            public final void onClick(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                SmartRouter.buildRoute(context, "//manage_video_chapter?enter_method=link").open();
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setUnderlineText(false);
                ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0601f4));
            }
        }, iIndexOf$default, length, 33);
        duxAlertDialogBuild.setMessage(spannableString, false);
        TextView messageView = duxAlertDialogBuild.getMessageView();
        if (messageView != null) {
            messageView.setMovementMethod(LinkMovementMethod.getInstance());
            messageView.setHighlightColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, android.R.color.transparent));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuild);
    }
}
