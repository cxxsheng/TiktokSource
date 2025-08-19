package X;

import android.view.ViewGroup;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.14CL, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14CL {
    public final /* synthetic */ C14CK LIZ;

    public final void LIZ() {
        C146A c146a;
        C14CK c14ck = this.LIZ;
        c14ck.getClass();
        AdALogHelper.LIZIZ("AdSpecialCardComponent", " showMannorComponent ");
        C202506145l c202506145l = c14ck.LIZ;
        if (c202506145l != null && (c146a = c202506145l.LJI) != null) {
            c146a.realShow();
        }
        C215109190e c215109190e = c14ck.LJ;
        if (c215109190e != null) {
            InterfaceC215114190j interfaceC215114190j = c215109190e.LJ;
            if (interfaceC215114190j != null) {
                interfaceC215114190j.onVisible();
            }
            Function2<? super Boolean, ? super String, Unit> function2 = c215109190e.LJI;
            if (function2 != null) {
                function2.invoke(Boolean.TRUE, "success");
            }
        }
    }

    public final void LIZJ() {
        AwemeRawAd awemeRawAdLIZIZ;
        C146B c146b;
        C14CK c14ck = this.LIZ;
        c14ck.getClass();
        AdALogHelper.LIZIZ("AdSpecialCardComponent", " showDowngradeComponent ");
        Aweme aweme = c14ck.LIZLLL;
        AwemeRawAd awemeRawAdLIZIZ2 = null;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C1033020csb.LIZ(awemeRawAdLIZIZ, "othershow_fail", null);
        C1032900csP c1032900csP = c14ck.LJFF;
        if (c1032900csP != null && (c146b = c1032900csP.LIZIZ) != null) {
            ViewGroup viewGroup = c146b.LIZLLL;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            C146A c146a = c146b.LIZ.LJI;
            if (c146a != null) {
                c146a.realShow();
            }
            Aweme aweme2 = c146b.LIZIZ;
            if (aweme2 != null) {
                awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2);
            }
            C1033020csb.LIZ(awemeRawAdLIZIZ2, "othershow", "fallback");
        }
    }

    public C14CL(C14CK c14ck) {
        this.LIZ = c14ck;
    }

    public final void LIZIZ(long j) {
        C14CK c14ck = this.LIZ;
        c14ck.LJII.postDelayed(c14ck.LJIIJ, j);
    }
}
