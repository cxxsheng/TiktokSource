package X;

import com.bytedance.ecg_engine.api.trace.SpanKind;
import com.bytedance.ecg_engine.sdk.trace.RandomIdGenerator;
import com.bytedance.ecg_engine.sdk.trace.samplers.AlwaysOffSampler;
import com.bytedance.ecg_engine.sdk.trace.samplers.AlwaysOnSampler;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1G5W, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G5W {
    public static final C2330811G5k LJII;
    public final List<InterfaceC2330851G5o> LIZ = new ArrayList();
    public final C1G6E LIZIZ = C1G6E.LIZ;
    public final C1G6C LIZJ = RandomIdGenerator.INSTANCE;
    public C1G5N LIZLLL = C1G5N.LIZ;
    public final C1G64 LJ = new InterfaceC2212781BcH() { // from class: X.1G64
        @Override // X.InterfaceC2212781BcH
        public final Object get() {
            return C1G63.LIZ;
        }
    };
    public final C2330811G5k LJFF = LJII;
    public final C11JE<C1G69> LJI;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1G5k] */
    static {
        final InterfaceC2330831G5m interfaceC2330831G5mLIZ = C1G60.LIZ();
        LJII = new InterfaceC2330831G5m(interfaceC2330831G5mLIZ) { // from class: X.1G5k
            public final InterfaceC2330831G5m a;
            public final InterfaceC2330831G5m b;
            public final InterfaceC2330831G5m c;
            public final InterfaceC2330831G5m d;
            public final InterfaceC2330831G5m e;

            public final String toString() {
                return getDescription();
            }

            @Override // X.InterfaceC2330831G5m
            public final String getDescription() {
                return String.format("ParentBased{root:%s,remoteParentSampled:%s,remoteParentNotSampled:%s,localParentSampled:%s,localParentNotSampled:%s}", this.a.getDescription(), this.b.getDescription(), this.c.getDescription(), this.d.getDescription(), this.e.getDescription());
            }

            public final int hashCode() {
                return (((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode();
            }

            {
                this.a = interfaceC2330831G5mLIZ;
                AlwaysOnSampler alwaysOnSampler = AlwaysOnSampler.INSTANCE;
                this.b = alwaysOnSampler;
                AlwaysOffSampler alwaysOffSampler = AlwaysOffSampler.INSTANCE;
                this.c = alwaysOffSampler;
                this.d = alwaysOnSampler;
                this.e = alwaysOffSampler;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C2330811G5k)) {
                    return false;
                }
                C2330811G5k c2330811G5k = (C2330811G5k) obj;
                if (this.a.equals(c2330811G5k.a) && this.b.equals(c2330811G5k.b) && this.c.equals(c2330811G5k.c) && this.d.equals(c2330811G5k.d) && this.e.equals(c2330811G5k.e)) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC2330831G5m
            public final C1G6L shouldSample(C1G62 c1g62, String str, String str2, SpanKind spanKind, C1G5G c1g5g, List<Object> list) {
                C2330841G5n c2330841G5n = (C2330841G5n) C2330891G5s.LIZ(c1g62).LIZ();
                if (!c2330841G5n.LJFF) {
                    return this.a.shouldSample(c1g62, str, str2, spanKind, c1g5g, list);
                }
                if (c2330841G5n.LJI) {
                    if ((((C2214571BfA) c2330841G5n.LIZLLL).LIZIZ & 1) != 0) {
                        return this.b.shouldSample(c1g62, str, str2, spanKind, c1g5g, list);
                    }
                    return this.c.shouldSample(c1g62, str, str2, spanKind, c1g5g, list);
                }
                if ((((C2214571BfA) c2330841G5n.LIZLLL).LIZIZ & 1) != 0) {
                    return this.d.shouldSample(c1g62, str, str2, spanKind, c1g5g, list);
                }
                return this.e.shouldSample(c1g62, str, str2, spanKind, c1g5g, list);
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1G64] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.11JF] */
    public C1G5W() {
        C1G6A c1g6a = C1G69.LIZ;
        this.LJI = new C11JE<>(new C11JK() { // from class: X.11JF
            @Override // X.C11JY
            public final Object apply(C1G5P c1g5p) {
                return null;
            }
        });
    }
}
