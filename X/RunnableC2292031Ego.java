package X;

import Y.ARunnableS180S0200000_49;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.utils.LynxUIMethodsExecutor;
import com.lynx.tasm.utils.UIThreadUtils;
import com.relax.relaxui.UIProxy;
import com.relax.relaxui.value.JavaOnlyArray;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1Ego, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class RunnableC2292031Ego implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ long a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;
    public final /* synthetic */ ReadableMap d;
    public final /* synthetic */ UIProxy e;

    @Override // java.lang.Runnable
    public final void run() {
        LynxBaseUI node = this.e.LIZJ.getNode(this.b);
        if (node != null) {
            LynxUIMethodsExecutor.invokeMethod(node, this.c, this.d, new Callback() { // from class: X.1Egs
                @Override // com.lynx.react.bridge.Callback
                public final void invoke(Object[] objArr) {
                    RunnableC2292031Ego runnableC2292031Ego = this.LIZ;
                    runnableC2292031Ego.getClass();
                    UIThreadUtils.runOnUiThreadImmediately(new ARunnableS180S0200000_49(runnableC2292031Ego, objArr, 1));
                }
            });
        } else {
            LIZ(6, String.format("Worklet: node %d does not have a LynxUI", Integer.valueOf(this.b)));
        }
    }

    public final void LIZ(Object... objArr) {
        UIProxy uIProxy = this.e;
        if (uIProxy.LIZ == 0) {
            return;
        }
        if (uIProxy.LIZJ.getContext() == null) {
            UIProxy uIProxy2 = this.e;
            uIProxy2.nativeInvokeUIMethodCallback(uIProxy2.LIZ, this.a, -1, JavaOnlyArray.of(objArr));
            return;
        }
        if (objArr.length == 0) {
            UIProxy uIProxy3 = this.e;
            uIProxy3.nativeInvokeUIMethodCallback(uIProxy3.LIZ, this.a, 0, new JavaOnlyArray());
            return;
        }
        Object obj = objArr[0];
        if (obj instanceof Number) {
            int iIntValue = ((Number) obj).intValue();
            Object[] objArr2 = new Object[objArr.length - 1];
            if (objArr.length > 1) {
                System.arraycopy(objArr, 1, objArr2, 0, objArr.length - 1);
            }
            JavaOnlyArray javaOnlyArrayOf = JavaOnlyArray.of(objArr2);
            this.e.LIZJ.getNode(this.b).getTagName();
            UIProxy uIProxy4 = this.e;
            uIProxy4.nativeInvokeUIMethodCallback(uIProxy4.LIZ, this.a, iIntValue, javaOnlyArrayOf);
            return;
        }
        UIProxy uIProxy5 = this.e;
        uIProxy5.nativeInvokeUIMethodCallback(uIProxy5.LIZ, this.a, 0, JavaOnlyArray.of(objArr));
    }

    public RunnableC2292031Ego(UIProxy uIProxy, long j, int i, String str, ReadableMap readableMap) {
        this.e = uIProxy;
        this.a = j;
        this.b = i;
        this.c = str;
        this.d = readableMap;
    }
}
