package X;

import android.app.Application;
import android.content.SharedPreferences;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12Vo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19808912Vo implements C12WJ {
    public static final C19808912Vo LIZ = new C19808912Vo();

    @Override // X.C12WJ
    public final void onAppBackground() {
    }

    @Override // X.C12WJ
    public final void LIZIZ() {
        C0H8V.LIZIZ(new Runnable() { // from class: X.12Vv
            @Override // java.lang.Runnable
            public final void run() {
                SharedPreferences sharedPreferences;
                String string;
                C19807512Va c19807512VaLIZ;
                Object objCreateFailure;
                C12W1.LIZ.getClass();
                Application application = C12W1.LJIIL;
                Object obj = null;
                if (application != null && (sharedPreferences = KevaSpAopHook.getSharedPreferences(application, "sp_ad_open_appback", 0)) != null && (string = sharedPreferences.getString(ProfileManager.VERSION, null)) != null && (c19807512VaLIZ = C12VP.LIZ(string)) != null) {
                    try {
                        objCreateFailure = new JSONObject().putOpt(Scene.SCENE_SERVICE, "click_count").putOpt("duration", Long.valueOf(System.currentTimeMillis() - c19807512VaLIZ.LJFF)).putOpt("rit", C19809412Vt.LIZ(c19807512VaLIZ.LIZLLL.LJ));
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.ad.app65.mon.OpenAppBackLogWatcher", "dispatchStop$lambda$11", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (!Result.m1872isFailureimpl(objCreateFailure)) {
                        obj = objCreateFailure;
                    }
                    C19808612Vl.LJIIIZ("bdal_applink_pop_link", (JSONObject) obj);
                }
            }
        }, 0L);
    }

    @Override // X.C12WJ
    public final void onAppForeground() {
        SharedPreferences sharedPreferences;
        String string;
        SharedPreferences.Editor editorRemove;
        Object objCreateFailure;
        C12W1.LIZ.getClass();
        Application application = C12W1.LJIIL;
        if (application != null && (sharedPreferences = KevaSpAopHook.getSharedPreferences(application, "sp_ad_open_appback", 0)) != null && (string = sharedPreferences.getString(ProfileManager.VERSION, null)) != null) {
            C19807512Va c19807512VaLIZ = C12VP.LIZ(string);
            if (c19807512VaLIZ != null) {
                long j = C19810012Vz.LIZJ - c19807512VaLIZ.LJFF;
                if (j > TimeUnit.HOURS.toMillis(24L)) {
                    return;
                }
                try {
                    objCreateFailure = new JSONObject().putOpt("duration", Long.valueOf(j));
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.ad.app65.mon.OpenAppBackLogWatcher", "oappfor3", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                C12W1.LIZ.getClass();
                C12W1.LJIIJJI = null;
                C19808612Vl.LIZJ("open_appback", (JSONObject) objCreateFailure, c19807512VaLIZ);
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            if (editorEdit != null && (editorRemove = editorEdit.remove(ProfileManager.VERSION)) != null) {
                editorRemove.apply();
            }
        }
    }

    @Override // X.C12WJ
    public final void LIZ() {
        SharedPreferences sharedPreferences;
        String string;
        Object objCreateFailure;
        Object objCreateFailure2;
        String lowerCase;
        SharedPreferences.Editor editorRemove;
        C12W1.LIZ.getClass();
        Application application = C12W1.LJIIL;
        if (application != null && (sharedPreferences = KevaSpAopHook.getSharedPreferences(application, "sp_ad_open_appback", 0)) != null && (string = sharedPreferences.getString(ProfileManager.VERSION, null)) != null) {
            C19807512Va c19807512VaLIZ = C12VP.LIZ(string);
            if (c19807512VaLIZ != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    String str = Build.MANUFACTURER;
                    if (str != null) {
                        Locale locale = Locale.getDefault();
                        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
                        lowerCase = str.toLowerCase(locale);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                    } else {
                        lowerCase = null;
                    }
                    objCreateFailure = jSONObject.putOpt("manufacturer", lowerCase).putOpt("duration", Long.valueOf(System.currentTimeMillis() - c19807512VaLIZ.LJFF));
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.ad.app65.mon.OpenAppBackLogWatcher", "dispatchOnlyPause", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                JSONObject jSONObject2 = (JSONObject) objCreateFailure;
                try {
                    objCreateFailure2 = new JSONObject().putOpt(Scene.SCENE_SERVICE, "click_to_cancel").putOpt("duration", Long.valueOf(System.currentTimeMillis() - c19807512VaLIZ.LJFF)).putOpt("rit", C19809412Vt.LIZ(c19807512VaLIZ.LIZLLL.LJ));
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.ad.app65.mon.OpenAppBackLogWatcher", "dispatchOnlyPause", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                if (Result.m1872isFailureimpl(objCreateFailure2)) {
                    objCreateFailure2 = null;
                }
                C12W1.LIZ.getClass();
                C12W1.LJIIJJI = null;
                C19808612Vl.LIZJ("intercept_pop", jSONObject2, c19807512VaLIZ);
                C19808612Vl.LJIIIZ("bdal_applink_pop_link", (JSONObject) objCreateFailure2);
                C12WZ c12wz = C12W1.LJIIJ;
                if (c12wz != null) {
                    c12wz.onIntercept();
                }
                C12W1.LJIIJ = null;
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            if (editorEdit != null && (editorRemove = editorEdit.remove(ProfileManager.VERSION)) != null) {
                editorRemove.apply();
            }
        }
    }

    public static void LIZJ(C19807512Va nativeAppLinkModel) {
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit;
        Intrinsics.checkNotNullParameter(nativeAppLinkModel, "nativeAppLinkModel");
        C12W1.LIZ.getClass();
        Application application = C12W1.LJIIL;
        if (application != null && (sharedPreferences = KevaSpAopHook.getSharedPreferences(application, "sp_ad_open_appback", 0)) != null && (editorEdit = sharedPreferences.edit()) != null) {
            editorEdit.putString(ProfileManager.VERSION, nativeAppLinkModel.toString()).apply();
        }
    }
}
