package X;

import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.widget.TabHost;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qr1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C687400Qr1 {
    public final LinearLayout LIZ;
    public final HashMap<String, Function0<Unit>> LIZIZ;

    public C687400Qr1(ShortVideoContext shortVideoContext, TabHost tabHost) {
        Intrinsics.checkNotNullParameter(tabHost, "tabHost");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        this.LIZ = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(tabHost, R.id.container);
        this.LIZIZ = new HashMap<>();
    }

    public final void LIZ(int i, C687410Qr2 bottomTabItem) {
        Intrinsics.checkNotNullParameter(bottomTabItem, "bottomTabItem");
        String str = bottomTabItem.LIZ;
        String str2 = bottomTabItem.LIZIZ;
        Pair<Integer, Integer> pair = bottomTabItem.LJFF;
        C687160Qqd c687160Qqd = new C687160Qqd(C687690QrU.LIZ(), this.LIZ.getContext());
        c687160Qqd.setText(str);
        if (pair != null) {
            int iIntValue = pair.getFirst().intValue();
            int iIntValue2 = pair.getSecond().intValue();
            c687160Qqd.I1(iIntValue, iIntValue2, iIntValue, iIntValue2);
        }
        c687160Qqd.setTag(str2);
        this.LIZ.addView(c687160Qqd, i);
    }
}
