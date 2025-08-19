package X;

import com.bytedance.ies.fluent.net.RequestType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ADE, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1ADE {
    public static final C10FM LIZ;
    public static final C10FN LIZIZ;
    public static final C10FL LIZJ;
    public static final C10FL LIZLLL;
    public static final C10FM LJ;
    public static final C10FN LJFF;
    public static final C10FL LJI;
    public static final C10FL LJII;
    public static final C10FM LJIIIIZZ;
    public static final C10FN LJIIIZ;
    public static final C10FL LJIIJ;
    public static final C10FL LJIIJJI;
    public static final C10FM LJIIL;
    public static final C10FN LJIILIIL;
    public static final C10FL LJIILJJIL;
    public static final C10FL LJIILL;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.10FM] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.10FN] */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.10FL] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.10FL] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.10FM] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.10FN] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.10FL] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.10FL] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.10FL] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.10FL] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.10FM] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.10FN] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.10FL] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.10FL] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.10FM] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.10FN] */
    static {
        final RequestType requestType = RequestType.INIT;
        LIZ = new C10FP(requestType) { // from class: X.10FM
            public final RequestType LIZ;

            @Override // X.C10FP
            public final RequestType LIZ() {
                return this.LIZ;
            }

            public final int hashCode() {
                return this.LIZ.hashCode();
            }

            @Override // X.C10FP
            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LoadingStatus(requestType=");
                sb.append(this.LIZ);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            {
                Intrinsics.checkNotNullParameter(requestType, "requestType");
                this.LIZ = requestType;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof C10FM) && this.LIZ == ((C10FM) obj).LIZ) {
                    return true;
                }
                return false;
            }
        };
        LIZIZ = new C10FP(requestType) { // from class: X.10FN
            public final RequestType LIZ;

            @Override // X.C10FP
            public final RequestType LIZ() {
                return this.LIZ;
            }

            public final int hashCode() {
                return this.LIZ.hashCode();
            }

            @Override // X.C10FP
            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SuccessStatus(requestType=");
                sb.append(this.LIZ);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            {
                Intrinsics.checkNotNullParameter(requestType, "requestType");
                this.LIZ = requestType;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof C10FN) && this.LIZ == ((C10FN) obj).LIZ) {
                    return true;
                }
                return false;
            }
        };
        final boolean z = true;
        LIZJ = new C10FP(requestType, z) { // from class: X.10FL
            public final RequestType LIZ;
            public final boolean LIZIZ;

            @Override // X.C10FP
            public final RequestType LIZ() {
                return this.LIZ;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final int hashCode() {
                int iHashCode = this.LIZ.hashCode() * 31;
                boolean z2 = this.LIZIZ;
                int i = z2;
                if (z2 != 0) {
                    i = 1;
                }
                return iHashCode + i;
            }

            @Override // X.C10FP
            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("EmptyStatus(requestType=");
                sb.append(this.LIZ);
                sb.append(", realEmpty=");
                sb.append(this.LIZIZ);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C10FL)) {
                    return false;
                }
                C10FL c10fl = (C10FL) obj;
                if (this.LIZ == c10fl.LIZ && this.LIZIZ == c10fl.LIZIZ) {
                    return true;
                }
                return false;
            }

            {
                Intrinsics.checkNotNullParameter(requestType, "requestType");
                this.LIZ = requestType;
                this.LIZIZ = z;
            }
        };
        final boolean z2 = false;
        LIZLLL = new C10FP(requestType, z2) { // from class: X.10FL
            public final RequestType LIZ;
            public final boolean LIZIZ;

            @Override // X.C10FP
            public final RequestType LIZ() {
                return this.LIZ;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final int hashCode() {
                int iHashCode = this.LIZ.hashCode() * 31;
                boolean z22 = this.LIZIZ;
                int i = z22;
                if (z22 != 0) {
                    i = 1;
                }
                return iHashCode + i;
            }

            @Override // X.C10FP
            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("EmptyStatus(requestType=");
                sb.append(this.LIZ);
                sb.append(", realEmpty=");
                sb.append(this.LIZIZ);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C10FL)) {
                    return false;
                }
                C10FL c10fl = (C10FL) obj;
                if (this.LIZ == c10fl.LIZ && this.LIZIZ == c10fl.LIZIZ) {
                    return true;
                }
                return false;
            }

            {
                Intrinsics.checkNotNullParameter(requestType, "requestType");
                this.LIZ = requestType;
                this.LIZIZ = z2;
            }
        };
        final RequestType requestType2 = RequestType.REFRESH;
        LJ = new C10FP(requestType2) { // from class: X.10FM
            public final RequestType LIZ;

            @Override // X.C10FP
            public final RequestType LIZ() {
                return this.LIZ;
            }

            public final int hashCode() {
                return this.LIZ.hashCode();
            }

            @Override // X.C10FP
            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LoadingStatus(requestType=");
                sb.append(this.LIZ);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            {
                Intrinsics.checkNotNullParameter(requestType2, "requestType");
                this.LIZ = requestType2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof C10FM) && this.LIZ == ((C10FM) obj).LIZ) {
                    return true;
                }
                return false;
            }
        };
        LJFF = new C10FP(requestType2) { // from class: X.10FN
            public final RequestType LIZ;

            @Override // X.C10FP
            public final RequestType LIZ() {
                return this.LIZ;
            }

            public final int hashCode() {
                return this.LIZ.hashCode();
            }

            @Override // X.C10FP
            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SuccessStatus(requestType=");
                sb.append(this.LIZ);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            {
                Intrinsics.checkNotNullParameter(requestType2, "requestType");
                this.LIZ = requestType2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof C10FN) && this.LIZ == ((C10FN) obj).LIZ) {
                    return true;
                }
                return false;
            }
        };
        LJI = new C10FP(requestType2, z) { // from class: X.10FL
            public final RequestType LIZ;
            public final boolean LIZIZ;

            @Override // X.C10FP
            public final RequestType LIZ() {
                return this.LIZ;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final int hashCode() {
                int iHashCode = this.LIZ.hashCode() * 31;
                boolean z22 = this.LIZIZ;
                int i = z22;
                if (z22 != 0) {
                    i = 1;
                }
                return iHashCode + i;
            }

            @Override // X.C10FP
            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("EmptyStatus(requestType=");
                sb.append(this.LIZ);
                sb.append(", realEmpty=");
                sb.append(this.LIZIZ);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C10FL)) {
                    return false;
                }
                C10FL c10fl = (C10FL) obj;
                if (this.LIZ == c10fl.LIZ && this.LIZIZ == c10fl.LIZIZ) {
                    return true;
                }
                return false;
            }

            {
                Intrinsics.checkNotNullParameter(requestType2, "requestType");
                this.LIZ = requestType2;
                this.LIZIZ = z;
            }
        };
        LJII = new C10FP(requestType2, z2) { // from class: X.10FL
            public final RequestType LIZ;
            public final boolean LIZIZ;

            @Override // X.C10FP
            public final RequestType LIZ() {
                return this.LIZ;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final int hashCode() {
                int iHashCode = this.LIZ.hashCode() * 31;
                boolean z22 = this.LIZIZ;
                int i = z22;
                if (z22 != 0) {
                    i = 1;
                }
                return iHashCode + i;
            }

            @Override // X.C10FP
            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("EmptyStatus(requestType=");
                sb.append(this.LIZ);
                sb.append(", realEmpty=");
                sb.append(this.LIZIZ);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C10FL)) {
                    return false;
                }
                C10FL c10fl = (C10FL) obj;
                if (this.LIZ == c10fl.LIZ && this.LIZIZ == c10fl.LIZIZ) {
                    return true;
                }
                return false;
            }

            {
                Intrinsics.checkNotNullParameter(requestType2, "requestType");
                this.LIZ = requestType2;
                this.LIZIZ = z2;
            }
        };
        final RequestType requestType3 = RequestType.LOAD_BEFORE;
        LJIIIIZZ = new C10FP(requestType3) { // from class: X.10FM
            public final RequestType LIZ;

            @Override // X.C10FP
            public final RequestType LIZ() {
                return this.LIZ;
            }

            public final int hashCode() {
                return this.LIZ.hashCode();
            }

            @Override // X.C10FP
            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LoadingStatus(requestType=");
                sb.append(this.LIZ);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            {
                Intrinsics.checkNotNullParameter(requestType3, "requestType");
                this.LIZ = requestType3;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof C10FM) && this.LIZ == ((C10FM) obj).LIZ) {
                    return true;
                }
                return false;
            }
        };
        LJIIIZ = new C10FP(requestType3) { // from class: X.10FN
            public final RequestType LIZ;

            @Override // X.C10FP
            public final RequestType LIZ() {
                return this.LIZ;
            }

            public final int hashCode() {
                return this.LIZ.hashCode();
            }

            @Override // X.C10FP
            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SuccessStatus(requestType=");
                sb.append(this.LIZ);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            {
                Intrinsics.checkNotNullParameter(requestType3, "requestType");
                this.LIZ = requestType3;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof C10FN) && this.LIZ == ((C10FN) obj).LIZ) {
                    return true;
                }
                return false;
            }
        };
        LJIIJ = new C10FP(requestType3, z) { // from class: X.10FL
            public final RequestType LIZ;
            public final boolean LIZIZ;

            @Override // X.C10FP
            public final RequestType LIZ() {
                return this.LIZ;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final int hashCode() {
                int iHashCode = this.LIZ.hashCode() * 31;
                boolean z22 = this.LIZIZ;
                int i = z22;
                if (z22 != 0) {
                    i = 1;
                }
                return iHashCode + i;
            }

            @Override // X.C10FP
            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("EmptyStatus(requestType=");
                sb.append(this.LIZ);
                sb.append(", realEmpty=");
                sb.append(this.LIZIZ);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C10FL)) {
                    return false;
                }
                C10FL c10fl = (C10FL) obj;
                if (this.LIZ == c10fl.LIZ && this.LIZIZ == c10fl.LIZIZ) {
                    return true;
                }
                return false;
            }

            {
                Intrinsics.checkNotNullParameter(requestType3, "requestType");
                this.LIZ = requestType3;
                this.LIZIZ = z;
            }
        };
        LJIIJJI = new C10FP(requestType3, z2) { // from class: X.10FL
            public final RequestType LIZ;
            public final boolean LIZIZ;

            @Override // X.C10FP
            public final RequestType LIZ() {
                return this.LIZ;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final int hashCode() {
                int iHashCode = this.LIZ.hashCode() * 31;
                boolean z22 = this.LIZIZ;
                int i = z22;
                if (z22 != 0) {
                    i = 1;
                }
                return iHashCode + i;
            }

            @Override // X.C10FP
            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("EmptyStatus(requestType=");
                sb.append(this.LIZ);
                sb.append(", realEmpty=");
                sb.append(this.LIZIZ);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C10FL)) {
                    return false;
                }
                C10FL c10fl = (C10FL) obj;
                if (this.LIZ == c10fl.LIZ && this.LIZIZ == c10fl.LIZIZ) {
                    return true;
                }
                return false;
            }

            {
                Intrinsics.checkNotNullParameter(requestType3, "requestType");
                this.LIZ = requestType3;
                this.LIZIZ = z2;
            }
        };
        final RequestType requestType4 = RequestType.LOAD_MORE;
        LJIIL = new C10FP(requestType4) { // from class: X.10FM
            public final RequestType LIZ;

            @Override // X.C10FP
            public final RequestType LIZ() {
                return this.LIZ;
            }

            public final int hashCode() {
                return this.LIZ.hashCode();
            }

            @Override // X.C10FP
            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LoadingStatus(requestType=");
                sb.append(this.LIZ);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            {
                Intrinsics.checkNotNullParameter(requestType4, "requestType");
                this.LIZ = requestType4;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof C10FM) && this.LIZ == ((C10FM) obj).LIZ) {
                    return true;
                }
                return false;
            }
        };
        LJIILIIL = new C10FP(requestType4) { // from class: X.10FN
            public final RequestType LIZ;

            @Override // X.C10FP
            public final RequestType LIZ() {
                return this.LIZ;
            }

            public final int hashCode() {
                return this.LIZ.hashCode();
            }

            @Override // X.C10FP
            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SuccessStatus(requestType=");
                sb.append(this.LIZ);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            {
                Intrinsics.checkNotNullParameter(requestType4, "requestType");
                this.LIZ = requestType4;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof C10FN) && this.LIZ == ((C10FN) obj).LIZ) {
                    return true;
                }
                return false;
            }
        };
        LJIILJJIL = new C10FP(requestType4, z) { // from class: X.10FL
            public final RequestType LIZ;
            public final boolean LIZIZ;

            @Override // X.C10FP
            public final RequestType LIZ() {
                return this.LIZ;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final int hashCode() {
                int iHashCode = this.LIZ.hashCode() * 31;
                boolean z22 = this.LIZIZ;
                int i = z22;
                if (z22 != 0) {
                    i = 1;
                }
                return iHashCode + i;
            }

            @Override // X.C10FP
            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("EmptyStatus(requestType=");
                sb.append(this.LIZ);
                sb.append(", realEmpty=");
                sb.append(this.LIZIZ);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C10FL)) {
                    return false;
                }
                C10FL c10fl = (C10FL) obj;
                if (this.LIZ == c10fl.LIZ && this.LIZIZ == c10fl.LIZIZ) {
                    return true;
                }
                return false;
            }

            {
                Intrinsics.checkNotNullParameter(requestType4, "requestType");
                this.LIZ = requestType4;
                this.LIZIZ = z;
            }
        };
        LJIILL = new C10FP(requestType4, z2) { // from class: X.10FL
            public final RequestType LIZ;
            public final boolean LIZIZ;

            @Override // X.C10FP
            public final RequestType LIZ() {
                return this.LIZ;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final int hashCode() {
                int iHashCode = this.LIZ.hashCode() * 31;
                boolean z22 = this.LIZIZ;
                int i = z22;
                if (z22 != 0) {
                    i = 1;
                }
                return iHashCode + i;
            }

            @Override // X.C10FP
            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("EmptyStatus(requestType=");
                sb.append(this.LIZ);
                sb.append(", realEmpty=");
                sb.append(this.LIZIZ);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C10FL)) {
                    return false;
                }
                C10FL c10fl = (C10FL) obj;
                if (this.LIZ == c10fl.LIZ && this.LIZIZ == c10fl.LIZIZ) {
                    return true;
                }
                return false;
            }

            {
                Intrinsics.checkNotNullParameter(requestType4, "requestType");
                this.LIZ = requestType4;
                this.LIZIZ = z2;
            }
        };
    }

    public static final C10FN LIZIZ(RequestType requestType) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        int i = C1AD8.LIZ[requestType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return LJIILIIL;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return LJIIIZ;
            }
            return LIZIZ;
        }
        return LJFF;
    }

    public static final C10FL LIZ(RequestType requestType, boolean z) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        int i = C1AD8.LIZ[requestType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        if (z) {
                            return LJIILJJIL;
                        }
                        return LJIILL;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                if (z) {
                    return LJIIJ;
                }
                return LJIIJJI;
            }
            if (z) {
                return LIZJ;
            }
            return LIZLLL;
        }
        if (z) {
            return LJI;
        }
        return LJII;
    }
}
