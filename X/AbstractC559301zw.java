package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01zw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC559301zw<T> {
    public final String LIZ;
    public final T LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;

    public final synchronized T LIZJ() {
        return LIZIZ();
    }

    public final Keva LIZ() {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(AppContextManager.INSTANCE.getApplicationContext(), this.LIZJ, this.LIZLLL);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp, "getRepoFromSp(...)");
        return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp;
    }

    public final T LIZIZ() {
        Comparable comparableValueOf;
        Object objCreateFailure;
        T t2 = this.LIZIZ;
        Object obj = null;
        if (t2 instanceof Boolean) {
            comparableValueOf = (T) Boolean.valueOf(LIZ().getBoolean(this.LIZ, ((Boolean) this.LIZIZ).booleanValue()));
        } else if (t2 instanceof String) {
            comparableValueOf = LIZ().getString(this.LIZ, (String) this.LIZIZ);
            Intrinsics.checkNotNull(comparableValueOf, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.dsp.common.BaseConfig");
        } else if (t2 instanceof Integer) {
            comparableValueOf = Integer.valueOf(LIZ().getInt(this.LIZ, ((Number) this.LIZIZ).intValue()));
        } else if (t2 instanceof Long) {
            comparableValueOf = Long.valueOf(LIZ().getLong(this.LIZ, ((Number) this.LIZIZ).longValue()));
        } else if (t2 instanceof Float) {
            comparableValueOf = Float.valueOf(LIZ().getFloat(this.LIZ, ((Number) this.LIZIZ).floatValue()));
        } else {
            comparableValueOf = null;
        }
        if (comparableValueOf == null) {
            try {
                String string = LIZ().getString(this.LIZ, "");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                objCreateFailure = C559401zx.LIZ(this.LIZIZ.getClass(), string);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.com.BaseConfig", "getKevaValueByType", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            comparableValueOf = (T) obj;
        }
        if (comparableValueOf == null) {
            EnsureManager.ensureNotReachHere(new UnsupportedOperationException("Unsupported value class"));
        }
        return comparableValueOf == null ? this.LIZIZ : (T) comparableValueOf;
    }

    public final synchronized void LJ(T value) {
        Intrinsics.checkNotNullParameter(value, "value");
        LIZLLL(value);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(T t2) {
        if (t2 instanceof Boolean) {
            LIZ().storeBoolean(this.LIZ, ((Boolean) t2).booleanValue());
            return;
        }
        if (t2 instanceof String) {
            LIZ().storeString(this.LIZ, (String) t2);
            return;
        }
        if (t2 instanceof Integer) {
            LIZ().storeInt(this.LIZ, ((Number) t2).intValue());
            return;
        }
        if (t2 instanceof Long) {
            LIZ().storeLong(this.LIZ, ((Number) t2).longValue());
            return;
        }
        if (t2 instanceof Float) {
            LIZ().storeFloat(this.LIZ, ((Number) t2).floatValue());
            return;
        }
        String strLIZIZ = C559401zx.LIZIZ(t2);
        if (strLIZIZ.length() > 0) {
            LIZ().storeString(this.LIZ, strLIZIZ);
        } else {
            EnsureManager.ensureNotReachHere(new UnsupportedOperationException("Unsupported value class"));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC559301zw(Object defaultValue, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        this.LIZ = key;
        this.LIZIZ = defaultValue;
        this.LIZJ = "music_dsp";
        this.LIZLLL = 0;
    }
}
