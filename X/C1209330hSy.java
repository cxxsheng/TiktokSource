package X;

import com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.presenter.AiTextTypingPresenter;
import com.ss.android.ugc.aweme.search.ai.typewriter.ITypeWriterService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hSy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1209330hSy {
    public static ITypeWriterService LIZIZ() {
        return AiTextTypingPresenter.LJII.getValue();
    }

    public static boolean LIZ(C1209290hSu c1209290hSu) {
        C963880b55 c963880b55LIZLLL;
        C1207620hQD c1207620hQDLIZ;
        if (c1209290hSu == null) {
            return false;
        }
        Boolean boolLJFF = c1209290hSu.i.LJFF();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolLJFF, bool)) {
            return false;
        }
        C1208130hR2 c1208130hR2 = c1209290hSu.c;
        if (c1208130hR2 != null && (c963880b55LIZLLL = c1208130hR2.LIZLLL()) != null && (c1207620hQDLIZ = c963880b55LIZLLL.LIZ()) != null && Intrinsics.areEqual(c1207620hQDLIZ.LIZJ(), bool)) {
            return false;
        }
        return true;
    }
}
