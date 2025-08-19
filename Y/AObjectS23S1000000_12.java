package Y;

import com.ss.android.ugc.aweme.framework.services.dyext.LoadPluginScope;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class AObjectS23S1000000_12 implements Function1 {
    public final int $t;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public AObjectS23S1000000_12(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }

    public static final Object invoke$0(AObjectS23S1000000_12 aObjectS23S1000000_12, Object obj) {
        String str = aObjectS23S1000000_12.s0;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.getFirst(), str));
    }

    public static final Object invoke$1(AObjectS23S1000000_12 aObjectS23S1000000_12, Object obj) {
        ((IExternalService) ((LoadPluginScope) obj).getService(IExternalService.class)).publishService().deleteLivePublishItem(aObjectS23S1000000_12.s0);
        return null;
    }
}
