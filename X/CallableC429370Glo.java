package X;

import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Glo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class CallableC429370Glo<V> implements Callable {
    public static final CallableC429370Glo<V> a = new CallableC429370Glo<>();

    @Override // java.util.concurrent.Callable
    public final Object call() {
        C429380Glp.LIZ.getClass();
        String sMixImageResizedDir = C1FEY.LJIJI;
        Intrinsics.checkNotNullExpressionValue(sMixImageResizedDir, "sMixImageResizedDir");
        if (FileUtils.LIZJ(sMixImageResizedDir)) {
            C429380Glp.LIZ(new File(sMixImageResizedDir));
            return null;
        }
        return null;
    }
}
