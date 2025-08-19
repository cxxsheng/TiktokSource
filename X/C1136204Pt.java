package X;

import android.util.Log;
import com.bytedance.android.live.middlelayer.alog.ILiveALogService;
import com.bytedance.android.livesdk.room.LiveScope;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Pt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1136204Pt {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Throwable th) {
        ILiveALogService iLiveALogServiceLJFF = C936980aNh.LJFF();
        if (iLiveALogServiceLJFF != null) {
            iLiveALogServiceLJFF.i("liveLifecycle_core_", Log.getStackTraceString(th));
        }
    }

    public static void LIZJ(String str, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ILiveALogService iLiveALogServiceLJFF = C936980aNh.LJFF();
        if (iLiveALogServiceLJFF != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("liveLifecyclePef_");
            sb.append(str);
            iLiveALogServiceLJFF.i(StringBuilderCache.release(sb), msg);
        }
    }

    public static void LIZ(LiveScope scope, String str, String msg) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(msg, "msg");
        int i = C1136404Pv.LIZ[scope.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ILiveALogService iLiveALogServiceLJFF = C936980aNh.LJFF();
                    if (iLiveALogServiceLJFF != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("liveLifecycle_core_live_");
                        sb.append(str);
                        iLiveALogServiceLJFF.i(StringBuilderCache.release(sb), msg);
                        return;
                    }
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            ILiveALogService iLiveALogServiceLJFF2 = C936980aNh.LJFF();
            if (iLiveALogServiceLJFF2 == null) {
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("liveLifecycle_core_session_");
            sb2.append(str);
            iLiveALogServiceLJFF2.i(StringBuilderCache.release(sb2), msg);
        }
    }
}
