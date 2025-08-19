package X;

import android.view.View;
import com.bytedance.android.live.revenue.platform.hybrid.api.HybridType;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import io.reactivex.disposables.Disposable;
import java.util.Map;

/* renamed from: X.17NE, reason: invalid class name */
/* loaded from: classes39.dex */
public interface C17NE<VIEW extends View> extends InterfaceC1641160shT, Disposable {
    @Override // io.reactivex.disposables.Disposable
    void dispose();

    VIEW getHybridView();

    @Override // io.reactivex.disposables.Disposable
    boolean isDisposed();

    HybridType jq0();

    void load();

    void load(String str);

    void load(String str, Map<String, ? extends Object> map);

    @Override // X.InterfaceC1641160shT
    void registerMethod(String str, BaseStatefulMethod.Provider provider);

    @Override // X.InterfaceC1641160shT
    void registerMethod(String str, BaseStatelessMethod<?, ?> baseStatelessMethod);

    @Override // X.InterfaceC1641160shT
    void sendJsEvent(String str, Object obj);

    void updateData(Map<String, ? extends Object> map);

    void updateGlobalProps(Map<String, ? extends Object> map);

    void updateScreenMetrics(int i, int i2);
}
