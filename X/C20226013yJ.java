package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.13yJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20226013yJ extends C0Z3F<C20779816Cz, Aweme> {
    @Override // X.C0Z3F
    public final List<Aweme> getAwemeList() {
        List<Aweme> list;
        C20779816Cz c20779816Cz = (C20779816Cz) this.mModel;
        if (c20779816Cz == null || (list = c20779816Cz.i) == null) {
            return new ArrayList();
        }
        return list;
    }

    @Override // X.C0Z3F
    public final List<Aweme> getItems() {
        List<Aweme> list;
        C20779816Cz c20779816Cz = (C20779816Cz) this.mModel;
        if (c20779816Cz == null || (list = c20779816Cz.i) == null) {
            return new ArrayList();
        }
        return list;
    }

    @Override // X.C0Z3F
    public final String LJJJLZIJ(Aweme aweme) {
        String aid;
        Aweme aweme2 = aweme;
        if (aweme2 == null || (aid = aweme2.getAid()) == null) {
            return "";
        }
        return aid;
    }
}
