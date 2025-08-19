package X;

import android.os.Looper;
import android.os.Message;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.13n1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class HandlerC20156013n1 extends TransmitHandler implements InterfaceC20037813Lp {
    public String r;
    public final /* synthetic */ C20153113mY s;

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LJI(message);
        } finally {
            StackCarrier.restore();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(android.os.Message r20) throws android.provider.Settings.SettingNotFoundException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1849
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.HandlerC20156013n1.LJI(android.os.Message):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC20156013n1(C20153113mY c20153113mY, Looper looper) {
        super(looper);
        this.s = c20153113mY;
    }

    @Override // X.InterfaceC20037813Lp
    public final void LIZJ(String str, String str2) {
        this.r = str2;
        sendEmptyMessage(0);
    }
}
