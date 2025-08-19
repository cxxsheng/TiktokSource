package X;

import Y.ACListenerS208S0000000_39;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.downloadlib.utils.AsyncTaskUtils;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.profile.model.FollowerDetail;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadAsyncTask;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.11bT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19574811bT implements C108C {
    public C811000Vkt LIZ;
    public AsyncTaskC19562211Yr LIZIZ;
    public DownloadInfo LIZJ;

    @Override // X.C108C
    public final void LIZ(DouYinSettingNewVersionActivity douYinSettingNewVersionActivity, FollowerDetail followerDetail, User user) {
        LIZIZ(douYinSettingNewVersionActivity, followerDetail, user, null);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.11Yr, android.os.AsyncTask] */
    public final void LIZIZ(final Context context, final FollowerDetail followerDetail, final User user, final C20733115xu c20733115xu) {
        String string;
        String string2;
        if ((context instanceof Activity) && !((Activity) context).isFinishing() && followerDetail != null) {
            String downloadUrl = followerDetail.getDownloadUrl();
            AsyncTaskC19562211Yr asyncTaskC19562211Yr = this.LIZIZ;
            if (asyncTaskC19562211Yr != null && asyncTaskC19562211Yr.getStatus() != AsyncTask.Status.FINISHED) {
                cancel(true);
            }
            ?? r1 = new PthreadAsyncTask<String, Void, DownloadInfo>() { // from class: X.11Yr
                @Override // android.os.AsyncTask
                public final Object doInBackground(Object[] objArr) {
                    String[] strArr = (String[]) objArr;
                    if (strArr != null) {
                        if (strArr.length >= 1 && TextUtils.isEmpty(strArr[0])) {
                            return null;
                        }
                        return AppDownloader.getInstance().getAppDownloadInfo(AppContextManager.INSTANCE.getApplicationContext(), strArr[0]);
                    }
                    return null;
                }

                @Override // android.os.AsyncTask
                public final void onPostExecute(Object obj) {
                    DownloadInfo downloadInfo = (DownloadInfo) obj;
                    super.onPostExecute(downloadInfo);
                    if (!isCancelled()) {
                        if (downloadInfo != null) {
                            try {
                                if (downloadInfo.getId() != 0 && !Downloader.getInstance(AppContextManager.INSTANCE.getApplicationContext()).isDownloadSuccessAndFileNotExist(downloadInfo)) {
                                    DownloadInfo downloadInfo2 = this.h.LIZJ;
                                    if (downloadInfo2 != null && (downloadInfo2.getStatus() == -4 || this.h.LIZJ.getStatus() == -1)) {
                                        this.h.LIZJ = null;
                                        return;
                                    } else {
                                        this.h.LIZJ = downloadInfo;
                                        return;
                                    }
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.uti.tur1", "opoexe", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                return;
                            }
                        }
                        this.h.LIZJ = null;
                    }
                }
            };
            this.LIZIZ = r1;
            AsyncTaskUtils.executeAsyncTask(r1, downloadUrl);
            if (this.LIZ == null) {
                this.LIZ = C697802hB.LIZ(context);
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            if (ToolUtils.isInstalledApp(context, followerDetail.getPackageName())) {
                C811000Vkt c811000Vkt = this.LIZ;
                if (c811000Vkt != null && !c811000Vkt.LIZIZ()) {
                    string = context.getString(R.string.__res_0x7f11062e, followerDetail.getName());
                } else {
                    string = context.getString(R.string.__res_0x7f114de3, followerDetail.getName());
                }
            } else {
                string = context.getString(R.string.__res_0x7f11620f, followerDetail.getName());
            }
            builder.setMessage(string);
            if (ToolUtils.isInstalledApp(context, followerDetail.getPackageName())) {
                C811000Vkt c811000Vkt2 = this.LIZ;
                if (c811000Vkt2 != null && !c811000Vkt2.LIZIZ()) {
                    string2 = context.getString(R.string.__res_0x7f114de4);
                } else {
                    string2 = context.getString(R.string.__res_0x7f114de2);
                }
            } else {
                string2 = context.getString(R.string.__res_0x7f114ddf);
            }
            builder.setPositiveButton(string2, new DialogInterface.OnClickListener() { // from class: X.15xq
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    if (user == null) {
                        return;
                    }
                    if (ToolUtils.isInstalledApp(context, followerDetail.getPackageName()) && this.e.LIZ.LIZIZ()) {
                        String str = "others_homepage";
                        String str2 = "personal_homepage";
                        if (c20733115xu != null) {
                            MobClick mobClickObtain = MobClick.obtain();
                            mobClickObtain.setEventName("head_to_other_link");
                            if (AccountProxyService.userService().isMe(user.getUid())) {
                                str = "personal_homepage";
                            }
                            mobClickObtain.setLabelName(str);
                            mobClickObtain.setValue(user.getUid());
                            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                            eventJsonBuilderNewBuilder.addValuePair("link_type", followerDetail.getAppName());
                            eventJsonBuilderNewBuilder.addValuePair("enter_from", "fans_power");
                            mobClickObtain.setJsonObject(eventJsonBuilderNewBuilder.build());
                            MobClickHelper.onEvent(mobClickObtain);
                            C20733115xu c20733115xu2 = (C20733115xu) c20733115xu;
                            String openUrl = c20733115xu2.LIZ.f.getOpenUrl();
                            C20732915xs c20732915xs = c20733115xu2.LIZ;
                            if (c20732915xs.i && TextUtils.equals(c20732915xs.f.getPackageName(), "com.ss.android.article.news")) {
                                try {
                                    C20732915xs c20732915xs2 = c20733115xu2.LIZ;
                                    Context context2 = c20732915xs2.e;
                                    c20732915xs2.f.getPackageName();
                                    C1469605iN.LIZ(context2, AccountProxyService.userService().getCurUserId());
                                    MobClick mobClickObtain2 = MobClick.obtain();
                                    mobClickObtain2.setEventName("app_awake_from_fans_power");
                                    if (c20733115xu2.LIZ.g >= 5) {
                                        str2 = "others_fans_page";
                                    }
                                    mobClickObtain2.setLabelName(str2);
                                    EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
                                    eventJsonBuilder.addValuePair("to_app", c20733115xu2.LIZ.f.getAppName());
                                    mobClickObtain2.setJsonObject(eventJsonBuilder.build());
                                    MobClickHelper.onEvent(mobClickObtain2);
                                    return;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.w.FansCardViewHolder$2", "ocl", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    return;
                                }
                            }
                            if (!TextUtils.isEmpty(openUrl)) {
                                Uri uri = Uri.parse(openUrl);
                                Intent intent = new Intent("android.intent.action.VIEW");
                                intent.setData(uri);
                                try {
                                    if (ToolUtils.isInstalledApp(c20733115xu2.LIZ.e, intent)) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(c20733115xu2.LIZ.e, intent);
                                        MobClick mobClickObtain3 = MobClick.obtain();
                                        mobClickObtain3.setEventName("app_awake_from_fans_power");
                                        C20732915xs c20732915xs3 = c20733115xu2.LIZ;
                                        if (c20732915xs3.i) {
                                            if (c20732915xs3.g < 5) {
                                                str2 = "others_fans_page";
                                            } else {
                                                str2 = "personal_fans_page";
                                            }
                                        }
                                        mobClickObtain3.setLabelName(str2);
                                        EventJsonBuilder eventJsonBuilder2 = new EventJsonBuilder();
                                        eventJsonBuilder2.addValuePair("to_app", c20733115xu2.LIZ.f.getAppName());
                                        mobClickObtain3.setJsonObject(eventJsonBuilder2.build());
                                        MobClickHelper.onEvent(mobClickObtain3);
                                        return;
                                    }
                                    return;
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.ui.w.FansCardViewHolder$2", "ocl", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                    return;
                                }
                            }
                            return;
                        }
                        MobClick mobClickObtain4 = MobClick.obtain();
                        mobClickObtain4.setEventName("head_to_other_link");
                        if (AccountProxyService.userService().isMe(user.getUid())) {
                            str = "personal_homepage";
                        }
                        mobClickObtain4.setLabelName(str);
                        mobClickObtain4.setValue(user.getUid());
                        EventJsonBuilder eventJsonBuilderNewBuilder2 = EventJsonBuilder.newBuilder();
                        eventJsonBuilderNewBuilder2.addValuePair("link_type", followerDetail.getAppName());
                        eventJsonBuilderNewBuilder2.addValuePair("enter_from", "more_profile");
                        mobClickObtain4.setJsonObject(eventJsonBuilderNewBuilder2.build());
                        MobClickHelper.onEvent(mobClickObtain4);
                        if (TextUtils.equals(AccountProxyService.userService().getCurUserId(), user.getUid())) {
                            Context context3 = context;
                            followerDetail.getPackageName();
                            C1469605iN.LIZ(context3, AccountProxyService.userService().getCurUserId());
                            return;
                        }
                        C19574811bT c19574811bT = this.e;
                        User user2 = user;
                        c19574811bT.getClass();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("snssdk143://profile?uid=");
                        sb.append(user2.getUid());
                        String strRelease = StringBuilderCache.release(sb);
                        List<FollowerDetail> followerDetailList = user2.getFollowerDetailList();
                        if (followerDetailList != null) {
                            Iterator<FollowerDetail> it = followerDetailList.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                FollowerDetail next = it.next();
                                if (next.getPackageName().equals("com.ss.android.article.news")) {
                                    strRelease = next.getOpenUrl();
                                    break;
                                }
                            }
                        }
                        Uri uri2 = Uri.parse(strRelease);
                        Intent intent2 = new Intent("android.intent.action.VIEW");
                        intent2.setData(uri2);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent2);
                        return;
                    }
                    C19574811bT c19574811bT2 = this.e;
                    Context context4 = context;
                    c19574811bT2.getClass();
                    if (context4 != null) {
                        Intent intent3 = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.ss.android.article.news"));
                        intent3.addFlags(268435456);
                        try {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context4, intent3);
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.pr.uti.tur3", "gotmar3", "java/lang/Exception", ProfileManager.VERSION);
                            DmtDialog.Builder builder2 = new DmtDialog.Builder(context4);
                            builder2.setTitle(context4.getString(R.string.__res_0x7f118d0e));
                            builder2.setMessage(context4.getString(R.string.__res_0x7f118d0d));
                            builder2.setPositiveButton(R.string.__res_0x7f111e60, (DialogInterface.OnClickListener) null);
                            builder2.create().showDmtDialog();
                        }
                    }
                }
            });
            builder.setNegativeButton(R.string.__res_0x7f110cca, new ACListenerS208S0000000_39(0));
            builder.setCancelable(false);
            builder.show();
        }
    }
}
