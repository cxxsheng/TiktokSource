package com.bytedance.android.ec.host.api.hybrid;

import android.view.View;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import java.util.Map;

/* loaded from: classes7.dex */
public interface IECLiveHybridComponent {

    public static final class DefaultImpls {
        public static void registerCrashMonitor(IECLiveHybridComponent iECLiveHybridComponent) {
        }

        public static void unRegisterCrashMonitor(IECLiveHybridComponent iECLiveHybridComponent) {
        }
    }

    View getHybridView();

    View getImplView();

    void loadUrl(String str);

    void registerAnnieXMethod(MethodFinder methodFinder);

    void registerCrashMonitor();

    void registerMethod(String str, BaseStatefulMethod.Provider provider);

    <P, R> void registerMethod(String str, BaseStatelessMethod<P, R> baseStatelessMethod);

    void release();

    void reload();

    void renderTemplate(String str, Map<String, ? extends Object> map);

    <T> void sendJsEvent(String str, T t2);

    void unRegisterCrashMonitor();

    void updateBusinessGlobalProps(Map<String, ? extends Object> map);

    void updateData(Map<String, ? extends Object> map);

    void updateData(Map<String, ? extends Object> map, boolean z, String str);
}
