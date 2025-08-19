package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.qrcode.data.HandleSuccessEvent;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

/* renamed from: X.0aWn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C942620aWn extends AbstractC942680aWt {
    @Override // X.AbstractC942680aWt
    public final void LIZ(ScanResult data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.AbstractC942680aWt
    public final String LIZJ() {
        return "live";
    }

    public static void LIZLLL() {
        EventBus.getDefault().post(new HandleSuccessEvent(1, 0, null, 6, null));
    }

    @Override // X.AbstractC942680aWt
    public final boolean LIZIZ(final ScanResult data) throws NumberFormatException {
        String result;
        Intrinsics.checkNotNullParameter(data, "data");
        super.LIZIZ(data);
        if (!AccountProxyService.userService().isLogin()) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "LiveSchemaAction_doAction");
            transmitHandler.post(new Runnable() { // from class: X.0KXk
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DmtToast.makeNegativeToast(AppMonitor.INSTANCE.getCurrentActivity(), R.string.__res_0x7f11b5e8, 0).show();
                }
            });
            LIZLLL();
            return true;
        }
        if (!LiveOuterService.LLLLLLIL().isLiveAvailable() || (result = data.getResult()) == null) {
            return false;
        }
        C1027220cjF.LIZIZ().getShareService().LJIL(Integer.parseInt(data.LJFF), result, null);
        TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler2, "LiveSchemaAction_doAction");
        transmitHandler2.post(new Runnable() { // from class: X.0aWi
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:128:0x02e5  */
            /* JADX WARN: Removed duplicated region for block: B:132:0x02f7  */
            /* JADX WARN: Removed duplicated region for block: B:142:0x032b  */
            /* JADX WARN: Removed duplicated region for block: B:145:0x0359  */
            /* JADX WARN: Removed duplicated region for block: B:14:0x0068  */
            /* JADX WARN: Removed duplicated region for block: B:17:0x0076  */
            /* JADX WARN: Removed duplicated region for block: B:200:0x04a1  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x009a  */
            /* JADX WARN: Removed duplicated region for block: B:222:0x02f9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:56:0x0170  */
            /* JADX WARN: Removed duplicated region for block: B:59:0x01a6  */
            /* JADX WARN: Removed duplicated region for block: B:66:0x01b4  */
            /* JADX WARN: Removed duplicated region for block: B:71:0x01c6  */
            /* JADX WARN: Removed duplicated region for block: B:72:0x01cb  */
            /* JADX WARN: Type inference failed for: r0v86, types: [X.0aWo] */
            /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() throws org.json.JSONException, java.lang.NumberFormatException {
                /*
                    Method dump skipped, instructions count: 1202
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC942570aWi.run():void");
            }
        });
        LockSupport.park();
        return true;
    }
}
