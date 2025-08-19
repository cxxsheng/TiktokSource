package X;

import android.view.View;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import io.reactivex.disposables.Disposable;
import java.util.Map;

/* renamed from: X.17Zl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21093017Zl extends Disposable {
    View Md();

    String getContainerId();

    void load(String str, Map<String, ? extends Object> map);

    void registerMethod(String str, BaseStatefulMethod.Provider provider);

    void registerMethod(String str, BaseStatelessMethod<?, ?> baseStatelessMethod);

    void sendJsEvent(String str, Object obj);

    void updateData(Map<String, ? extends Object> map);

    void updateGlobalProps(Map<String, ? extends Object> map);

    void updateScreenMetrics(int i, int i2);
}
