package Y;

import X.C18RQ;
import X.C215181192y;
import com.bytedance.lynx.webview.TTWebSdk;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.concurrent.Callable;

/* loaded from: classes40.dex */
public class ACallableS11S2100000_44 implements Callable {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS11S2100000_44 aCallableS11S2100000_44) {
        return ((C18RQ) aCallableS11S2100000_44.l2).LJI(aCallableS11S2100000_44.s0, aCallableS11S2100000_44.s1);
    }

    public static final Object call$1(ACallableS11S2100000_44 aCallableS11S2100000_44) {
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(((C215181192y) aCallableS11S2100000_44.l2).LJ);
        if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.enablePrefetchHtml()) {
            TTWebSdk.preloadUrl(aCallableS11S2100000_44.s0, 60L, "", "", false);
            return null;
        }
        TTWebSdk.preresolveHosts(new String[]{aCallableS11S2100000_44.s1});
        return null;
    }

    public ACallableS11S2100000_44(C18RQ c18rq, int i) {
        this.$t = i;
        this.l2 = c18rq;
        this.s0 = "__version__";
        this.s1 = "";
    }

    public ACallableS11S2100000_44(C215181192y c215181192y, String str, String str2, int i) {
        this.$t = i;
        this.l2 = c215181192y;
        this.s0 = str;
        this.s1 = str2;
    }
}
