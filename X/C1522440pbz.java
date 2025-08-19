package X;

import com.lynx.tasm.LynxView;
import com.lynx.tasm.service.security.ILynxSecurityService;
import java.util.HashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pbz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1522440pbz extends AbstractC1522570pcC<LynxView> {
    public String LJI;
    public Long LJII;
    public Long LJIIIIZZ;
    public final HashMap<String, C965930b8O> LJIIIZ = new HashMap<>();
    public C1523680pdz LJIIJ;

    public final C1523680pdz LJIIJ(ILynxSecurityService.LynxTasmType tasmType) {
        Intrinsics.checkNotNullParameter(tasmType, "tasmType");
        int i = C1524460pfF.LIZIZ[tasmType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return null;
            }
            throw new NoWhenBranchMatchedException();
        }
        return this.LJIIJ;
    }
}
