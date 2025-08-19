package X;

import O.O;
import com.ss.ugc.effectplatform.model.algorithm.ExtendedUrlModel;
import com.ss.ugc.effectplatform.model.algorithm.ModelInfo;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fca, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2314891Fca {
    public C2315331FdI<String, C2315541Fdd> LIZ = new C2315331FdI<>();
    public final C2316701FfV<String, ModelInfo> LIZIZ = new C2316701FfV<>(false);

    public final C2316701FfV LIZIZ() {
        if (this.LIZIZ.isEmpty()) {
            Iterator it = ((ArrayList) this.LIZ.LIZIZ()).iterator();
            while (it.hasNext()) {
                C2315541Fdd c2315541Fdd = (C2315541Fdd) it.next();
                this.LIZIZ.put(c2315541Fdd.LIZ.getName(), c2315541Fdd.LIZ);
            }
        }
        return this.LIZIZ;
    }

    public final ExtendedUrlModel LIZ(String modelName) {
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        Iterator it = ((ArrayList) this.LIZ.LIZIZ()).iterator();
        while (it.hasNext()) {
            C2315541Fdd c2315541Fdd = (C2315541Fdd) it.next();
            if (Intrinsics.areEqual(c2315541Fdd.LIZ.getName(), modelName)) {
                return c2315541Fdd.LIZ.getFile_url();
            }
        }
        throw new IllegalArgumentException(O.C("modelName ", modelName, " doesn't exist"));
    }
}
