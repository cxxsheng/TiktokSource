package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.tag.ITagBusiness;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import java.util.Map;

/* renamed from: X.1D2r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2253661D2r {
    public QContext LIZ;
    public Map<Integer, ? extends ITagBusiness> LIZIZ;
    public Map<Integer, ? extends ITagBusiness> LIZJ;

    public final boolean LIZ(String str, Aweme aweme, int i) {
        ITagBusiness iTagBusiness;
        if (aweme == null) {
            return false;
        }
        C03XB c03xb = new C03XB(aweme, str, null);
        Map<Integer, ? extends ITagBusiness> map = this.LIZIZ;
        if (map == null || (iTagBusiness = map.get(Integer.valueOf(i))) == null || !iTagBusiness.LIZLLL(c03xb)) {
            return false;
        }
        return true;
    }
}
