package X;

import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;

/* renamed from: X.0shT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1641160shT {
    void registerMethod(String str, BaseStatefulMethod.Provider provider);

    void registerMethod(String str, BaseStatelessMethod<?, ?> baseStatelessMethod);

    void sendJsEvent(String str, Object obj);
}
