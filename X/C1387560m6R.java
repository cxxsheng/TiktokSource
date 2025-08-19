package X;

import com.ss.android.ugc.aweme.memories.settings.FlashbackDayDenyList;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m6R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1387560m6R extends AbstractC1387580m6T {
    public final String LIZIZ;

    @Override // X.AbstractC1387580m6T
    public final String LIZIZ() {
        return this.LIZIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1387560m6R(C1387550m6Q dependencyExplainer) {
        super(dependencyExplainer);
        Intrinsics.checkNotNullParameter(dependencyExplainer, "dependencyExplainer");
        this.LIZIZ = "DenyListFlashbackEntranceExplainer";
    }

    @Override // X.AbstractC1387580m6T
    public final int LIZJ(int i) {
        Triple<Integer, Integer, Integer> tripleLIZJ = C677030QaI.LIZJ();
        C1387570m6S[] c1387570m6SArr = FlashbackDayDenyList.LIZ;
        for (C1387570m6S c1387570m6S : (C1387570m6S[]) FlashbackDayDenyList.LIZIZ.getValue()) {
            if (c1387570m6S.LIZIZ() == tripleLIZJ.getSecond().intValue() && c1387570m6S.LIZ() == tripleLIZJ.getThird().intValue()) {
                return i | 4;
            }
        }
        return i;
    }
}
