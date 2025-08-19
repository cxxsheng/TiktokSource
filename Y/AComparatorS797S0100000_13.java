package Y;

import com.ss.android.ugc.aweme.face2face.net.Face2FaceUser;
import com.ss.android.ugc.aweme.face2face.v2.F2FUserViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class AComparatorS797S0100000_13 implements Comparator {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ int compare$1(AComparatorS797S0100000_13 aComparatorS797S0100000_13, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS797S0100000_13.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$2(AComparatorS797S0100000_13 aComparatorS797S0100000_13, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS797S0100000_13.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$3(AComparatorS797S0100000_13 aComparatorS797S0100000_13, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS797S0100000_13.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$4(AComparatorS797S0100000_13 aComparatorS797S0100000_13, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS797S0100000_13.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$5(AComparatorS797S0100000_13 aComparatorS797S0100000_13, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS797S0100000_13.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$6(AComparatorS797S0100000_13 aComparatorS797S0100000_13, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS797S0100000_13.l0).invoke(obj, obj2)).intValue();
    }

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
            case 4:
                return compare$4(this, t2, t3);
            case 5:
                return compare$5(this, t2, t3);
            case 6:
                return compare$6(this, t2, t3);
            default:
                return 0;
        }
    }

    public AComparatorS797S0100000_13(Function2 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public AComparatorS797S0100000_13(F2FUserViewModel f2FUserViewModel, int i) {
        this.$t = i;
        this.l0 = f2FUserViewModel;
    }

    public static final int compare$0(AComparatorS797S0100000_13 aComparatorS797S0100000_13, Object obj, Object obj2) {
        String uid;
        Map<String, Long> map = ((F2FUserViewModel) aComparatorS797S0100000_13.l0).z;
        User user = ((Face2FaceUser) obj).user;
        String uid2 = null;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        Long l = (Long) ((LinkedHashMap) map).get(uid);
        Map<String, Long> map2 = ((F2FUserViewModel) aComparatorS797S0100000_13.l0).z;
        User user2 = ((Face2FaceUser) obj2).user;
        if (user2 != null) {
            uid2 = user2.getUid();
        }
        return ComparisonsKt__ComparisonsKt.compareValues(l, (Long) ((LinkedHashMap) map2).get(uid2));
    }
}
