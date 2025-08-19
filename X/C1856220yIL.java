package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yIL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1856220yIL {
    public static HandlerC1757670vjO LIZ;
    public static List<String> LIZIZ;

    @JvmStatic
    public static final void LIZ() {
        Integer numValueOf;
        List<String> list = LIZIZ;
        if (list != null && (numValueOf = Integer.valueOf(((CopyOnWriteArrayList) list).size())) != null && numValueOf.intValue() > 0) {
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            List<String> conversationIdList = LIZIZ;
            Intrinsics.checkNotNull(conversationIdList);
            c20433414qfLIZ.getClass();
            Intrinsics.checkNotNullParameter(conversationIdList, "conversationIdList");
            C20433614qh.LJ().d0(conversationIdList);
            List<String> list2 = LIZIZ;
            Intrinsics.checkNotNull(list2);
            ((CopyOnWriteArrayList) list2).clear();
            HandlerC1757670vjO handlerC1757670vjO = LIZ;
            if (handlerC1757670vjO != null) {
                QmiHandler.removeMessages2(handlerC1757670vjO, 220);
            }
        }
    }
}
