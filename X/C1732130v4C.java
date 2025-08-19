package X;

import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v4C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1732130v4C {
    public final String LIZ;
    public final List<C1717130ug0> LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final C1728650uya LJFF;
    public final Function1<BaseContent, Unit> LJI;
    public final Function0<Unit> LJII;

    public C1732130v4C(String emojiText, List list, boolean z, boolean z2, boolean z3, C1728650uya c1728650uya, Function1 function1) {
        Intrinsics.checkNotNullParameter(emojiText, "emojiText");
        this.LIZ = emojiText;
        this.LIZIZ = list;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = c1728650uya;
        this.LJI = function1;
        this.LJII = null;
    }
}
