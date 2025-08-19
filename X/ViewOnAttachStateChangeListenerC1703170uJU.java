package X;

import android.app.Activity;
import android.os.Looper;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uJU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class ViewOnAttachStateChangeListenerC1703170uJU extends C1703180uJV implements View.OnAttachStateChangeListener, InterfaceC1703340uJl {
    public final DmtTextView e;
    public final HandlerC636102Tk f;

    public final void LIZJ() {
        HandlerC636102Tk handlerC636102Tk = this.f;
        if (handlerC636102Tk != null) {
            QmiHandler.removeMessages2(handlerC636102Tk, 1);
        }
    }

    @Override // X.C1703180uJV
    public final void LIZ() {
        super.LIZ();
        DmtTextView dmtTextView = this.e;
        if (dmtTextView != null) {
            dmtTextView.setText(dmtTextView.getResources().getString(R.string.__res_0x7f1112e0));
            dmtTextView.setVisibility(0);
        }
    }

    @Override // X.C1703180uJV
    public final void LIZIZ() {
        super.LIZIZ();
        HandlerC636102Tk handlerC636102Tk = this.f;
        if (handlerC636102Tk != null) {
            QmiHandler.removeMessages2(handlerC636102Tk, 1);
        }
        DmtTextView dmtTextView = this.e;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(8);
        }
    }

    public final void LIZLLL() {
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        DmtTextView dmtTextView = this.e;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(4);
        }
        LJ();
    }

    public final void LJ() {
        DmtTextView dmtTextView;
        Message message = this.a;
        if (message != null && message.getMsgStatus() < 2 && (dmtTextView = this.e) != null) {
            dmtTextView.setText(dmtTextView.getResources().getString(R.string.__res_0x7f114a83));
            dmtTextView.setVisibility(0);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        onSpotReadStateChanged((C1706820uPN) obj);
    }

    @Override // X.InterfaceC1703340uJl
    public final void onSpotReadStateChanged(C1706820uPN c1706820uPN) {
        String uuid;
        if (c1706820uPN != null) {
            String uuid2 = c1706820uPN.LIZ.getUuid();
            Message message = this.a;
            if (message != null) {
                uuid = message.getUuid();
            } else {
                uuid = null;
            }
            if (Intrinsics.areEqual(uuid2, uuid) && c1706820uPN.LIZIZ >= 0) {
                LIZIZ();
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(v, "v");
        Activity activity = ViewUtils.getActivity(this.e);
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
            C579690Mhg.LIZ(fragmentActivity).Yk1(fragmentActivity, this);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(v, "v");
        Activity activity = ViewUtils.getActivity(this.e);
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
            C579690Mhg.LIZ(fragmentActivity).Zk1(this);
        }
    }

    public ViewOnAttachStateChangeListenerC1703170uJU(ImageView imageView, DmtTextView dmtTextView) {
        super(imageView);
        this.e = dmtTextView;
        final Looper looperLIZ = C558860LpB.LIZ();
        TransmitHandler transmitHandler = new TransmitHandler(looperLIZ) { // from class: X.02Tk
            @Override // android.os.Handler
            public final void handleMessage(android.os.Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    super.handleMessage(msg);
                    if (msg.what == 1) {
                        this.r.LJ();
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("msg is illegal:");
                    sb.append(msg);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "StatusIconWithText_createHandler");
        this.f = (HandlerC636102Tk) transmitHandler;
        if (dmtTextView != null) {
            dmtTextView.addOnAttachStateChangeListener(this);
        }
    }
}
