package X;

import io.reactivex.subjects.PublishSubject;

/* renamed from: X.0OMp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C622400OMp {
    public static volatile C622400OMp LIZIZ;
    public final AbstractC1633080sUR<Object> LIZ = PublishSubject.create().toSerialized();

    public static C622400OMp LIZ() {
        if (LIZIZ == null) {
            synchronized (C622400OMp.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C622400OMp();
                }
            }
        }
        return LIZIZ;
    }
}
