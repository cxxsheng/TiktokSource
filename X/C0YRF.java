package X;

import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.metrics.EnterPersonalDetailEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YRF, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YRF {
    public static final C0YRF LIZ = new C0YRF();

    public final String LIZ(String str) {
        String strLIZIZ = C0YSV.LIZIZ(str);
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getEnterMethod(...)");
        return strLIZIZ;
    }

    public final void LIZIZ(View view, Aweme aweme, String str, String str2, String str3) {
        C0YSV.LJFF(-1, 0L, view, aweme, str, str2, "", "", "", "", str3, "", "");
    }

    public final void LIZJ(View view, int i, String str, String str2, String str3, String str4, int i2, String str5) {
        C1176270gbe.LIZ(i2, str3, view);
        EnterPersonalDetailEvent enterPersonalDetailEvent = new EnterPersonalDetailEvent();
        enterPersonalDetailEvent.LJJJJJ();
        String strLIZ = C0YSV.LIZ(7);
        enterPersonalDetailEvent.LIZJ = strLIZ;
        enterPersonalDetailEvent.LLIIJI = strLIZ;
        enterPersonalDetailEvent.LJJLIIIJILLIZJL = str2;
        enterPersonalDetailEvent.LJJJJJL();
        enterPersonalDetailEvent.LJJJJL(String.valueOf(i2));
        enterPersonalDetailEvent.LJJLI = str3;
        enterPersonalDetailEvent.appendExtraParams(C0YR2.LJ(null, "enter_personal_detail", C0YSV.LIZ(7), null));
        C0YSV.LJ(i, str, str2, enterPersonalDetailEvent, 7, str4, str5, "");
        C0YSV.LJIILIIL(7, str2, str3);
    }
}
