package Y;

import X.C0SWB;
import X.C0SWH;
import X.C715290Ruu;
import X.InterfaceC726840SWh;
import X.InterfaceC744660T2v;
import Y.ACallableS404S0100000_17;
import Y.AContinuationS92S1100000_17;
import Y.ARunnableS14S0110000_17;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.EditInfoStickerConfigure;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.InfoStickerEditView;
import com.ss.android.ugc.aweme.shortvideo.edit.pin.PinHelper;
import com.ss.android.ugc.aweme.teen.edit.sticker.infosticker.StickerPinLoadingDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public class AObjectS3S0120000_17 implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS3S0120000_17 aObjectS3S0120000_17) {
        int i;
        C0SWH c0swh = (C0SWH) aObjectS3S0120000_17.l0;
        boolean z = aObjectS3S0120000_17.z1;
        boolean z2 = aObjectS3S0120000_17.z2;
        boolean z3 = !z;
        InfoStickerEditView infoStickerEditView = c0swh.c;
        if (z3) {
            i = 0;
        } else {
            i = 4;
        }
        infoStickerEditView.setVisibility(i);
        if (z3) {
            c0swh.c.LIZ();
        }
        if (z) {
            c0swh.c.n = 1;
            c0swh.u.LJIIL(true);
            return null;
        }
        c0swh.c.n = 0;
        if (z2) {
            c0swh.T.LIZLLL();
            final PinHelper pinHelper = c0swh.T;
            EditInfoStickerConfigure editInfoStickerConfigure = c0swh.x;
            final String pinCacheDir = editInfoStickerConfigure.LJI;
            Function2<? super String[], ? super InterfaceC744660T2v, Unit> fetchRequest = editInfoStickerConfigure.LJIILJJIL;
            pinHelper.getClass();
            Intrinsics.checkNotNullParameter(pinCacheDir, "pinCacheDir");
            Intrinsics.checkNotNullParameter(fetchRequest, "fetchRequest");
            fetchRequest.invoke(new String[]{"objectTracking"}, new InterfaceC744660T2v() { // from class: X.0SWN
                @Override // X.InterfaceC744660T2v
                public final void onFailed(Exception e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    C0SWY c0swy = pinHelper.LJI;
                    if (c0swy != null) {
                        c0swy.onError();
                    }
                }

                @Override // X.InterfaceC744660T2v
                public final void onSuccess(String[] requirements) {
                    Intrinsics.checkNotNullParameter(requirements, "requirements");
                    Task.call(new ACallableS404S0100000_17(pinHelper, 5), Task.UI_THREAD_EXECUTOR).continueWith(new AContinuationS92S1100000_17(pinHelper, pinCacheDir, 0), Task.BACKGROUND_EXECUTOR);
                }
            });
            return null;
        }
        c0swh.u.LJIIL(true);
        c0swh.w.Z31().setValue(C715290Ruu.LIZ());
        return null;
    }

    public static final Object invoke$1(AObjectS3S0120000_17 aObjectS3S0120000_17) {
        int i;
        StickerPinLoadingDialog stickerPinLoadingDialog;
        C0SWB c0swb = (C0SWB) aObjectS3S0120000_17.l0;
        boolean z = aObjectS3S0120000_17.z1;
        boolean z2 = aObjectS3S0120000_17.z2;
        boolean z3 = !z;
        com.ss.android.ugc.aweme.teen.edit.sticker.infosticker.InfoStickerEditView infoStickerEditView = c0swb.b;
        if (z3) {
            i = 0;
        } else {
            i = 4;
        }
        infoStickerEditView.setVisibility(i);
        if (z3) {
            c0swb.b.LIZ();
        }
        if (z) {
            c0swb.b.o = 1;
            c0swb.k.LJIIL(true);
            return null;
        }
        c0swb.b.o = 0;
        if (z2) {
            com.ss.android.ugc.aweme.teen.edit.sticker.utils.PinHelper pinHelper = c0swb.L;
            FragmentActivity fragmentActivity = c0swb.a;
            if (fragmentActivity == null) {
                pinHelper.getClass();
            } else {
                if (pinHelper.LJIIIZ == null) {
                    pinHelper.LJIIIZ = new StickerPinLoadingDialog(fragmentActivity);
                }
                StickerPinLoadingDialog stickerPinLoadingDialog2 = pinHelper.LJIIIZ;
                if ((stickerPinLoadingDialog2 == null || !stickerPinLoadingDialog2.isShowing()) && (stickerPinLoadingDialog = pinHelper.LJIIIZ) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(stickerPinLoadingDialog);
                }
            }
            final com.ss.android.ugc.aweme.teen.edit.sticker.utils.PinHelper pinHelper2 = c0swb.L;
            com.ss.android.ugc.aweme.teen.edit.sticker.infosticker.EditInfoStickerConfigure editInfoStickerConfigure = c0swb.f2198m;
            final String pinCacheDir = editInfoStickerConfigure.LIZ;
            Function2<? super String[], ? super InterfaceC726840SWh, Unit> fetchRequest = editInfoStickerConfigure.LJIIIIZZ;
            pinHelper2.getClass();
            Intrinsics.checkNotNullParameter(pinCacheDir, "pinCacheDir");
            Intrinsics.checkNotNullParameter(fetchRequest, "fetchRequest");
            fetchRequest.invoke(new String[]{"objectTracking"}, new InterfaceC726840SWh() { // from class: X.0SWF
                @Override // X.InterfaceC726840SWh
                public final void onFailed(Exception e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    InterfaceC726980SWv interfaceC726980SWv = pinHelper2.LJI;
                    if (interfaceC726980SWv != null) {
                        C726880SWl c726880SWl = (C726880SWl) interfaceC726980SWv;
                        TimonTransmit.android_view_View_post(c726880SWl.LIZ.b, new ARunnableS14S0110000_17(c726880SWl, 1));
                    }
                }

                @Override // X.InterfaceC726840SWh
                public final void onSuccess(String[] requirements) {
                    Intrinsics.checkNotNullParameter(requirements, "requirements");
                    Task.call(new ACallableS404S0100000_17(pinHelper2, 11), Task.UI_THREAD_EXECUTOR).continueWith(new AContinuationS92S1100000_17(pinHelper2, pinCacheDir, 2), Task.BACKGROUND_EXECUTOR);
                }
            });
            return null;
        }
        c0swb.k.LJIIL(true);
        c0swb.l.Z31().setValue(C715290Ruu.LIZ());
        return null;
    }

    public AObjectS3S0120000_17(Object obj, boolean z, boolean z2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z1 = z;
        this.z2 = z2;
    }
}
