package X;

import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0g6P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1156900g6P {
    public final Map<String, AtomicBoolean> LIZ;
    public final AtomicBoolean LIZIZ;
    public final Runnable LIZJ;

    public C1156900g6P(RunnableC1156870g6M runnableC1156870g6M, String... strArr) {
        this.LIZJ = runnableC1156870g6M;
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(TuplesKt.to(str, new AtomicBoolean(false)));
        }
        this.LIZ = MapsKt__MapsKt.toMap(arrayList);
        this.LIZIZ = new AtomicBoolean(false);
    }
}
