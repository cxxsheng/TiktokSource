package X;

import com.ss.android.ugc.aweme.popview.pizza.IPizzaPopViewExtendService;
import com.ss.android.ugc.aweme.popview.pizza.PopViewClickType;
import com.ss.android.ugc.aweme.popview.pizza.PopViewCloseType;
import com.ss.android.ugc.aweme.service.PizzaPopViewExtendService;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XcB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C856560XcB implements IPizzaPopViewExtendService {
    public static final C856560XcB LIZIZ = new C856560XcB();
    public final /* synthetic */ IPizzaPopViewExtendService LIZ = PizzaPopViewExtendService.LJI();

    @Override // com.ss.android.ugc.aweme.popview.pizza.IPizzaPopViewExtendService
    public final boolean LIZ(String taskId, PopViewCloseType closeType) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(closeType, "closeType");
        return this.LIZ.LIZ(taskId, closeType);
    }

    @Override // com.ss.android.ugc.aweme.popview.pizza.IPizzaPopViewExtendService
    public final void LIZIZ(String taskId, PopViewClickType clickType) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        this.LIZ.LIZIZ(taskId, clickType);
    }

    @Override // com.ss.android.ugc.aweme.popview.pizza.IPizzaPopViewExtendService
    public final void LIZJ(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        this.LIZ.LIZJ(taskId);
    }

    @Override // com.ss.android.ugc.aweme.popview.pizza.IPizzaPopViewExtendService
    public final void LIZLLL(String taskId, String triggerId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(triggerId, "triggerId");
        this.LIZ.LIZLLL(taskId, triggerId);
    }

    @Override // com.ss.android.ugc.aweme.popview.pizza.IPizzaPopViewExtendService
    public final Pair<Boolean, String> LJ(String componentId) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        return this.LIZ.LJ(componentId);
    }

    @Override // com.ss.android.ugc.aweme.popview.pizza.IPizzaPopViewExtendService
    public final Map<String, Integer> LJFF(String componentId) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        return this.LIZ.LJFF(componentId);
    }
}
