package X;

import android.hardware.Camera;
import android.os.Handler;
import android.os.Message;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.journeyapps.barcodescanner.camera.CameraSettings;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Collection;

/* renamed from: X.0wB9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1774880wB9 {
    public static final Collection<String> LJI;
    public boolean LIZ;
    public boolean LIZIZ;
    public final boolean LIZJ;
    public final Camera LIZLLL;
    public final TransmitHandler LJ;
    public final C1774980wBJ LJFF;

    static {
        ArrayList arrayList = new ArrayList(2);
        LJI = arrayList;
        arrayList.add("auto");
        arrayList.add("macro");
    }

    public final synchronized void LIZ() {
        if (!this.LIZ && !QmiHandler.hasMessages2(this.LJ, 1)) {
            TransmitHandler transmitHandler = this.LJ;
            transmitHandler.sendMessageDelayed(transmitHandler.obtainMessage(1), 2000L);
        }
    }

    public C1774880wB9(Camera camera, CameraSettings cameraSettings) {
        Handler.Callback callback = new Handler.Callback() { // from class: X.0wBB
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    int i = message.what;
                    this.a.getClass();
                    boolean z = true;
                    if (i == 1) {
                        C1774880wB9 c1774880wB9 = this.a;
                        if (c1774880wB9.LIZJ && !c1774880wB9.LIZ && !c1774880wB9.LIZIZ) {
                            try {
                                c1774880wB9.LIZLLL.autoFocus(c1774880wB9.LJFF);
                                c1774880wB9.LIZIZ = true;
                            } catch (RuntimeException unused) {
                                c1774880wB9.LIZ();
                            }
                        }
                    } else {
                        z = false;
                    }
                    return z;
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        C1774980wBJ c1774980wBJ = new C1774980wBJ(this);
        this.LJFF = c1774980wBJ;
        TransmitHandler transmitHandler = new TransmitHandler(callback);
        QmiHandler.setName2(transmitHandler, "AutoFocusManager_<init>_handler");
        this.LJ = transmitHandler;
        this.LIZLLL = camera;
        String focusMode = camera.getParameters().getFocusMode();
        cameraSettings.getClass();
        boolean zContains = ((ArrayList) LJI).contains(focusMode);
        this.LIZJ = zContains;
        this.LIZ = false;
        if (zContains && !this.LIZIZ) {
            try {
                camera.autoFocus(c1774980wBJ);
                this.LIZIZ = true;
            } catch (RuntimeException unused) {
                LIZ();
            }
        }
    }
}
