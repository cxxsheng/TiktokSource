package X;

import java.io.File;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ea6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1098430ea6 extends AbstractC1098410ea4<Pair<? extends String, ? extends String>> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1098430ea6(List<? extends InterfaceC1098420ea5> iOfflineController) {
        super(iOfflineController);
        Intrinsics.checkNotNullParameter(iOfflineController, "iOfflineController");
    }

    public final Object LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        File fileLIZ = LIZ(key);
        if (fileLIZ != null && fileLIZ.exists()) {
            return new Pair(fileLIZ.getParent(), fileLIZ.getName());
        }
        return null;
    }
}
