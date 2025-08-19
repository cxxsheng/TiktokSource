package com.bytedance.android.live.broadcast.dialog;

import X.C0XNL;
import X.C1471905ik;
import X.C1480005k3;
import X.C1621630sBy;
import X.C2359291HGy;
import X.C274780Aj3;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.utils.ClipPrimaryUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes23.dex */
public class CopyPushUrlDialog extends CommonBottomDialog implements View.OnClickListener {
    public static final Cert CLIPBOARD_CERT = TokenCert.with("bpea-copypushurldialog_clipboard");
    public static final String OBS_HELP_URL = C1471905ik.LIZ.getValue();
    public String mDownloadUrl;
    public String mObsHelpUrl;
    public String mPushUrl;
    public Room mRoom;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3964;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_live_broadcast_dialog_CopyPushUrlDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    private void createHelpUrl() {
        Uri.Builder builderBuildUpon = Uri.parse(C1471905ik.LIZ.getValue()).buildUpon();
        String value = C1480005k3.LIZ.getValue();
        this.mDownloadUrl = value;
        builderBuildUpon.appendQueryParameter("download_url", value);
        builderBuildUpon.appendQueryParameter("is_white_list", ProfileManager.VERSION);
        builderBuildUpon.appendQueryParameter("has_nav_bar", "0");
        this.mObsHelpUrl = builderBuildUpon.toString();
    }

    private void copy2Clipboard(String str) {
        try {
            ClipPrimaryUtil.setPrimaryText(str, CLIPBOARD_CERT);
            ToastUtil.centerToast(R.string.__res_0x7f11a090);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.di.cop6", "cop2cli2", "java/lang/Exception", ProfileManager.VERSION);
            ToastUtil.centerToast(R.string.__res_0x7f11a08e);
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View viewFindViewById = findViewById(R.id.e63);
        TextView textView = (TextView) findViewById(R.id._3y0_res_0x7f0ac24c);
        View viewFindViewById2 = findViewById(R.id._2e6_res_0x7f0ab8d7);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, this);
        textView.setText(this.mPushUrl);
        TextView textView2 = (TextView) findViewById(R.id.ge__res_0x7f0a2dd4);
        View viewFindViewById3 = findViewById(R.id.gdq);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, this);
        if (LiveFlavorUtils.isDouyin) {
            textView2.setText(this.mDownloadUrl);
            C2359291HGy.LIZLLL().sendLog("livesdk_streaming_half_screen_show");
        }
    }

    public void com_bytedance_android_live_broadcast_dialog_CopyPushUrlDialog__onClick$___twin___(View view) {
        int id = view.getId();
        if (id == R.id._2e6_res_0x7f0ab8d7) {
            if (LiveFlavorUtils.isDouyin) {
                ((IBaseBrowserService) ServiceManager.getService(IBrowserService.class)).buildFullScreenWebPage(getContext(), this.mObsHelpUrl).setHideNavBar(true).jump();
            } else {
                ((IBaseBrowserService) ServiceManager.getService(IBrowserService.class)).buildFullScreenWebPage(getContext(), OBS_HELP_URL).setTitle(C1621630sBy.LJJIII(R.string.__res_0x7f11a31f)).jump();
            }
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            C274780Aj3 c274780Aj3 = new C274780Aj3();
            c274780Aj3.LIZ = "live";
            c274780Aj3.LJFF = "click";
            c274780Aj3.LIZIZ = "live_take_page";
            iLiveLoggerLIZLLL.sendLog("thirdparty_take_guide", c274780Aj3);
            return;
        }
        if (id != R.id.e63 && id != R.id._3y0_res_0x7f0ac24c) {
            if (id != R.id.ge__res_0x7f0a2dd4 && id != R.id.gdq) {
                return;
            }
            if (LiveFlavorUtils.isDouyin) {
                copy2Clipboard(this.mDownloadUrl);
                C2359291HGy.LIZLLL().sendLog("livesdk_half_screen_downloadlink_copy");
                return;
            } else {
                copy2Clipboard(C1621630sBy.LJJIII(R.string.__res_0x7f11a7ea));
                return;
            }
        }
        copy2Clipboard(this.mPushUrl);
        if (!LiveFlavorUtils.isDouyin) {
            return;
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_half_screen_obslink_copy");
    }

    public static void com_bytedance_android_live_broadcast_dialog_CopyPushUrlDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(CopyPushUrlDialog copyPushUrlDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_live_broadcast_dialog_CopyPushUrlDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(copyPushUrlDialog, view);
        } else {
            OperateMonitor.onClick(view, copyPushUrlDialog.getClass().getName());
            com_bytedance_android_live_broadcast_dialog_CopyPushUrlDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(copyPushUrlDialog, view);
        }
    }

    public static void com_bytedance_android_live_broadcast_dialog_CopyPushUrlDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(CopyPushUrlDialog copyPushUrlDialog, View view) {
        String simpleName;
        copyPushUrlDialog.com_bytedance_android_live_broadcast_dialog_CopyPushUrlDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(copyPushUrlDialog.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.di.cop6", "com_bytedance_android_live_broadcast_dialog_CopyPushUrlDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public CopyPushUrlDialog(Context context, String str, Room room) {
        super(context);
        this.mPushUrl = str;
        this.mRoom = room;
        int iIndexOf = str.indexOf("signature");
        if (iIndexOf != -1) {
            int iIndexOf2 = this.mPushUrl.indexOf(61, iIndexOf) + 1;
            int iIndexOf3 = this.mPushUrl.indexOf(38, iIndexOf2);
            iIndexOf3 = iIndexOf3 == -1 ? this.mPushUrl.length() : iIndexOf3;
            String strSubstring = this.mPushUrl.substring(iIndexOf2, iIndexOf3);
            StringBuilder sb = new StringBuilder(this.mPushUrl);
            sb.replace(iIndexOf2, iIndexOf3, strSubstring.replace("%", "%25"));
            this.mPushUrl = sb.toString();
        }
        if (LiveFlavorUtils.isDouyin) {
            createHelpUrl();
        }
    }
}
