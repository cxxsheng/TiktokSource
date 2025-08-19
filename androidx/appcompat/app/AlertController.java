package androidx.appcompat.app;

import X.C0XNL;
import X.HandlerC1438605dN;
import Y.ACListenerS57S0100000_20;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import defpackage.v2;
import java.lang.ref.WeakReference;

/* loaded from: classes48.dex */
public final class AlertController {
    public final Context LIZ;
    public final AppCompatDialog LIZIZ;
    public final Window LIZJ;
    public final int LIZLLL;
    public CharSequence LJ;
    public CharSequence LJFF;
    public RecycleListView LJI;
    public View LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public boolean LJIILIIL;
    public Button LJIILJJIL;
    public CharSequence LJIILL;
    public Message LJIILLIIL;
    public Drawable LJIIZILJ;
    public Button LJIJ;
    public CharSequence LJIJI;
    public Message LJIJJ;
    public Drawable LJIJJLI;
    public Button LJIL;
    public CharSequence LJJ;
    public Message LJJI;
    public Drawable LJJIFFI;
    public NestedScrollView LJJII;
    public int LJJIII;
    public Drawable LJJIIJ;
    public ImageView LJJIIJZLJL;
    public TextView LJJIIZ;
    public TextView LJJIIZI;
    public View LJJIJ;
    public ListAdapter LJJIJIIJI;
    public final int LJJIJIL;
    public final int LJJIJL;
    public final int LJJIJLIJ;
    public final int LJJIL;
    public final int LJJIZ;
    public final int LJJJ;
    public final boolean LJJJI;
    public int LJJJIL;
    public final HandlerC1438605dN LJJJJ;
    public int LJJIJIIJIL = -1;
    public final ACListenerS57S0100000_20 LJJJJI = new ACListenerS57S0100000_20(this, 0);

    public static void LIZIZ(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(button, layoutParams);
    }

    public final void LJ(int i) {
        this.LJJIIJ = null;
        this.LJJIII = i;
        ImageView imageView = this.LJJIIJZLJL;
        if (imageView != null) {
            if (i != 0) {
                imageView.setVisibility(0);
                this.LJJIIJZLJL.setImageResource(this.LJJIII);
            } else {
                imageView.setVisibility(8);
            }
        }
    }

    /* loaded from: classes23.dex */
    public static class RecycleListView extends ListView {
        public final int a;
        public final int b;

        @Override // android.widget.AbsListView, android.view.View
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
            if (boolValueOf != null) {
                boolean zBooleanValue = boolValueOf.booleanValue();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        v2.LIZJ(zBooleanValue, motionEvent, this);
                    }
                } catch (Exception unused) {
                }
                return zBooleanValue;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040985, R.attr.__res_0x7f040987});
            this.b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, -1);
            this.a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, -1);
        }
    }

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

    public static ViewGroup LIZJ(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    public AlertController(Context context, final AppCompatDialog appCompatDialog, Window window) {
        this.LIZ = context;
        this.LIZIZ = appCompatDialog;
        this.LIZJ = window;
        TransmitHandler transmitHandler = new TransmitHandler(appCompatDialog) { // from class: X.05dN
            public final WeakReference<DialogInterface> r;

            {
                this.r = new WeakReference<>(appCompatDialog);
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
        this.LJJJJ = (HandlerC1438605dN) transmitHandler;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{android.R.attr.layout, R.attr.__res_0x7f0402f9, R.attr.__res_0x7f0402fb, R.attr.__res_0x7f040871, R.attr.__res_0x7f040872, R.attr.__res_0x7f040923, R.attr.__res_0x7f040c49, R.attr.__res_0x7f040c58}, R.attr.__res_0x7f040114, 0);
        this.LJJIJIL = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        this.LJJIJL = typedArrayObtainStyledAttributes.getResourceId(2, 0);
        this.LJJIJLIJ = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        this.LJJIL = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.LJJIZ = typedArrayObtainStyledAttributes.getResourceId(7, 0);
        this.LJJJ = typedArrayObtainStyledAttributes.getResourceId(3, 0);
        this.LJJJI = typedArrayObtainStyledAttributes.getBoolean(6, true);
        this.LIZLLL = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        appCompatDialog.supportRequestWindowFeature(1);
    }

    public final void LIZLLL(int i, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        if (message == null && onClickListener != null) {
            message = obtainMessage(i, onClickListener);
        }
        if (i != -3) {
            if (i != -2) {
                if (i == -1) {
                    this.LJIILL = charSequence;
                    this.LJIILLIIL = message;
                    this.LJIIZILJ = drawable;
                    return;
                }
                throw new IllegalArgumentException("Button does not exist");
            }
            this.LJIJI = charSequence;
            this.LJIJJ = message;
            this.LJIJJLI = drawable;
            return;
        }
        this.LJJ = charSequence;
        this.LJJI = message;
        this.LJJIFFI = drawable;
    }
}
