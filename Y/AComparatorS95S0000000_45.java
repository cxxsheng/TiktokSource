package Y;

import X.C1G7C;
import java.io.File;
import java.util.Comparator;
import java.util.Map;

/* loaded from: classes41.dex */
public class AComparatorS95S0000000_45 implements Comparator {
    public final int $t;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return compare$0(this, obj, obj2);
            case 1:
                return compare$1(this, obj, obj2);
            case 2:
                return compare$2(this, obj, obj2);
            case 3:
                return compare$3(this, obj, obj2);
            case 4:
                return compare$4(this, obj, obj2);
            default:
                return 0;
        }
    }

    public AComparatorS95S0000000_45(int i) {
        this.$t = i;
    }

    public static final int compare$0(AComparatorS95S0000000_45 aComparatorS95S0000000_45, Object obj, Object obj2) {
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = (byte[]) obj2;
        if (bArr.length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        for (int i = 0; i < bArr.length; i++) {
            byte b = bArr[i];
            byte b2 = bArr2[i];
            if (b != b2) {
                return b - b2;
            }
        }
        return 0;
    }

    public static final int compare$1(AComparatorS95S0000000_45 aComparatorS95S0000000_45, Object obj, Object obj2) {
        return ((C1G7C) ((Map.Entry) obj2).getKey()).LJIIIZ.compareTo(((C1G7C) ((Map.Entry) obj).getKey()).LJIIIZ);
    }

    public static final int compare$2(AComparatorS95S0000000_45 aComparatorS95S0000000_45, Object obj, Object obj2) {
        return Long.compare(((File) obj).lastModified(), ((File) obj2).lastModified());
    }

    public static final int compare$3(AComparatorS95S0000000_45 aComparatorS95S0000000_45, Object obj, Object obj2) {
        return Long.compare(((File) obj).lastModified(), ((File) obj2).lastModified());
    }

    public static final int compare$4(AComparatorS95S0000000_45 aComparatorS95S0000000_45, Object obj, Object obj2) {
        if (obj == obj2) {
            return 0;
        }
        if (obj == null) {
            return -1;
        }
        if (obj2 == null) {
            return 1;
        }
        return String.CASE_INSENSITIVE_ORDER.compare(obj, obj2);
    }
}
