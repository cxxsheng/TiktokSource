package X;

import android.os.Looper;
import android.os.Message;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.playerkit.model.MediaError;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tFQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1662210tFQ {
    public final C568790MCk<Boolean> LIZ;
    public final C568790MCk<Boolean> LIZIZ;
    public final C568790MCk<Boolean> LIZJ;
    public final C568790MCk<Integer> LIZLLL;
    public final C568790MCk<MediaError> LJ;
    public LifecycleOwner LJFF;
    public final Map<String, Integer> LJI;
    public final HandlerC1662230tFS LJII;

    public C1662210tFQ() {
        Boolean bool = Boolean.FALSE;
        this.LIZ = new C568790MCk<>(bool);
        this.LIZIZ = new C568790MCk<>(bool);
        this.LIZJ = new C568790MCk<>(bool);
        this.LIZLLL = new C568790MCk<>(0);
        this.LJ = new C568790MCk<>(new MediaError(0, 0, 0, null, null));
        this.LJI = new LinkedHashMap();
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0tFS
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                int iIntValue;
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                if (msg.what == 1) {
                    Object obj = msg.obj;
                    if (!(obj instanceof String)) {
                        obj = null;
                    }
                    String str = (String) obj;
                    if (str == null) {
                        str = "";
                    }
                    Integer numValueOf = Integer.valueOf(msg.arg1);
                    if (numValueOf != null) {
                        iIntValue = numValueOf.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("PlayerNotifyHelper handleMessage videoId:");
                    sb.append(str);
                    sb.append(", state-");
                    sb.append(iIntValue);
                    c1664120tIV.LIZ("horizon_kit", StringBuilderCache.release(sb));
                    this.r.LIZLLL.LIZIZ(Integer.valueOf(iIntValue), str);
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "HorizonPlayerNotifyHelper_<init>_playStateHandler");
        this.LJII = (HandlerC1662230tFS) transmitHandler;
    }

    public final void LIZ(int i, String str) {
        int iIntValue;
        long j;
        Integer num;
        if (str != null && (num = (Integer) ((LinkedHashMap) this.LJI).get(str)) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        if (iIntValue == i) {
            return;
        }
        QmiHandler.removeMessages2(this.LJII, 1);
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.obj = str;
        messageObtain.arg1 = i;
        if (str != null) {
            this.LJI.put(str, Integer.valueOf(i));
        }
        HandlerC1662230tFS handlerC1662230tFS = this.LJII;
        if (i != 2) {
            j = 0;
        } else {
            j = 500;
        }
        handlerC1662230tFS.sendMessageDelayed(messageObtain, j);
    }
}
