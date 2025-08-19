package X;

import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0p3V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1501060p3V {
    public final String LIZ;
    public final CopyOnWriteArrayList<InterfaceC1501050p3U> LIZIZ;
    public Disposable LIZJ;
    public C1G2P LIZLLL;
    public Long LJ;
    public final ArrayList<String> LJFF;

    public final void LIZ() {
        Disposable disposable = this.LIZJ;
        if (disposable != null && disposable.isDisposed()) {
            IMLog2.LJIIJ(IMModuleTag.PETAI, "SSETask onComplete job is disposed", null);
            return;
        }
        Iterator<InterfaceC1501050p3U> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onComplete(this.LIZ);
        }
    }

    public C1501060p3V(String uniqueId, String requestId, CopyOnWriteArrayList<InterfaceC1501050p3U> callbacks) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        this.LIZ = requestId;
        this.LIZIZ = callbacks;
        this.LJFF = new ArrayList<>();
    }
}
