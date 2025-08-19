package X;

import android.content.res.Resources;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.CukaieManifest;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FUB, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1FUB {
    public String LIZ;
    public final boolean LIZIZ;
    public final Function1<? super C0M99, String> LIZJ;
    public final Function1<? super C0M99, Boolean> LIZLLL;
    public final int LJ;

    public C1FUB() {
        this(0);
    }

    public C1FUB(int i) throws Resources.NotFoundException {
        String hintText = CukaieManifest.LIZ().getResources().getString(R.string.__res_0x7f118c8b);
        AFLambdaS367S0000000_13 showInCategory = AFLambdaS367S0000000_13.get$arr$(26);
        Intrinsics.checkNotNullParameter(hintText, "hintText");
        Intrinsics.checkNotNullParameter(showInCategory, "showInCategory");
        this.LIZ = hintText;
        this.LIZIZ = true;
        this.LIZJ = null;
        this.LIZLLL = showInCategory;
        this.LJ = 0;
    }
}
