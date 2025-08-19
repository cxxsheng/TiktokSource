package com.bytedance.android.live.core.monitor;

import X.C442650HHg;
import X.C914820Znx;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes16.dex */
public final class SafetyGuard {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final C914820Znx LIZLLL;

    static {
        new SafetyGuard();
        LIZ = "SafetyGuard";
        LIZIZ = "ttlive_safety_guard_log_type";
        LIZJ = "ttlive_";
        LIZLLL = LiveInfraSettingKeys.LIVE_SAFETY_GUARD_CONFIG.getValue();
    }

    @JvmStatic
    public static final void ensureNotReachHere(Throwable th) {
        ensureNotReachHere(th, (String) null);
    }

    @JvmStatic
    public static final void ensureNotReachHere(String str) {
        ensureNotReachHere(null, str, null);
    }

    public static final class SafetyGuardCustomException extends RuntimeException {
        public SafetyGuardCustomException(String str, Throwable th) {
            super(str, th);
        }
    }

    @JvmStatic
    public static final void ensureNotReachHereOrThrow(String str, Throwable th) {
        ensureNotReachHereOrThrow(null, str, th);
    }

    @JvmStatic
    public static final void ensureNotReachHere(String str, Throwable th) {
        ensureNotReachHere(str, null, th);
    }

    @JvmStatic
    public static final void ensureNotReachHere(Throwable th, String str) {
        ensureNotReachHere(null, str, th);
    }

    @JvmStatic
    public static final void ensureNotReachHereOrThrow(String str, String str2, Throwable th) {
        ensureNotReachHere(str, str2, th);
        C914820Znx c914820Znx = LIZLLL;
        if (!CollectionsKt___CollectionsKt.contains(c914820Znx.LIZJ(), str) && !CollectionsKt___CollectionsKt.contains(c914820Znx.LIZLLL(), str2)) {
            throw new SafetyGuardCustomException(str2, th);
        }
    }

    @JvmStatic
    public static final void ensureNotReachHere(final String str, final String str2, final Throwable th) {
        String strRelease;
        if (str != null && str.length() != 0) {
            String str3 = LIZJ;
            if (!StringsKt__StringsJVMKt.startsWith$default(str, str3, false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str3);
                sb.append(str);
                str = StringBuilderCache.release(sb);
            }
        } else {
            str = LIZIZ;
        }
        if (str2 == null) {
            strRelease = "[SafetyGuard]";
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[SafetyGuard] ");
            sb2.append(str2);
            strRelease = StringBuilderCache.release(sb2);
        }
        ALogger.e(LIZ, strRelease, th);
        C914820Znx c914820Znx = LIZLLL;
        if (c914820Znx.LIZIZ()) {
            ThreadPlus.submitRunnable(new Runnable() { // from class: X.0LOy
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Ensure.ensureNotReachHereWithLogType(str, th, str2);
                }
            });
            if (c914820Znx.LIZ() && C442650HHg.LIZIZ()) {
                if (th != null) {
                    throw th;
                }
                throw new IllegalStateException(strRelease);
            }
        }
    }
}
