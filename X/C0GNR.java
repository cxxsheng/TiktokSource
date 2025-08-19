package X;

import com.ss.android.ugc.aweme.aicreation.monitor.AIGCPerfMonitorExtraData;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GNR, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GNR {
    public static final <T> void LIZ(C0GNX c0gnx, T t2, Class<T> cls) {
        Intrinsics.checkNotNullParameter(c0gnx, "<this>");
        Intrinsics.checkNotNullParameter(cls, "cls");
        final WeakReference weakReference = new WeakReference(t2);
        if (!AIGCPerfMonitorExtraData.LIZ().containsKey(c0gnx.LIZJ())) {
            AIGCPerfMonitorExtraData.LIZ().put(c0gnx.LIZJ(), new HashMap());
        }
        HashMap map = (HashMap) AIGCPerfMonitorExtraData.LIZ().get(c0gnx.LIZJ());
        if (map != null) {
            map.put(new C0GNJ(cls), new C0GNN() { // from class: X.0GNO
                @Override // X.C0GNN
                public final Object get() {
                    return weakReference.get();
                }
            });
        }
    }
}
