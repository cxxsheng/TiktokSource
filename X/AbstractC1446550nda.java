package X;

import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.broadcast.model.PreInitState;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0nda, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1446550nda extends C1627510sLS {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final CompositeDisposable b = new CompositeDisposable();
    public final C951570alE c = C1606420rnR.LIZ(this, PreInitState.DISABLE, AFLambdaS390S0000000_32.get$arr$(332));
    public long d;

    public abstract void al1(PreviewWidgetContext previewWidgetContext);

    public abstract void bl1(PreviewSourceParam previewSourceParam);

    public abstract void cl1();

    public abstract void el1(Function1 function1, String str, Function0 function0);

    public abstract void fl1();

    public final InterfaceC1162204Zt<PreInitState> dl1() {
        return (InterfaceC1162204Zt) this.c.LIZ(this, e[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AbstractC1446550nda.class, "preInitContextState", "getPreInitContextState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        e = new KProperty[]{propertyReference1Impl};
    }

    public final boolean Zk1(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        return this.b.add(disposable);
    }
}
