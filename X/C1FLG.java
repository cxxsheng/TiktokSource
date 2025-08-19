package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.homepage.tab.util.GsonUtil;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FLG, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FLG {
    public final String LIZ;

    public final void LIZ(C1FLI c1fli) {
        String strLIZJ;
        Object objCreateFailure;
        Keva keva = C1FLR.LIZ;
        String key = this.LIZ;
        Intrinsics.checkNotNullParameter(key, "key");
        if (c1fli != null && (strLIZJ = c1fli.LIZJ()) != null && strLIZJ.length() != 0) {
            try {
                Keva keva2 = C1FLR.LIZ;
                GsonUtil gsonUtil = GsonUtil.LIZ;
                keva2.storeString(key, GsonUtil.LIZIZ(c1fli));
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.act11.con1.rea11.act25", "sacusta6", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C806920VeJ.LIZIZ.LIZ("ActivityTabRealTimeStore", O.C("saveCurrentStage, ", thM1869exceptionOrNullimpl.getMessage()));
                return;
            }
            return;
        }
        C1FLR.LIZ.storeString(key, "");
    }

    public C1FLG(String activityTabId, String entryId) {
        Intrinsics.checkNotNullParameter(activityTabId, "activityTabId");
        Intrinsics.checkNotNullParameter(entryId, "entryId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("last_stage_");
        sb.append(activityTabId);
        sb.append('_');
        sb.append(entryId);
        this.LIZ = StringBuilderCache.release(sb);
    }
}
