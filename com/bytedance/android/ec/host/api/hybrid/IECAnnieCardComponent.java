package com.bytedance.android.ec.host.api.hybrid;

import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import java.util.Map;

/* loaded from: classes7.dex */
public interface IECAnnieCardComponent {
    View getHybridView();

    View getMView();

    void injectCrashMonitor(LifecycleOwner lifecycleOwner);

    void load(String str, Map<String, ? extends Object> map);

    void registerCrashMonitor();

    void registerMethod(String str, BaseStatefulMethod.Provider provider);

    <P, R> void registerMethod(String str, BaseStatelessMethod<P, R> baseStatelessMethod);

    void release();

    <T> void sendJsEvent(String str, T t2);

    void unRegisterCrashMonitor();

    void updateData(Map<String, ? extends Object> map);
}
