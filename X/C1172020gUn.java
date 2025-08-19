package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gUn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1172020gUn extends C1171950gUg {
    public final boolean LIZJ() {
        if (this.LJII != null && this.LJIILLIIL != null && this.LJIILJJIL != null && this.LJIILL != null) {
            return true;
        }
        return false;
    }

    public final String LIZLLL() {
        if (!TextUtils.isEmpty(this.LJIILIIL)) {
            String str = this.LJIILIIL;
            if (str == null) {
                return "";
            }
            return str;
        }
        String str2 = this.LJIILLIIL;
        if (str2 == null) {
            return "";
        }
        return str2;
    }

    public C1172020gUn(SearchRequestTrigger searchRequestTrigger) {
        super(searchRequestTrigger);
    }

    public final C1172030gUo LIZIZ(SearchRequestTrigger requestTrigger) {
        Intrinsics.checkNotNullParameter(requestTrigger, "requestTrigger");
        C1172030gUo c1172030gUo = new C1172030gUo(requestTrigger);
        Intrinsics.checkNotNullParameter(this, "another");
        c1172030gUo.LIZ(this);
        return c1172030gUo;
    }
}
