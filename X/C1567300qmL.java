package X;

import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.bottomsheet.sheetview.AbsBottomSheetView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qmL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1567300qmL extends C1567380qmT {
    public final AbsBottomSheetView LIZJ;
    public Bundle LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1567300qmL(Context context, C1567350qmQ args) {
        C1EF8 c1ef8;
        super(args);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(args, "args");
        AbsBottomSheetView absBottomSheetViewLIZIZ = C1567400qmV.LIZ.LIZIZ(context);
        if (absBottomSheetViewLIZIZ != null) {
            if ((absBottomSheetViewLIZIZ instanceof C1EF8) && (c1ef8 = (C1EF8) absBottomSheetViewLIZIZ) != null) {
                c1ef8.setWebViewClientDelegate(new C0W80(this));
            }
        } else {
            absBottomSheetViewLIZIZ = null;
        }
        this.LIZJ = absBottomSheetViewLIZIZ;
        this.LIZLLL = new Bundle();
    }
}
