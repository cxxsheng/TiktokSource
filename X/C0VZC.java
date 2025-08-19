package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.TTAccountConfig;
import com.ss.android.account.TTAccountInit;
import com.ss.android.token.TokenGuardTemporarySettings;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VZC, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VZC {
    public volatile String LIZ;
    public volatile Set<String> LIZIZ;
    public final Object LIZJ = new Object();

    public final void LIZ() {
        Context applicationContext;
        TokenGuardTemporarySettings.LIZJ.getClass();
        TTAccountConfig tTAccountConfig = TTAccountInit.LIZIZ;
        if (tTAccountConfig != null) {
            applicationContext = tTAccountConfig.getApplicationContext();
        } else {
            applicationContext = null;
        }
        if (applicationContext == null) {
            C0VYC.LIZIZ("TokenGuardTemporarySettings", "Context is null, unable to save temporary settings");
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(applicationContext, "token_temporary_settings", 0).edit();
            editorEdit.putString("config_version", this.LIZ);
            editorEdit.putStringSet("need_sign_paths", CollectionsKt___CollectionsKt.toSet(this.LIZIZ));
            editorEdit.apply();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.tok2.TokenGuardTemporarySettings$Storage", "saveToStorage", "java/lang/Exception", ProfileManager.VERSION);
            C0VYC.LIZJ("TokenGuardTemporarySettings", "saveToStorage error", e);
        }
    }

    public C0VZC(Context context) {
        Object objCreateFailure;
        Object objCreateFailure2;
        this.LIZIZ = C449301iC.LIZ();
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "token_temporary_settings", 0);
        try {
            objCreateFailure = sharedPreferences.getString("config_version", null);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.tok2.TokenGuardTemporarySettings$Storage", "loadFromStorage", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        this.LIZ = (String) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure);
        try {
            Set<String> stringSet = sharedPreferences.getStringSet("need_sign_paths", C449301iC.LIZ());
            if (stringSet == null) {
                Intrinsics.throwNpe();
            }
            objCreateFailure2 = CollectionsKt___CollectionsKt.toMutableSet(stringSet);
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.tok2.TokenGuardTemporarySettings$Storage", "loadFromStorage", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        this.LIZIZ = (Set) (Result.m1872isFailureimpl(objCreateFailure2) ? C449301iC.LIZ() : objCreateFailure2);
    }
}
