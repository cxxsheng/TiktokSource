package X;

import android.content.Context;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.0H0K, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H0K {
    public final Context LIZ;
    public final C0H0I LIZIZ = new C0H0I(this);
    public boolean LIZJ;
    public final TransmitHandler LIZLLL;
    public final Runnable LJ;
    public boolean LJFF;

    public C0H0K(Context context, RunnableC1775340wBt runnableC1775340wBt) {
        this.LIZ = context;
        this.LJ = runnableC1775340wBt;
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "InactivityTimer_<init>_handler");
        this.LIZLLL = transmitHandler;
    }
}
