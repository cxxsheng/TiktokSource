package X;

import android.app.Activity;
import android.os.Bundle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ec.host.api.user.IECHostUserService;
import com.bytedance.android.ecom.service_annotation.ServiceDefaultImpl;
import io.reactivex.Observable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ServiceDefaultImpl
/* renamed from: X.0O7Y, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O7Y implements IECHostUserService {
    @Override // com.bytedance.android.ec.host.api.user.IECHostUserService
    public final String getAccessToken() {
        return "";
    }

    @Override // com.bytedance.android.ec.host.api.user.IECHostUserService
    public final String getCurrentSecUserId() {
        return "";
    }

    @Override // com.bytedance.android.ec.host.api.user.IECHostUserService
    public final String getCurrentUserId() {
        return "";
    }

    @Override // com.bytedance.android.ec.host.api.user.IECHostUserService
    public final long getHostUid() {
        return 0L;
    }

    @Override // com.bytedance.android.ec.host.api.user.IECHostUserService
    public final String getUserToken() {
        return null;
    }

    @Override // com.bytedance.android.ec.host.api.user.IECHostUserService
    public final boolean isLogin() {
        return false;
    }

    @Override // com.bytedance.android.ec.host.api.user.IECHostUserService
    public final Observable<Boolean> observeCurrentUserLogin() {
        return null;
    }

    @Override // com.bytedance.android.ec.host.api.user.IECHostUserService
    public final Pair<MutableLiveData<Boolean>, Object> observeCurrentUserLoginStatus() {
        return null;
    }

    @Override // com.bytedance.android.ec.host.api.user.IECHostUserService
    public final Pair<LiveData<Boolean>, Object> observeUserStateChange(InterfaceC618530O7s interfaceC618530O7s) {
        return null;
    }

    @Override // com.bytedance.android.ec.host.api.user.IECHostUserService
    public final void removeUserChangeLister(Object obj) {
    }

    @Override // com.bytedance.android.ec.host.api.user.IECHostUserService
    public final void showLogin(Activity activity, String str, String str2, Bundle bundle, Function0<Unit> function0, Function0<Unit> function02) {
    }

    @Override // com.bytedance.android.ec.host.api.user.IECHostUserService
    public final void showLogin(Activity activity, String str, String str2, String str3, Function0<Unit> function0, Function0<Unit> function02) {
    }

    @Override // com.bytedance.android.ec.host.api.user.IECHostUserService
    public final void showLogin(Activity activity, String str, String str2, Function0<Unit> function0, Function0<Unit> function02) {
    }

    @Override // com.bytedance.android.ec.host.api.user.IECHostUserService
    public final boolean currentUserEnableAuthOpt(String ecSceneID, String sceneType) {
        Intrinsics.checkNotNullParameter(ecSceneID, "ecSceneID");
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        return false;
    }
}
