package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Gi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20278914Gi implements InterfaceC20278614Gf {
    public int LIZ;
    public int LIZIZ;
    public final Map<Integer, InterfaceC20279714Gq> LIZJ = new LinkedHashMap();

    @Override // X.InterfaceC20278614Gf
    public final Map<Integer, InterfaceC20279714Gq> LIZIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC20278614Gf
    public final int LIZLLL() {
        return this.LIZ;
    }

    @Override // X.InterfaceC20278614Gf
    public final int LJ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC20278614Gf
    public final InterfaceC20279714Gq LIZJ(int i) {
        return (InterfaceC20279714Gq) ((LinkedHashMap) this.LIZJ).get(Integer.valueOf(i));
    }

    @Override // X.InterfaceC20278614Gf
    public final void LIZ(InterfaceC20279714Gq actionInfo) {
        Intrinsics.checkNotNullParameter(actionInfo, "actionInfo");
        this.LIZJ.put(Integer.valueOf(actionInfo.getActionType()), actionInfo);
    }
}
