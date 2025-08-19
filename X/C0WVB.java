package X;

import Y.ACListenerS57S0100000_20;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;

/* renamed from: X.0WVB, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WVB {
    public final Context LIZ;
    public final DialogInterface LIZIZ;
    public final Window LIZJ;
    public CharSequence LIZLLL;
    public CharSequence LJ;
    public View LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public boolean LJIIJJI;
    public Button LJIIL;
    public CharSequence LJIILIIL;
    public Message LJIILJJIL;
    public Button LJIILL;
    public CharSequence LJIILLIIL;
    public Message LJIIZILJ;
    public Button LJIJ;
    public CharSequence LJIJI;
    public Message LJIJJ;
    public ScrollView LJIJJLI;
    public int LJIL;
    public Drawable LJJ;
    public ImageView LJJI;
    public TextView LJJIFFI;
    public TextView LJJII;
    public View LJJIII;
    public final int LJJIIJZLJL;
    public final HandlerC1750206mX LJJIIZ;
    public int LJJIIJ = -1;
    public final ACListenerS57S0100000_20 LJJIIZI = new ACListenerS57S0100000_20(this, 57);

    public static boolean LIZ(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount))) {
                return true;
            }
        }
        return false;
    }

    public static void LIZIZ(View view, View view2, View view3) {
        int i;
        int i2 = 0;
        if (view2 != null) {
            if (view.canScrollVertically(-1)) {
                i = 0;
            } else {
                i = 8;
            }
            view2.setVisibility(i);
        }
        if (view3 != null) {
            if (!view.canScrollVertically(1)) {
                i2 = 8;
            }
            view3.setVisibility(i2);
        }
    }

    public C0WVB(Context context, final DialogInterface dialogInterface, Window window) {
        this.LIZ = context;
        this.LIZIZ = dialogInterface;
        this.LIZJ = window;
        TransmitHandler transmitHandler = new TransmitHandler(dialogInterface) { // from class: X.06mX
            public final WeakReference<DialogInterface> r;

            {
                super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                this.r = new WeakReference<>(dialogInterface);
            }

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    int i = message.what;
                    if (i != -3 && i != -2 && i != -1) {
                        if (i == 1) {
                            ((DialogInterface) message.obj).dismiss();
                        }
                    } else {
                        ((DialogInterface.OnClickListener) message.obj).onClick(this.r.get(), message.what);
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "AlertController_<init>_mHandler");
        this.LJJIIZ = (HandlerC1750206mX) transmitHandler;
        this.LJJIIJZLJL = R.layout.__res_0x7f0d09ff;
    }

    public final void LIZJ(int i, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message) {
        if (message == null && onClickListener != null) {
            message = obtainMessage(i, onClickListener);
        }
        if (i != -3) {
            if (i != -2) {
                if (i == -1) {
                    this.LJIILIIL = charSequence;
                    this.LJIILJJIL = message;
                    return;
                }
                throw new IllegalArgumentException("Button does not exist");
            }
            this.LJIILLIIL = charSequence;
            this.LJIIZILJ = message;
            return;
        }
        this.LJIJI = charSequence;
        this.LJIJJ = message;
    }
}
