package X;

import bytedance.jvm.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* renamed from: X.1Hrv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2375361Hrv {
    public static final List<InterfaceC2375501Hs9> LIZ;

    static {
        int i = 0;
        Object[] objArr = {ChronoUnit.SECONDS, ChronoUnit.NANOS};
        ArrayList arrayList = new ArrayList(2);
        do {
            Object obj = objArr[i];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
            i++;
        } while (i < 2);
        LIZ = Collections.unmodifiableList(arrayList);
    }
}
