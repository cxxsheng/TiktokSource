package X;

import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Oh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20554415Oh {
    public final View LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final ViewStub LIZLLL;
    public InterfaceC1861020yQ5 LJ;

    public C20554415Oh(View itemView, Integer num, Integer num2, String location) {
        ViewStub viewStub;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(location, "location");
        this.LIZ = itemView;
        this.LIZIZ = location;
        this.LIZJ = num2;
        if (num != null) {
            viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, num.intValue());
        } else {
            viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e6t);
        }
        this.LIZLLL = viewStub;
    }
}
