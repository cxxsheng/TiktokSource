package X;

import android.os.Looper;
import android.os.Message;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.13mx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class HandlerC20155613mx extends TransmitHandler implements InterfaceC20037813Lp {
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ C20038013Lr f4114t;

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LJI(message);
        } finally {
            StackCarrier.restore();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(android.os.Message r17) {
        /*
            Method dump skipped, instructions count: 749
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.HandlerC20155613mx.LJI(android.os.Message):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC20155613mx(C20038013Lr c20038013Lr, Looper looper) {
        super(looper);
        this.f4114t = c20038013Lr;
    }

    @Override // X.InterfaceC20037813Lp
    public final void LIZJ(String str, String str2) {
        this.r = str;
        this.s = str2;
        sendEmptyMessage(0);
    }
}
