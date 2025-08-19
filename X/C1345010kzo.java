package X;

import Y.AObjectS12S2200000_28;
import Y.ARunnableS157S0000000_29;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.miniapp_api.listener.MpResultCallback;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.qrcode.view.LoadingDialog;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.IRecordService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.shortvideo.view.AwemeProgressDialog;
import com.ss.android.ugc.aweme.video.FileHelper;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0kzo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1345010kzo implements InterfaceC1340650ksm {
    public LoadingDialog LIZ;
    public final Context LIZIZ;
    public String LIZJ = "";
    public boolean LIZLLL = true;
    public final int LJ;
    public final RecordConfig LJFF;
    public C1345050kzs LJI;
    public String LJII;
    public Disposable LJIIIIZZ;
    public int LJIIIZ;
    public Music LJIIJ;
    public IRecordService LJIIJJI;

    @Override // X.InterfaceC1340650ksm
    public final void LIZLLL() {
        this.LIZLLL = false;
    }

    @Override // X.InterfaceC1340650ksm
    public final void cancelCutSame() {
        IRecordService iRecordService = this.LJIIJJI;
        if (iRecordService == null) {
            return;
        }
        iRecordService.cancelCutSame();
    }

    @Override // X.InterfaceC1340650ksm
    public final void LIZ(Music music) {
        this.LJIIJ = music;
    }

    @Override // X.InterfaceC1340650ksm
    public final void LIZIZ(String str) {
        this.LJII = str;
    }

    @Override // X.InterfaceC1340650ksm
    public final void LIZJ(String str) {
        this.LIZJ = "mv_page";
        LJIIIIZZ(14, null, str);
    }

    @Override // X.InterfaceC1340650ksm
    public final void LJI(Function1<? super Integer, Unit> function1) {
        if (function1 != null) {
            this.LJI = new C1345050kzs(function1);
        }
    }

    public final void LJIIIZ(Dialog dialog) {
        Context context = this.LIZIZ;
        if ((context instanceof Activity) && !((Activity) context).isFinishing() && dialog.isShowing()) {
            dialog.dismiss();
        }
    }

    public C1345010kzo(Context context, int i, RecordConfig recordConfig) {
        this.LIZIZ = context;
        this.LJ = i;
        this.LJFF = recordConfig;
    }

    public final void LJIIIIZZ(final int i, final Integer num, final String str) {
        Boolean boolValueOf;
        final String shootway;
        IExternalService.Companion companion = IExternalService.Companion;
        if (companion.getOrNull() != null) {
            boolValueOf = Boolean.valueOf(companion.getOrNull().abilityService().avUtilsService().validSDWritableWithLogger("reuseMv"));
        } else {
            boolValueOf = Boolean.valueOf(FileHelper.LJIILLIIL());
        }
        if (!boolValueOf.booleanValue()) {
            UIUtils.displayToast(this.LIZIZ, R.string.__res_0x7f1177ce);
            return;
        }
        if (FileHelper.LJIILJJIL() < 20971520) {
            MainThreadExecutor.INSTANCE.LIZ(1000L, new ARunnableS157S0000000_29(2));
            UIUtils.displayToast(this.LIZIZ, R.string.__res_0x7f1177cf);
            return;
        }
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (!NetworkUtils.isNetworkAvailable(appContextManager.getApplicationContext())) {
            DmtToast.makeNegativeToast(appContextManager.getApplicationContext(), R.string.__res_0x7f116112).show();
            return;
        }
        if (this.LIZLLL) {
            if (this.LIZ == null) {
                Context context = this.LIZIZ;
                LoadingDialog loadingDialogShow = LoadingDialog.show(context, context.getResources().getString(R.string.__res_0x7f1126bd));
                this.LIZ = loadingDialogShow;
                loadingDialogShow.setIndeterminate(false);
            } else {
                Context context2 = this.LIZIZ;
                if ((context2 instanceof Activity) && !((Activity) context2).isFinishing()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.LIZ);
                    this.LIZ.showLoading();
                }
            }
        }
        RecordConfig recordConfig = this.LJFF;
        if (recordConfig != null && !TextUtils.isEmpty(recordConfig.getShootway())) {
            shootway = this.LJFF.getShootway();
        } else if (i == 14) {
            int i2 = this.LJ;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 4) {
                        if (i2 != 6) {
                            shootway = "reuse_mv";
                        } else {
                            shootway = "jianying_mv_mini_app";
                        }
                    } else {
                        shootway = "jianying_mv_h5";
                    }
                } else {
                    shootway = "jianying_mv_page";
                }
            } else {
                shootway = "jianying_mv_reuse";
            }
        } else {
            int i3 = this.LJ;
            if (i3 != 1) {
                if (i3 != 3) {
                    if (i3 != 5) {
                        shootway = "mv_page";
                    } else {
                        shootway = "mv_search";
                    }
                } else {
                    shootway = "mv_scan";
                }
            } else {
                shootway = "mv_reuse";
            }
        }
        AsyncService<IExternalService> asyncServiceAsyncSpi = companion.asyncSpi();
        asyncServiceAsyncSpi.withDialog(this.LIZIZ);
        asyncServiceAsyncSpi.execute(null, new Function1() { // from class: X.0kzn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                C1345010kzo c1345010kzo = this.a;
                String str2 = shootway;
                ((IExternalService) obj).asyncService(c1345010kzo.LIZIZ, str2, new C1344990kzm(c1345010kzo, str2, str, i, num));
                return null;
            }
        });
    }

    @Override // X.InterfaceC1340650ksm
    public final void LJ(int i, String str, String str2, Bundle bundle) {
        if (i != 1) {
            return;
        }
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi();
        asyncServiceAsyncSpi.withDialog(this.LIZIZ);
        asyncServiceAsyncSpi.execute(null, new AObjectS12S2200000_28(this, str2, bundle, str, 1));
    }

    @Override // X.InterfaceC1340650ksm
    public final void LJII(int i, Integer num, String str, String str2) {
        int i2;
        this.LIZJ = str2;
        if (i != 1 && i != 2 && i != 3) {
            i2 = 13;
        } else {
            i2 = 14;
        }
        LJIIIIZZ(i2, num, str);
    }

    @Override // X.InterfaceC1340650ksm
    public final void LJFF(final String str, final List list, final String str2, final Bundle bundle, final MpResultCallback mpResultCallback) {
        final LoadingDialog loadingDialog = new LoadingDialog(this.LIZIZ);
        final AwemeProgressDialog awemeProgressDialog = new AwemeProgressDialog(this.LIZIZ);
        awemeProgressDialog.setMessage(this.LIZIZ.getResources().getString(R.string.__res_0x7f116101));
        awemeProgressDialog.setCancelable(false);
        this.LJIIIZ = 0;
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi();
        asyncServiceAsyncSpi.withDialog(this.LIZIZ);
        asyncServiceAsyncSpi.execute(null, new Function1() { // from class: X.0kzp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                C1345010kzo c1345010kzo = this.a;
                String str3 = str2;
                List list2 = list;
                LoadingDialog loadingDialog2 = loadingDialog;
                AwemeProgressDialog awemeProgressDialog2 = awemeProgressDialog;
                String str4 = str;
                Bundle bundle2 = bundle;
                MpResultCallback mpResultCallback2 = mpResultCallback;
                c1345010kzo.getClass();
                ((IExternalService) obj).asyncService(str3, new C1345030kzq(c1345010kzo, list2, loadingDialog2, awemeProgressDialog2, str4, bundle2, mpResultCallback2));
                return null;
            }
        });
    }
}
