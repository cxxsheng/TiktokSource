package X;

import android.view.View;
import com.bytedance.android.live.revenue.platform.hybrid.api.HybridType;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Zj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21092817Zj implements C17NE<View> {
    public final HybridType a = HybridType.LYNX;
    public final View b;
    public final /* synthetic */ C21092917Zk c;

    @Override // X.C17NE
    public final View getHybridView() {
        return this.b;
    }

    @Override // X.C17NE
    public final HybridType jq0() {
        return this.a;
    }

    @Override // X.C17NE, io.reactivex.disposables.Disposable
    public final void dispose() {
        this.c.c.dispose();
    }

    @Override // X.C17NE, io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.c.c.isDisposed();
    }

    @Override // X.C17NE
    public final void load() {
        load(null, null);
    }

    @Override // X.C17NE
    public final void load(String str) {
        load(str, null);
    }

    @Override // X.C17NE
    public final void updateGlobalProps(Map<String, ? extends Object> map) {
        this.c.c.updateGlobalProps(map);
    }

    public final void LIZ(Map<String, ? extends Object> map) {
        this.c.c.load(null, map);
    }

    @Override // X.C17NE
    public final void updateData(Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.c.c.updateData(data);
    }

    public C21092817Zj(C21092917Zk c21092917Zk) {
        this.c = c21092917Zk;
        c21092917Zk.c.getContainerId();
        this.b = c21092917Zk.c.Md();
    }

    @Override // X.C17NE
    public final void updateScreenMetrics(int i, int i2) {
        this.c.c.updateScreenMetrics(i, i2);
    }

    @Override // X.C17NE
    public final void load(String str, Map<String, ? extends Object> map) {
        this.c.c.load(str, map);
    }

    @Override // X.C17NE, X.InterfaceC1641160shT
    public final void registerMethod(String name, BaseStatelessMethod<?, ?> method) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        this.c.c.registerMethod(name, method);
    }

    @Override // X.C17NE, X.InterfaceC1641160shT
    public final void sendJsEvent(String name, Object data) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(data, "data");
        this.c.c.sendJsEvent(name, data);
    }

    @Override // X.C17NE, X.InterfaceC1641160shT
    public final void registerMethod(String name, BaseStatefulMethod.Provider methodProvider) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(methodProvider, "methodProvider");
        this.c.c.registerMethod(name, methodProvider);
    }
}
