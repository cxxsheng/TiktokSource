package X;

import Y.AContinuationS671S0100000_23;
import bolts.Task;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.basic.experiment.NearbyCardImgLoadOptExperiment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cEo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1008350cEo {
    public static final CopyOnWriteArrayList<C1008400cEt> LIZ = new CopyOnWriteArrayList<>();
    public static int LIZIZ;
    public static volatile boolean LIZJ;

    public static void LIZIZ(long j) {
        if (!((Boolean) NearbyCardImgLoadOptExperiment.LIZ.getValue()).booleanValue()) {
            return;
        }
        int i = LIZIZ;
        CopyOnWriteArrayList<C1008400cEt> copyOnWriteArrayList = LIZ;
        if (i >= copyOnWriteArrayList.size()) {
            LIZJ = false;
            return;
        }
        C1008400cEt c1008400cEt = copyOnWriteArrayList.get(LIZIZ);
        Task<Void> taskDelay = Task.delay(j);
        Intrinsics.checkNotNullExpressionValue(taskDelay, "delay(...)");
        Intrinsics.checkNotNullExpressionValue(taskDelay.continueWith(new AContinuationS671S0100000_23(c1008400cEt, 2), Task.BACKGROUND_EXECUTOR), "continueWith(...)");
    }

    public static List LIZ(int i, List list) {
        if (list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (list.size() < 3) {
            arrayList.add(new C1008400cEt((UrlModel) list.get(0)));
        } else if (list.size() <= i) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new C1008400cEt((UrlModel) it.next()));
            }
        } else {
            Iterator it2 = list.subList(0, i).iterator();
            while (it2.hasNext()) {
                arrayList.add(new C1008400cEt((UrlModel) it2.next()));
            }
        }
        return arrayList;
    }
}
