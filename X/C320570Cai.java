package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cai, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320570Cai {
    public static final List<C320660Car> LIZ(List<C321160Cbf> headNodeGroupList) {
        Intrinsics.checkNotNullParameter(headNodeGroupList, "headNodeGroupList");
        ArrayList arrayList = new ArrayList();
        Iterator<C321160Cbf> it = headNodeGroupList.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().LIZJ);
        }
        return arrayList;
    }
}
