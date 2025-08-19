package Y;

import X.C1433305cW;
import com.ss.android.ugc.aweme.im.business.cleanstoragepage.model.AttachmentType;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* loaded from: classes23.dex */
public class AComparatorS789S0100000_2 implements Comparator {
    public final int $t;
    public Object l0;

    @Override // java.util.Comparator
    public final int compare(T t2, T t3) {
        switch (this.$t) {
            case 0:
                return compare$0(this, t2, t3);
            case 1:
                return compare$1(this, t2, t3);
            case 2:
                return compare$2(this, t2, t3);
            default:
                return 0;
        }
    }

    public AComparatorS789S0100000_2(AttachmentType attachmentType, int i) {
        this.$t = i;
        this.l0 = attachmentType;
    }

    public static final int compare$0(AComparatorS789S0100000_2 aComparatorS789S0100000_2, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C1433305cW) obj2).LIZ((AttachmentType) aComparatorS789S0100000_2.l0, true)), Long.valueOf(((C1433305cW) obj).LIZ((AttachmentType) aComparatorS789S0100000_2.l0, true)));
    }

    public static final int compare$1(AComparatorS789S0100000_2 aComparatorS789S0100000_2, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C1433305cW) obj2).LIZ((AttachmentType) aComparatorS789S0100000_2.l0, true)), Long.valueOf(((C1433305cW) obj).LIZ((AttachmentType) aComparatorS789S0100000_2.l0, true)));
    }

    public static final int compare$2(AComparatorS789S0100000_2 aComparatorS789S0100000_2, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C1433305cW) obj2).LIZ((AttachmentType) aComparatorS789S0100000_2.l0, true)), Long.valueOf(((C1433305cW) obj).LIZ((AttachmentType) aComparatorS789S0100000_2.l0, true)));
    }
}
