package X;

import com.bytedance.nita.view.NitaFullInflaterFactory;
import com.bytedance.nita.view.NitaViewFactory;
import com.ss.android.ugc.aweme.inflate.NitaFullInflaterOpt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BGI, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BGI {
    public static final /* synthetic */ int LIZ = 0;

    public static NitaViewFactory LIZ(NitaViewFactory defaultFactory) {
        Intrinsics.checkNotNullParameter(defaultFactory, "defaultFactory");
        if (((Number) NitaFullInflaterOpt.LIZIZ.getValue()).intValue() == 2) {
            if (NitaFullInflaterOpt.LIZ) {
                return NitaFullInflaterFactory.INSTANCE;
            }
            return defaultFactory;
        }
        if (!NitaFullInflaterOpt.LIZ()) {
            return defaultFactory;
        }
        return NitaFullInflaterFactory.INSTANCE;
    }
}
