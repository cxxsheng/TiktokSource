package X;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Uk3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785000Uk3 {
    public final Set<String> LIZ;
    public final C784980Uk1 LIZIZ;

    public C785000Uk3(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = new LinkedHashSet();
        this.LIZIZ = new C784980Uk1(tag);
    }

    public final void LIZ(String str) {
        if (str != null && !StringsKt__StringsKt.isBlank(str) && !this.LIZ.contains(str)) {
            C784980Uk1 c784980Uk1 = this.LIZIZ;
            c784980Uk1.LIZ().storeInt("key_swipe_guide_shown_times", c784980Uk1.LIZ().getInt("key_swipe_guide_shown_times", 0) + 1);
        }
    }
}
