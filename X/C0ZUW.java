package X;

import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZUW, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZUW implements C0ZV4 {
    public static final C0ZUW LIZ = new C0ZUW();
    public static final ConcurrentHashMap<Long, InterfaceC904640ZUd> LIZIZ = new ConcurrentHashMap<>();

    @Override // X.C0ZV4
    public final void log(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1EWD.LIZJ(4, "prePullStreamForPreview", msg);
    }

    @Override // X.C0ZV4
    public final boolean LIZ(ILivePlayerClient iLivePlayerClient) {
        Collection<InterfaceC904640ZUd> collectionValues = LIZIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ILivePlayerClient iLivePlayerClientLIZIZ = ((InterfaceC904640ZUd) it.next()).LIZIZ();
            if (Intrinsics.areEqual(iLivePlayerClientLIZIZ, iLivePlayerClient) && Intrinsics.areEqual(iLivePlayerClientLIZIZ.getEventHub().getStartPullStream().getValue(), Boolean.TRUE)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.C0ZV4
    public final boolean LIZIZ(ILivePlayerClient iLivePlayerClient) {
        Collection<InterfaceC904640ZUd> collectionValues = LIZIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ILivePlayerClient iLivePlayerClientLIZIZ = ((InterfaceC904640ZUd) it.next()).LIZIZ();
            if (Intrinsics.areEqual(iLivePlayerClientLIZIZ, iLivePlayerClient) && iLivePlayerClientLIZIZ.isPlaying()) {
                return true;
            }
        }
        return false;
    }
}
