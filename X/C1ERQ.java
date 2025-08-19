package X;

import com.facebook.keyframes.util.VectorCommand;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1ERQ, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1ERQ {
    public final List<VectorCommand> LIZ;

    public C1ERQ(List<String> list) {
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(VectorCommand.LIZLLL(list.get(i)));
        }
        this.LIZ = C1ERX.LIZ(arrayList);
    }
}
