package com.bytedance.android.annie.card;

import X.InterfaceC1426770n7g;
import com.bytedance.android.annie.Annie;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS443S0000000_30;

/* loaded from: classes25.dex */
public final class ExternalAddJsEventHelper {
    public static final List<Disposable> LIZ = new ArrayList();
    public static final Object LIZIZ = new Object();
    public static int LIZJ;

    public static void LIZ() {
        if (LIZJ > 0) {
            synchronized (LIZIZ) {
                int i = LIZJ;
                if (i > 0) {
                    int i2 = i - 1;
                    LIZJ = i2;
                    if (i2 == 0) {
                        Iterator it = ((ArrayList) LIZ).iterator();
                        while (it.hasNext()) {
                            Disposable disposable = (Disposable) it.next();
                            if (!disposable.isDisposed()) {
                                disposable.dispose();
                            }
                        }
                        ((ArrayList) LIZ).clear();
                    }
                }
            }
        }
    }

    public static void LIZIZ() {
        List<Disposable> listLJLJJI;
        synchronized (LIZIZ) {
            if (LIZJ == 0 && (listLJLJJI = ((InterfaceC1426770n7g) Annie.LJIIIZ(InterfaceC1426770n7g.class, "host")).LJLJJI(AFLambdaS443S0000000_30.get$arr$(0))) != null) {
                for (Disposable disposable : listLJLJJI) {
                    if (!disposable.isDisposed()) {
                        ((ArrayList) LIZ).add(disposable);
                    }
                }
                List<Disposable> list = listLJLJJI;
            }
            LIZJ++;
        }
    }
}
