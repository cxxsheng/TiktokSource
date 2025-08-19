package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS332S0100000_43;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.vivo.push.BuildConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17ug, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21222717ug implements InterfaceC1651690syS, C07VH {
    public final InterfaceC21223517uo a;
    public final C21222817uh b;
    public final InterfaceC21223717uq c;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1651690syS
    public final void dismissBigGiftComboDialog() {
        String strLIZIZ;
        C21224117uu c21224117uu = this.b.f;
        if (c21224117uu != null && (strLIZIZ = c21224117uu.LIZIZ()) != null) {
            this.a.m81(strLIZIZ);
        }
        C21222817uh c21222817uh = this.b;
        C17MJ c17mj = c21222817uh.c;
        if (c17mj != null) {
            c17mj.dispose();
        }
        c21222817uh.e = null;
        c21222817uh.f = null;
        c21222817uh.c = null;
    }

    @Override // X.InterfaceC1651690syS
    public final void continueSendGift(int i) {
        String strLIZIZ;
        C21222817uh c21222817uh = this.b;
        C1645130sns c1645130sns = c21222817uh.e;
        if (c1645130sns != null) {
            InterfaceC21223517uo interfaceC21223517uo = this.a;
            C21224117uu c21224117uu = c21222817uh.f;
            if (c21224117uu != null) {
                strLIZIZ = c21224117uu.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            interfaceC21223517uo.S20(strLIZIZ, c1645130sns, i).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(ReportExperiment.MASK_REPORT), 860), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, BuildConfig.VERSION_CODE), 861));
        }
    }

    public C21222717ug(InterfaceC21223517uo sendGiftService, C21222817uh bigGiftComboDialogService, InterfaceC21223717uq logService) {
        Intrinsics.checkNotNullParameter(sendGiftService, "sendGiftService");
        Intrinsics.checkNotNullParameter(bigGiftComboDialogService, "bigGiftComboDialogService");
        Intrinsics.checkNotNullParameter(logService, "logService");
        this.a = sendGiftService;
        this.b = bigGiftComboDialogService;
        this.c = logService;
    }
}
