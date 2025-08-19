package X;

import androidx.core.util.Pair;
import java.util.Comparator;

/* renamed from: X.0Lqa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C559730Lqa implements Comparator<Pair<String, Float>> {
    @Override // java.util.Comparator
    public final int compare(Pair<String, Float> pair, Pair<String, Float> pair2) {
        float fFloatValue = pair.second.floatValue();
        float fFloatValue2 = pair2.second.floatValue();
        if (fFloatValue2 > fFloatValue) {
            return 1;
        }
        if (fFloatValue > fFloatValue2) {
            return -1;
        }
        return 0;
    }
}
