package X;

import android.view.View;
import com.ss.android.ugc.aweme.discover.absettings.SearchSingleVideoAwemePatchFixSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0Xi3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C860200Xi3 {
    public static final /* synthetic */ int LIZLLL = 0;
    public final View LIZ;
    public final InterfaceC860220Xi5 LIZIZ;
    public final InterfaceC872350Y3y<Aweme> LIZJ;

    public final void LIZ(C861320Xjr c861320Xjr, Aweme aweme) {
        C0Y9S c0y9s;
        if (aweme != null && aweme.isBrief && ((Boolean) SearchSingleVideoAwemePatchFixSettings.LIZ.getValue()).booleanValue()) {
            this.LIZIZ.LIZ();
            if (c861320Xjr != null && (c0y9s = c861320Xjr.a) != null) {
                c0y9s.LIZJ(this.LIZ, this.LIZJ, aweme.fp);
            }
        }
    }

    public C860200Xi3(View view, InterfaceC860220Xi5 interfaceC860220Xi5, InterfaceC872350Y3y interfaceC872350Y3y) {
        this.LIZ = view;
        this.LIZIZ = interfaceC860220Xi5;
        this.LIZJ = interfaceC872350Y3y;
    }
}
