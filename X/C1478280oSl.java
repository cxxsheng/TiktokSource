package X;

import com.bytedance.android.live.xplay.basic.XplayCompositeTask;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oSl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1478280oSl extends XplayCompositeTask {
    public final String LIZJ;

    @Override // X.InterfaceC1477970oSG
    public final String getName() {
        return this.LIZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1478280oSl(Function2 function2, List tasks) {
        super(tasks, function2);
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        this.LIZJ = "root";
    }
}
