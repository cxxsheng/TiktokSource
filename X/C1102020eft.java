package X;

import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.task.utils.ThreadPoolUtils;
import kotlin.jvm.internal.ALambdaS85S0210000_25;

/* renamed from: X.0eft, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1102020eft<T> implements Observer {
    public final /* synthetic */ C1102010efs a;
    public final /* synthetic */ boolean b;

    public C1102020eft(C1102010efs c1102010efs, boolean z) {
        this.a = c1102010efs;
        this.b = z;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS85S0210000_25 aLambdaS85S0210000_25 = new ALambdaS85S0210000_25(this.a, (C1104270ejW) obj, this.b, 0);
        threadPoolUtils.getClass();
        ThreadPoolUtils.LIZJ(aLambdaS85S0210000_25);
    }
}
