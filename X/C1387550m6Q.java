package X;

import com.ss.android.ugc.aweme.memories.settings.PastMemorySwitch;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m6Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1387550m6Q extends AbstractC1387580m6T {
    public final String LIZIZ;

    @Override // X.AbstractC1387580m6T
    public final String LIZIZ() {
        return this.LIZIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1387550m6Q(C1387530m6O dependencyExplainer) {
        super(dependencyExplainer);
        Intrinsics.checkNotNullParameter(dependencyExplainer, "dependencyExplainer");
        this.LIZIZ = "LibraFlashbackEntranceExplainer";
    }

    @Override // X.AbstractC1387580m6T
    public final int LIZJ(int i) {
        if (PastMemorySwitch.LIZ()) {
            return i;
        }
        return i | 8;
    }
}
