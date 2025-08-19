package X;

import com.bytedance.android.ec.hybrid.card.event.ECEvent;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.hybrid.card.event.ECJs2NativeEvent;
import com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N7m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C592990N7m {
    public Function1<? super Map<String, ? extends Object>, Unit> LIZLLL;
    public final String LIZ = "ec.mallRequestResourceControl";
    public final String LIZIZ = "ec.mallNotifyResourceResult";
    public String LIZJ = "";
    public final C593040N7r LJ = new ECJsEventSubscriber() { // from class: X.0N7r
        @Override // com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber
        public void onReceiveJsEvent(ECJs2NativeEvent jsEvent) {
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            Function1<? super Map<String, ? extends Object>, Unit> function1 = this.LIZ.LIZLLL;
            if (function1 != null) {
                function1.invoke(jsEvent.getParams());
            }
            this.LIZ.LIZLLL = null;
        }
    };

    public static void LIZ(C592990N7m c592990N7m, Map map, Function1 function1) {
        if (function1 != null) {
            Function1<? super Map<String, ? extends Object>, Unit> function12 = c592990N7m.LIZLLL;
            if (function12 != null) {
                function12.invoke(null);
                c592990N7m.LIZLLL = null;
            }
            c592990N7m.LIZLLL = function1;
        } else {
            c592990N7m.getClass();
        }
        ECEventCenter.enqueueEvent(new ECEvent(System.currentTimeMillis(), c592990N7m.LIZ, c592990N7m.LIZJ, map, false, true));
    }
}
