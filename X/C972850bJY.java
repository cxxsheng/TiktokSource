package X;

import Y.AObjectS117S0000000_23;
import Y.AObjectS314S0100000_23;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.Function;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* renamed from: X.0bJY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C972850bJY<R, F extends Function<? extends R>> {
    public final ArrayList<F> LIZ = new ArrayList<>(0);

    public final void LIZIZ() {
        if (this.LIZ.isEmpty()) {
            return;
        }
        SequencesKt___SequencesKt.count(LIZLLL(null));
    }

    public final void LIZ(F function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.LIZ.add(function);
    }

    public final void LIZJ(Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        if (this.LIZ.isEmpty()) {
            return;
        }
        SequencesKt___SequencesKt.count(LIZLLL(args));
    }

    public final Sequence<R> LIZLLL(Object[] objArr) {
        Integer numValueOf;
        int functionArity = TypeIntrinsics.getFunctionArity(CollectionsKt___CollectionsKt.first((List) this.LIZ));
        if (functionArity == 0) {
            if (objArr != null && objArr.length != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("function requires 0 params, but received ");
                if (objArr != null) {
                    numValueOf = Integer.valueOf(objArr.length);
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalArgumentException(strRelease);
            }
            return SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(this.LIZ), new AObjectS117S0000000_23(7));
        }
        if (objArr != null) {
            if (objArr.length == functionArity) {
                Sequence sequenceAsSequence = CollectionsKt___CollectionsKt.asSequence(this.LIZ);
                switch (functionArity) {
                    case 1:
                        return SequencesKt___SequencesKt.map(sequenceAsSequence, new AObjectS314S0100000_23(objArr, 0));
                    case 2:
                        return SequencesKt___SequencesKt.map(sequenceAsSequence, new AObjectS314S0100000_23(objArr, 1));
                    case 3:
                        return SequencesKt___SequencesKt.map(sequenceAsSequence, new AObjectS314S0100000_23(objArr, 2));
                    case 4:
                        return SequencesKt___SequencesKt.map(sequenceAsSequence, new AObjectS314S0100000_23(objArr, 3));
                    case 5:
                        return SequencesKt___SequencesKt.map(sequenceAsSequence, new AObjectS314S0100000_23(objArr, 4));
                    case 6:
                        return SequencesKt___SequencesKt.map(sequenceAsSequence, new AObjectS314S0100000_23(objArr, 5));
                    default:
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Failed to transform function call typed: ");
                        sb2.append(CollectionsKt___CollectionsKt.first((List) this.LIZ).getClass());
                        String strRelease2 = StringBuilderCache.release(sb2);
                        strRelease2.toString();
                        throw new IllegalStateException(strRelease2);
                }
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("function requires ");
            sb3.append(functionArity);
            sb3.append(" params, but received ");
            sb3.append(objArr.length);
            String strRelease3 = StringBuilderCache.release(sb3);
            strRelease3.toString();
            throw new IllegalArgumentException(strRelease3);
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("received null for args, but need ");
        sb4.append(functionArity);
        String strRelease4 = StringBuilderCache.release(sb4);
        strRelease4.toString();
        throw new IllegalArgumentException(strRelease4);
    }
}
