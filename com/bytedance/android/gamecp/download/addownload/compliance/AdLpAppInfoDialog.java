package com.bytedance.android.gamecp.download.addownload.compliance;

import X.C11MF;
import X.C11U2;
import X.C11UP;
import X.C11W1;
import X.C11WB;
import X.C11WU;
import X.C11XA;
import X.C11XO;
import X.C1261570ipE;
import X.C19531211Mt;
import X.C19550011Tz;
import X.C19560511Ya;
import X.C19561611Yl;
import X.C19561711Ym;
import X.C19581511cY;
import X.C818860VxZ;
import X.InterfaceC19583011cn;
import X.InterfaceC19583111co;
import Y.ACListenerS76S0100000_39;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.download.addownload.compliance.AdLpAppInfoDialog;
import com.bytedance.android.gamecp.download.event.AdEventHandler;
import com.bytedance.android.gamecp.download.guide.install.ClipImageView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.appdownloader.AppDownloadUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import java.lang.ref.SoftReference;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class AdLpAppInfoDialog extends Dialog {
    public static final String TAG = "AdLpAppInfoDialog";
    public Activity activity;
    public final C19581511cY authInfo;
    public long cid;
    public int downloadStatus;
    public final long infoId;
    public boolean isComplianceDialogFromFeed;
    public ClipImageView ivAppIcon;
    public int showDialogScene;
    public TextView tvAppDesc;
    public TextView tvAppDetail;
    public TextView tvAppDeveloper;
    public TextView tvAppName;
    public TextView tvAppPrivacy;
    public TextView tvAppVersion;
    public TextView tvDownload;
    public TextView tvGiveUp;
    public TextView tvRegInfo;

    public void com_bytedance_android_gamecp_download_addownload_compliance_AdLpAppInfoDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_gamecp_download_addownload_compliance_AdLpAppInfoDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_gamecp_download_addownload_compliance_AdLpAppInfoDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_gamecp_download_addownload_compliance_AdLpAppInfoDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_gamecp_download_addownload_compliance_AdLpAppInfoDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_gamecp_download_addownload_compliance_AdLpAppInfoDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_gamecp_download_addownload_compliance_AdLpAppInfoDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        AppDownloadUtils.safeFinish(this.activity);
    }

    private void initView() {
        final String str;
        JSONObject jSONObject = C11XO.LIZ;
        C11XA c11xaLJFF = C11MF.LIZ.LJFF(this.cid);
        if (c11xaLJFF != null) {
            str = c11xaLJFF.LIZ.LJIIJ;
        } else {
            str = null;
        }
        final C19560511Ya c19560511YaLJFF = C19550011Tz.LJIIIIZZ().LJFF(str);
        this.tvAppName = (TextView) findViewById(R.id.jtu);
        this.tvAppVersion = (TextView) findViewById(R.id.jtw);
        this.tvAppDeveloper = (TextView) findViewById(R.id.jtt);
        this.tvAppDetail = (TextView) findViewById(R.id.jts);
        this.tvAppPrivacy = (TextView) findViewById(R.id.jtv);
        this.tvAppDesc = (TextView) findViewById(R.id.jtr);
        this.tvGiveUp = (TextView) findViewById(R.id.jtz);
        this.ivAppIcon = (ClipImageView) findViewById(R.id.jsb);
        this.tvDownload = (TextView) findViewById(R.id.jsm);
        this.tvRegInfo = (TextView) findViewById(R.id.jt0);
        View viewFindViewById = findViewById(R.id.jtx);
        final int iLIZ = C19561711Ym.LIZ(this.downloadStatus);
        if (this.showDialogScene == 2) {
            setButtonText(this.tvDownload, this.tvGiveUp, iLIZ);
        } else {
            this.tvDownload.setText(R.string.__res_0x7f113443);
            this.tvGiveUp.setText(R.string.__res_0x7f11343f);
        }
        this.tvAppName.setText(C11UP.LIZIZ(this.authInfo.LIZ, "--"));
        TextView textView = this.tvAppVersion;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("版本号：");
        sb.append(C11UP.LIZIZ(this.authInfo.LIZIZ, "--"));
        textView.setText(StringBuilderCache.release(sb));
        TextView textView2 = this.tvAppDeveloper;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("开发者：");
        sb2.append(C11UP.LIZIZ(this.authInfo.LIZJ, "应用信息正在完善中"));
        textView2.setText(StringBuilderCache.release(sb2));
        this.ivAppIcon.setRoundRadius((int) ((8.0f * C11XO.LIZ().getResources().getDisplayMetrics().density) + 0.5f));
        this.ivAppIcon.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#EBEBEB"));
        final String str2 = this.authInfo.LJI;
        if (TextUtils.isEmpty(str2)) {
            this.tvRegInfo.setVisibility(8);
            viewFindViewById.setVisibility(8);
        } else {
            this.tvRegInfo.setVisibility(0);
            viewFindViewById.setVisibility(0);
        }
        BitmapCache.getInstance().setCallback(this.infoId, new InterfaceC19583111co() { // from class: X.11cc
            @Override // X.InterfaceC19583111co
            public final void loadFinish(Bitmap bitmap) throws JSONException {
                this.LIZ.lambda$initView$1(bitmap);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.tvAppDetail, new View.OnClickListener() { // from class: X.11cg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$2(str, iLIZ, view);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.tvAppPrivacy, new ACListenerS76S0100000_39(this, 23));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.tvAppDesc, new ACListenerS76S0100000_39(this, 24));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.tvRegInfo, new View.OnClickListener() { // from class: X.11ch
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$5(str2, view);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.tvGiveUp, new View.OnClickListener() { // from class: X.11ci
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$6(null, iLIZ, view);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.tvDownload, new View.OnClickListener() { // from class: X.11cb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$7(c19560511YaLJFF, null, iLIZ, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(DialogInterface dialogInterface) {
        C11WU.LIZIZ("lp_app_dialog_cancel", this.cid);
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_download_addownload_compliance_AdLpAppInfoDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_gamecp_download_addownload_compliance_AdLpAppInfoDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(AdLpAppInfoDialog adLpAppInfoDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(adLpAppInfoDialog, false);
        }
        adLpAppInfoDialog.com_bytedance_android_gamecp_download_addownload_compliance_AdLpAppInfoDialog__hide$___twin___();
    }

    public static void com_bytedance_android_gamecp_download_addownload_compliance_AdLpAppInfoDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(AdLpAppInfoDialog adLpAppInfoDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(adLpAppInfoDialog, true);
        }
        adLpAppInfoDialog.com_bytedance_android_gamecp_download_addownload_compliance_AdLpAppInfoDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_gamecp_download_addownload_compliance_AdLpAppInfoDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(AdLpAppInfoDialog adLpAppInfoDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(adLpAppInfoDialog, false);
        }
        adLpAppInfoDialog.com_bytedance_android_gamecp_download_addownload_compliance_AdLpAppInfoDialog__onStop$___twin___();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$1(Bitmap bitmap) throws JSONException {
        ClipImageView clipImageView;
        if (bitmap != null && (clipImageView = this.ivAppIcon) != null) {
            clipImageView.setImageBitmap(bitmap);
        } else {
            C11WU.LIZLLL(203, this.cid);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$initView$3(View view) {
        C11WB c11wb = C11U2.LIZ;
        Activity activity = this.activity;
        c11wb.getClass();
        c11wb.LIZ = new SoftReference<>(activity);
        if (this.isComplianceDialogFromFeed) {
            Activity activity2 = this.activity;
            String str = this.authInfo.LJ;
            long j = this.cid;
            long j2 = this.infoId;
            int i = this.showDialogScene;
            Intent intent = new Intent(activity2, (Class<?>) AppPrivacyPolicyActivity.class);
            intent.putExtra("app_info_id", j2);
            intent.putExtra("compliance_privacy_url", str);
            intent.putExtra("feed_compliance_cid", j);
            intent.putExtra("app_show_compliance_dialog_scene", i);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity2, intent);
        } else {
            Activity activity3 = this.activity;
            long j3 = this.infoId;
            Intent intent2 = new Intent(activity3, (Class<?>) AppPrivacyPolicyActivity.class);
            intent2.putExtra("app_info_id", j3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity3, intent2);
        }
        C11WU.LIZIZ("lp_app_dialog_click_privacy", this.cid);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$initView$4(View view) {
        C11WB c11wb = C11U2.LIZ;
        Activity activity = this.activity;
        c11wb.getClass();
        c11wb.LIZ = new SoftReference<>(activity);
        if (this.isComplianceDialogFromFeed) {
            Activity activity2 = this.activity;
            String str = this.authInfo.LJFF;
            long j = this.cid;
            long j2 = this.infoId;
            int i = this.showDialogScene;
            Intent intent = new Intent(activity2, (Class<?>) AppDescriptionInfoActivity.class);
            intent.putExtra("app_info_id", j2);
            intent.putExtra("compliance_description_url", str);
            intent.putExtra("feed_compliance_cid", j);
            intent.putExtra("app_show_compliance_dialog_scene", i);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity2, intent);
        } else {
            Activity activity3 = this.activity;
            long j3 = this.infoId;
            Intent intent2 = new Intent(activity3, (Class<?>) AppDescriptionInfoActivity.class);
            intent2.putExtra("app_info_id", j3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity3, intent2);
        }
        C11WU.LIZIZ("lp_app_dialog_click_description", this.cid);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) throws JSONException {
        super.onCreate(bundle);
        if (this.authInfo == null) {
            dismiss();
            C11WU.LIZJ(110, this.cid);
            return;
        }
        requestWindowFeature(1);
        setContentView(R.layout.__res_0x7f0d1468);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(R.drawable.__res_0x7f08229d);
        }
        setCancelable(true);
        setCanceledOnTouchOutside(true);
        initView();
        C11XA c11xaLJFF = C11MF.LIZ.LJFF(this.cid);
        C19531211Mt.LIZ.getClass();
        AdEventHandler.LJIIJJI(null, "lp_app_dialog_show", null, c11xaLJFF);
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(this, new DialogInterface.OnCancelListener() { // from class: X.11ca
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.a.lambda$onCreate$0(dialogInterface);
            }
        });
    }

    public AdLpAppInfoDialog(Activity activity, long j) {
        super(activity);
        this.activity = activity;
        this.infoId = j;
        this.authInfo = ComplianceResultCache.getInstance().getAuthInfo(j);
        this.cid = ComplianceResultCache.getInstance().getCId(j);
    }

    public static void showDialog(Activity activity, long j) {
        if (activity.isFinishing()) {
            C11WU.LIZJ(109, j);
            return;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new AdLpAppInfoDialog(activity, j));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.com6.AdLpAppInfoDialog", "sdi", "java/lang/Exception", ProfileManager.VERSION);
            C11WU.LIZJ(109, j);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$initView$5(String str, View view) {
        C11WB c11wb = C11U2.LIZ;
        Activity activity = this.activity;
        c11wb.getClass();
        c11wb.LIZ = new SoftReference<>(activity);
        if (this.isComplianceDialogFromFeed) {
            Activity activity2 = this.activity;
            long j = this.cid;
            long j2 = this.infoId;
            Intent intent = new Intent(activity2, (Class<?>) AppRegInfoActivity.class);
            intent.putExtra("app_info_id", j2);
            intent.putExtra("compliance_reg_url", str);
            intent.putExtra("feed_compliance_cid", j);
            intent.putExtra("app_show_compliance_dialog_scene", 1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity2, intent);
        } else {
            Activity activity3 = this.activity;
            long j3 = this.infoId;
            Intent intent2 = new Intent(activity3, (Class<?>) AppRegInfoActivity.class);
            intent2.putExtra("app_info_id", j3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity3, intent2);
        }
        C11WU.LIZIZ("lp_app_dialog_click_reg_info", this.cid);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$6(InterfaceC19583011cn interfaceC19583011cn, int i, View view) {
        dismiss();
        C11WU.LIZIZ("lp_app_dialog_click_giveup", this.cid);
        if (this.showDialogScene == 2 && interfaceC19583011cn != null) {
            interfaceC19583011cn.LIZIZ();
        }
    }

    private void setButtonText(TextView textView, TextView textView2, int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    C11W1.LJ(TAG, "setButtonText", "未获取到符合预期的下载状态值");
                    return;
                } else {
                    textView.setText(R.string.__res_0x7f113440);
                    textView2.setText(R.string.__res_0x7f113445);
                    return;
                }
            }
            textView.setText(R.string.__res_0x7f113442);
            textView2.setText(R.string.__res_0x7f113445);
            return;
        }
        textView.setText(R.string.__res_0x7f113443);
        textView2.setText(R.string.__res_0x7f11343f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$initView$2(String str, int i, View view) {
        C11WB c11wb = C11U2.LIZ;
        Activity activity = this.activity;
        c11wb.getClass();
        c11wb.LIZ = new SoftReference<>(activity);
        if (this.isComplianceDialogFromFeed) {
            Activity activity2 = this.activity;
            String str2 = this.authInfo.LIZLLL;
            long j = this.cid;
            long j2 = this.infoId;
            int i2 = this.showDialogScene;
            Intent intent = new Intent(activity2, (Class<?>) AppDetailInfoActivity.class);
            intent.putExtra("app_info_id", j2);
            intent.putExtra("compliance_permission_url", str2);
            intent.putExtra("feed_compliance_cid", j);
            intent.putExtra("app_show_compliance_dialog_scene", i2);
            intent.putExtra("download_url", str);
            intent.putExtra("app_download_status", i);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity2, intent);
        } else {
            Activity activity3 = this.activity;
            long j3 = this.infoId;
            Intent intent2 = new Intent(activity3, (Class<?>) AppDetailInfoActivity.class);
            intent2.putExtra("app_info_id", j3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity3, intent2);
        }
        C11WU.LIZIZ("lp_app_dialog_click_detail", this.cid);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$initView$7(C19560511Ya c19560511Ya, InterfaceC19583011cn interfaceC19583011cn, int i, View view) {
        C11WU.LIZIZ("lp_app_dialog_click_download", this.cid);
        if (this.showDialogScene == 2) {
            c19560511Ya.LJII(3);
            if (interfaceC19583011cn != null) {
                interfaceC19583011cn.LIZ();
            }
        } else {
            C11WB c11wb = C11U2.LIZ;
            long j = this.cid;
            c11wb.getClass();
            C11WB.LJ(j);
        }
        dismiss();
    }

    public AdLpAppInfoDialog(Activity activity, C19581511cY c19581511cY, long j, long j2, int i, int i2) {
        super(activity);
        activity.getApplication().registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.11cX
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity2, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity2) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity2) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity2, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity2) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity2) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity2) {
                if (activity2 == this.a.activity) {
                    C11W1.LJ(AdLpAppInfoDialog.TAG, "onActivityPaused", "上层activity处于onPause,关闭弹窗");
                    this.a.dismiss();
                }
            }
        });
        this.activity = activity;
        this.authInfo = c19581511cY;
        this.infoId = j2;
        this.cid = j;
        this.isComplianceDialogFromFeed = true;
        this.downloadStatus = i;
        this.showDialogScene = i2;
    }

    public static void showDialog(Activity activity, String str, long j, long j2, int i, int i2) {
        if (activity.isFinishing()) {
            return;
        }
        try {
            C19561611Yl c19561611YlLIZJ = C19561611Yl.LIZJ(new JSONObject(str));
            C19581511cY c19581511cY = new C19581511cY();
            c19581511cY.LIZ = c19561611YlLIZJ.LIZ;
            c19581511cY.LIZJ = c19561611YlLIZJ.LIZIZ;
            c19581511cY.LIZIZ = c19561611YlLIZJ.LIZJ;
            c19581511cY.LJ = c19561611YlLIZJ.LJ;
            c19581511cY.LIZLLL = c19561611YlLIZJ.LIZLLL;
            c19581511cY.LJFF = c19561611YlLIZJ.LJI;
            c19581511cY.LJI = c19561611YlLIZJ.LJII;
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new AdLpAppInfoDialog(activity, c19581511cY, j, j2, i, i2));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.com6.AdLpAppInfoDialog", "sdi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
