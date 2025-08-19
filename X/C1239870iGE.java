package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.cache.experiment.TimeStage;
import com.ss.android.ugc.aweme.feed.cache.loader.store.update.AllStrategyGroup;
import com.ss.android.ugc.aweme.feed.cache.loader.store.update.AnyStrategyGroup;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0iGE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1239870iGE implements InterfaceC1239890iGG {
    public final String LIZ;
    public final TimeStage LIZIZ;

    @Override // X.InterfaceC1239890iGG
    public final InterfaceC1239860iGD create() {
        String str = this.LIZ;
        if (str != null && str.length() != 0) {
            return LIZIZ(this.LIZ);
        }
        return null;
    }

    public final InterfaceC1239860iGD LIZIZ(String str) {
        if (StringsKt__StringsJVMKt.startsWith$default(str, "any", false, 2, null)) {
            String strSubstring = str.substring(4, str.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return new AnyStrategyGroup(LIZ(strSubstring));
        }
        if (StringsKt__StringsJVMKt.startsWith$default(str, "all", false, 2, null)) {
            String strSubstring2 = str.substring(4, str.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            return new AllStrategyGroup(LIZ(strSubstring2));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invalid rule: ");
        sb.append(str);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public final List<InterfaceC1239860iGD> LIZ(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            int i5 = i2 + 1;
            if (cCharAt != '(') {
                if (cCharAt == ')') {
                    i3--;
                }
            } else {
                i3++;
            }
            if (i3 == 0) {
                if (cCharAt == ')') {
                    String strSubstring = str.substring(i4, i5);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    C20224513y4.LIZIZ(arrayList, LIZIZ(strSubstring));
                    i4 = i2 + 2;
                } else {
                    InterfaceC1239860iGD interfaceC1239860iGDLIZ = null;
                    int iIntValue = -1;
                    if (cCharAt == ',' && i4 < i2) {
                        String strSubstring2 = str.substring(i4, i2);
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strSubstring2);
                        if (intOrNull != null) {
                            iIntValue = intOrNull.intValue();
                        }
                        TimeStage timeStage = this.LIZIZ;
                        if (iIntValue >= 0) {
                            interfaceC1239860iGDLIZ = C1239820iG9.LIZ(1 << iIntValue, timeStage);
                        }
                        C20224513y4.LIZIZ(arrayList, interfaceC1239860iGDLIZ);
                        i4 = i5;
                    } else if (i2 == str.length() - 1) {
                        String strSubstring3 = str.substring(i4, i5);
                        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                        Integer intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(strSubstring3);
                        if (intOrNull2 != null) {
                            iIntValue = intOrNull2.intValue();
                        }
                        TimeStage timeStage2 = this.LIZIZ;
                        if (iIntValue >= 0) {
                            interfaceC1239860iGDLIZ = C1239820iG9.LIZ(1 << iIntValue, timeStage2);
                        }
                        C20224513y4.LIZIZ(arrayList, interfaceC1239860iGDLIZ);
                    }
                }
            }
            i++;
            i2 = i5;
        }
        return arrayList;
    }

    public C1239870iGE(String str, TimeStage timeStage) {
        this.LIZ = str;
        this.LIZIZ = timeStage;
    }
}
