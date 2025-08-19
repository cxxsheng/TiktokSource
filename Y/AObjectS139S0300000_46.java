package Y;

import X.C0MRZ;
import X.C1298250jmO;
import X.C1AZK;
import X.C2184081ATb;
import X.C23435090c;
import android.animation.AnimatorSet;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.fund.redpacket.widget.DetailPasswordSendLayout;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferInfoResponse;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferSendParams;
import com.ss.android.ugc.aweme.fund.transfer.viewmodel.TransferReceiveViewModel;
import com.ss.android.ugc.aweme.fund.transfer.viewmodel.TransferSendViewModel;

/* loaded from: classes42.dex */
public class AObjectS139S0300000_46 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS139S0300000_46 aObjectS139S0300000_46, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((AnimatorSet) aObjectS139S0300000_46.l0).start();
            return;
        }
        ((DetailPasswordSendLayout) aObjectS139S0300000_46.l1).LJIIIZ();
        C1AZK c1azk = (C1AZK) aObjectS139S0300000_46.l2;
        if (c1azk == null) {
            return;
        }
        c1azk.LIZ();
    }

    public static final void onChanged$3(AObjectS139S0300000_46 aObjectS139S0300000_46, Object obj) {
        NextLiveData nextLiveData = (NextLiveData) aObjectS139S0300000_46.l0;
        if (nextLiveData != null) {
            nextLiveData.setValue(Boolean.FALSE);
        }
        ((LiveData) ((TransferReceiveViewModel) aObjectS139S0300000_46.l1).c.getValue()).removeObserver(aObjectS139S0300000_46);
        C1298250jmO.LIZ((FragmentActivity) aObjectS139S0300000_46.l2, C23435090c.LIZJ(R.string.__res_0x7f1147ba));
    }

    public static final void onChanged$1(AObjectS139S0300000_46 aObjectS139S0300000_46, Object obj) {
        String strLJJLIIIJLJLI;
        String strLJJLIIIJLLLLLLLZ;
        TransferInfoResponse transferInfoResponse = (TransferInfoResponse) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TransferService getTransferInfo: transferInfoResponse");
        sb.append(transferInfoResponse);
        C0MRZ.LIZ("TransferService", StringBuilderCache.release(sb));
        TransferSendParams transferSendParams = (TransferSendParams) aObjectS139S0300000_46.l0;
        String str = "";
        if (transferInfoResponse == null || (strLJJLIIIJLJLI = transferInfoResponse.LJJLIIIJLJLI()) == null) {
            strLJJLIIIJLJLI = "";
        }
        transferSendParams.setMaskName(strLJJLIIIJLJLI);
        TransferSendParams transferSendParams2 = (TransferSendParams) aObjectS139S0300000_46.l0;
        if (transferInfoResponse != null && (strLJJLIIIJLLLLLLLZ = transferInfoResponse.LJJLIIIJLLLLLLLZ()) != null) {
            str = strLJJLIIIJLLLLLLLZ;
        }
        transferSendParams2.setRiskHint(str);
        C2184081ATb.LIZ((FragmentActivity) aObjectS139S0300000_46.l1, (TransferSendParams) aObjectS139S0300000_46.l0);
        ((LiveData) ((TransferSendViewModel) aObjectS139S0300000_46.l2).d.getValue()).removeObserver(aObjectS139S0300000_46);
    }

    public static final void onChanged$2(AObjectS139S0300000_46 aObjectS139S0300000_46, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TransferService getTransferInfo throwable: ");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        C0MRZ.LIZIZ("TransferService", StringBuilderCache.release(sb));
        ((TransferSendParams) aObjectS139S0300000_46.l0).setMaskName("");
        ((TransferSendParams) aObjectS139S0300000_46.l0).setRiskHint("");
        C2184081ATb.LIZ((FragmentActivity) aObjectS139S0300000_46.l1, (TransferSendParams) aObjectS139S0300000_46.l0);
        ((LiveData) ((TransferSendViewModel) aObjectS139S0300000_46.l2).e.getValue()).removeObserver(aObjectS139S0300000_46);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0066 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$4(Y.AObjectS139S0300000_46 r25, java.lang.Object r26) {
        /*
            Method dump skipped, instructions count: 585
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS139S0300000_46.onChanged$4(Y.AObjectS139S0300000_46, java.lang.Object):void");
    }

    public AObjectS139S0300000_46(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj3;
        this.l2 = obj2;
    }
}
