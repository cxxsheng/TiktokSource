package X;

import com.lynx.tasm.base.TraceEvent;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z71, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z71 {
    public static void LIZIZ(String sectionName) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        if (SearchTool.LJIIJJI()) {
            TraceEvent.beginSection(sectionName);
        }
    }

    public static void LIZJ(String sectionName) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        if (SearchTool.LJIIJJI()) {
            TraceEvent.endSection(sectionName);
        }
    }

    public static void LIZ(String sectionName) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        if (SearchTool.LJIIJJI()) {
            TraceEvent.instant(0L, sectionName);
        }
    }
}
