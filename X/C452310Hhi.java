package X;

import com.bytedance.android.push.permission.boot.service.impl.GoogleCustomSysDialogServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hhi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C452310Hhi {
    public static final /* synthetic */ int LIZ = 0;

    public static InterfaceC452280Hhf LIZ() {
        InterfaceC452280Hhf interfaceC452280HhfLJFF = GoogleCustomSysDialogServiceImpl.LJFF();
        Intrinsics.checkExpressionValueIsNotNull(interfaceC452280HhfLJFF, "GoogleCustomSysDialogServiceImpl.getInstance()");
        return interfaceC452280HhfLJFF;
    }

    public static C452300Hhh LIZIZ() {
        if (C452300Hhh.LJII == null) {
            synchronized (C452300Hhh.class) {
                if (C452300Hhh.LJII == null) {
                    C452300Hhh.LJII = new C452300Hhh();
                }
            }
        }
        C452300Hhh c452300Hhh = C452300Hhh.LJII;
        Intrinsics.checkExpressionValueIsNotNull(c452300Hhh, "HwHwCustomSysDialogServiceImpl.getInstance()");
        return c452300Hhh;
    }
}
