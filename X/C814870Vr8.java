package X;

import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.pad.framework.PadFeedBreakPoint;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vr8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C814870Vr8 {
    public static final /* synthetic */ int LIZ = 0;

    public static PadFeedBreakPoint LIZIZ(int i) {
        C814800Vr1 c814800Vr1 = PadFeedBreakPoint.Companion;
        BreakPointClass breakPointClass = new BreakPointClass(DuxUnitExtensionKt.LIZ(Integer.valueOf(i)));
        c814800Vr1.getClass();
        return C814800Vr1.LIZ(breakPointClass);
    }

    public static Observer LIZ(BreakPointConfig config, final Function1 listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.0Vr9
            @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
            public final void onChange(BreakPointUpdate breakPointUpdate) {
                Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
                Function1<C814890VrA, Unit> function1 = listener;
                C814800Vr1 c814800Vr1 = PadFeedBreakPoint.Companion;
                BreakPointClass horizontalBreakPoint = breakPointUpdate.getHorizontalBreakPoint();
                c814800Vr1.getClass();
                function1.invoke(new C814890VrA(breakPointUpdate.LIZ, C814800Vr1.LIZ(horizontalBreakPoint), C814800Vr1.LIZ(breakPointUpdate.LIZJ), breakPointUpdate.getPageSize(), breakPointUpdate.LJ));
            }
        };
        duxWindowAdaptManager.getClass();
        return DuxWindowAdaptManager.LIZIZ(config, true, onBreakPointChangeListener);
    }
}
