package com.bytedance.android.ec.adapter.api.browser;

import android.view.View;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import java.util.Map;

/* loaded from: classes7.dex */
public interface IExternalAnnieComponent {
    View getHybridView();

    void load(String str, Map<String, ? extends Object> map);

    void registerMethod(String str, BaseStatefulMethod.Provider provider);

    <P, R> void registerMethod(String str, BaseStatelessMethod<P, R> baseStatelessMethod);

    void release();

    <T> void sendJsEvent(String str, T t2);

    void updateData(Map<String, ? extends Object> map);
}
