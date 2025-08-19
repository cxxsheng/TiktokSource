package Y;

import X.C1373490ljk;
import X.C1400730mRg;
import com.ss.android.ugc.aweme.closefriends.moment3.db.bean.AwemeCacheBean;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* loaded from: classes24.dex */
public class AComparatorS82S0000000_29 implements Comparator {
    public final int $t;

    @Override // java.util.Comparator
    public final int compare(T t2, T t3) {
        switch (this.$t) {
            case 0:
                return compare$0(this, t2, t3);
            case 1:
                return compare$1(this, t2, t3);
            case 2:
                return compare$2(this, t2, t3);
            case 3:
                return compare$3(this, t2, t3);
            default:
                return 0;
        }
    }

    public AComparatorS82S0000000_29(int i) {
        this.$t = i;
    }

    public static final int compare$2(AComparatorS82S0000000_29 aComparatorS82S0000000_29, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((C1400730mRg) obj).LJFF(), ((C1400730mRg) obj2).LJFF());
    }

    public static final int compare$0(AComparatorS82S0000000_29 aComparatorS82S0000000_29, Object obj, Object obj2) {
        Long lValueOf;
        Aweme aweme = ((AwemeCacheBean) obj2).getAweme();
        Long lValueOf2 = null;
        if (aweme != null) {
            lValueOf = Long.valueOf(aweme.getCreateTime());
        } else {
            lValueOf = null;
        }
        Aweme aweme2 = ((AwemeCacheBean) obj).getAweme();
        if (aweme2 != null) {
            lValueOf2 = Long.valueOf(aweme2.getCreateTime());
        }
        return ComparisonsKt__ComparisonsKt.compareValues(lValueOf, lValueOf2);
    }

    public static final int compare$1(AComparatorS82S0000000_29 aComparatorS82S0000000_29, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C1373490ljk) obj).LIZIZ.LLIFFJFJJ().LIZJ.getValue()), Integer.valueOf(((C1373490ljk) obj2).LIZIZ.LLIFFJFJJ().LIZJ.getValue()));
    }

    public static final int compare$3(AComparatorS82S0000000_29 aComparatorS82S0000000_29, Object obj, Object obj2) {
        IMUser iMUser = (IMUser) obj;
        IMUser iMUser2 = (IMUser) obj2;
        if (iMUser.getFollowStatus() == 2 && iMUser2.getFollowStatus() != 2) {
            return -1;
        }
        if (iMUser.getFollowStatus() != 2 && iMUser2.getFollowStatus() == 2) {
            return 1;
        }
        return 0;
    }
}
