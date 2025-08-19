package X;

import android.os.Looper;
import android.os.Message;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.playerkit.model.MediaError;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tEu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1661890tEu {
    public final C1661690tEa<Boolean> LIZ;
    public final C1661690tEa<Boolean> LIZIZ;
    public final C1661690tEa<Boolean> LIZJ;
    public final C1661690tEa<Integer> LIZLLL;
    public final C1661690tEa<MediaError> LJ;
    public LifecycleOwner LJFF;
    public final Map<String, Integer> LJI;
    public final HandlerC1661900tEv LJII;

    public C1661890tEu() {
        Boolean bool = Boolean.FALSE;
        this.LIZ = new C1661690tEa<>(bool);
        this.LIZIZ = new C1661690tEa<>(bool);
        this.LIZJ = new C1661690tEa<>(bool);
        this.LIZLLL = new C1661690tEa<>(0);
        this.LJ = new C1661690tEa<>(new MediaError(0, 0, 0, null, null));
        this.LJI = new LinkedHashMap();
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0tEv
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
                String str;
                int iIntValue;
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                if (msg.what == 1) {
                    Object obj = msg.obj;
                    if (!(obj instanceof String) || (str = (String) obj) == null) {
                        str = "";
                    }
                    Integer numValueOf = Integer.valueOf(msg.arg1);
                    if (numValueOf != null) {
                        iIntValue = numValueOf.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("SlidesPlayerNotifyHelper handleMessage state-");
                    sb.append(iIntValue);
                    ALog.i("slides_clip", StringBuilderCache.release(sb));
                    this.r.LIZLLL.LIZIZ(Integer.valueOf(iIntValue), str);
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "SlidesPlayerNotifyHelper_<init>_mPlayStateHandler");
        this.LJII = (HandlerC1661900tEv) transmitHandler;
    }

    public final void LIZ(int i, String str) {
        int iIntValue;
        long j;
        Integer num;
        Integer num2;
        int iIntValue2 = -1;
        if (str != null && (num2 = (Integer) ((LinkedHashMap) this.LJI).get(str)) != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = -1;
        }
        if (iIntValue == i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SlidesPlayerNotifyHelper lastPlayState(videoId):");
            if (str != null && (num = (Integer) ((LinkedHashMap) this.LJI).get(str)) != null) {
                iIntValue2 = num.intValue();
            }
            sb.append(iIntValue2);
            sb.append(" state: ");
            sb.append(i);
            sb.append(" return ");
            ALog.i("slides_clip", StringBuilderCache.release(sb));
            return;
        }
        QmiHandler.removeMessages2(this.LJII, 1);
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.obj = str;
        messageObtain.arg1 = i;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SlidesPlayerNotifyHelper notifyPlayState(");
        sb2.append(str);
        sb2.append(", ");
        sb2.append(i);
        sb2.append(')');
        ALog.i("slides_clip", StringBuilderCache.release(sb2));
        if (str != null) {
            this.LJI.put(str, Integer.valueOf(i));
        }
        HandlerC1661900tEv handlerC1661900tEv = this.LJII;
        if (i != 2) {
            j = 0;
        } else {
            j = 500;
        }
        handlerC1661900tEv.sendMessageDelayed(messageObtain, j);
    }
}
