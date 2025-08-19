package X;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tn1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C761360Tn1 {
    public final AtomicBoolean LIZ = new AtomicBoolean(false);
    public final List<InterfaceC761370Tn2> LIZIZ = new ArrayList();

    public final void LIZ(InterfaceC761370Tn2 pipeline) {
        Intrinsics.checkNotNullParameter(pipeline, "pipeline");
        if (!((ArrayList) this.LIZIZ).contains(pipeline)) {
            ((ArrayList) this.LIZIZ).add(pipeline);
        }
    }

    public final void LIZJ(String str) {
        if (str == null) {
            return;
        }
        LIZIZ(C2268221DjV.LIZ().LIZ().getFileProvider().getFile(str), true);
    }

    public final void LIZIZ(File file, boolean z) {
        File[] fileArrListFiles;
        if (!this.LIZ.get() && file != null && file.exists()) {
            this.LIZ.set(true);
            Iterator it = ((ArrayList) this.LIZIZ).iterator();
            while (it.hasNext()) {
                ((InterfaceC761370Tn2) it.next()).LIZ(file, true);
            }
            if (!file.isDirectory()) {
                this.LIZ.set(false);
                return;
            }
            LinkedList linkedList = new LinkedList();
            linkedList.add(file);
            while (!linkedList.isEmpty() && this.LIZ.get()) {
                File file2 = (File) linkedList.remove();
                if (file2.exists() && (fileArrListFiles = file2.listFiles()) != null && fileArrListFiles.length != 0) {
                    for (File file3 : fileArrListFiles) {
                        if (file3 != null && file3.exists()) {
                            Iterator it2 = ((ArrayList) this.LIZIZ).iterator();
                            while (it2.hasNext()) {
                                ((InterfaceC761370Tn2) it2.next()).LIZ(file3, false);
                            }
                            if (file3.isDirectory() && z) {
                                linkedList.add(file3);
                            }
                        }
                    }
                }
            }
            this.LIZ.set(false);
        }
    }
}
