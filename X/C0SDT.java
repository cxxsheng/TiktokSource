package X;

import com.ss.ugc.effectplatform.repository.AlgorithmRepository;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SDT, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SDT {
    public static AlgorithmRepository LIZ() {
        AlgorithmRepository algorithmRepository = AlgorithmRepository.LJI;
        if (algorithmRepository != null) {
            Intrinsics.checkNotNull(algorithmRepository);
            return algorithmRepository;
        }
        throw new RuntimeException("Please initialize AlgorithmRepository first!");
    }
}
