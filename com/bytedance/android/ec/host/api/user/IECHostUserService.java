package com.bytedance.android.ec.host.api.user;

import X.InterfaceC618530O7s;
import android.app.Activity;
import android.os.Bundle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import io.reactivex.Observable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes7.dex */
public interface IECHostUserService {
    boolean currentUserEnableAuthOpt(String str, String str2);

    String getAccessToken();

    String getCurrentSecUserId();

    String getCurrentUserId();

    long getHostUid();

    String getUserToken();

    boolean isLogin();

    Observable<Boolean> observeCurrentUserLogin();

    Pair<MutableLiveData<Boolean>, Object> observeCurrentUserLoginStatus();

    Pair<LiveData<Boolean>, Object> observeUserStateChange(InterfaceC618530O7s interfaceC618530O7s);

    void removeUserChangeLister(Object obj);

    void showLogin(Activity activity, String str, String str2, Bundle bundle, Function0<Unit> function0, Function0<Unit> function02);

    void showLogin(Activity activity, String str, String str2, String str3, Function0<Unit> function0, Function0<Unit> function02);

    void showLogin(Activity activity, String str, String str2, Function0<Unit> function0, Function0<Unit> function02);
}
