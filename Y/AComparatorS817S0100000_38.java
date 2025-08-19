package Y;

import X.C19412110qK;
import com.ss.android.ugc.aweme.profile.model.CardEntryEditWrapModel;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.Comparator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class AComparatorS817S0100000_38 implements Comparator {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ int compare$1(AComparatorS817S0100000_38 aComparatorS817S0100000_38, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS817S0100000_38.l0).invoke(obj, obj2)).intValue();
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return compare$0(this, obj, obj2);
            case 1:
                return compare$1(this, obj, obj2);
            default:
                return 0;
        }
    }

    public AComparatorS817S0100000_38(Function2 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public AComparatorS817S0100000_38(C19412110qK c19412110qK, int i) {
        this.$t = i;
        this.l0 = c19412110qK;
    }

    public static final int compare$0(AComparatorS817S0100000_38 aComparatorS817S0100000_38, Object obj, Object obj2) {
        int iIndexOf;
        C19412110qK c19412110qK = (C19412110qK) aComparatorS817S0100000_38.l0;
        CardEntryEditWrapModel cardEntryEditWrapModel = (CardEntryEditWrapModel) obj;
        CardEntryEditWrapModel cardEntryEditWrapModel2 = (CardEntryEditWrapModel) obj2;
        boolean zContains = c19412110qK.a.contains(Integer.valueOf(cardEntryEditWrapModel.LIZ().type));
        int iIndexOf2 = UserPublishActiveness.INVALID_VALUE;
        if (zContains) {
            iIndexOf = c19412110qK.a.indexOf(Integer.valueOf(cardEntryEditWrapModel.LIZ().type));
        } else {
            iIndexOf = UserPublishActiveness.INVALID_VALUE;
        }
        if (c19412110qK.a.contains(Integer.valueOf(cardEntryEditWrapModel.LIZ().type))) {
            iIndexOf2 = c19412110qK.a.indexOf(Integer.valueOf(cardEntryEditWrapModel2.LIZ().type));
        }
        return iIndexOf - iIndexOf2;
    }
}
