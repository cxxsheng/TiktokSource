package Y;

import android.util.Pair;
import com.tt.miniapp.cpu.JatoController;
import java.util.Collection;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes4.dex */
public class AObjectS20S0000000_11 implements Function0 {
    public final int $t;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public AObjectS20S0000000_11(int i) {
        this.$t = i;
    }

    public static final Object invoke$0(AObjectS20S0000000_11 aObjectS20S0000000_11) {
        JatoController.stopBlockGcForLaunch();
        return null;
    }

    public static final Object invoke$1(AObjectS20S0000000_11 aObjectS20S0000000_11) {
        return CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt__CollectionsKt.emptyList(), (Iterable) CollectionsKt__CollectionsKt.emptyList());
    }

    public static final Object invoke$2(AObjectS20S0000000_11 aObjectS20S0000000_11) {
        Float fValueOf = Float.valueOf(1.25f);
        return new Pair(fValueOf, fValueOf);
    }
}
