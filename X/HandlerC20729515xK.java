package X;

import android.os.Looper;
import android.os.Message;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.shortvideo.view.AwemeCancelableProgressDialog;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import org.json.JSONException;

/* renamed from: X.15xK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public class HandlerC20729515xK extends TransmitHandler {
    public final /* synthetic */ C20728915xE r;

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LJI(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public final void LJI(Message message) {
        int i = message.what;
        if (1 == i) {
            AwemeCancelableProgressDialog awemeCancelableProgressDialog = this.r.LJIILJJIL;
            if (awemeCancelableProgressDialog != null && awemeCancelableProgressDialog.isShowing()) {
                this.r.LJIILJJIL.setOnCancelViewListener(new C05CI() { // from class: X.15xM
                    @Override // X.C05CI
                    public final void LIZ() throws JSONException {
                        this.LIZ.r.LJ();
                    }
                });
                this.r.LJIILJJIL.startCancelDialogAnimation((int) UIUtils.dip2Px(C20728915xE.LJIIIZ(), 180.0f));
                this.r.LJIILJJIL.setCancelViewVisible(true, 0.0f, C20728915xE.LJIIIZ());
                return;
            }
            return;
        }
        if (2 != i) {
            return;
        }
        C20728915xE c20728915xE = this.r;
        if (c20728915xE.LJJIL != 0) {
            return;
        }
        c20728915xE.LJIIJJI();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC20729515xK(C20728915xE c20728915xE, Looper looper) {
        super(looper);
        this.r = c20728915xE;
    }
}
