package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mZu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1405830mZu {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> List<T> LIZ(InterfaceC1406000maB<T> interfaceC1406000maB, List<? extends T> curNodeData, List<? extends T> datas) {
        Intrinsics.checkNotNullParameter(curNodeData, "curNodeData");
        Intrinsics.checkNotNullParameter(datas, "datas");
        if (interfaceC1406000maB != 0) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : datas) {
                if (interfaceC1406000maB.LIZIZ(obj) && !interfaceC1406000maB.LIZ(obj, curNodeData)) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return datas;
    }
}
