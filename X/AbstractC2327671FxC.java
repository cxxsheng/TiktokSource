package X;

import java.util.Map;

/* renamed from: X.1FxC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public abstract class AbstractC2327671FxC implements InterfaceC2327701FxF {
    public final String LIZ;
    public final int LIZIZ;
    public final Map<String, String> LIZJ;
    public int LIZLLL = -1;
    public String LJ = "";

    @Override // X.InterfaceC2327701FxF
    public final String LIZIZ() {
        return this.LJ;
    }

    @Override // X.InterfaceC2327701FxF
    public Map<String, String> LIZLLL() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC2327701FxF
    public final int end() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC2327701FxF
    public final String name() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2327701FxF
    public final int start() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2327701FxF
    public final boolean isClosed() {
        if (this.LIZLLL > -1) {
            return true;
        }
        return false;
    }

    public AbstractC2327671FxC(String str, int i, Map<String, String> map) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = map;
    }
}
