package Y;

import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import io.reactivex.functions.Action;
import kotlin.jvm.internal.Ref;

/* loaded from: classes7.dex */
public class AActionS113S1100000_14 implements Action {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public static final void run$0(AActionS113S1100000_14 aActionS113S1100000_14) {
        JsEventSubscriber jsEventSubscriber = (JsEventSubscriber) ((Ref.ObjectRef) aActionS113S1100000_14.l1).element;
        if (jsEventSubscriber != null) {
            EventCenter.unregisterJsEventSubscriber(aActionS113S1100000_14.s0, jsEventSubscriber);
        }
    }

    public static final void run$1(AActionS113S1100000_14 aActionS113S1100000_14) {
        JsEventSubscriber jsEventSubscriber = (JsEventSubscriber) ((Ref.ObjectRef) aActionS113S1100000_14.l1).element;
        if (jsEventSubscriber != null) {
            EventCenter.unregisterJsEventSubscriber(aActionS113S1100000_14.s0, jsEventSubscriber);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AActionS113S1100000_14(Ref.ObjectRef objectRef, Ref.ObjectRef<JsEventSubscriber> objectRef2, String str) {
        this.$t = str;
        this.l1 = objectRef;
        this.s0 = objectRef2;
    }
}
