package X;

import android.view.View;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.live.revenue.platform.hybrid.api.HybridType;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qEU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1546310qEU<VIEW extends View> extends AbstractC1546330qEW implements C17NE<VIEW> {
    public final IHybridComponent b;

    @Override // X.AbstractC1546330qEW
    public final void LIZ() {
        this.b.release();
    }

    @Override // X.C17NE
    public final void load() {
        load(null, null);
    }

    public VIEW getHybridView() {
        VIEW view = (VIEW) this.b.getHybridView();
        if (!(view instanceof View)) {
            return null;
        }
        return view;
    }

    @Override // X.C17NE
    public HybridType jq0() {
        int i = C1546290qES.LIZ[this.b.hybridType().ordinal()];
        if (i != 1) {
            if (i == 2) {
                return HybridType.LYNX;
            }
            throw new NoWhenBranchMatchedException();
        }
        return HybridType.H5;
    }

    public void updateGlobalProps(Map<String, ? extends Object> map) {
        this.b.updateGlobalProps(map);
    }

    public C1546310qEU(IHybridComponent originalIComponent) {
        Intrinsics.checkNotNullParameter(originalIComponent, "originalIComponent");
        this.b = originalIComponent;
    }

    public void updateData(Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.b.updateData(data);
    }

    @Override // X.C17NE
    public final void load(String str) {
        load(str, null);
    }

    @Override // X.C17NE
    public final void load(String str, Map<String, ? extends Object> map) {
        this.b.load(str, map);
    }

    public void registerMethod(String name, BaseStatefulMethod.Provider methodProvider) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(methodProvider, "methodProvider");
        this.b.registerMethod(name, methodProvider);
    }

    @Override // X.C17NE, X.InterfaceC1641160shT
    public final void sendJsEvent(String name, Object data) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(data, "data");
        this.b.sendJsEvent(name, data);
    }

    public void updateScreenMetrics(int i, int i2) {
        "not implemented".toString();
        throw new IllegalStateException("not implemented");
    }

    public void registerMethod(String name, BaseStatelessMethod<?, ?> method) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        this.b.registerMethod(name, method);
    }
}
