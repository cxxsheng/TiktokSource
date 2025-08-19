package X;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1F49, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F49 {
    public static final C1F42 LIZIZ(boolean z, InterfaceC2304971F4a interfaceC2304971F4a, String str, int i, int i2) {
        if (i2 >= (z ? 1 : 0) + 1) {
            List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
            if (z) {
                listCreateListBuilder.add(new C2304911F3u(Constants.ACCEPT_TIME_SEPARATOR_SERVER));
            }
            listCreateListBuilder.add(new C2304941F3x(CollectionsKt__CollectionsJVMKt.listOf(new C1F4A(Integer.valueOf(i - (z ? 1 : 0)), Integer.valueOf(i2 - (z ? 1 : 0)), interfaceC2304971F4a, str, z))));
            return new C1F42(CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder), CollectionsKt__CollectionsKt.emptyList());
        }
        "Check failed.".toString();
        throw new IllegalStateException("Check failed.");
    }

    public static final C1F42 LIZ(Integer num, Integer num2, Integer num3, InterfaceC2304971F4a setter, String name, boolean z) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        Intrinsics.checkNotNullParameter(setter, "setter");
        Intrinsics.checkNotNullParameter(name, "name");
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 1;
        }
        int i = iIntValue + (z ? 1 : 0);
        if (num2 != null) {
            iIntValue2 = num2.intValue();
            if (z) {
                iIntValue2++;
            }
        } else {
            iIntValue2 = UserPublishActiveness.INVALID_VALUE;
        }
        if (num3 != null) {
            iIntValue3 = num3.intValue();
        } else {
            iIntValue3 = 0;
        }
        int iMin = Math.min(iIntValue2, iIntValue3);
        if (i >= iMin) {
            return LIZIZ(z, setter, name, i, iIntValue2);
        }
        C1F42 c1f42LIZIZ = LIZIZ(z, setter, name, i, i);
        while (i < iMin) {
            i++;
            c1f42LIZIZ = new C1F42(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.listOf((Object[]) new C1F42[]{LIZIZ(z, setter, name, i, i), C1F48.LIZ(CollectionsKt__CollectionsKt.listOf((Object[]) new C1F42[]{new C1F42(CollectionsKt__CollectionsJVMKt.listOf(new C2304911F3u(" ")), CollectionsKt__CollectionsKt.emptyList()), c1f42LIZIZ}))}));
        }
        if (iIntValue3 > iIntValue2) {
            return C1F48.LIZ(CollectionsKt__CollectionsKt.listOf((Object[]) new C1F42[]{new C1F42(CollectionsKt__CollectionsJVMKt.listOf(new C2304911F3u(StringsKt__StringsJVMKt.repeat(" ", iIntValue3 - iIntValue2))), CollectionsKt__CollectionsKt.emptyList()), c1f42LIZIZ}));
        }
        if (iIntValue3 == iIntValue2) {
            return c1f42LIZIZ;
        }
        return new C1F42(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.listOf((Object[]) new C1F42[]{LIZIZ(z, setter, name, iIntValue3 + 1, iIntValue2), c1f42LIZIZ}));
    }
}
