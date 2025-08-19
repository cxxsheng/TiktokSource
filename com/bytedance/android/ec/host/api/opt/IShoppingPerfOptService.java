package com.bytedance.android.ec.host.api.opt;

import X.InterfaceC1884030z1C;
import android.content.Context;
import com.bytedance.common.profilesdk.snapboost.ClassList;
import com.google.gson.Gson;
import java.util.List;

/* loaded from: classes53.dex */
public interface IShoppingPerfOptService {
    void closeAnimDelay();

    void forcePreloadTypeAdapter(Class<?> cls);

    void forcePreloadTypeAdapter(Class<?> cls, Gson gson);

    InterfaceC1884030z1C getEcHostDynamicOptConfig();

    <T> T getValue(String str, T t2, boolean z);

    boolean isECFontPreloadDelay();

    void openAnimDelay();

    boolean preloadClassListScatter(List<? extends ClassList> list);

    void requestBlockGc(Context context, long j);

    void requestBlockJitCompile(boolean z);

    void requestBlockJitGc(boolean z);

    void startBlockGc(String str);

    void stopBlockGc(String str);
}
