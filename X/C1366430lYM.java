package X;

import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.poi.photopage.view.PoiAlbumPageActivity;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lYM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1366430lYM {
    public final Context LIZ;
    public final Function1<? super View, Unit> LIZIZ;
    public final ArrayList<C1366440lYN> LIZJ;
    public final int LIZLLL;
    public boolean LJ;

    public C1366430lYM(PoiAlbumPageActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = AFLambdaS387S0000000_29.get$arr$(167);
        this.LIZJ = new ArrayList<>();
        this.LIZLLL = -1;
    }

    public final void LIZ(CharSequence charSequence, Integer num, Function1 function1) {
        int iIntValue;
        ArrayList<C1366440lYN> arrayList = this.LIZJ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        arrayList.add(new C1366440lYN(iIntValue, charSequence, null, function1, false));
    }
}
