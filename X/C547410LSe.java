package X;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* renamed from: X.0LSe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C547410LSe<T> implements Comparator<T> {
    public final /* synthetic */ String a;

    public C547410LSe(String str) {
        this.a = str;
    }

    @Override // java.util.Comparator
    public final int compare(T t2, T t3) {
        int iIntValue;
        Integer num = ((InterfaceC547400LSd) t2).providePriorityInfo().get(this.a);
        int iIntValue2 = UserPublishActiveness.INVALID_VALUE;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = UserPublishActiveness.INVALID_VALUE;
        }
        Integer numValueOf = Integer.valueOf(iIntValue);
        Integer num2 = ((InterfaceC547400LSd) t3).providePriorityInfo().get(this.a);
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        }
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, Integer.valueOf(iIntValue2));
    }
}
