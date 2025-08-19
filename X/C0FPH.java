package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.compliance.business.recommend.model.IPrivacySettingApi;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import io.reactivex.Observable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FPH, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FPH {
    public static final /* synthetic */ C0FPH LIZ = new C0FPH();
    public static final IPrivacySettingApi LIZIZ;

    static {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(IPrivacySettingApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZIZ = (IPrivacySettingApi) objCreate;
    }

    public static Observable LIZ(IBDNetworkTagContextProvider provider, boolean z, int i) {
        String str;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (z) {
            str = "on";
        } else {
            str = "off";
        }
        try {
            objCreateFailure = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(provider).second;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.bu.rec2.mo.ipr2", "popri4set", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = "";
        }
        String str2 = (String) objCreateFailure;
        IPrivacySettingApi iPrivacySettingApi = LIZIZ;
        Intrinsics.checkNotNull(str2);
        return iPrivacySettingApi.postPrivacySetting(str2, i, str);
    }
}
