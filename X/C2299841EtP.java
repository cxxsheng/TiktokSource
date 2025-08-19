package X;

import com.larus.business.markdown.api.model.TitleStyle;
import com.ss.android.ugc.aweme.R;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: X.1EtP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2299841EtP {
    public static final /* synthetic */ int LIZ = 0;

    public static C2299771EtI LIZ(TitleStyle titleStyle) {
        int i;
        if (titleStyle != null && (i = C2299891EtU.LIZ[titleStyle.ordinal()]) != -1) {
            if (i != 1) {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                return new C2299771EtI(C0XN2.LIZ(9), R.drawable.__res_0x7f0816b2, Integer.valueOf(R.drawable.__res_0x7f082155), C0XN2.LIZ(7), C0XN2.LIZ(7), C0XN2.LIZ(7), C0XN2.LIZ(7), C0XN2.LIZ(8));
            }
        }
        return new C2299771EtI(C0XN2.LIZ(6), R.drawable.__res_0x7f0816ac, null, C0XN2.LIZ(4), 0, 0, 0, C0XN2.LIZ(12));
    }
}
