package X;

import O.O;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.property.AVPreferences;
import com.ss.android.ugc.aweme.shortvideo.AVApiImpl;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadSettingConfig;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.publish.AuthKeyApi;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lyw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1382910lyw {
    public static final Keva LIZ = Keva.getRepo("TOOLS_PUBLISH_REPO_NAME");
    public static volatile UploadAuthKeyConfig LIZIZ;

    static {
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.0lyy
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "AuthKeyCenter";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (z) {
                    if (i == 1 || i == 3 || i == 2) {
                        Keva keva = C1382910lyw.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("account change type: => ");
                        sb.append(i);
                        C1382910lyw.LJ(StringBuilderCache.release(sb));
                        C1382910lyw.LIZIZ = null;
                    }
                }
            }
        });
    }

    public static String LIZIZ() {
        String uid;
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser == null || (uid = curUser.getUid()) == null) {
            return "";
        }
        return uid;
    }

    public static void LIZLLL() {
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UPLOAD_AUTH_KEY_CONFIG");
        sb.append(LIZIZ());
        keva.erase(StringBuilderCache.release(sb));
        LIZIZ = null;
    }

    @JvmStatic
    public static final String LIZ() {
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UPLOAD_AUTH_KEY_CONFIG");
        sb.append(LIZIZ());
        String string = keva.getString(StringBuilderCache.release(sb), "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static void LIZJ() {
        Object objFromJson;
        if (LIZIZ == null) {
            String strLIZ = LIZ();
            LJ(O.C("restore serializedAuthKey:", strLIZ));
            Gson gson = C2268221DjV.LIZ().LJJLIIIJLJLI().getGson();
            if (strLIZ != null && strLIZ.length() != 0) {
                try {
                    objFromJson = gson.fromJson(strLIZ, UploadAuthKeyConfig.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.pu.aut71", "res7", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            } else {
                objFromJson = null;
            }
            LIZIZ = (UploadAuthKeyConfig) objFromJson;
        }
    }

    public static void LJ(String str) {
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AuthKeyCenter ");
        sb.append(str);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
    }

    public static void LJFF(final Function1 function1, final Function2 function2) {
        LJ("realRequestAuthKey");
        String strLIZIZ = AVApiImpl.LIZ().LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAPI_URL_PREFIX_SI(...)");
        Observable<UploadAuthKeyConfig> uploadAuthKeyConfig = ((AuthKeyApi) CreativeNetworkFactory.LIZ(strLIZIZ, AuthKeyApi.class, 1301, null)).getUploadAuthKeyConfig(new LinkedHashMap<>());
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            uploadAuthKeyConfig = uploadAuthKeyConfig.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(uploadAuthKeyConfig, "observeOn(...)");
        }
        uploadAuthKeyConfig.subscribe(new Observer<UploadAuthKeyConfig>() { // from class: X.0lyv
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                Keva keva = C1382910lyw.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("realRequestAuthKey onError ");
                sb.append(t2.getMessage());
                C1382910lyw.LJ(StringBuilderCache.release(sb));
                C1382910lyw.LIZJ();
                UploadAuthKeyConfig uploadAuthKeyConfig2 = C1382910lyw.LIZIZ;
                if (uploadAuthKeyConfig2 != null) {
                    LIZ(uploadAuthKeyConfig2, true);
                } else {
                    function1.invoke(t2);
                }
            }

            @Override // io.reactivex.Observer
            public final void onNext(UploadAuthKeyConfig uploadAuthKeyConfig2) {
                String str;
                UploadAuthKeyConfig config = uploadAuthKeyConfig2;
                Intrinsics.checkNotNullParameter(config, "config");
                Keva keva = C1382910lyw.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("realRequestAuthKey onSuccess LogId:");
                BaseResponse.ServerTimeExtra serverTimeExtra = config.extra;
                if (serverTimeExtra != null) {
                    str = serverTimeExtra.logid;
                } else {
                    str = null;
                }
                sb.append(str);
                C1382910lyw.LJ(StringBuilderCache.release(sb));
                config.g = System.currentTimeMillis();
                C2268221DjV.LIZ().getApplicationService().getClass();
                config.h = AppContextManager.INSTANCE.getVersionCode();
                LIZ(config, false);
            }

            public final void LIZ(UploadAuthKeyConfig config, boolean z) {
                Intrinsics.checkNotNullParameter(config, "config");
                function2.invoke(config, Boolean.valueOf(z));
                Keva keva = C1382910lyw.LIZ;
                C1382910lyw.LIZIZ = config;
                String json = GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), config);
                Keva keva2 = C1382910lyw.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("UPLOAD_AUTH_KEY_CONFIG");
                sb.append(C1382910lyw.LIZIZ());
                keva2.storeString(StringBuilderCache.release(sb), json);
            }
        });
    }

    public static final void LJIIIIZZ(Function1<? super UploadAuthKeyConfig, Unit> function1, UploadAuthKeyConfig uploadAuthKeyConfig, boolean z) {
        String str;
        boolean z2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("innerOnSuccess isFromCache:");
        sb.append(z);
        sb.append(" logId:");
        BaseResponse.ServerTimeExtra serverTimeExtra = uploadAuthKeyConfig.extra;
        if (serverTimeExtra != null) {
            str = serverTimeExtra.logid;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(" videoConfig:");
        sb.append(uploadAuthKeyConfig.a);
        sb.append(" settingConfig:");
        sb.append(uploadAuthKeyConfig.b);
        LJ(StringBuilderCache.release(sb));
        function1.invoke(uploadAuthKeyConfig);
        UploadSettingConfig uploadSettingConfig = uploadAuthKeyConfig.b;
        if (uploadSettingConfig != null) {
            C701690RXo.LJ().LJIIIZ = uploadSettingConfig.p;
            AVPreferences aVPreferencesLJIJJLI = C2268221DjV.LIZ().LJIJJLI();
            boolean z3 = false;
            if (uploadSettingConfig.b == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            aVPreferencesLJIJJLI.setEnablePreUpload(z2);
            C2268221DjV.LIZ().LJIJJLI().setPreUploadEncryptionMode(uploadSettingConfig.c);
            AVPreferences aVPreferencesLJIJJLI2 = C2268221DjV.LIZ().LJIJJLI();
            if (uploadSettingConfig.a == 0) {
                z3 = true;
            }
            aVPreferencesLJIJJLI2.setWatermarkHardcode(z3);
            AVPreferences aVPreferencesLJIJJLI3 = C2268221DjV.LIZ().LJIJJLI();
            String json = GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), uploadAuthKeyConfig);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            aVPreferencesLJIJJLI3.setSdkV4AuthKey(json);
            return;
        }
        C701690RXo.LJ().LJIIIZ = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00f8  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJI(kotlin.jvm.functions.Function1 r9, kotlin.jvm.functions.Function1 r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1382910lyw.LJI(kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, boolean):void");
    }
}
