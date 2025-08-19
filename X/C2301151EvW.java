package X;

import com.ss.android.ugc.aweme.sticker.slideslip.refactor.GenericTemplateConfig$1;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EvW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301151EvW {
    public final Function0<Pair<String, String>> LIZ;
    public final Function0<String> LIZIZ;
    public final Function0<Integer> LIZJ;
    public final Function0<Boolean> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2301151EvW) {
            return CheckNpe.checkEqual(((C2301151EvW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GenericTemplateConfig:%s,%s,%s,%s", LIZ());
    }

    public C2301151EvW() {
        this((GenericTemplateConfig$1) new Function0<Pair<? extends String, ? extends String>>() { // from class: com.ss.android.ugc.aweme.sticker.slideslip.refactor.GenericTemplateConfig$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Pair<? extends String, ? extends String> invoke() {
                return new Pair<>("", "effect");
            }
        }, AFLambdaS348S0000000_50.get$arr$(534), AFLambdaS323S0000000_25.get$arr$(496), AFLambdaS348S0000000_50.get$arr$(535));
    }

    public C2301151EvW(Function0<Pair<String, String>> leftRightRecommendKeys, Function0<String> defaultRecommendKeys, Function0<Integer> supportGenericTemplatePreDownloadCount, Function0<Boolean> enableApplyTemplateWhileSliding) {
        Intrinsics.checkNotNullParameter(leftRightRecommendKeys, "leftRightRecommendKeys");
        Intrinsics.checkNotNullParameter(defaultRecommendKeys, "defaultRecommendKeys");
        Intrinsics.checkNotNullParameter(supportGenericTemplatePreDownloadCount, "supportGenericTemplatePreDownloadCount");
        Intrinsics.checkNotNullParameter(enableApplyTemplateWhileSliding, "enableApplyTemplateWhileSliding");
        this.LIZ = leftRightRecommendKeys;
        this.LIZIZ = defaultRecommendKeys;
        this.LIZJ = supportGenericTemplatePreDownloadCount;
        this.LIZLLL = enableApplyTemplateWhileSliding;
    }
}
