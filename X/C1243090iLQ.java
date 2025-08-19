package X;

import android.content.Context;
import com.bytedance.timonbase.scene.ScenesDetector;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.ALambdaS911S0100000_27;

/* renamed from: X.0iLQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1243090iLQ extends C1245500iPJ {
    public final Lazy LJ;
    public final Context LJFF;
    public final String LJI;

    public C1243090iLQ(Context context, int i, List list, String str) {
        super(i, list);
        this.LJFF = context;
        this.LJI = str;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 96));
        InterfaceC833580WgD interfaceC833580WgD = ScenesDetector.LJI;
        if (interfaceC833580WgD != null) {
            interfaceC833580WgD.LIZ(new ALambdaS911S0100000_27(this, 11));
        }
    }
}
