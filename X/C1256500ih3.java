package X;

import Y.ACallableS122S0200000_27;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.interfaces.IPreloadHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ih3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1256500ih3 implements IPreloadHelper<Object> {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public Future<Object> LJI;

    @Override // com.ss.android.ugc.aweme.interfaces.IDataPreloadHelper
    public final void preload(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length < 7) {
            return;
        }
        this.LJI = ThreadPoolHelper.getIOExecutor().submit(new ACallableS122S0200000_27(params, this, 13));
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IDataPreloadHelper
    public final Object getResult(long j) {
        Object obj;
        Future<Object> future = this.LJI;
        if (future == null) {
            return null;
        }
        try {
            if (j < 0) {
                obj = future.get();
            } else {
                obj = future.get(j, TimeUnit.MILLISECONDS);
            }
            return obj;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pre1.rec29", "gres", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            return null;
        } finally {
            this.LJI = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IDataPreloadHelper
    public final boolean isSameRequest(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length < 6) {
            return false;
        }
        try {
            if (!TextUtils.equals(this.LIZ, (String) params[0])) {
                return false;
            }
            if (!TextUtils.equals(this.LIZIZ, (String) params[1])) {
                return false;
            }
            if (!TextUtils.equals(this.LIZJ, (String) params[2])) {
                return false;
            }
            if (!TextUtils.equals(this.LIZLLL, (String) params[3])) {
                return false;
            }
            if (!TextUtils.equals(this.LJ, (String) params[4])) {
                return false;
            }
            return TextUtils.equals(this.LJFF, (String) params[5]);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pre1.rec29", "issamre", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            return false;
        }
    }
}
