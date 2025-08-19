package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.utils.StackTraceUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gjT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1181120gjT {
    @JvmStatic
    public static final void LIZ(String tag, String desc) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(desc, "desc");
        LJ(3, tag, desc);
    }

    @JvmStatic
    public static final void LIZIZ(String tag, String desc) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(desc, "desc");
        LIZJ(tag, desc, null);
    }

    @JvmStatic
    public static final void LIZLLL(String tag, String desc) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(desc, "desc");
        LJ(4, tag, desc);
    }

    @JvmStatic
    public static final void LJFF(String tag, String desc) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(desc, "desc");
        LJ(5, tag, desc);
    }

    @JvmStatic
    public static final void LIZJ(String tag, String desc, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(desc, "desc");
        if (th != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(desc);
            sb.append("\n");
            sb.append(th.getMessage());
            sb.append("\n");
            sb.append(StackTraceUtils.getStackTraceString(th));
            String strRelease = StringBuilderCache.release(sb);
            if (strRelease != null) {
                desc = strRelease;
            }
        }
        LJ(6, tag, desc);
    }

    @JvmStatic
    public static final void LJ(int i, String str, String str2) {
        C1181140gjV c1181140gjV;
        if (i >= 4 || ((c1181140gjV = C1181150gjW.LIZ) != null && c1181140gjV.LIZ() && C0G0D.LIZ(c1181140gjV.LIZIZ()).contains(str))) {
            CrashlyticsWrapper.log(i, str, str2);
            return;
        }
        if (i != 2) {
            if (i != 3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("该ALog线上不输出: ");
                sb.append(str2);
                StringBuilderCache.release(sb);
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("该ALog线上不输出: ");
            sb2.append(str2);
            StringBuilderCache.release(sb2);
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("该ALog线上不输出: ");
        sb3.append(str2);
        StringBuilderCache.release(sb3);
    }
}
