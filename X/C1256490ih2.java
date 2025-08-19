package X;

import Y.ACallableS122S0200000_27;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.interfaces.IPreloadHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ih2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1256490ih2 implements IPreloadHelper<BatchDetailList> {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public Future<BatchDetailList> LIZLLL;

    @Override // com.ss.android.ugc.aweme.interfaces.IDataPreloadHelper
    public final void preload(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length < 4) {
            return;
        }
        this.LIZLLL = ThreadPoolHelper.getIOExecutor().submit(new ACallableS122S0200000_27(params, this, 11));
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IDataPreloadHelper
    public final Object getResult(long j) {
        BatchDetailList batchDetailList;
        Future<BatchDetailList> future = this.LIZLLL;
        if (future == null) {
            return null;
        }
        try {
            if (j < 0) {
                batchDetailList = future.get();
            } else {
                batchDetailList = future.get(j, TimeUnit.MILLISECONDS);
            }
            return batchDetailList;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pre1.det13", "gres", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            return null;
        } finally {
            this.LIZLLL = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IDataPreloadHelper
    public final boolean isSameRequest(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length < 3) {
            return false;
        }
        try {
            if (!TextUtils.equals(this.LIZ, (String) params[0])) {
                return false;
            }
            if (!TextUtils.equals(this.LIZIZ, (String) params[1])) {
                return false;
            }
            return TextUtils.equals(this.LIZJ, (String) params[2]);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pre1.det13", "issamre", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            return false;
        }
    }
}
