package X;

import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.103s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192269103s<Response> {
    public PublishSubject<Response> LIZ = null;
    public final List<Disposable> LIZIZ = new ArrayList();

    public final void LIZ() {
        Iterator<Disposable> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().dispose();
        }
        ((ArrayList) this.LIZIZ).clear();
        PublishSubject<Response> publishSubject = this.LIZ;
        Intrinsics.checkNotNull(publishSubject);
        publishSubject.onComplete();
        this.LIZ = null;
    }

    public C192269103s(int i) {
    }
}
