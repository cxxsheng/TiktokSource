package Y;

import Y.AObjectS303S0100000_12;
import Y.ARunnableS157S0000000_29;
import Y.ARunnableS364S0100000_28;
import android.app.Activity;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.download.DownloadMonitorData;
import com.ss.android.ugc.aweme.services.download.DownloadVideoListener;
import com.ss.android.ugc.aweme.tools.external.parse.PublishVideoJumpActivity;
import com.ss.android.ugc.aweme.video.FileHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public class AObjectS62S1100000_28 implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS62S1100000_28 aObjectS62S1100000_28, Object obj) {
        return SmartRouter.buildRoute((Activity) aObjectS62S1100000_28.l1, aObjectS62S1100000_28.s0);
    }

    public static final Object invoke$1(AObjectS62S1100000_28 aObjectS62S1100000_28, Object obj) {
        boolean z;
        final PublishVideoJumpActivity publishVideoJumpActivity = (PublishVideoJumpActivity) aObjectS62S1100000_28.l1;
        final String str = aObjectS62S1100000_28.s0;
        final IExternalService iExternalService = (IExternalService) obj;
        publishVideoJumpActivity.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check can publish uniqueKey:");
        sb.append(publishVideoJumpActivity.I);
        CrashlyticsWrapper.log("PublishVideoJumpActivity", StringBuilderCache.release(sb));
        if (!iExternalService.publishService().checkIsAlreadyPublished(publishVideoJumpActivity)) {
            CrashlyticsWrapper.log("PublishVideoJumpActivity", "in publish state return");
            TimonTransmit.android_app_Activity_runOnUiThread(publishVideoJumpActivity, new ARunnableS364S0100000_28(publishVideoJumpActivity, 33));
            return Unit.INSTANCE;
        }
        if (!publishVideoJumpActivity.H.booleanValue()) {
            publishVideoJumpActivity.a = str;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("no need download go next with file:");
            sb2.append(publishVideoJumpActivity.a);
            CrashlyticsWrapper.log("PublishVideoJumpActivity", StringBuilderCache.release(sb2));
            if (str != null && str.contains("cache")) {
                z = false;
            } else {
                z = true;
            }
            publishVideoJumpActivity.a4(z);
            return Unit.INSTANCE;
        }
        Task.callInBackground(new ACallableS109S0200000_12(iExternalService, publishVideoJumpActivity, 25)).continueWith(new Continuation() { // from class: X.0l62
            @Override // bolts.Continuation
            public final Object then(Task task) {
                boolean zLJIILLIIL;
                final PublishVideoJumpActivity publishVideoJumpActivity2 = publishVideoJumpActivity;
                final String str2 = str;
                IExternalService iExternalService2 = iExternalService;
                publishVideoJumpActivity2.getClass();
                if (!TextUtils.isEmpty((CharSequence) task.getResult())) {
                    publishVideoJumpActivity2.a = (String) task.getResult();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("file ready go next with key:");
                    sb3.append(publishVideoJumpActivity2.I);
                    sb3.append(", file:");
                    sb3.append(publishVideoJumpActivity2.a);
                    CrashlyticsWrapper.log("PublishVideoJumpActivity", StringBuilderCache.release(sb3));
                    publishVideoJumpActivity2.a4(true);
                    return null;
                }
                if (!TextUtils.isEmpty(str2)) {
                    IExternalService.Companion companion = IExternalService.Companion;
                    if (companion.getOrNull() != null) {
                        zLJIILLIIL = companion.getOrNull().abilityService().avUtilsService().validSDWritableWithLogger("publishVideo");
                    } else {
                        zLJIILLIIL = FileHelper.LJIILLIIL();
                    }
                    if (!zLJIILLIIL) {
                        DmtToast.makeNegativeToast(publishVideoJumpActivity2.getApplicationContext(), R.string.__res_0x7f1177ce).show();
                    } else if (FileHelper.LJIILJJIL() < 20971520) {
                        MainThreadExecutor.INSTANCE.LIZ(1000L, new ARunnableS157S0000000_29(4));
                        DmtToast.makeNegativeToast(publishVideoJumpActivity2.getApplicationContext(), R.string.__res_0x7f1177cf).show();
                    } else {
                        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                            DmtToast.makeNegativeToast(publishVideoJumpActivity2.getApplicationContext(), R.string.__res_0x7f11b489).show();
                            CrashlyticsWrapper.log("PublishVideoJumpActivity", "no net return");
                            publishVideoJumpActivity2.finish();
                            return null;
                        }
                        if (publishVideoJumpActivity2.isFinishing()) {
                            return null;
                        }
                        if (publishVideoJumpActivity2.e == null) {
                            publishVideoJumpActivity2.e = DoubleBallLoadingDialog.show(publishVideoJumpActivity2, DoubleBallLoadingDialog.CancelType.VISIBLE_AFTER_5S, new InterfaceC1655406Tl() { // from class: X.0l27
                                @Override // X.InterfaceC1655406Tl
                                public final void LIZ() {
                                    PublishVideoJumpActivity publishVideoJumpActivity3 = publishVideoJumpActivity2;
                                    publishVideoJumpActivity3.Z3();
                                    IExternalService.Companion.asyncSpi().execute(new AObjectS303S0100000_12(publishVideoJumpActivity3, 24));
                                    publishVideoJumpActivity3.finish();
                                }
                            });
                        }
                        publishVideoJumpActivity2.e.setIndeterminate(false);
                        publishVideoJumpActivity2.e.setMessage(publishVideoJumpActivity2.getResources().getString(R.string.__res_0x7f11263e));
                        publishVideoJumpActivity2.e.setProgress(0);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(publishVideoJumpActivity2.e);
                        iExternalService2.downloadVideoService().startDownload(publishVideoJumpActivity2.I, str2, new DownloadVideoListener() { // from class: X.0l73
                            @Override // com.ss.android.ugc.aweme.services.download.DownloadVideoListener
                            public final void onCancel() {
                                CrashlyticsWrapper.log("PublishVideoJumpActivity", "download file canceled");
                            }

                            @Override // com.ss.android.ugc.aweme.services.download.DownloadVideoListener
                            public final void onProgress(int i) {
                                PublishVideoJumpActivity publishVideoJumpActivity3 = publishVideoJumpActivity2;
                                publishVideoJumpActivity3.k = i;
                                publishVideoJumpActivity3.b = i;
                                Worker.postMain(publishVideoJumpActivity3.l);
                            }

                            @Override // com.ss.android.ugc.aweme.services.download.DownloadVideoListener
                            public final void onError(String str3) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("download file error:");
                                sb4.append(str3);
                                CrashlyticsWrapper.log("PublishVideoJumpActivity", StringBuilderCache.release(sb4));
                                publishVideoJumpActivity2.h4();
                            }

                            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
                            java.lang.NullPointerException
                             */
                            /* JADX WARN: Removed duplicated region for block: B:10:0x004c  */
                            @Override // com.ss.android.ugc.aweme.services.download.DownloadVideoListener
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void onSuccess(java.lang.String r8) {
                                /*
                                    Method dump skipped, instructions count: 288
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C1349500l73.onSuccess(java.lang.String):void");
                            }
                        }, new DownloadMonitorData(publishVideoJumpActivity2.k4(), false, publishVideoJumpActivity2.z), null);
                        publishVideoJumpActivity2.k = 0;
                        publishVideoJumpActivity2.f.postDelayed(new ARunnableS364S0100000_28(publishVideoJumpActivity2, 35), 60000L);
                        return null;
                    }
                }
                CrashlyticsWrapper.log("PublishVideoJumpActivity", "url empty or sdcard not available return");
                publishVideoJumpActivity2.finish();
                return null;
            }
        }, Task.UI_THREAD_EXECUTOR);
        return Unit.INSTANCE;
    }

    public AObjectS62S1100000_28(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
