package X;

import android.content.Context;
import android.os.Looper;
import android.view.View;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.0s1D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1614960s1D {
    public final View LIZ;
    public final Context LIZIZ;
    public final TransmitHandler LIZJ;
    public RunnableC1615080s1P LIZLLL;
    public C1614970s1E LJ;
    public boolean LJFF;
    public C1614770s0u LJI;

    public C1614960s1D(View view, Context context) {
        TransmitHandler transmitHandler;
        this.LIZ = view;
        this.LIZIZ = context;
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null) {
            TransmitHandler transmitHandler2 = new TransmitHandler(looperMyLooper);
            QmiHandler.setName2(transmitHandler2, "NativeTopRightComponent_<init>");
            transmitHandler = transmitHandler2;
        } else {
            transmitHandler = null;
        }
        this.LIZJ = transmitHandler;
        this.LJFF = true;
    }
}
