package com.bytedance.android.ec.sdk.helper;

import X.InterfaceC618530O7s;
import android.app.Activity;
import android.os.Bundle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ec.host.api.user.IECHostUserService;
import io.reactivex.Observable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECUserService implements IECHostUserService {
    public static final ECUserService INSTANCE = new ECUserService();

    private final IECHostUserService getService() {
        return ECBaseHostService.INSTANCE.getIECHostUserService();
    }

    @Override // com.bytedance.android.ec.host.api.user.IECHostUserService
    public String getAccessToken() {
        return getService().getAccessToken();
    }

    @Override // com.bytedance.android.ec.host.api.user.IECHostUserService
    public String getCurrentSecUserId() {
        return getService().getCurrentSecUserId();
    }

    @Override // com.bytedance.android.ec.host.api.user.IECHostUserService
    public String getCurrentUserId() {
        return getService().getCurrentUserId();
    }

    @Override // com.bytedance.android.ec.host.api.user.IECHostUserService
    public long getHostUid() {
        return getService().getHostUid();
    }

    @Override // com.bytedance.android.ec.host.api.user.IECHostUserService
    public String getUserToken() {
        return getService().getUserToken();
    }

    @Override // com.bytedance.android.ec.host.api.user.IECHostUserService
    public boolean isLogin() {
        return getService().isLogin();
    }

    @Override // com.bytedance.android.ec.host.api.user.IECHostUserService
    public Observable<Boolean> observeCurrentUserLogin() {
        return getService().observeCurrentUserLogin();
    }

    @Override // com.bytedance.android.ec.host.api.user.IECHostUserService
    public Pair<MutableLiveData<Boolean>, Object> observeCurrentUserLoginStatus() {
        return getService().observeCurrentUserLoginStatus();
    }

    @Override // com.bytedance.android.ec.host.api.user.IECHostUserService
    public void removeUserChangeLister(Object obj) {
        getService().removeUserChangeLister(obj);
    }

    @Override // com.bytedance.android.ec.host.api.user.IECHostUserService
    public Pair<LiveData<Boolean>, Object> observeUserStateChange(InterfaceC618530O7s interfaceC618530O7s) {
        return getService().observeUserStateChange(interfaceC618530O7s);
    }

    @Override // com.bytedance.android.ec.host.api.user.IECHostUserService
    public boolean currentUserEnableAuthOpt(String ecSceneID, String sceneType) {
        Intrinsics.checkNotNullParameter(ecSceneID, "ecSceneID");
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        return getService().currentUserEnableAuthOpt(ecSceneID, sceneType);
    }

    @Override // com.bytedance.android.ec.host.api.user.IECHostUserService
    public void showLogin(Activity activity, String enterFrom, String enterMethod, Function0<Unit> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        getService().showLogin(activity, enterFrom, enterMethod, function0, function02);
    }

    @Override // com.bytedance.android.ec.host.api.user.IECHostUserService
    public void showLogin(Activity activity, String enterFrom, String enterMethod, String source, Function0<Unit> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(source, "source");
        getService().showLogin(activity, enterFrom, enterMethod, source, function0, function02);
    }

    @Override // com.bytedance.android.ec.host.api.user.IECHostUserService
    public void showLogin(Activity activity, String enterFrom, String enterMethod, Bundle bundle, Function0<Unit> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        getService().showLogin(activity, enterFrom, enterMethod, bundle, function0, function02);
    }
}
