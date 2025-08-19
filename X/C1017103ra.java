package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.03ra, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1017103ra {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Integer num) {
        Map mapMapOf;
        if (num == null) {
            return null;
        }
        int iIntValue = num.intValue();
        try {
            mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("alpha", Integer.valueOf((iIntValue >> 24) & 255)), TuplesKt.to("red", Integer.valueOf((iIntValue >> 16) & 255)), TuplesKt.to("green", Integer.valueOf((iIntValue >> 8) & 255)), TuplesKt.to("blue", Integer.valueOf(iIntValue & 255)));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.uti.hom47", "gargbma", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1BNP.LIZIZ.LIZ("HomeAntiScreenColorUtil", O.C("getARGBMap exception:", thM1869exceptionOrNullimpl.getMessage()));
            }
            mapMapOf = null;
        }
        if (mapMapOf == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(mapMapOf.get("red"));
        sb.append(',');
        sb.append(mapMapOf.get("green"));
        sb.append(',');
        sb.append(mapMapOf.get("blue"));
        sb.append(',');
        sb.append(mapMapOf.get("alpha"));
        return StringBuilderCache.release(sb);
    }
}
