package X;

import android.text.SpannableStringBuilder;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.1FuG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2325851FuG {
    public static final /* synthetic */ int LJFF = 0;
    public final long LIZ;
    public final TransmitHandler LIZIZ;
    public int LIZJ;
    public SpannableStringBuilder LIZLLL;
    public InterfaceC2326091Fue LJ;

    public C2325851FuG(long j) {
        this.LIZ = j;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DataPrinter_<init>_handler");
        this.LIZIZ = transmitHandler;
    }
}
