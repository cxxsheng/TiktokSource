package X;

import android.icu.text.AlphabeticIndex;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* renamed from: X.11A1, reason: invalid class name */
/* loaded from: classes33.dex */
public class C11A1 implements InterfaceC381620Eqz {
    public final AlphabeticIndex.ImmutableIndex LIZ;
    public final int LIZIZ;

    @Override // X.InterfaceC381620Eqz
    public final String LIZIZ(String str) {
        int iLIZJ;
        if (C194978119x.LJII(str) || (iLIZJ = LIZJ(str)) < 0 || iLIZJ >= this.LIZIZ + 1) {
            return "#";
        }
        return this.LIZ.getBucket(iLIZJ).getLabel();
    }

    public int LIZJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        int bucketIndex = this.LIZ.getBucketIndex(str);
        if (this.LIZ.getBucket(bucketIndex).getLabelType() != AlphabeticIndex.Bucket.LabelType.NORMAL) {
            return -1;
        }
        return bucketIndex;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C11A1(List<Locale> list) {
        ArrayList arrayList = (ArrayList) list;
        AlphabeticIndex maxLabelCount = new AlphabeticIndex((Locale) arrayList.get(0)).setMaxLabelCount(100);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            maxLabelCount.addLabels(it.next());
        }
        AlphabeticIndex.ImmutableIndex immutableIndexBuildImmutableIndex = maxLabelCount.buildImmutableIndex();
        this.LIZ = immutableIndexBuildImmutableIndex;
        this.LIZIZ = immutableIndexBuildImmutableIndex.getBucketCount();
    }

    @Override // X.InterfaceC381620Eqz
    public final String LIZ(String str) {
        int iLIZLLL;
        if (TextUtils.isEmpty(str)) {
            return "0";
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        int i2 = 0;
        do {
            if (i2 < str.length()) {
                iLIZLLL = LIZLLL(i2, str);
                if (iLIZLLL >= 10) {
                    if (iLIZLLL == 99) {
                        i2++;
                    }
                }
                sb.append(String.valueOf(iLIZLLL));
                i++;
                i2++;
            } else {
                iLIZLLL = 0;
            }
            sb.append("0");
            sb.append(String.valueOf(iLIZLLL));
            i++;
            i2++;
        } while (i < 12);
        return sb.toString();
    }

    public int LIZLLL(int i, String str) {
        int iLIZJ = LIZJ(str.substring(i, i + 1));
        if (iLIZJ == -1) {
            char cCharAt = str.charAt(i);
            if (Character.isUpperCase(cCharAt)) {
                return ((this.LIZIZ + 1) + cCharAt) - 65;
            }
            if (Character.isLowerCase(cCharAt)) {
                return (((this.LIZIZ + 1) + cCharAt) - 97) + 26;
            }
            if (Character.isDigit(cCharAt)) {
                return (((this.LIZIZ + 1) + cCharAt) - 48) + 52;
            }
            if (C194978119x.LJIIJ(cCharAt)) {
                return this.LIZIZ + 1 + 62;
            }
            if (C194978119x.LJII(str.substring(i))) {
                return 99;
            }
            return this.LIZIZ + 1 + 63;
        }
        return iLIZJ;
    }
}
