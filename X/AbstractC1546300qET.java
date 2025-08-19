package X;

import android.view.View;
import com.bytedance.android.annie.card.base.BaseHybridComponent;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qET, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1546300qET<VIEW extends View> extends C1546310qEU<VIEW> {
    public static final /* synthetic */ int d = 0;
    public final BaseHybridComponent c;

    @Override // X.C1546310qEU, X.C17NE
    public final VIEW getHybridView() {
        return (VIEW) this.c.getHybridView();
    }

    @Override // X.C1546310qEU, X.C17NE
    public final void updateGlobalProps(Map<String, ? extends Object> map) {
        this.c.updateGlobalProps(map);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1546300qET(BaseHybridComponent originalComponent) {
        super(originalComponent);
        Intrinsics.checkNotNullParameter(originalComponent, "originalComponent");
        this.c = originalComponent;
    }

    @Override // X.C1546310qEU, X.C17NE
    public final void updateData(Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.c.updateData(data);
    }

    @Override // X.C1546310qEU, X.C17NE
    public final void updateScreenMetrics(int i, int i2) {
        this.c.updateScreenMetrics(i, i2);
    }

    @Override // X.C1546310qEU, X.C17NE, X.InterfaceC1641160shT
    public final void registerMethod(String name, BaseStatefulMethod.Provider methodProvider) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(methodProvider, "methodProvider");
        this.c.registerMethod(name, methodProvider);
    }

    @Override // X.C1546310qEU, X.C17NE, X.InterfaceC1641160shT
    public final void registerMethod(String name, BaseStatelessMethod<?, ?> method) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        this.c.registerMethod(name, method);
    }
}
