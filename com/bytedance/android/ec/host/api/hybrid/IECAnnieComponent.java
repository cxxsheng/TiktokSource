package com.bytedance.android.ec.host.api.hybrid;

import android.view.View;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import java.util.Map;

/* loaded from: classes48.dex */
public interface IECAnnieComponent {
    View getHybridView();

    void load(String str, Map<String, ? extends Object> map);

    <P, R> void registerMethod(String str, BaseStatelessMethod<P, R> baseStatelessMethod);

    void release();

    <T> void sendJsEvent(String str, T t2);
}
