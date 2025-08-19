package com.bytedance.android.ec.adapter.api.browser;

import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import java.util.Map;

/* loaded from: classes7.dex */
public interface IExternalLiveHybridComponentAdapter {
    View getHybridView();

    View getImplView();

    String getUrl();

    void injectCrashMonitor(LifecycleOwner lifecycleOwner);

    void loadUrl(String str, Map<String, ? extends Object> map);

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

    public static final class DefaultImpls {
        public static void injectCrashMonitor(IExternalLiveHybridComponentAdapter iExternalLiveHybridComponentAdapter, LifecycleOwner lifecycleOwner) {
        }

        public static void registerCrashMonitor(IExternalLiveHybridComponentAdapter iExternalLiveHybridComponentAdapter) {
        }

        public static void unRegisterCrashMonitor(IExternalLiveHybridComponentAdapter iExternalLiveHybridComponentAdapter) {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void loadUrl$default(IExternalLiveHybridComponentAdapter iExternalLiveHybridComponentAdapter, String str, Map map, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    map = null;
                }
                iExternalLiveHybridComponentAdapter.loadUrl(str, map);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadUrl");
        }
    }
}
