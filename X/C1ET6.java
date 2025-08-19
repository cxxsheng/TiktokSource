package X;

import android.os.Handler;
import android.os.Message;
import android.text.DynamicLayout;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.llm.assist.PrinterTextView;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ET6, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1ET6 implements Handler.Callback {
    public C1ET9 a = new C1ET7();
    public final TransmitHandler b;
    public long c;
    public int d;
    public CharSequence e;
    public DynamicLayout f;
    public float g;
    public boolean h;
    public int i;
    public boolean j;
    public int k;
    public final /* synthetic */ PrinterTextView l;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LIZ(message);
            StackCarrier.restore();
            return true;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    public C1ET6(PrinterTextView printerTextView) {
        this.l = printerTextView;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(transmitHandler, "PrinterTextView$State_<init>_handler");
        this.b = transmitHandler;
        this.c = PrinterTextView.n;
        this.d = -1;
        this.g = -1.0f;
        this.i = 4;
    }

    public final void LIZ(Message p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        if (p0.what == 0) {
            CharSequence charSequence = this.e;
            if (charSequence == null) {
                LIZIZ(2);
                return;
            }
            C1ET9 c1et9 = this.a;
            int i = this.d;
            charSequence.length();
            this.d = c1et9.LIZ(i);
            int length = charSequence.length();
            int i2 = this.d;
            if (length <= i2 + 1) {
                LIZIZ(2);
            } else {
                this.l.setText(this.a.LIZIZ(i2, charSequence));
                this.b.sendEmptyMessageDelayed(0, this.c);
            }
        }
    }

    public final void LIZIZ(int i) {
        this.k = i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(" state set status ");
        sb.append(i);
        sb.append(",charsequenece ");
        sb.append((Object) this.e);
        C1225470ht0.LIZ("PrintTextView", StringBuilderCache.release(sb));
        int i2 = this.k;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    this.j = false;
                    this.d = -1;
                    QmiHandler.removeCallbacksAndMessages2(this.b, null);
                    this.l.setText(this.e);
                    return;
                }
                return;
            }
            this.d = -1;
            this.j = true;
            this.l.setText((CharSequence) null);
            QmiHandler.removeCallbacksAndMessages2(this.b, null);
            this.b.sendEmptyMessage(0);
            return;
        }
        this.d = -1;
    }
}
