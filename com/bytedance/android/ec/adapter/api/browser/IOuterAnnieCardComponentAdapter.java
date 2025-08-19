package com.bytedance.android.ec.adapter.api.browser;

import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import java.util.Map;

/* loaded from: classes26.dex */
public interface IOuterAnnieCardComponentAdapter {

    public static final class DefaultImpls {
        public static void injectCrashMonitor(IOuterAnnieCardComponentAdapter iOuterAnnieCardComponentAdapter, LifecycleOwner lifecycleOwner) {
        }

        public static void registerCrashMonitor(IOuterAnnieCardComponentAdapter iOuterAnnieCardComponentAdapter) {
        }

        public static void unRegisterCrashMonitor(IOuterAnnieCardComponentAdapter iOuterAnnieCardComponentAdapter) {
        }
    }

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
