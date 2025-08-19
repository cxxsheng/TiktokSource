package X;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Es2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C382270Es2 {
    public final List<C382250Es0> LIZ;
    public final String LIZIZ;
    public final C113X LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(String str, Function1<? super C382250Es0, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        for (Object obj : this.LIZ) {
            if (Intrinsics.areEqual(((C382250Es0) obj).LIZ, str)) {
                if (obj != 0) {
                    block.invoke(obj);
                    return;
                }
                return;
            }
        }
    }

    public C382270Es2(List<C382250Es0> userChangeList, String reason, C113X sceneInfo) {
        Intrinsics.checkNotNullParameter(userChangeList, "userChangeList");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
        this.LIZ = userChangeList;
        this.LIZIZ = reason;
        this.LIZJ = sceneInfo;
    }
}
