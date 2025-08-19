package Y;

import X.C1343360kx9;
import X.InterfaceC1343540kxR;
import X.InterfaceC1343580kxV;
import X.InterfaceC1343690kxg;
import android.app.Activity;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.refactor.douyin.share.prop.ReusePropPreloadUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.download.DownloadMonitorData;
import com.ss.android.ugc.aweme.services.download.DownloadVideoListener;
import com.ss.android.ugc.aweme.services.download.IDownloadVideoService;
import com.ss.android.ugc.aweme.tools.external.parse.ComposerDownloadHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.File;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public class AContinuationS312S0200000_28 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            default:
                return null;
        }
    }

    public static final Object then$0(final AContinuationS312S0200000_28 aContinuationS312S0200000_28, Task task) {
        Map<String, String> mapLJJIIZI = ((C1343360kx9) aContinuationS312S0200000_28.l1).LJJIIZI();
        C1343360kx9 c1343360kx9 = (C1343360kx9) aContinuationS312S0200000_28.l1;
        c1343360kx9.LJIJJLI = (InterfaceC1343580kxV) aContinuationS312S0200000_28.l0;
        InterfaceC1343540kxR interfaceC1343540kxRLJJIJIIJIL = c1343360kx9.LJJIJIIJIL();
        InterfaceC1343690kxg interfaceC1343690kxg = new InterfaceC1343690kxg() { // from class: X.0kxK
            @Override // X.InterfaceC1343690kxg
            public final void onStart(Effect effect) {
            }

            @Override // X.InterfaceC1343690kxg
            public final void LIZIZ(C1343680kxf c1343680kxf) {
                C1343360kx9 c1343360kx92 = (C1343360kx9) this.LIZ.l1;
                c1343360kx92.LJIIJ = null;
                InterfaceC1343580kxV interfaceC1343580kxV = c1343360kx92.LJIJJLI;
                if (interfaceC1343580kxV != null) {
                    interfaceC1343580kxV.onFail();
                }
            }

            @Override // X.InterfaceC1343690kxg
            public final void LIZJ(C1343680kxf c1343680kxf) {
                C1343360kx9 c1343360kx92 = (C1343360kx9) this.LIZ.l1;
                Effect effect = c1343680kxf.LJ;
                c1343360kx92.LJIIJ = effect;
                c1343360kx92.LJI = true;
                ((IExternalService) ReusePropPreloadUtils.LIZ.getValue()).abilityService().effectService().preloadHintIconIfNeed(effect);
                InterfaceC1343580kxV interfaceC1343580kxV = ((C1343360kx9) this.LIZ.l1).LJIJJLI;
                if (interfaceC1343580kxV != null) {
                    interfaceC1343580kxV.LIZ(c1343680kxf.LJ);
                }
                ((C1343360kx9) this.LIZ.l1).LJJIJIIJIL = c1343680kxf.LIZ;
            }

            @Override // X.InterfaceC1343690kxg
            public final void LIZ(int i, Effect effect, Long l) {
                ((C1343360kx9) this.LIZ.l1).LJIIJ = effect;
            }
        };
        C1343360kx9 c1343360kx92 = (C1343360kx9) aContinuationS312S0200000_28.l1;
        interfaceC1343540kxRLJJIJIIJIL.LIZ(mapLJJIIZI, interfaceC1343690kxg, c1343360kx92.LJJJIL, c1343360kx92.LIZLLL);
        return null;
    }

    public static final Object then$1(AContinuationS312S0200000_28 aContinuationS312S0200000_28, Task task) {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (!NetworkUtils.isNetworkAvailable(appContextManager.getApplicationContext())) {
            DmtToast.makeNegativeToast(appContextManager.getApplicationContext(), R.string.__res_0x7f11b489).show();
            ((ComposerDownloadHelper) aContinuationS312S0200000_28.l0).LIZLLL().downloadFailed("Network error");
        } else {
            Activity activityLIZJ = ((ComposerDownloadHelper) aContinuationS312S0200000_28.l0).LIZJ();
            final ComposerDownloadHelper composerDownloadHelper = (ComposerDownloadHelper) aContinuationS312S0200000_28.l0;
            TimonTransmit.android_app_Activity_runOnUiThread(activityLIZJ, new Runnable() { // from class: X.0l5t
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ComposerDownloadHelper composerDownloadHelper2 = composerDownloadHelper;
                    C1345490l0a c1345490l0a = DoubleBallLoadingDialog.Companion;
                    Activity activityLIZJ2 = composerDownloadHelper2.LIZJ();
                    DoubleBallLoadingDialog.CancelType cancelType = DoubleBallLoadingDialog.CancelType.GONE;
                    final ComposerDownloadHelper composerDownloadHelper3 = composerDownloadHelper;
                    InterfaceC1655406Tl interfaceC1655406Tl = new InterfaceC1655406Tl() { // from class: X.0l5u
                        @Override // X.InterfaceC1655406Tl
                        public final void LIZ() {
                            DoubleBallLoadingDialog doubleBallLoadingDialog = composerDownloadHelper3.LIZ;
                            if (doubleBallLoadingDialog != null) {
                                doubleBallLoadingDialog.dismiss();
                            }
                            ComposerDownloadHelper composerDownloadHelper4 = composerDownloadHelper3;
                            composerDownloadHelper4.getClass();
                            IExternalService.Companion.asyncSpi(composerDownloadHelper4.LIZJ()).execute(new ALambdaS912S0100000_28(composerDownloadHelper4, 602));
                        }
                    };
                    c1345490l0a.getClass();
                    composerDownloadHelper2.LIZ = C1345490l0a.LIZIZ(activityLIZJ2, cancelType, interfaceC1655406Tl);
                    DoubleBallLoadingDialog doubleBallLoadingDialog = composerDownloadHelper.LIZ;
                    if (doubleBallLoadingDialog != null) {
                        doubleBallLoadingDialog.setIndeterminate(false);
                    }
                    ComposerDownloadHelper composerDownloadHelper4 = composerDownloadHelper;
                    DoubleBallLoadingDialog doubleBallLoadingDialog2 = composerDownloadHelper4.LIZ;
                    if (doubleBallLoadingDialog2 != null) {
                        doubleBallLoadingDialog2.setMessage(composerDownloadHelper4.LIZJ().getString(R.string.__res_0x7f11263e));
                    }
                    DoubleBallLoadingDialog doubleBallLoadingDialog3 = composerDownloadHelper.LIZ;
                    if (doubleBallLoadingDialog3 != null) {
                        doubleBallLoadingDialog3.setProgress(0);
                    }
                    DoubleBallLoadingDialog doubleBallLoadingDialog4 = composerDownloadHelper.LIZ;
                    if (doubleBallLoadingDialog4 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(doubleBallLoadingDialog4);
                    }
                }
            });
            IDownloadVideoService iDownloadVideoServiceDownloadVideoService = ((IExternalService) aContinuationS312S0200000_28.l1).downloadVideoService();
            String str = ((ComposerDownloadHelper) aContinuationS312S0200000_28.l0).LJ;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("uniqueKey");
                str = null;
            }
            String str2 = ((ComposerDownloadHelper) aContinuationS312S0200000_28.l0).LIZLLL;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videourl");
                str2 = null;
            }
            final ComposerDownloadHelper composerDownloadHelper2 = (ComposerDownloadHelper) aContinuationS312S0200000_28.l0;
            IDownloadVideoService.DefaultImpls.startDownload$default(iDownloadVideoServiceDownloadVideoService, str, str2, new DownloadVideoListener() { // from class: X.0l5z
                @Override // com.ss.android.ugc.aweme.services.download.DownloadVideoListener
                public final void onCancel() {
                    composerDownloadHelper2.LIZLLL().downloadFailed("download cancel");
                }

                @Override // com.ss.android.ugc.aweme.services.download.DownloadVideoListener
                public final void onProgress(final int i) {
                    Activity activityLIZJ2 = composerDownloadHelper2.LIZJ();
                    final ComposerDownloadHelper composerDownloadHelper3 = composerDownloadHelper2;
                    TimonTransmit.android_app_Activity_runOnUiThread(activityLIZJ2, new Runnable() { // from class: X.0l5v
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            DoubleBallLoadingDialog doubleBallLoadingDialog = composerDownloadHelper3.LIZ;
                            if (doubleBallLoadingDialog != null) {
                                doubleBallLoadingDialog.setProgress(i);
                            }
                        }
                    });
                }

                @Override // com.ss.android.ugc.aweme.services.download.DownloadVideoListener
                public final void onError(String errorMsg) {
                    Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                    ComposerDownloadHelper composerDownloadHelper3 = composerDownloadHelper2;
                    if (!composerDownloadHelper3.LIZJ().isFinishing()) {
                        TimonTransmit.android_app_Activity_runOnUiThread(composerDownloadHelper3.LIZJ(), new RunnableC1348820l5x(composerDownloadHelper3));
                    }
                    composerDownloadHelper2.LIZLLL().downloadFailed(errorMsg);
                }

                @Override // com.ss.android.ugc.aweme.services.download.DownloadVideoListener
                public final void onSuccess(String localPath) {
                    Intrinsics.checkNotNullParameter(localPath, "localPath");
                    if (new File(localPath).length() == 0) {
                        ComposerDownloadHelper composerDownloadHelper3 = composerDownloadHelper2;
                        if (!composerDownloadHelper3.LIZJ().isFinishing()) {
                            TimonTransmit.android_app_Activity_runOnUiThread(composerDownloadHelper3.LIZJ(), new RunnableC1348820l5x(composerDownloadHelper3));
                            return;
                        }
                        return;
                    }
                    ComposerDownloadHelper composerDownloadHelper4 = composerDownloadHelper2;
                    TimonTransmit.android_app_Activity_runOnUiThread(composerDownloadHelper4.LIZJ(), new RunnableC1348810l5w(composerDownloadHelper4));
                    composerDownloadHelper2.LIZLLL().downloadSuccess(localPath);
                }
            }, new DownloadMonitorData(false, false, 0), null, 16, null);
        }
        return Unit.INSTANCE;
    }

    public AContinuationS312S0200000_28(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l0 = obj2;
    }
}
