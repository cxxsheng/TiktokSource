package X;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.provider.Settings;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.api.config.TokenEnum;
import com.ss.android.ugc.aweme.compliance.common.ComplianceManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TerminalTeenageManager$syncStatusToServer$1;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.settings.TerminalTeenageExp;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

@Deprecated(message = "重构中，谨慎使用")
/* renamed from: X.0kCu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1314690kCu {
    public static final C1314690kCu LIZ;
    public static volatile boolean LIZIZ;
    public static volatile boolean LIZJ;
    public static volatile int LIZLLL;
    public static volatile int LJ;
    public static final TransmitHandler LJFF;
    public static boolean LJI;

    static {
        C1314690kCu c1314690kCu = new C1314690kCu();
        LIZ = c1314690kCu;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TerminalTeenageManager_<clinit>_handler");
        LJFF = transmitHandler;
        c1314690kCu.LIZIZ(true);
    }

    public static int LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i = 0;
        try {
            i = Settings.Secure.getInt(context.getContentResolver(), "minors_mode_age_range", 0);
            return i;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tee.TerminalTeenageManager", "getMinorsModeAgeRange", "java/lang/Exception", ProfileManager.VERSION);
            return i;
        }
    }

    public static boolean LIZLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            boolean z = true;
            if (Settings.Secure.getInt(context.getContentResolver(), "minors_mode_enabled", 0) != 1) {
                z = false;
            }
            ALog.e("DeviceTeenageManager", "getMinorsModeState isOpen=" + z, new Throwable());
            return z;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tee.TerminalTeenageManager", "getMinorsModeState", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, kotlin.Unit] */
    public static void LJFF(int i) {
        if (LIZIZ && LJ != i) {
            LJ = i;
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                C1305620jyH c1305620jyH = C1305620jyH.LIZIZ;
                TeenUserSelf teenUserCopy = c1305620jyH.getTeenUserCopy();
                if (teenUserCopy != null) {
                    teenUserCopy.setAge(i);
                    c1305620jyH.updateCurrentUser(teenUserCopy);
                }
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
        }
    }

    public final void LIZIZ(boolean z) {
        final Context context = AppContextManager.INSTANCE.getApplicationContext();
        Intrinsics.checkNotNullParameter(context, "context");
        if (((Number) TerminalTeenageExp.LIZ.getValue()).intValue() > 0 && PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            try {
                if (Settings.Secure.getInt(context.getContentResolver(), "minors_mode", 0) == 1) {
                    if (z) {
                        if (LJI) {
                            return;
                        }
                        LJI = true;
                        final TransmitHandler transmitHandler = LJFF;
                        try {
                            final Uri uriFor = Settings.Secure.getUriFor("minors_mode_enabled");
                            LIZ(context.getContentResolver(), uriFor, new ContentObserver(transmitHandler) { // from class: X.0kCt
                                public AsyncContext _async_context;

                                @Override // android.database.ContentObserver
                                public final void onChange(boolean z2, Uri uri) {
                                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                                    try {
                                        LIZ(uri);
                                    } finally {
                                        CallbackContextCarrier.restore(zReplay);
                                    }
                                }

                                public final void LIZ(Uri uri) {
                                    if (Intrinsics.areEqual(uriFor, uri)) {
                                        C1314690kCu.LIZ.LIZIZ(false);
                                        C1314690kCu.LIZIZ = C1314690kCu.LIZLLL(context);
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("startWatchingMinorsModeState newState=");
                                        sb.append(C1314690kCu.LIZIZ);
                                        ALog.i("DeviceTeenageManager", StringBuilderCache.release(sb));
                                    }
                                }
                            });
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tee.TerminalTeenageManager", "startWatchingMinorsModeState", "java/lang/Exception", ProfileManager.VERSION);
                            ALog.e("DeviceTeenageManager", e);
                        }
                        final TransmitHandler transmitHandler2 = LJFF;
                        try {
                            final Uri uriFor2 = Settings.Secure.getUriFor("minors_mode_age_range");
                            LIZ(context.getContentResolver(), uriFor2, new ContentObserver(transmitHandler2) { // from class: X.0kCv
                                public AsyncContext _async_context;

                                @Override // android.database.ContentObserver
                                public final void onChange(boolean z2, Uri uri) {
                                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                                    try {
                                        LIZ(uri, z2);
                                    } finally {
                                        CallbackContextCarrier.restore(zReplay);
                                    }
                                }

                                public final void LIZ(Uri uri, boolean z2) {
                                    if (Intrinsics.areEqual(uriFor2, uri)) {
                                        C1314690kCu c1314690kCu = C1314690kCu.LIZ;
                                        C1314690kCu.LIZLLL = C1314690kCu.LIZJ(context);
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("startWatchingMinorsModeAgeRange newRange=");
                                        sb.append(C1314690kCu.LIZLLL);
                                        sb.append(", selfChange=");
                                        sb.append(z2);
                                        ALog.i("DeviceTeenageManager", StringBuilderCache.release(sb));
                                        C1314690kCu.LJFF(C1314690kCu.LIZLLL);
                                    }
                                }
                            });
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com6.pro1.tee.TerminalTeenageManager", "startWatchingMinorsModeAgeRange", "java/lang/Exception", ProfileManager.VERSION);
                            ALog.e("DeviceTeenageManager", e2);
                        }
                    }
                    LIZIZ = LIZLLL(context);
                    LIZLLL = LIZJ(context);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("DeviceTeenageManager deviceMinorsModeState=");
                    sb.append(LIZIZ);
                    sb.append(", deviceMinorAge=");
                    sb.append(LIZLLL);
                    ALog.i("DeviceTeenageManager", StringBuilderCache.release(sb));
                    LJFF(LIZLLL);
                    synchronized (this) {
                        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new TerminalTeenageManager$syncStatusToServer$1(null), 3, null);
                        ComplianceManager complianceManager = ComplianceManager.LIZ;
                        ComplianceManager.LIZ(new C858660XfZ(TokenEnum.REGET_SETTINGS_AFTER_LOGIN).LIZJ(), new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.compliance.protection.teenmode.TerminalTeenageManager$updateTeenModeStatus$1$1
                            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                            public final int triggerType() {
                                return 0;
                            }
                        });
                    }
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com6.pro1.tee.TerminalTeenageManager", "supportMinorsMode", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static void LJ(Activity activity, final Function1 callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intent intent = new Intent("com.android.action.PARENTAL_CREDENTIAL_AUTHENTICATE");
        TokenCert tokenCertWith = TokenCert.Companion.with("bpea-teen-intent-ternimal-check");
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0kCz
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                Bundle data = msg.getData();
                Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
                int i = data.getInt("key_authentication_type");
                int i2 = data.getInt("key_authentication_result_code");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("launchCredentialConfirmController resultCode=");
                sb.append(i2);
                sb.append(", type=");
                sb.append(i);
                ALog.i("DeviceTeenageManager", StringBuilderCache.release(sb));
                C1314690kCu c1314690kCu = C1314690kCu.LIZ;
                if (i2 == 100) {
                    callback.invoke(Boolean.TRUE);
                    return;
                }
                if (i2 == 101) {
                    callback.invoke(Boolean.FALSE);
                    return;
                }
                if (i2 == 102) {
                    callback.invoke(Boolean.FALSE);
                    String string = data.getString("key_authentication_message");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("RESULT_ERROR error=");
                    sb2.append(string);
                    sb2.append(", resultCode=");
                    sb2.append(i2);
                    ALog.i("DeviceTeenageManager", StringBuilderCache.release(sb2));
                    return;
                }
                if (i2 != 103) {
                    return;
                }
                String string2 = data.getString("key_authentication_message");
                callback.invoke(Boolean.FALSE);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("RESULT_HELP help=");
                sb3.append(string2);
                sb3.append(", resultCode=");
                sb3.append(i2);
                ALog.i("DeviceTeenageManager", StringBuilderCache.release(sb3));
            }
        };
        QmiHandler.setName2(transmitHandler, "TerminalTeenageManager_launchCredentialConfirmController");
        intent.putExtra("key_authentication_messenger", new Messenger(transmitHandler));
        AppJumpEntry.startActivityForResultByActCompat(activity, intent, 999, null, tokenCertWith);
    }

    public static void LIZ(ContentResolver contentResolver, Uri uri, ContentObserver contentObserver) {
        CallbackContextCarrier.captureAndSet(contentObserver);
        if (!HeliosOptimize.shouldSkip(100600, contentResolver)) {
            Object[] objArr = {uri, Boolean.FALSE, contentObserver};
            if (!HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
                extraInfo.setHashTokenValue(-1026934225);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        contentResolver.registerContentObserver(uri, false, contentObserver);
    }
}
