package Y;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.framework.services.dyext.LoadPluginScope;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class AObjectS107S0000000_12 implements Function1 {
    public final int $t;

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

    public AObjectS107S0000000_12(int i) {
        this.$t = i;
    }

    public static final Object invoke$1(AObjectS107S0000000_12 aObjectS107S0000000_12, Object obj) {
        ((EventMapBuilder) obj).appendParam("enter_from", "download_video");
        return null;
    }

    public static final Object invoke$0(AObjectS107S0000000_12 aObjectS107S0000000_12, Object obj) {
        ((IExternalService) ((LoadPluginScope) obj).getService(IExternalService.class)).publishService().setLiveThumCallback(null);
        return null;
    }
}
