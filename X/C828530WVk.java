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
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.TextView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;

/* renamed from: X.0WVk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C828530WVk {
    public final Context LIZ;
    public final DialogInterface LIZIZ;
    public final Window LIZJ;
    public CharSequence LIZLLL;
    public CharSequence LJ;
    public ListView LJFF;
    public View LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public boolean LJIIL;
    public Button LJIILIIL;
    public CharSequence LJIILJJIL;
    public Message LJIILL;
    public Button LJIILLIIL;
    public CharSequence LJIIZILJ;
    public Message LJIJ;
    public Button LJIJI;
    public CharSequence LJIJJ;
    public Message LJIJJLI;
    public ScrollView LJIL;
    public int LJJ;
    public Drawable LJJI;
    public ImageView LJJIFFI;
    public TextView LJJII;
    public TextView LJJIII;
    public View LJJIIJ;
    public ListAdapter LJJIIJZLJL;
    public final int LJJIIZI;
    public final int LJJIJ;
    public final int LJJIJIIJI;
    public final HandlerC2257008m5 LJJIJIIJIL;
    public int LJJIIZ = -1;
    public final ACListenerS57S0100000_20 LJJIJIL = new ACListenerS57S0100000_20(this, 39);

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
            if (LIZ(viewGroup.getChildAt(childCount))) {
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
                i = 4;
            }
            view2.setVisibility(i);
        }
        if (view3 != null) {
            if (!view.canScrollVertically(1)) {
                i2 = 4;
            }
            view3.setVisibility(i2);
        }
    }

    public C828530WVk(Context context, final DialogInterface dialogInterface, Window window) {
        this.LIZ = context;
        this.LIZIZ = dialogInterface;
        this.LIZJ = window;
        TransmitHandler transmitHandler = new TransmitHandler(dialogInterface) { // from class: X.08m5
            public final WeakReference<DialogInterface> r;

            {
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
        this.LJJIJIIJIL = (HandlerC2257008m5) transmitHandler;
        this.LJJIIZI = R.layout.__res_0x7f0d0569;
        this.LJJIJ = R.layout.__res_0x7f0d0582;
        this.LJJIJIIJI = R.layout.__res_0x7f0d0583;
    }

    public final void LIZJ(int i, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message) {
        if (message == null && onClickListener != null) {
            message = obtainMessage(i, onClickListener);
        }
        if (i != -3) {
            if (i != -2) {
                if (i == -1) {
                    this.LJIILJJIL = charSequence;
                    this.LJIILL = message;
                    return;
                }
                throw new IllegalArgumentException("Button does not exist");
            }
            this.LJIIZILJ = charSequence;
            this.LJIJ = message;
            return;
        }
        this.LJIJJ = charSequence;
        this.LJIJJLI = message;
    }
}
