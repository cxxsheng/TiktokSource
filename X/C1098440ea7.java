package X;

import java.io.File;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ea7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1098440ea7 extends AbstractC1098410ea4<File> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1098440ea7(List<? extends InterfaceC1098420ea5> iOfflineController) {
        super(iOfflineController);
        Intrinsics.checkNotNullParameter(iOfflineController, "iOfflineController");
    }

    public final Object LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LIZ(key);
    }
}
