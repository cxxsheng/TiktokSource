package com.bytedance.android.gamecp.download.activity;

import X.C11MF;
import X.C11XA;
import X.C11XO;
import X.C11YP;
import X.C19531211Mt;
import X.C19550511Ue;
import X.C19564811Zr;
import X.C19565811a1;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.app.ActivityCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.download.event.AdEventHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.xiaomi.clientreport.data.Config;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class TTDelegateActivity extends Activity implements ActivityCompat.OnRequestPermissionsResultCallback {
    public static C11YP d;
    public Intent a;
    public boolean b;
    public C11XA c;

    @Override // android.app.Activity
    public void onStop() {
        C11XA c11xa;
        DownloadInfo downloadInfoLIZIZ;
        super.onStop();
        if (this.b && (c11xa = this.c) != null) {
            if (c11xa.LIZJ.LJIILIIL && !TextUtils.isEmpty(c11xa.LIZ.LJJJJL)) {
                C19550511Ue c19550511UeLIZLLL = C19550511Ue.LIZLLL(C11XO.LIZ());
                String str = this.c.LIZ.LJJJJL;
                c19550511UeLIZLLL.getClass();
                downloadInfoLIZIZ = C19550511Ue.LIZJ(str);
            } else {
                C19550511Ue c19550511UeLIZLLL2 = C19550511Ue.LIZLLL(C11XO.LIZ());
                String str2 = this.c.LIZ.LJIIJ;
                c19550511UeLIZLLL2.getClass();
                downloadInfoLIZIZ = C19550511Ue.LIZIZ(str2);
            }
            if (downloadInfoLIZIZ != null && downloadInfoLIZIZ.getCurBytes() >= downloadInfoLIZIZ.getTotalBytes() && !isFinishing()) {
                finish();
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.do.act.TTDelegateActivity", "com_bytedance_android_gamecp_download_activity_TTDelegateActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:100:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0285  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LIZIZ() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 828
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.download.activity.TTDelegateActivity.LIZIZ():void");
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) throws JSONException {
        super.onNewIntent(intent);
        setIntent(intent);
        this.a = intent;
        C11XO.LIZLLL(this);
        LIZIZ();
    }

    public static Intent LIZ(Context context) {
        if (context == null) {
            return new Intent(C11XO.LIZ(), (Class<?>) TTDelegateActivity.class);
        }
        return new Intent(context, (Class<?>) TTDelegateActivity.class);
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) throws JSONException {
        super.onCreate(bundle);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, getResources().getConfiguration());
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.do.act.TTDelegateActivity", "INVOKESPECIAL_com_bytedance_android_gamecp_download_activity_TTDelegateActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.alpha = 0.0f;
        window.setAttributes(attributes);
        this.a = getIntent();
        C11XO.LIZLLL(this);
        LIZIZ();
    }

    public final void LIZJ(long j, String str) throws JSONException {
        if (C19564811Zr.LIZ == null) {
            return;
        }
        C11XA c11xaLJFF = C11MF.LIZ.LJFF(j);
        if (c11xaLJFF != null) {
            DownloadInfo downloadInfo = Downloader.getInstance(C11XO.LIZ()).getDownloadInfo(c11xaLJFF.LJFF);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("time_after_click", Long.valueOf(System.currentTimeMillis() - c11xaLJFF.LJJIJ));
                jSONObject.putOpt("click_download_size", Long.valueOf(c11xaLJFF.LJJIJIIJI));
                if (downloadInfo != null) {
                    jSONObject.putOpt("download_length", Long.valueOf(downloadInfo.getCurBytes()));
                    jSONObject.putOpt("download_percent", Long.valueOf(downloadInfo.getCurBytes() / downloadInfo.getTotalBytes()));
                    jSONObject.putOpt("download_apk_size", Long.valueOf(downloadInfo.getTotalBytes()));
                    jSONObject.putOpt("download_current_bytes", Integer.valueOf((int) (downloadInfo.getCurBytes() / Config.DEFAULT_MAX_FILE_LENGTH)));
                    jSONObject.putOpt("download_total_bytes", Integer.valueOf((int) (downloadInfo.getTotalBytes() / Config.DEFAULT_MAX_FILE_LENGTH)));
                    jSONObject.putOpt("pause_optimise_action", "show_dialog");
                    jSONObject.putOpt("pause_optimise_type", "reserve_wifi");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.do.act.TTDelegateActivity", "showReverseWifiDialogInner", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (!TextUtils.isEmpty(str)) {
                C19531211Mt.LIZ.getClass();
                AdEventHandler.LJIILJJIL(0, c11xaLJFF, "cancel_pause_reserve_wifi_dialog_show", jSONObject);
                AdEventHandler.LJIILLIIL(c11xaLJFF, "bdal_cancel_pause_retain_optimise", jSONObject);
            } else {
                C19531211Mt.LIZ.getClass();
                AdEventHandler.LJIIJJI(null, "pause_reserve_wifi_dialog_show", jSONObject, c11xaLJFF);
            }
        }
        C19565811a1 c19565811a1 = new C19565811a1(this);
        c19565811a1.LJFF = false;
        c19565811a1.LJI = C19564811Zr.LIZ;
        if (!TextUtils.isEmpty(str)) {
            c19565811a1.LJ = str;
            c19565811a1.LJII = C19564811Zr.LIZIZ;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(c19565811a1.LIZ());
        this.b = true;
        this.c = c11xaLJFF;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0069  */
    @Override // android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onRequestPermissionsResult(int r11, java.lang.String[] r12, int[] r13) {
        /*
            r10 = this;
            boolean r0 = com.ss.android.ugc.aweme.experiment.LocationStateOptAB.isCacheEnable()
            if (r0 == 0) goto Lb
            java.lang.String r0 = "permission-activity"
            com.ss.android.ugc.aweme.utils.LocationStateHelper.dispatchStateChanged(r0)
        Lb:
            r2 = 102611(0x190d3, float:1.43789E-40)
            r6 = r10
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto L69
            r0 = 3
            java.lang.Object[] r7 = new java.lang.Object[r0]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r11)
            r1 = 0
            r7[r1] = r0
            r0 = 1
            r7[r0] = r12
            r0 = 2
            r7[r0] = r13
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto L69
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(I[Ljava/lang/String;[I)V"
            r9.<init>(r1, r0)
            r0 = -398339350(0xffffffffe841d2ea, float:-3.6612296E24)
            r9.setHashTokenValue(r0)
            r9.psm = r1
            r3 = 102611(0x190d3, float:1.43789E-40)
            java.lang.String r4 = "android/app/Activity"
            java.lang.String r5 = "onRequestPermissionsResult"
            java.lang.String r8 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L69
        L52:
            java.lang.Class<X.11Zj> r0 = X.InterfaceC19564011Zj.class
            java.lang.Object r2 = X.C19565611Zz.LIZ(r0)
            X.11Zj r2 = (X.InterfaceC19564011Zj) r2
            if (r2 == 0) goto L68
            java.util.ArrayList r1 = new java.util.ArrayList
            java.util.List r0 = java.util.Arrays.asList(r12)
            r1.<init>(r0)
            r2.onRequestPermissionsResult(r6, r11, r1, r13)
        L68:
            return
        L69:
            super.onRequestPermissionsResult(r11, r12, r13)
            goto L52
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.download.activity.TTDelegateActivity.onRequestPermissionsResult(int, java.lang.String[], int[]):void");
    }

    public static void LIZLLL(C11XA c11xa, int i, String str, String str2, String str3, String str4, boolean z, Context context) {
        Intent intentLIZ = LIZ(context);
        intentLIZ.putExtra("type", i);
        if (!TextUtils.isEmpty(str2)) {
            intentLIZ.putExtra("positive_button_text", str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            intentLIZ.putExtra("negative_button_text", str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            intentLIZ.putExtra("delete_button_text", str4);
        }
        if (!TextUtils.isEmpty(str)) {
            intentLIZ.putExtra("message_text", str);
        }
        intentLIZ.putExtra("model_id", c11xa.LIZ.LIZ);
        if ((context instanceof Activity) && z) {
            intentLIZ.setFlags(536870912);
        } else {
            intentLIZ.setFlags(335544320);
        }
        if (context != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intentLIZ);
        } else {
            if (C11XO.LIZ() == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(C11XO.LIZ(), intentLIZ);
        }
    }
}
