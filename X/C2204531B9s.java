package X;

import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B9s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2204531B9s extends AbstractC2204541B9t {
    public final Function0<C2Section> LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2204531B9s(Set supportType, Function0 section) {
        super(supportType);
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(supportType, "supportType");
        this.LIZIZ = section;
    }
}
