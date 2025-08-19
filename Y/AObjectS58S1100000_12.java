package Y;

import bolts.TaskCompletionSource;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ability.IAVProcessService;
import java.util.Objects;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class AObjectS58S1100000_12 implements Function1 {
    public final int $t;
    public Object l1;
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

    public static final Object invoke$0(AObjectS58S1100000_12 aObjectS58S1100000_12, Object obj) {
        String str = aObjectS58S1100000_12.s0;
        final TaskCompletionSource taskCompletionSource = (TaskCompletionSource) aObjectS58S1100000_12.l1;
        IAVProcessService iAVProcessServiceProcessService = ((IExternalService) obj).abilityService().processService();
        Objects.requireNonNull(taskCompletionSource);
        iAVProcessServiceProcessService.compressPhoto(str, 216, 384, new IAVProcessService.IProcessCallback() { // from class: X.0KlB
            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService.IProcessCallback
            public final void finish(Object obj2) {
                taskCompletionSource.trySetResult(obj2);
            }
        });
        return null;
    }

    public static final Object invoke$1(AObjectS58S1100000_12 aObjectS58S1100000_12, Object obj) {
        String str = aObjectS58S1100000_12.s0;
        final TaskCompletionSource taskCompletionSource = (TaskCompletionSource) aObjectS58S1100000_12.l1;
        IAVProcessService iAVProcessServiceProcessService = ((IExternalService) obj).abilityService().processService();
        Objects.requireNonNull(taskCompletionSource);
        iAVProcessServiceProcessService.compressPhoto(str, 216, 384, new IAVProcessService.IProcessCallback() { // from class: X.0KXw
            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService.IProcessCallback
            public final void finish(Object obj2) {
                taskCompletionSource.trySetResult(obj2);
            }
        });
        return null;
    }

    public AObjectS58S1100000_12(String str, TaskCompletionSource taskCompletionSource, int i) {
        this.$t = i;
        this.s0 = str;
        this.l1 = taskCompletionSource;
    }
}
