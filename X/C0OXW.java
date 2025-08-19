package X;

import com.bytedance.android.ec.adapter.api.handler.toolbar.ECToolbarComponentCheckInterface;
import com.bytedance.android.ec.adapter.api.handler.toolbar.ECToolbarMatchInterface;
import com.bytedance.android.ec.adapter.api.message.model.RoomCartIcons;
import com.bytedance.android.ec.core.monitor.CommerceMonitorManager;
import com.bytedance.android.ec.core.monitor.MetricNames;
import com.bytedance.android.ec.core.utils.ECLiveEntranceMonitor;
import com.bytedance.android.livesdk.livecommerce.opt.ECLivePerformanceMonitor;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController;
import com.bytedance.android.livesdk.livecommerce.room.widgets.shoppingcart.ShoppingCart;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OXW, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OXW implements ECToolbarComponentCheckInterface, ToolbarComponentCheckInterface {
    public final /* synthetic */ EntryController LIZ;

    public C0OXW(EntryController entryController) {
        this.LIZ = entryController;
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface
    public final boolean LIZ(ToolbarMatchInterface model, Function0<Unit> loadButton, Function1<? super String, Unit> stopLoadCallback) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(loadButton, "loadButton");
        Intrinsics.checkNotNullParameter(stopLoadCallback, "stopLoadCallback");
        LIZIZ(model, loadButton, stopLoadCallback);
        return true;
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.toolbar.ECToolbarComponentCheckInterface
    public final boolean checkThenLoad(ECToolbarMatchInterface model, Function0<Unit> loadButton, Function1<? super String, Unit> stopLoadCallback) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(loadButton, "loadButton");
        Intrinsics.checkNotNullParameter(stopLoadCallback, "stopLoadCallback");
        LIZIZ(model, loadButton, stopLoadCallback);
        return true;
    }

    public final void LIZIZ(Object obj, Function0 function0, Function1 function1) {
        if (!this.LIZ.LJJ()) {
            ECLiveEntranceMonitor.trace("checkThenLoad roomState not attached", "EntryController", false);
            function1.invoke("roomState is not attached");
            return;
        }
        ECLivePerformanceMonitor value = this.LIZ.LJIIJJI().el1().getValue();
        value.LJIIJ();
        String str = value.LJIILLIIL;
        if (str != null) {
            CommerceMonitorManager.INSTANCE.stopMetricDurationMonitor(str, MetricNames.ENTER_ROOM_DURATION);
        }
        EntryController entryController = this.LIZ;
        try {
            RoomCartIcons roomCartIcons = C2347221Gnd.LIZLLL;
            C0OXY.LJFF(C0OXY.LIZJ(entryController.LJJIIZ().getExtra()), entryController.LJJIIJ().LJJII());
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.r.con2.bu.EntryController$onViewHandlerAttached$checkInterface$1", "checkThenLoadInner", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        RoomCartIcons roomCartIcons2 = C2347221Gnd.LIZLLL;
        boolean zLIZ = C0OXY.LIZ(this.LIZ.LJJIIZ());
        ECLiveEntranceMonitor.trace("checkThenLoad canShowCart=" + zLIZ, "EntryController", false);
        if (zLIZ) {
            ShoppingCart shoppingCartLJJLIIJ = this.LIZ.LJJLIIJ();
            if (shoppingCartLJJLIIJ == null && (shoppingCartLJJLIIJ = this.LIZ.LJJIL()) == null) {
                function1.invoke("cart is null");
                return;
            }
            this.LIZ.LLJ(shoppingCartLJJLIIJ);
            if (obj instanceof ECToolbarMatchInterface) {
                ((ECToolbarMatchInterface) obj).setExtraDataAfterCheck(shoppingCartLJJLIIJ);
            } else if (obj instanceof ToolbarMatchInterface) {
                ((ToolbarMatchInterface) obj).setExtraDataAfterCheck(shoppingCartLJJLIIJ);
            }
            function0.invoke();
            return;
        }
        function1.invoke("canShowCart=false");
    }
}
