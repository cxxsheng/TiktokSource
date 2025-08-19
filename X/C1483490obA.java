package X;

import com.lynx.tasm.LynxGroup;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0obA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1483490obA {
    public static final Map<String, LynxGroup> LIZ = new LinkedHashMap();

    public static final LynxGroup LIZ(String str, boolean z, boolean z2, int i, String bizKey) {
        LynxGroup lynxGroupLIZ;
        Intrinsics.checkNotNullParameter(bizKey, "bizKey");
        InterfaceC1483080oaV interfaceC1483080oaV = C1482840oa7.LIZ(bizKey).LIZJ;
        if (interfaceC1483080oaV == null || (lynxGroupLIZ = interfaceC1483080oaV.LIZ(str, z, z2, i)) == null) {
            return LynxGroup.Create(str, null);
        }
        return lynxGroupLIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x012b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.lynx.tasm.LynxViewBuilder r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, boolean r15, boolean r16, int r17) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1483490obA.LIZIZ(com.lynx.tasm.LynxViewBuilder, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, int):void");
    }
}
