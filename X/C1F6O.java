package X;

import android.content.Context;
import android.os.Message;
import com.bytedance.nita.api.INitaView;
import com.bytedance.nita.schduler.AbsSchduler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS575S0200000_50;

/* renamed from: X.1F6O, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F6O extends AbsSchduler {
    public final ConcurrentHashMap<String, Integer> d = new ConcurrentHashMap<>();

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            StackCarrier.restore();
            return true;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    @Override // com.bytedance.nita.schduler.AbsSchduler, X.C1F6S
    public final void LIZJ(String str) {
        this.d.put(str, 1);
    }

    @Override // com.bytedance.nita.schduler.AbsSchduler
    public final void LJFF(INitaView iNitaView) {
        this.d.remove(iNitaView.viewTag());
    }

    @Override // com.bytedance.nita.schduler.AbsSchduler, X.C1F6S
    public final void LIZLLL(String str) {
        Integer num = this.d.get(str);
        if (num != null && num.intValue() == 1) {
            this.d.put(str, 2);
        }
    }

    @Override // X.C1F6S
    public final void LIZ(final int i, final Context context, final INitaView iNitaView) {
        if ((C2305571F6i.LIZ() & 1) != 0) {
            LJ(iNitaView, i, context, new ALambdaS575S0200000_50(this, iNitaView, 23)).invoke();
        } else {
            C1F6P.LJ.LIZIZ().postDelayed(new Runnable() { // from class: X.1F6N
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJ(iNitaView, i, context, AFLambdaS348S0000000_50.get$arr$(280)).invoke();
                }
            }, 5L);
        }
    }
}
