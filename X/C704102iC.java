package X;

import X.C02E6;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.02iC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C704102iC<T> extends C704202iD<T> {
    public final Keva LJ;
    public String LJFF;
    public final Class<T> LJI;

    public final void LIZIZ(String newKey) {
        Intrinsics.checkNotNullParameter(newKey, "newKey");
        if (this.LIZ) {
            this.LJFF = newKey;
            synchronized (this) {
                if (this.LIZ) {
                    this.LIZJ = false;
                    this.LIZLLL = null;
                } else {
                    try {
                        throw new RuntimeException("called reset() while enableReset is false");
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.con6.bac8.thr11", "res6", "java/lang/Throwable", ProfileManager.VERSION);
                        Object objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (thM1869exceptionOrNullimpl != null) {
                            CrashlyticsWrapper.log("releaseRunCatching", ExceptionsKt__ExceptionsKt.stackTraceToString(thM1869exceptionOrNullimpl));
                        }
                        Result.m1873isSuccessimpl(objCreateFailure);
                    }
                }
            }
            return;
        }
        try {
            throw new RuntimeException("called reset() while enableReset is false");
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.pla1.bu.con6.bac8.thr8", "res6", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
            Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure2);
            if (thM1869exceptionOrNullimpl2 != null) {
                CrashlyticsWrapper.log("releaseRunCatching", ExceptionsKt__ExceptionsKt.stackTraceToString(thM1869exceptionOrNullimpl2));
            }
            Result.m1873isSuccessimpl(objCreateFailure2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(KProperty property, Object obj) {
        Intrinsics.checkNotNullParameter(property, "property");
        synchronized (this) {
            this.LIZLLL = obj;
            if (!this.LIZJ) {
                this.LIZJ = true;
                if (!this.LIZ) {
                    this.LIZIZ = null;
                }
            }
        }
        C02E6.LIZIZ(this.LJ, this.LJI, this.LJFF, obj);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C704102iC(final Keva repo, final String keyName, final Class type) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        Intrinsics.checkNotNullParameter(keyName, "keyName");
        Intrinsics.checkNotNullParameter(type, "type");
        final Object obj = null;
        super(true, new Function0<Object>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.backgroundplay.ThreadSafeLazyKevaVar$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C02E6.LIZ(repo, type, keyName, obj);
            }
        });
        this.LJ = repo;
        this.LJFF = keyName;
        this.LJI = type;
    }
}
