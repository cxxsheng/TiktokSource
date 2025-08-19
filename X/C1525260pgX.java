package X;

import com.GlobalProxyLancet;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livehostapi.business.depend.gamecp.IAirCompressListener;
import com.bytedance.android.livehostapi.business.depend.gamecp.IGameDownloadListener;
import com.bytedance.android.livehostapi.business.depend.gamecp.InstalledFinishData;
import com.bytedance.android.livehostapi.business.depend.gamecp.ProgressData;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0pgX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1525260pgX implements IGameDownloadListener {
    public final /* synthetic */ Map<String, Object> LIZ;
    public final /* synthetic */ IHostGameCP LIZIZ;
    public final /* synthetic */ C1525230pgU LIZJ;
    public final /* synthetic */ Ref.IntRef LIZLLL;

    @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameDownloadListener
    public final void onUpdate() {
    }

    @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameDownloadListener
    public final void onCancel() {
        C1525230pgU.LIZLLL(this.LIZJ, 4, this.LIZLLL.element, 0, 0, null, 28);
    }

    @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameDownloadListener
    public final void onReady() {
        String strReplace$default;
        String string;
        Object obj = this.LIZ.get("gameId");
        if (obj != null && (string = obj.toString()) != null) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default(string, "\"", "", false, 4, (Object) null);
        } else {
            strReplace$default = null;
        }
        IHostGameCP iHostGameCP = this.LIZIZ;
        Intrinsics.checkNotNull(iHostGameCP);
        if (iHostGameCP.isRestoreFailed(strReplace$default)) {
            LIZ(new ProgressData(0, 0, 1023));
            onError(0);
        } else {
            C1525230pgU.LIZLLL(this.LIZJ, 0, this.LIZLLL.element, 0, 0, null, 28);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameDownloadListener
    public final void onError(int i) {
        C1525230pgU.LIZLLL(this.LIZJ, 5, this.LIZLLL.element, 0, i, null, 16);
    }

    @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameDownloadListener
    public final void LIZ(ProgressData progressData) {
        Intrinsics.checkNotNullParameter(progressData, "progressData");
        C1525230pgU c1525230pgU = this.LIZJ;
        int i = this.LIZLLL.element;
        c1525230pgU.getClass();
        C1525230pgU.LIZLLL(c1525230pgU, 1, i, C1525230pgU.LIZJ(progressData), 0, null, 24);
    }

    @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameDownloadListener
    public final void LIZIZ(ProgressData progressData) {
        Intrinsics.checkNotNullParameter(progressData, "progressData");
        C1525230pgU c1525230pgU = this.LIZJ;
        int i = this.LIZLLL.element;
        c1525230pgU.getClass();
        C1525230pgU.LIZLLL(c1525230pgU, 2, i, C1525230pgU.LIZJ(progressData), 0, null, 24);
    }

    @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameDownloadListener
    public final void LJIJJ(int i) {
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                break;
            default:
                C1525230pgU.LIZLLL(this.LIZJ, i, this.LIZLLL.element, 0, 0, null, 28);
                break;
        }
    }

    @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameDownloadListener
    public final void onInstalled(InstalledFinishData installedFinishData) {
        String strReplace$default;
        String string;
        Intrinsics.checkNotNullParameter(installedFinishData, "installedFinishData");
        C1525230pgU.LIZLLL(this.LIZJ, 6, this.LIZLLL.element, 0, 0, installedFinishData, 12);
        Object obj = this.LIZ.get("gameId");
        if (obj != null && (string = obj.toString()) != null) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default(string, "\"", "", false, 4, (Object) null);
        } else {
            strReplace$default = null;
        }
        IHostGameCP iHostGameCP = this.LIZIZ;
        Intrinsics.checkNotNull(iHostGameCP);
        iHostGameCP.unregisterAirCompressListener(strReplace$default);
    }

    @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameDownloadListener
    public final void LJJI(String str) {
        String strReplace$default = StringsKt__StringsJVMKt.replace$default(String.valueOf(this.LIZ.get("gameId")), "\"", "", false, 4, (Object) null);
        IHostGameCP iHostGameCP = this.LIZIZ;
        if (iHostGameCP != null && iHostGameCP.isSupportAirCompress(str)) {
            LIZ(new ProgressData(99, 99, 1006));
            IHostGameCP iHostGameCP2 = this.LIZIZ;
            final C1525230pgU c1525230pgU = this.LIZJ;
            final Ref.IntRef intRef = this.LIZLLL;
            iHostGameCP2.registerAirCompressListener(strReplace$default, str, new IAirCompressListener() { // from class: X.0pgY
                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IAirCompressListener
                public final void onAirCompressSuccess() {
                    C1525230pgU.LIZLLL(c1525230pgU, 3, intRef.element, 0, 0, null, 28);
                }

                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IAirCompressListener
                public final void onAirCompressFailed() {
                    this.LIZ(new ProgressData(0, 0, 1023));
                    this.onError(0);
                }
            });
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "XRegisterGamePromoteDownloadMethod$handle$1_onDownloaded");
        final C1525230pgU c1525230pgU2 = this.LIZJ;
        final Ref.IntRef intRef2 = this.LIZLLL;
        transmitHandler.post(new Runnable() { // from class: X.0pgW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1525230pgU.LIZLLL(c1525230pgU2, 3, intRef2.element, 0, 0, null, 28);
            }
        });
    }

    public C1525260pgX(Map<String, ? extends Object> map, IHostGameCP iHostGameCP, C1525230pgU c1525230pgU, Ref.IntRef intRef) {
        this.LIZ = map;
        this.LIZIZ = iHostGameCP;
        this.LIZJ = c1525230pgU;
        this.LIZLLL = intRef;
    }
}
