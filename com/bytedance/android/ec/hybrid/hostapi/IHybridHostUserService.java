package com.bytedance.android.ec.hybrid.hostapi;

import android.app.Activity;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public interface IHybridHostUserService {
    void LIZ(Object obj);

    void LIZIZ();

    Pair<MutableLiveData<Boolean>, Object> LIZJ();

    Pair LIZLLL(DataEngineMap.UserChangeListener userChangeListener);

    void LJ(Activity activity, String str, String str2, Bundle bundle, Function0<Unit> function0, Function1<? super String, Unit> function1);

    String getAccessToken();

    String getCurrentSecUserId();

    String getCurrentUserId();

    boolean isLogin();
}
