package X;

import android.app.Application;
import com.bytedance.env.api.EnvConfig;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hpV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1223300hpV {
    public static final /* synthetic */ int LIZ = 0;

    public static Application LIZ() {
        Application application = ApplicationHolder.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        return application;
    }

    public static User LIZJ() {
        return AccountService.LIZLLL().userService().getCurUser();
    }

    public static EnvConfig LIZIZ() {
        EnvConfig envConfig = ((LocalTestApi) ServiceManager.get().getService(LocalTestApi.class)).getEnvConfig();
        Intrinsics.checkNotNullExpressionValue(envConfig, "getEnvConfig(...)");
        return envConfig;
    }
}
