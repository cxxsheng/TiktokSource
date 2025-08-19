package X;

import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.ALambdaS8S1101100_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0oSb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1478180oSb extends AbstractC1478190oSc {
    public static final /* synthetic */ int LJIIJ = 0;
    public volatile boolean LIZLLL;
    public long LJ;
    public long LJFF;
    public final long[] LJI;
    public int LJII;
    public long LJIIIIZZ;
    public final HandlerC1478170oSa LJIIIZ;

    public final C1478210oSe LJI() {
        return this.LIZIZ.LIZ();
    }

    @Override // X.AbstractC1478190oSc
    public final void LJ() {
        if (!LJI().LIZIZ() || this.LIZLLL) {
            return;
        }
        this.LIZLLL = true;
        this.LJ = System.currentTimeMillis();
        this.LJII = 0;
        sendEmptyMessageDelayed(1, LJI().LIZ());
    }

    @Override // X.AbstractC1478190oSc
    public final void LJFF() {
        if (!this.LIZLLL) {
            return;
        }
        this.LIZLLL = false;
        if (this.LJFF == 0 && System.currentTimeMillis() - this.LJ > LJI().LIZ()) {
            LIZIZ("onStop, not receive frame");
            LJII(this, "ttlive_xplay_anchor_screen_detect_no_frame", 0, "onStop", 2);
        }
        QmiHandler.removeCallbacksAndMessages2(this.LJIIIZ, null);
        int length = this.LJI.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            this.LJI[i2] = 0;
            i++;
            i2++;
        }
        this.LJFF = 0L;
        this.LJIIIIZZ = 0L;
        this.LJ = 0L;
        this.LJII = 0;
    }

    public C1478180oSb(C1478200oSd c1478200oSd) {
        super(c1478200oSd);
        this.LJI = new long[LJI().LIZLLL()];
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) { // from class: X.0oSa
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
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (msg.what == 1) {
                    C1478180oSb c1478180oSb = this.r;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("no frame receive, during ");
                    sb.append(this.r.LJI().LIZ());
                    c1478180oSb.LIZIZ(StringBuilderCache.release(sb));
                    C1478180oSb.LJII(this.r, "ttlive_xplay_anchor_screen_detect_no_frame", 0, "during", 2);
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "XplayAnchorScreenDetector_<init>");
        this.LJIIIZ = (HandlerC1478170oSa) transmitHandler;
    }

    public static void LJII(C1478180oSb c1478180oSb, String str, int i, String str2, int i2) {
        String str3 = str2;
        int i3 = i;
        if ((i2 & 2) != 0) {
            i3 = -1;
        }
        if ((i2 & 4) != 0) {
            str3 = "";
        }
        c1478180oSb.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = c1478180oSb.LJIIIIZZ;
        if (j != 0 && (jCurrentTimeMillis - j) / 1000 < c1478180oSb.LJI().LJ()) {
            return;
        }
        c1478180oSb.LJIIIIZZ = jCurrentTimeMillis;
        c1478180oSb.LIZJ(str, AbstractC1478190oSc.LIZ(c1478180oSb, new ALambdaS8S1101100_30(i3, str3, jCurrentTimeMillis, c1478180oSb, 2)), new JSONObject(), new JSONObject());
    }
}
