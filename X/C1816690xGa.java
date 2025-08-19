package X;

import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.ab.XrStateSyncExp;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xGa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1816690xGa {
    public static final C1816700xGb LJIIJ = new Object() { // from class: X.0xGb
    };
    public final XrRoomInfo LIZ;
    public final C1814350xCo LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public final HandlerC1816670xGY LJIIIZ;

    public C1816690xGa(XrRoomInfo roomInfo) {
        C1814350xCo c1814350xCo;
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        this.LIZ = roomInfo;
        Lazy lazy = XrStateSyncExp.LIZ;
        if (((Boolean) XrStateSyncExp.LIZ.getValue()).booleanValue()) {
            c1814350xCo = new C1814350xCo(this);
        } else {
            c1814350xCo = null;
        }
        this.LIZIZ = c1814350xCo;
        this.LIZJ = 15L;
        this.LIZLLL = -1L;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) { // from class: X.0xGY
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:27:0x012a  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJI(android.os.Message r24) {
                /*
                    Method dump skipped, instructions count: 301
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.HandlerC1816670xGY.LJI(android.os.Message):void");
            }
        };
        QmiHandler.setName2(transmitHandler, "XRKeepAliveService_<init>_mainHandler");
        this.LJIIIZ = (HandlerC1816670xGY) transmitHandler;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(long r15, boolean r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1816690xGa.LIZ(long, boolean):void");
    }
}
