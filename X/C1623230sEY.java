package X;

import android.util.SparseArray;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sEY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1623230sEY {
    public final HashSet<Integer> LIZ = new HashSet<>();
    public final SparseArray<ToolbarComponentCheckInterface> LIZIZ = new SparseArray<>();
    public final HashMap<NewToolbarButtonConstants, Runnable> LIZJ = new HashMap<>();
    public final String LIZLLL = "NewToolbarLog";

    public final void LIZ(C1888507Lc c1888507Lc, Function0<Unit> function0, Function1<? super String, Unit> function1) {
        Boolean boolValueOf;
        ToolbarComponentCheckInterface toolbarComponentCheckInterface = this.LIZIZ.get(c1888507Lc.LIZ);
        if (toolbarComponentCheckInterface != null) {
            boolValueOf = Boolean.valueOf(toolbarComponentCheckInterface.LIZ(c1888507Lc, function0, function1));
        } else {
            boolValueOf = null;
        }
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(boolValueOf, bool)) {
            function0.invoke();
        }
        if (Intrinsics.areEqual(boolValueOf, bool)) {
            String str = this.LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("component handle! - ");
            sb.append(c1888507Lc);
            ALogger.i(str, StringBuilderCache.release(sb));
            return;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
            String str2 = this.LIZLLL;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("component don't handle! - ");
            sb2.append(c1888507Lc);
            ALogger.i(str2, StringBuilderCache.release(sb2));
            return;
        }
        if (boolValueOf == null) {
            String str3 = this.LIZLLL;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("no component filter - ");
            sb3.append(c1888507Lc);
            ALogger.i(str3, StringBuilderCache.release(sb3));
            return;
        }
        throw new NoWhenBranchMatchedException();
    }
}
