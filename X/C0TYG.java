package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.autoretry.AutoRetryController;
import com.ss.android.ugc.aweme.autoretry.AutoRetryInfo;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TYG, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TYG {
    public AutoRetryInfo LIZ;

    public C0TYG() {
        try {
            LIZJ((AutoRetryInfo) C2325508x8.LIZ(C748050TFw.LJIIL(), AutoRetryInfo.class));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.aut4.aut72", "<i", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final AutoRetryInfo LIZ(String str) {
        String creationId;
        if (str == null) {
            return this.LIZ;
        }
        AutoRetryInfo autoRetryInfo = this.LIZ;
        if (autoRetryInfo != null) {
            creationId = autoRetryInfo.getCreationId();
        } else {
            creationId = null;
        }
        if (!Intrinsics.areEqual(creationId, str)) {
            return null;
        }
        AutoRetryInfo autoRetryInfo2 = this.LIZ;
        Intrinsics.checkNotNull(autoRetryInfo2);
        return autoRetryInfo2;
    }

    public final void LIZLLL(AutoRetryInfo retryInfo) {
        Intrinsics.checkNotNullParameter(retryInfo, "retryInfo");
        LIZJ(retryInfo);
        String strLIZJ = C2325508x8.LIZJ(retryInfo);
        Intrinsics.checkNotNullExpressionValue(strLIZJ, "toJson(...)");
        C748050TFw.LJIILLIIL(strLIZJ);
    }

    public final AutoRetryInfo LIZIZ(String creationId) {
        String creationId2;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        AutoRetryInfo autoRetryInfo = this.LIZ;
        if (autoRetryInfo != null) {
            creationId2 = autoRetryInfo.getCreationId();
        } else {
            creationId2 = null;
        }
        if (Intrinsics.areEqual(creationId2, creationId)) {
            AutoRetryInfo autoRetryInfo2 = this.LIZ;
            Intrinsics.checkNotNull(autoRetryInfo2);
            return autoRetryInfo2;
        }
        AutoRetryInfo autoRetryInfo3 = new AutoRetryInfo(creationId, C2268221DjV.LIZ().getAccountService().getCurrentUserID(), 0, System.currentTimeMillis(), false, false, null, null);
        LIZLLL(autoRetryInfo3);
        return autoRetryInfo3;
    }

    public final void LIZJ(AutoRetryInfo autoRetryInfo) {
        Lazy lazy = AutoRetryController.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AutoRetryRecord from:");
        sb.append(this.LIZ);
        sb.append(" to:");
        sb.append(autoRetryInfo);
        AutoRetryController.LJI(StringBuilderCache.release(sb));
        this.LIZ = autoRetryInfo;
    }
}
