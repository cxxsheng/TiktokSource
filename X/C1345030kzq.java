package X;

import Y.AConsumerS115S0100000_28;
import Y.AFunctionS233S0000000_22;
import android.app.Activity;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.miniapp_api.listener.MpResultCallback;
import com.ss.android.ugc.aweme.miniapp_api.model.event.MpCommonEvent;
import com.ss.android.ugc.aweme.mvtheme.cutsame.CutSameParams;
import com.ss.android.ugc.aweme.qrcode.view.LoadingDialog;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.shortvideo.view.AwemeProgressDialog;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0kzq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1345030kzq extends SimpleServiceLoadCallback {
    public final /* synthetic */ List LIZ;
    public final /* synthetic */ LoadingDialog LIZIZ;
    public final /* synthetic */ AwemeProgressDialog LIZJ;
    public final /* synthetic */ String LIZLLL;
    public final /* synthetic */ Bundle LJ;
    public final /* synthetic */ MpResultCallback LJFF;
    public final /* synthetic */ C1345010kzo LJI;

    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
    public final void onLoad(AsyncAVService asyncAVService, long j) {
        int i;
        ArrayList arrayList = new ArrayList();
        if (CollectionUtils.isEmpty(this.LIZ)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.LIZIZ);
            i = 1001;
        } else {
            arrayList.addAll(this.LIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.LIZJ);
            this.LJI.LJIIIIZZ = Observable.interval(0L, 1L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS233S0000000_22(1)).subscribe(new AConsumerS115S0100000_28(this, 129));
            i = 1002;
        }
        CutSameParams cutSameParams = new CutSameParams(this.LIZLLL, "mv_mini_app", i, arrayList, true, this.LJ);
        this.LJI.LJIIJJI = asyncAVService.uiService().recordService();
        C1345010kzo c1345010kzo = this.LJI;
        c1345010kzo.LJIIJJI.startCutSame((Activity) c1345010kzo.LIZIZ, cutSameParams, new InterfaceC434190Gta() { // from class: X.0kzr
            @Override // X.InterfaceC434190Gta
            public final void onProgress(int i2) {
                Disposable disposable = this.LIZ.LJI.LJIIIIZZ;
                if (disposable != null && !disposable.isDisposed()) {
                    this.LIZ.LJI.LJIIIIZZ.dispose();
                    this.LIZ.LJI.LJIIIIZZ = null;
                }
                if (this.LIZ.LIZJ.isShowing()) {
                    C1345030kzq c1345030kzq = this.LIZ;
                    AwemeProgressDialog awemeProgressDialog = c1345030kzq.LIZJ;
                    int i3 = c1345030kzq.LJI.LJIIIZ;
                    awemeProgressDialog.setProgress(i3 + ((int) ((i2 * (100.0d - i3)) / 100.0d)));
                }
            }

            @Override // X.InterfaceC434190Gta
            public final void onSuccess(String str) {
                MpCommonEvent mpCommonEvent = new MpCommonEvent();
                mpCommonEvent.setSuccess(true);
                mpCommonEvent.setMessage(str);
                if (this.LIZ.LIZ.isEmpty()) {
                    mpCommonEvent.setType("to_mv_detail");
                }
                this.LIZ.LJFF.onCallBack(mpCommonEvent);
                C1345030kzq c1345030kzq = this.LIZ;
                c1345030kzq.LJI.LJIIIZ(c1345030kzq.LIZIZ);
                C1345030kzq c1345030kzq2 = this.LIZ;
                c1345030kzq2.LJI.LJIIIZ(c1345030kzq2.LIZJ);
            }

            @Override // X.InterfaceC434190Gta
            public final void onError(int i2, String str) {
                String str2;
                C1345030kzq c1345030kzq = this.LIZ;
                c1345030kzq.LJI.LJIIIZ(c1345030kzq.LIZIZ);
                C1345030kzq c1345030kzq2 = this.LIZ;
                c1345030kzq2.LJI.LJIIIZ(c1345030kzq2.LIZJ);
                MpCommonEvent mpCommonEvent = new MpCommonEvent();
                mpCommonEvent.setSuccess(false);
                if (this.LIZ.LIZ.isEmpty()) {
                    mpCommonEvent.setType("to_mv_detail");
                }
                mpCommonEvent.setCode(i2);
                switch (i2) {
                    case -1009:
                        str2 = "ERROR_NOTVALID_PARAMS";
                        break;
                    case -1008:
                        str2 = "ERROR_CONACT_NO_DATA";
                        break;
                    case -1007:
                        str2 = "ERROR_NOT_VALID_INPUT_SOURCE_DURATION";
                        break;
                    case -1006:
                        str2 = "ERROR_NOTVALID_INPUT_SOURCE";
                        break;
                    case -1005:
                        str2 = "ERROR_NOTVALID_DETAIL_DATA";
                        break;
                    case -1004:
                        str2 = "ERROR_GET_DETAIL";
                        break;
                    case -1003:
                        str2 = "ERROR_NOTVALID_PATH";
                        break;
                    case -1002:
                        str2 = "ERROR_NOTVALID_ID";
                        break;
                    case -1001:
                        str2 = "ERROR_ACTIVITY_FINISH";
                        break;
                    default:
                        str2 = "UNKNOWN";
                        break;
                }
                mpCommonEvent.setMessage(str2);
                this.LIZ.LJFF.onCallBack(mpCommonEvent);
            }
        });
    }

    public C1345030kzq(C1345010kzo c1345010kzo, List list, LoadingDialog loadingDialog, AwemeProgressDialog awemeProgressDialog, String str, Bundle bundle, MpResultCallback mpResultCallback) {
        this.LJI = c1345010kzo;
        this.LIZ = list;
        this.LIZIZ = loadingDialog;
        this.LIZJ = awemeProgressDialog;
        this.LIZLLL = str;
        this.LJ = bundle;
        this.LJFF = mpResultCallback;
    }
}
