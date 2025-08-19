package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.1EAc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2281071EAc {
    public static final Map<String, C2286111ETm> LIZ = new LinkedHashMap();

    public static C2286111ETm LIZ(String hashCode) {
        Intrinsics.checkNotNullParameter(hashCode, "hashCode");
        C2286111ETm c2286111ETm = new C2286111ETm();
        c2286111ETm.LIZ = "search-video";
        LIZ.put(hashCode, c2286111ETm);
        return c2286111ETm;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [X.1EAd, java.lang.Object] */
    public static void LIZIZ(Function1 catchFunc, String hashCode, Function0 execFunc) {
        Intrinsics.checkNotNullParameter(hashCode, "hashCode");
        Intrinsics.checkNotNullParameter(execFunc, "execFunc");
        Intrinsics.checkNotNullParameter(catchFunc, "catchFunc");
        try {
            execFunc.invoke();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.mon.sea386", "trexe1fun", "java/lang/Exception", ProfileManager.VERSION);
            C2286111ETm c2286111ETmLIZ = (C2286111ETm) ((LinkedHashMap) LIZ).get(hashCode);
            if (c2286111ETmLIZ == null) {
                c2286111ETmLIZ = LIZ(hashCode);
            }
            catchFunc.invoke(c2286111ETmLIZ);
            StackTraceElement[] stackTrace = e.getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(stackTrace.length, 10);
            for (int i = 0; i < iCoerceAtMost; i++) {
                List<String> list = c2286111ETmLIZ.LJIIIIZZ;
                String string = stackTrace[i].toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ((ArrayList) list).add(string);
            }
            String string2 = e.getClass().toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(e.getClass());
            sb.append("] ");
            sb.append(e.getMessage());
            String errorDesc = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(errorDesc, "errorDesc");
            ?? r1 = new C874160YAx() { // from class: X.1EAd

                @SerializedName("element_type")
                public String LIZIZ;

                @SerializedName("status")
                public Integer LIZJ;

                @SerializedName(PushMessageHelper.ERROR_TYPE)
                public String LIZLLL;

                @SerializedName("error_desc")
                public String LJ;

                public final void LIZIZ(String str) {
                    this.LIZIZ = str;
                }

                public final void LIZJ(String str) {
                    this.LJ = str;
                }

                public final void LIZLLL(String str) {
                    this.LIZLLL = str;
                }

                public final void LJ(Integer num) {
                    this.LIZJ = num;
                }
            };
            r1.LIZIZ(c2286111ETmLIZ.LIZ);
            r1.LJ(0);
            r1.LIZLLL(string2);
            r1.LIZJ(errorDesc);
            ((ArrayList) c2286111ETmLIZ.LJIIJ).add(r1);
            c2286111ETmLIZ.LIZ();
        }
    }
}
