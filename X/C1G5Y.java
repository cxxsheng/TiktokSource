package X;

import com.bytedance.ecg_engine.api.trace.SpanKind;
import com.bytedance.ecg_engine.sdk.internal.AttributesMap;
import com.bytedance.ecg_engine.sdk.trace.SdkSpan;
import com.bytedance.ecg_engine.sdk.trace.samplers.SamplingDecision;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.Closeable;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: X.1G5Y, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G5Y implements InterfaceC20306714Ra, Closeable {
    public static final Logger d = Logger.getLogger(C1G5Y.class.getName());
    public final C1G5Z a;
    public final C1G5T<C2330721G5b> b = new C1G5T<>(new C11JY() { // from class: X.1G5X
        @Override // X.C11JY
        public final Object apply(Object obj) {
            C1G5Y c1g5y = this.LIZ;
            C1G5P c1g5p = (C1G5P) obj;
            c1g5y.getClass();
            C1G5Z c1g5z = c1g5y.a;
            C1G69 c1g69Apply = c1g5y.c.apply(c1g5p);
            if (c1g69Apply == null) {
                c1g69Apply = C1G69.LIZ;
            }
            return new InterfaceC20309814Sf(c1g5z, c1g5p, c1g69Apply) { // from class: X.1G5b
                public static final InterfaceC20309814Sf LIZLLL = C14RZ.a.get("noop");
                public final C1G5Z LIZ;
                public final C1G5P LIZIZ;
                public final boolean LIZJ;

                @Override // X.InterfaceC20309814Sf
                public final C1G5A LIZ(final String str) {
                    if (!this.LIZJ) {
                        return LIZLLL.LIZ(str);
                    }
                    if (str == null || str.trim().isEmpty()) {
                        str = "<unspecified span name>";
                    }
                    if (this.LIZ.LJIIIIZZ != null) {
                        return C14RZ.a.get(this.LIZIZ.LIZ()).LIZ(str);
                    }
                    final C1G5P c1g5p2 = this.LIZIZ;
                    final C1G5Z c1g5z2 = this.LIZ;
                    final C1G63 c1g63 = c1g5z2.LJFF.get();
                    return new C1G5A(str, c1g5p2, c1g5z2, c1g63) { // from class: X.1G5g
                        public final String LIZ;
                        public final C1G5P LIZIZ;
                        public final C1G5Z LIZJ;
                        public final C1G63 LIZLLL;
                        public C1G62 LJ;
                        public final SpanKind LJFF = SpanKind.INTERNAL;
                        public AttributesMap LJI;
                        public long LJII;

                        @Override // X.C1G5A
                        public final C1G5A LIZJ() {
                            this.LJ = C1A45.LIZIZ.root();
                            return this;
                        }

                        @Override // X.C1G5A
                        public final C1G5C LIZIZ() {
                            String strGenerateTraceId;
                            C2214571BfA c2214571BfA;
                            C2330841G5n c2330841G5n;
                            C2330921G5v c2330921G5v;
                            C1A44 c1a44;
                            C1G62 c1g62Current = this.LJ;
                            if (c1g62Current == null && (c1g62Current = (c1a44 = C1A45.LIZIZ).current()) == null) {
                                c1g62Current = c1a44.root();
                            }
                            C1G5C c1g5cLIZ = C2330891G5s.LIZ(c1g62Current);
                            C1G5D c1g5dLIZ = c1g5cLIZ.LIZ();
                            C1G6C c1g6c = this.LIZJ.LIZJ;
                            String strGenerateSpanId = c1g6c.generateSpanId();
                            C2330841G5n c2330841G5n2 = (C2330841G5n) c1g5dLIZ;
                            if (!c2330841G5n2.LJFF) {
                                strGenerateTraceId = c1g6c.generateTraceId();
                            } else {
                                strGenerateTraceId = c2330841G5n2.LIZIZ;
                            }
                            List<Object> listEmptyList = Collections.emptyList();
                            C1G5G c1g5g = this.LJI;
                            if (c1g5g == null) {
                                c1g5g = C1G5J.d;
                            }
                            SamplingDecision samplingDecision = ((C1G61) this.LIZJ.LJI.shouldSample(c1g62Current, strGenerateTraceId, this.LIZ, this.LJFF, c1g5g, listEmptyList)).LIZ;
                            C1G6I c1g6i = c2330841G5n2.LJ;
                            SamplingDecision samplingDecision2 = SamplingDecision.RECORD_AND_SAMPLE;
                            if (samplingDecision2.equals(samplingDecision)) {
                                c2214571BfA = C2214571BfA.LIZLLL;
                            } else {
                                c2214571BfA = C2214571BfA.LIZJ;
                            }
                            boolean z = true;
                            if (!this.LIZJ.LIZLLL) {
                                if (strGenerateSpanId != null && strGenerateSpanId.length() == 16 && !"0000000000000000".contentEquals(strGenerateSpanId)) {
                                    char[] cArr = C2214501Bf3.LIZ;
                                    int length = strGenerateSpanId.length();
                                    int i = 0;
                                    while (true) {
                                        if (i < length) {
                                            if (!C2214501Bf3.LIZIZ[strGenerateSpanId.charAt(i)]) {
                                                break;
                                            }
                                            i++;
                                        } else if (strGenerateTraceId != null && strGenerateTraceId.length() == 32 && !"00000000000000000000000000000000".contentEquals(strGenerateTraceId)) {
                                            char[] cArr2 = C2214501Bf3.LIZ;
                                            int length2 = strGenerateTraceId.length();
                                            for (int i2 = 0; i2 < length2; i2++) {
                                                if (C2214501Bf3.LIZIZ[strGenerateTraceId.charAt(i2)]) {
                                                }
                                            }
                                        }
                                    }
                                }
                                c2330841G5n = new C2330841G5n("00000000000000000000000000000000", "0000000000000000", c2214571BfA, c1g6i, false);
                            } else {
                                c2330841G5n = new C2330841G5n(strGenerateTraceId, strGenerateSpanId, c2214571BfA, c1g6i, true);
                            }
                            if (!SamplingDecision.RECORD_ONLY.equals(samplingDecision) && !samplingDecision2.equals(samplingDecision)) {
                                return new C2330791G5i(c2330841G5n);
                            }
                            C1G5J c1g5j = C1G5J.d;
                            if (!c1g5j.isEmpty()) {
                                int i3 = 0;
                                while (true) {
                                    Object[] objArr = c1g5j.a;
                                    if (i3 >= objArr.length) {
                                        break;
                                    }
                                    Object obj2 = objArr[i3];
                                    Object obj3 = objArr[i3 + 1];
                                    C1G5L c1g5l = (C1G5L) obj2;
                                    AttributesMap attributesMapCreate = this.LJI;
                                    if (attributesMapCreate == null) {
                                        long jLIZ = this.LIZLLL.LIZ();
                                        this.LIZLLL.getClass();
                                        attributesMapCreate = AttributesMap.create(jLIZ, UserPublishActiveness.INVALID_VALUE);
                                        this.LJI = attributesMapCreate;
                                    }
                                    attributesMapCreate.put((C1G5L<C1G5L>) c1g5l, (C1G5L) obj3);
                                    i3 += 2;
                                }
                            }
                            AttributesMap attributesMap = this.LJI;
                            this.LJI = null;
                            String str2 = this.LIZ;
                            C1G5P c1g5p3 = this.LIZIZ;
                            SpanKind spanKind = this.LJFF;
                            C1G63 c1g632 = this.LIZLLL;
                            C1G5Z c1g5z3 = this.LIZJ;
                            InterfaceC2330851G5o interfaceC2330851G5o = c1g5z3.LJII;
                            C1G6J c1g6j = c1g5z3.LIZIZ;
                            C1G5N c1g5n = c1g5z3.LJ;
                            long jLIZ2 = this.LJII;
                            Logger logger = SdkSpan.LJIJJ;
                            if (c1g5cLIZ instanceof SdkSpan) {
                                c2330921G5v = ((SdkSpan) c1g5cLIZ).LJFF;
                                z = false;
                            } else {
                                c1g6j.getClass();
                                c2330921G5v = new C2330921G5v(c1g6j, TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis()), System.nanoTime());
                            }
                            if (jLIZ2 == 0) {
                                if (z) {
                                    jLIZ2 = c2330921G5v.LIZIZ;
                                } else {
                                    jLIZ2 = c2330921G5v.LIZ();
                                }
                            }
                            SdkSpan sdkSpan = new SdkSpan(c2330841G5n, str2, c1g5p3, spanKind, c1g5cLIZ.LIZ(), c1g632, interfaceC2330851G5o, c2330921G5v, c1g5n, attributesMap, null, jLIZ2);
                            if (interfaceC2330851G5o.LJIIIZ()) {
                                interfaceC2330851G5o.LJIIJJI(c1g62Current, sdkSpan);
                            }
                            return sdkSpan;
                        }

                        @Override // X.C1G5A
                        public final C1G5A LIZLLL(C1G62 c1g62) {
                            if (c1g62 != null) {
                                this.LJ = c1g62;
                            }
                            return this;
                        }

                        @Override // X.C1G5A
                        public final C1G5A LIZ(long j, TimeUnit timeUnit) {
                            if (j >= 0 && timeUnit != null) {
                                this.LJII = timeUnit.toNanos(j);
                            }
                            return this;
                        }

                        {
                            this.LIZ = str;
                            this.LIZIZ = c1g5p2;
                            this.LIZJ = c1g5z2;
                            this.LIZLLL = c1g63;
                        }
                    };
                }

                {
                    this.LIZ = c1g5z;
                    this.LIZIZ = c1g5p;
                    this.LIZJ = c1g69Apply.LIZ();
                }
            };
        }
    });
    public final C11JK<C1G69> c;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        shutdown().LIZJ(TimeUnit.SECONDS);
    }

    public final C1239110iF0 shutdown() {
        if (this.a.LJIIIIZZ != null) {
            d.log(Level.INFO, "Calling shutdown() multiple times.");
            return C1239110iF0.LJ;
        }
        C1G5Z c1g5z = this.a;
        synchronized (c1g5z.LIZ) {
            if (c1g5z.LJIIIIZZ != null) {
                return c1g5z.LJIIIIZZ;
            }
            c1g5z.LJIIIIZZ = c1g5z.LJII.shutdown();
            return c1g5z.LJIIIIZZ;
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SdkTracerProvider{clock=");
        sb.append(this.a.LIZIZ);
        sb.append(", idGenerator=");
        sb.append(this.a.LIZJ);
        sb.append(", resource=");
        sb.append(this.a.LJ);
        sb.append(", spanLimitsSupplier=");
        sb.append(this.a.LJFF.get());
        sb.append(", sampler=");
        sb.append(this.a.LJI);
        sb.append(", spanProcessor=");
        sb.append(this.a.LJII);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC20306714Ra
    public final InterfaceC20309814Sf get(String str) {
        return ((C1G5S) LIZ(str)).LIZ();
    }

    public final C1G5V LIZ(String str) {
        if (str == null || str.isEmpty()) {
            d.fine("Tracer requested without instrumentation scope name.");
            str = "";
        }
        return new C1G5S(this.b, str);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1G5X] */
    public C1G5Y(C1G6E c1g6e, C1G6C c1g6c, C1G5N c1g5n, C1G64 c1g64, C2330811G5k c2330811G5k, List list, C11JW c11jw) {
        this.a = new C1G5Z(c1g6e, c1g6c, c1g5n, c1g64, c2330811G5k, list);
        this.c = c11jw;
    }
}
