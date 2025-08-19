package X;

import android.os.SystemClock;
import com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry;
import com.bytedance.ies.popviewmanager.PopViewState;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.homepage.dialog.manager.PizzaPopViewComponentData;
import com.ss.android.ugc.aweme.homepage.dialog.manager.PizzaPopViewDataManager;
import com.ss.android.ugc.aweme.homepage.dialog.manager.PizzaPopViewManager;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.DialogMonitorSDK;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xbr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C856360Xbr implements Function4<String, PopViewState, PopViewState, Boolean, Unit> {
    public final String a;
    public final String b;
    public final IPizzaPopViewRegistry c;
    public final C112J d;
    public final Map<String, String> e;
    public final Map<String, String> f;
    public Function0<Unit> g;

    @Override // kotlin.jvm.functions.Function4
    public final Unit invoke(String str, PopViewState fromState, PopViewState popViewState, Boolean bool) {
        PopViewState toState = popViewState;
        bool.booleanValue();
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("id:");
        sb.append(str);
        sb.append(" StateCallback fromState:");
        sb.append(fromState);
        sb.append(" toState:");
        sb.append(toState);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (fromState != toState) {
            int i = C856250Xbg.LIZ[toState.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3 || i == 4) {
                        PizzaPopViewManager pizzaPopViewManager = PizzaPopViewManager.LIZ;
                        String str2 = this.b;
                        pizzaPopViewManager.getClass();
                        PizzaPopViewManager.LJ(str2);
                        Lazy lazy = PizzaPopViewDataManager.LIZ;
                        PizzaPopViewDataManager.LIZLLL(this.b);
                        Function0<Unit> function0 = this.g;
                        if (function0 != null) {
                            function0.invoke();
                        }
                    }
                } else {
                    PizzaPopViewManager pizzaPopViewManager2 = PizzaPopViewManager.LIZ;
                    String str3 = this.b;
                    pizzaPopViewManager2.getClass();
                    PizzaPopViewManager.LIZLLL(str3);
                    Lazy lazy2 = PizzaPopViewDataManager.LIZ;
                    PizzaPopViewDataManager.LIZLLL(this.b);
                    Function0<Unit> function02 = this.g;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }
            } else {
                PizzaPopViewManager pizzaPopViewManager3 = PizzaPopViewManager.LIZ;
                String str4 = this.b;
                pizzaPopViewManager3.getClass();
                PizzaPopViewManager.LJFF(str4);
                String str5 = this.a;
                String componentId = this.c.getComponentId();
                DialogMonitorSDK.INSTANCE.getClass();
                PizzaPopViewComponentData pizzaPopViewComponentData = new PizzaPopViewComponentData(str5, componentId, DialogMonitorSDK.LIZLLL(), SystemClock.elapsedRealtime(), this.e, this.f);
                C856330Xbo c856330Xbo = C856330Xbo.LIZ;
                String str6 = this.b;
                c856330Xbo.getClass();
                C856330Xbo.LIZJ(str6, pizzaPopViewComponentData);
                Lazy lazy3 = PizzaPopViewDataManager.LIZ;
                PizzaPopViewDataManager.LIZ(this.b, this.d.LIZIZ, pizzaPopViewComponentData);
            }
        }
        return Unit.INSTANCE;
    }

    public C856360Xbr(String triggerId, String taskId, IPizzaPopViewRegistry registry, C112J context, Map<String, String> commonMob, Map<String, String> extraMob) {
        Intrinsics.checkNotNullParameter(triggerId, "triggerId");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(commonMob, "commonMob");
        Intrinsics.checkNotNullParameter(extraMob, "extraMob");
        this.a = triggerId;
        this.b = taskId;
        this.c = registry;
        this.d = context;
        this.e = commonMob;
        this.f = extraMob;
    }
}
