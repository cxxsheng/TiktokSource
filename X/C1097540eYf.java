package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.cutsame.util.MediaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eYf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1097540eYf implements InterfaceC1378130lrE {
    @Override // X.InterfaceC1378130lrE
    public final boolean LIZ(Context context, String path) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(path, "path");
        C1097210eY8 c1097210eY8LIZ = MediaUtil.LIZ.LIZ(context, path);
        try {
            if (((Number) C1108450eqG.LIZ(Math.min(c1097210eY8LIZ.LIZIZ, c1097210eY8LIZ.LIZJ), Math.max(c1097210eY8LIZ.LIZIZ, c1097210eY8LIZ.LIZJ), c1097210eY8LIZ.LJIIIIZZ, c1097210eY8LIZ.LJIIIZ).getFirst()).intValue() == 0) {
                C757250TgO c757250TgO = C757250TgO.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("media ");
                sb.append(path);
                sb.append(" support FastImport");
                C1G59.LIZLLL(c757250TgO, "Smart_Video_CutSame", StringBuilderCache.release(sb));
                return true;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.cut1.h.med8", "isfas1imp1", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIILJJIL(C757250TgO.LIZIZ, "Smart_Video_CutSame", e.getMessage());
        }
        C757250TgO c757250TgO2 = C757250TgO.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("media ");
        sb2.append(path);
        sb2.append(" not support FastImport");
        C1G59.LIZLLL(c757250TgO2, "Smart_Video_CutSame", StringBuilderCache.release(sb2));
        return false;
    }
}
