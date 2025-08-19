package X;

import android.text.Layout;
import android.text.SpannableString;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0vSc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class ViewOnTouchListenerC1747270vSc implements View.OnTouchListener {
    public long a;
    public TransmitHandler b;
    public RunnableC1747260vSb c;
    public final /* synthetic */ InterfaceC1747250vSa d;
    public final /* synthetic */ TextView e;

    public ViewOnTouchListenerC1747270vSc(InterfaceC1747250vSa interfaceC1747250vSa, DmtTextView dmtTextView) {
        this.d = interfaceC1747250vSa;
        this.e = dmtTextView;
    }

    /* JADX WARN: Type inference failed for: r0v23, types: [X.0vSb] */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        TransmitHandler transmitHandler;
        RunnableC1747260vSb runnableC1747260vSb;
        RunnableC1747260vSb runnableC1747260vSb2;
        RunnableC1747260vSb runnableC1747260vSb3;
        int action = motionEvent.getAction();
        TextView textView = (TextView) view;
        CharSequence text = textView.getText();
        if (text instanceof SpannableString) {
            if (action == 0) {
                TransmitHandler transmitHandler2 = this.b;
                if (transmitHandler2 != null && (runnableC1747260vSb3 = this.c) != null) {
                    QmiHandler.removeCallbacks2(transmitHandler2, runnableC1747260vSb3);
                }
                if (this.b == null) {
                    TransmitHandler transmitHandler3 = new TransmitHandler(C558860LpB.LIZ());
                    QmiHandler.setName2(transmitHandler3, "MessageViewHelper$1_postCheckForLongClick_handler");
                    this.b = transmitHandler3;
                }
                if (this.c == null) {
                    this.c = new Runnable() { // from class: X.0vSb
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ViewOnTouchListenerC1747270vSc viewOnTouchListenerC1747270vSc = this.a;
                            InterfaceC1747250vSa interfaceC1747250vSa = viewOnTouchListenerC1747270vSc.d;
                            if (interfaceC1747250vSa != null) {
                                interfaceC1747250vSa.onLongClick(viewOnTouchListenerC1747270vSc.e);
                            }
                        }
                    };
                }
                this.b.postDelayed(this.c, ViewConfiguration.getLongPressTimeout());
                this.a = System.currentTimeMillis();
            } else if (action == 1) {
                TransmitHandler transmitHandler4 = this.b;
                if (transmitHandler4 != null && (runnableC1747260vSb2 = this.c) != null) {
                    QmiHandler.removeCallbacks2(transmitHandler4, runnableC1747260vSb2);
                }
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                int totalPaddingLeft = x - textView.getTotalPaddingLeft();
                int totalPaddingTop = y - textView.getTotalPaddingTop();
                int scrollX = totalPaddingLeft + textView.getScrollX();
                int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = totalPaddingTop + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(textView);
                Layout layout = textView.getLayout();
                int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY), scrollX);
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) ((SpannableString) text).getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                if (System.currentTimeMillis() - this.a < ViewConfiguration.getLongPressTimeout()) {
                    if (clickableSpanArr.length != 0) {
                        InterfaceC1747250vSa interfaceC1747250vSa = this.d;
                        if (interfaceC1747250vSa != null) {
                            interfaceC1747250vSa.LIZ(textView);
                            return true;
                        }
                    } else {
                        InterfaceC1747250vSa interfaceC1747250vSa2 = this.d;
                        if (interfaceC1747250vSa2 != null) {
                            interfaceC1747250vSa2.LIZIZ();
                            return true;
                        }
                    }
                }
            } else if (action == 3 && (transmitHandler = this.b) != null && (runnableC1747260vSb = this.c) != null) {
                QmiHandler.removeCallbacks2(transmitHandler, runnableC1747260vSb);
                return true;
            }
        }
        return true;
    }
}
