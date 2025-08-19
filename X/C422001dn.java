package X;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01dn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C422001dn {
    public static final int LIZ(final int i, final List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Function1<Integer, Integer> function1 = new Function1<Integer, Integer>() { // from class: com.ss.android.ugc.aweme.o.utils.ListExtKt$findIntervalIndex$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
                int iIntValue;
                int iIntValue2 = num.intValue();
                int iIntValue3 = list.get(iIntValue2).intValue();
                Integer num2 = (Integer) CollectionsKt___CollectionsKt.getOrNull(list, iIntValue2 + 1);
                if (num2 != null) {
                    iIntValue = num2.intValue();
                } else {
                    iIntValue = UserPublishActiveness.INVALID_VALUE;
                }
                int i2 = i;
                if (iIntValue3 <= i2 && i2 < iIntValue) {
                    return 0;
                }
                if (i2 < iIntValue3) {
                    return 1;
                }
                return -1;
            }
        };
        int size = list.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            int iIntValue = ((Number) function1.invoke(Integer.valueOf(i3))).intValue();
            if (iIntValue < 0) {
                i2 = i3 + 1;
            } else if (iIntValue > 0) {
                size = i3 - 1;
            } else {
                return i3;
            }
        }
        return -1;
    }
}
