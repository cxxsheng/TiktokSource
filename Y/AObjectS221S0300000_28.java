package Y;

import X.C1178590gfO;
import X.InterfaceC1340790kt0;
import android.app.Activity;
import com.ss.android.ugc.aweme.platform.collect.base.CollectClient;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class AObjectS221S0300000_28 implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS221S0300000_28 aObjectS221S0300000_28, Object obj, Object obj2) {
        final C1178590gfO c1178590gfO = (C1178590gfO) aObjectS221S0300000_28.l0;
        final RecordConfig recordConfig = (RecordConfig) aObjectS221S0300000_28.l1;
        final MusicModel musicModel = (MusicModel) aObjectS221S0300000_28.l2;
        ((IExternalService) obj).asyncService(c1178590gfO.LIZ, "SearchMusic", new SimpleServiceLoadCallback() { // from class: X.0l0i
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService asyncAVService, long j) {
                asyncAVService.uiService().recordService().startRecord((Activity) c1178590gfO.LIZ, recordConfig, musicModel, false);
            }
        });
        return null;
    }

    public static final Object invoke$1(AObjectS221S0300000_28 aObjectS221S0300000_28, Object obj, Object handle) {
        int iIntValue = ((Number) obj).intValue();
        Intrinsics.checkNotNullParameter(handle, "handle");
        CollectClient collectClient = (CollectClient) aObjectS221S0300000_28.l0;
        collectClient.LJI.LIZ(collectClient.LJIIIIZZ, (InterfaceC1340790kt0) aObjectS221S0300000_28.l1, iIntValue);
        Function2 function2 = (Function2) aObjectS221S0300000_28.l2;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(iIntValue), handle);
        }
        return Unit.INSTANCE;
    }

    public AObjectS221S0300000_28(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
