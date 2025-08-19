package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0jMu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1282450jMu implements InterfaceC1282470jMw {
    public final C1282520jN1 LIZ;

    @Override // X.InterfaceC1282470jMw
    public void LIZJ() {
        if (C1284350jPy.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stop detect when state is : ");
            sb.append(provideType());
            C1284320jPv.LIZLLL("APM-CPU", StringBuilderCache.release(sb));
        }
    }

    public AbstractC1282450jMu(C1282520jN1 c1282520jN1) {
        this.LIZ = c1282520jN1;
    }

    @Override // X.InterfaceC1282470jMw
    public void LIZ(boolean z) {
        if (C1284350jPy.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onLifeCycleChange when state is : ");
            sb.append(provideType());
            C1284320jPv.LIZLLL("APM-CPU", StringBuilderCache.release(sb));
        }
    }

    public final void LIZLLL(String str) {
        if (C1284350jPy.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[");
            sb.append(provideType());
            sb.append("]: ");
            sb.append(str);
            C1284320jPv.LIZLLL("APM-CPU", StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1282470jMw
    public void LIZIZ(C1282330jMi c1282330jMi, boolean z) {
        if (C1284350jPy.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enter : ");
            sb.append(provideType());
            C1284320jPv.LIZLLL("APM-CPU", StringBuilderCache.release(sb));
        }
    }
}
