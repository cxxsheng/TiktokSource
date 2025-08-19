package X;

import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BMZ, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BMZ extends C2207191BJy {
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final FragmentActivity LJFF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1BMZ(String bottomTabName, String str, String enterFrom, FragmentActivity fragmentActivity) {
        super(0, null);
        Intrinsics.checkNotNullParameter(bottomTabName, "bottomTabName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZJ = bottomTabName;
        this.LIZLLL = str;
        this.LJ = enterFrom;
        this.LJFF = fragmentActivity;
    }
}
