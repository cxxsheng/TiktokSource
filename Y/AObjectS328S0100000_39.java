package Y;

import X.C12TX;
import X.C19560511Ya;
import com.bytedance.scx.engine.sc.ipc.impl.SCXRenderProcessIpcProviderImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS164S1100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class AObjectS328S0100000_39 implements Function1 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public AObjectS328S0100000_39(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$0(AObjectS328S0100000_39 aObjectS328S0100000_39, Object obj) throws JSONException {
        Integer num = (Integer) obj;
        if (num.intValue() == 4) {
            ((C19560511Ya) aObjectS328S0100000_39.l0).LJIIZILJ(false, true);
            return null;
        }
        if (num.intValue() != 5) {
            return null;
        }
        ((C19560511Ya) aObjectS328S0100000_39.l0).LJIJ(false);
        return null;
    }

    public static final Object invoke$1(AObjectS328S0100000_39 aObjectS328S0100000_39, Object obj) {
        final String msg = (String) obj;
        Intrinsics.checkNotNullParameter(msg, "msg");
        int i = C12TX.E;
        C12TX c12tx = ((SCXRenderProcessIpcProviderImpl) aObjectS328S0100000_39.l0).LJIIJ;
        if (c12tx != null && c12tx.LJI()) {
            SCXRenderProcessIpcProviderImpl sCXRenderProcessIpcProviderImpl = (SCXRenderProcessIpcProviderImpl) aObjectS328S0100000_39.l0;
            final C12TX c12tx2 = sCXRenderProcessIpcProviderImpl.LJIIJ;
            if (c12tx2 != null) {
                final ALambdaS164S1100000_39 aLambdaS164S1100000_39 = new ALambdaS164S1100000_39(sCXRenderProcessIpcProviderImpl, msg, 23);
                c12tx2.LJII();
                TransmitHandler transmitHandler = c12tx2.D;
                if (transmitHandler != null) {
                    transmitHandler.post(new Runnable() { // from class: X.0IUR
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ int c = 1;

                        @Override // java.lang.Runnable
                        public final void run() throws IOException {
                            boolean zLJIIIIZZ = c12tx2.LJIIIIZZ(this.c, msg);
                            Function1<Boolean, Unit> function1 = aLambdaS164S1100000_39;
                            if (function1 != null) {
                                function1.invoke(Boolean.valueOf(zLJIIIIZZ));
                            }
                        }
                    });
                }
            }
        } else {
            ((SCXRenderProcessIpcProviderImpl) aObjectS328S0100000_39.l0).LJIIL.LIZIZ(new JSONObject(msg));
        }
        return Unit.INSTANCE;
    }
}
