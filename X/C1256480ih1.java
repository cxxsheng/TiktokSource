package X;

import Y.ACallableS122S0200000_27;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.interfaces.IPreloadHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ih1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1256480ih1 implements IPreloadHelper<Aweme> {
    public String LIZ;
    public String LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;
    public String LJ = ProfileManager.VERSION;
    public String LJFF = "";
    public Future<Aweme> LJI;

    @Override // com.ss.android.ugc.aweme.interfaces.IDataPreloadHelper
    public final void preload(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length < 6) {
            return;
        }
        this.LJI = ThreadPoolHelper.getIOExecutor().submit(new ACallableS122S0200000_27(params, this, 12));
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IDataPreloadHelper
    public final Object getResult(long j) {
        Aweme aweme;
        Future<Aweme> future = this.LJI;
        if (future == null) {
            return null;
        }
        try {
            if (j < 0) {
                aweme = future.get();
            } else {
                aweme = future.get(j, TimeUnit.MILLISECONDS);
            }
            return aweme;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pre1.det15", "gres", "java/lang/Exception", ProfileManager.VERSION);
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
            String str = (String) params[0];
            String str2 = "";
            if (str == null) {
                str = "";
            }
            if (!TextUtils.equals(this.LIZ, str)) {
                return false;
            }
            boolean z = true;
            String str3 = (String) params[1];
            if (str3 != null) {
                str2 = str3;
            }
            if (!TextUtils.equals(this.LIZIZ, str2)) {
                return false;
            }
            Object obj = params[2];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
            if (this.LIZJ != ((Integer) obj).intValue()) {
                return false;
            }
            Object obj2 = params[3];
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
            if (1 != ((Integer) obj2).intValue()) {
                z = false;
            }
            if (this.LIZLLL != z) {
                return false;
            }
            Object obj3 = params[4];
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
            if (!TextUtils.equals(this.LJ, (String) obj3)) {
                return false;
            }
            Object obj4 = params[5];
            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.String");
            return TextUtils.equals(this.LJFF, (String) obj4);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pre1.det15", "issamre", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            return false;
        }
    }
}
