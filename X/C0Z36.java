package X;

import X.AbstractC888680Ymt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z36, reason: invalid class name */
/* loaded from: classes15.dex */
public class C0Z36<T extends AbstractC888680Ymt<?>> extends C0Z3F<T, Aweme> {
    @Override // X.C0Z3F
    public final List<Aweme> getAwemeList() {
        return ((AbstractC1023460cdB) this.mModel).getItems();
    }

    @Override // X.C0Z3F
    public final List<Aweme> getItems() {
        return ((AbstractC1023460cdB) this.mModel).getItems();
    }

    @Override // X.C0Z3F
    public final String LJJJLZIJ(Aweme aweme) {
        Aweme aweme2 = aweme;
        if (aweme2 == null) {
            return "";
        }
        String strLIZIZ = C16EO.LIZIZ(aweme2);
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAid(...)");
        return strLIZIZ;
    }
}
