package X;

import android.os.Message;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ttvideoengine.net.TTHTTPNetwork;
import com.ss.ttvideoengine.net.TTVNetClient;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTHelper;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* renamed from: X.0H46, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0H46 {
    public final C0H47 LIZ;
    public boolean LIZIZ;
    public final String LIZJ;
    public C0H4D LIZLLL;
    public final TTVNetClient LJ;

    public void LIZ() {
    }

    public void LIZIZ() {
    }

    public void LIZLLL() {
    }

    public final void LIZJ(Error error) {
        sendMessage(obtainMessage(2, error));
    }

    public C0H46(String str) {
        this.LIZJ = str;
        TransmitHandler transmitHandler = new TransmitHandler(this) { // from class: X.0H47
            public final WeakReference<C0H46> r;

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            {
                super(TTHelper.LJIIJJI());
                this.r = new WeakReference<>(this);
            }

            public final void LJI(Message message) {
                C0H4D c0h4d;
                C0H46 c0h46 = this.r.get();
                if (c0h46 == null || (c0h4d = c0h46.LIZLLL) == null || c0h46.LIZIZ) {
                    return;
                }
                int i = message.what;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                c0h46.LIZIZ();
                                c0h4d.onCompletion((JSONObject) message.obj, null);
                                return;
                            }
                            return;
                        }
                        c0h46.LIZIZ();
                        c0h4d.onCompletion(null, (Error) message.obj);
                        return;
                    }
                    c0h46.LIZIZ();
                    c0h4d.onRetry((Error) message.obj);
                    return;
                }
                c0h4d.onCancelled();
            }
        };
        QmiHandler.setName2(transmitHandler, "BaseDNS_<init>_mHandler");
        this.LIZ = (C0H47) transmitHandler;
    }

    public C0H46(String str, TTVNetClient tTVNetClient) {
        this.LIZJ = str;
        TransmitHandler transmitHandler = new TransmitHandler(this) { // from class: X.0H47
            public final WeakReference<C0H46> r;

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            {
                super(TTHelper.LJIIJJI());
                this.r = new WeakReference<>(this);
            }

            public final void LJI(Message message) {
                C0H4D c0h4d;
                C0H46 c0h46 = this.r.get();
                if (c0h46 == null || (c0h4d = c0h46.LIZLLL) == null || c0h46.LIZIZ) {
                    return;
                }
                int i = message.what;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                c0h46.LIZIZ();
                                c0h4d.onCompletion((JSONObject) message.obj, null);
                                return;
                            }
                            return;
                        }
                        c0h46.LIZIZ();
                        c0h4d.onCompletion(null, (Error) message.obj);
                        return;
                    }
                    c0h46.LIZIZ();
                    c0h4d.onRetry((Error) message.obj);
                    return;
                }
                c0h4d.onCancelled();
            }
        };
        QmiHandler.setName2(transmitHandler, "BaseDNS_<init>_mHandler");
        this.LIZ = (C0H47) transmitHandler;
        this.LJ = tTVNetClient == null ? new TTHTTPNetwork() : tTVNetClient;
    }
}
