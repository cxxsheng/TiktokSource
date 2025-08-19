package X;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ea4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1098410ea4<T> {
    public final List<InterfaceC1098420ea5> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC1098410ea4(List<? extends InterfaceC1098420ea5> iOfflineController) {
        Intrinsics.checkNotNullParameter(iOfflineController, "iOfflineController");
        this.LIZ = iOfflineController;
    }

    public final File LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.LIZ);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            File fileLIZ = ((InterfaceC1098420ea5) it.next()).LIZ(key);
            if (fileLIZ != null && fileLIZ.exists()) {
                return fileLIZ;
            }
        }
        return null;
    }
}
