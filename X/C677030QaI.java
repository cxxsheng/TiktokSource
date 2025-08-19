package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Calendar;
import java.util.List;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0QaI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C677030QaI {
    public static final Triple<Integer, Integer, Integer> LIZJ() {
        String stringValue = ABManager.getInstance().getStringValue(true, "past_memory_mock_today", 31744, "");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        if (stringValue.length() == 0) {
            Calendar calendar = Calendar.getInstance();
            return new Triple<>(Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(5)));
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) stringValue, new String[]{"."}, false, 0, 6, (Object) null);
        return new Triple<>(2026, Integer.valueOf(Integer.parseInt((String) listSplit$default.get(0))), Integer.valueOf(Integer.parseInt((String) listSplit$default.get(1))));
    }

    public static final String LJFF(int i) {
        if (i < 10) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('0');
            sb.append(i);
            return StringBuilderCache.release(sb);
        }
        return String.valueOf(i);
    }

    public static final int LJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String strSubstring = str.substring(str.length() - 1, str.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        if (Intrinsics.areEqual(strSubstring, "2")) {
            return 2;
        }
        if (Intrinsics.areEqual(strSubstring, ProfileManager.VERSION)) {
            return 1;
        }
        return 0;
    }

    public static final String LIZIZ(int i, Triple dateInfo) {
        Intrinsics.checkNotNullParameter(dateInfo, "dateInfo");
        if (i != 1) {
            if (i != 2) {
                int iIntValue = ((Number) dateInfo.getFirst()).intValue();
                int iIntValue2 = ((Number) dateInfo.getSecond()).intValue();
                int iIntValue3 = ((Number) dateInfo.getThird()).intValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(iIntValue);
                sb.append(LJFF(iIntValue2));
                sb.append(LJFF(iIntValue3));
                return StringBuilderCache.release(sb);
            }
            int iIntValue4 = ((Number) dateInfo.getFirst()).intValue();
            int iIntValue5 = ((Number) dateInfo.getSecond()).intValue();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(iIntValue4);
            sb2.append(LJFF(iIntValue5));
            return StringBuilderCache.release(sb2);
        }
        Triple<Integer, Integer, Integer> tripleLIZLLL = LIZLLL(((Number) dateInfo.getFirst()).intValue(), ((Number) dateInfo.getSecond()).intValue(), ((Number) dateInfo.getThird()).intValue());
        int iIntValue6 = tripleLIZLLL.getFirst().intValue();
        int iIntValue7 = tripleLIZLLL.getSecond().intValue();
        int iIntValue8 = tripleLIZLLL.getThird().intValue();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(iIntValue6);
        sb3.append(LJFF(iIntValue7));
        sb3.append(LJFF(iIntValue8));
        return StringBuilderCache.release(sb3);
    }

    public static final Triple<Integer, Integer, Integer> LIZLLL(int i, int i2, int i3) {
        int i4;
        Calendar calendar = Calendar.getInstance();
        calendar.set(i, i2 - 1, i3);
        int i5 = calendar.get(7);
        if (i5 == 1) {
            i4 = 6;
        } else {
            i4 = i5 - 2;
        }
        if (i4 > 0) {
            calendar.add(5, -i4);
        }
        return new Triple<>(Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(5)));
    }

    public static final String LIZ(Triple<Integer, Integer, Integer> dateInfo, int i, int i2) {
        Intrinsics.checkNotNullParameter(dateInfo, "dateInfo");
        if (i != 1) {
            if (i != 2) {
                int iIntValue = dateInfo.getFirst().intValue();
                int iIntValue2 = dateInfo.getSecond().intValue();
                int iIntValue3 = dateInfo.getThird().intValue();
                if (i2 == 1) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(iIntValue);
                    sb.append(LJFF(iIntValue2));
                    sb.append(LJFF(iIntValue3));
                    sb.append('0');
                    return StringBuilderCache.release(sb);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("PASTYEARTODAY_");
                sb2.append(iIntValue);
                sb2.append('-');
                sb2.append(LJFF(iIntValue2));
                sb2.append('-');
                sb2.append(LJFF(iIntValue3));
                return StringBuilderCache.release(sb2);
            }
            int iIntValue4 = dateInfo.getFirst().intValue();
            int iIntValue5 = dateInfo.getSecond().intValue();
            if (i2 == 1) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(iIntValue4);
                sb3.append(LJFF(iIntValue5));
                sb3.append("012");
                return StringBuilderCache.release(sb3);
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("PASTYEARMONTH_");
            sb4.append(iIntValue4);
            sb4.append('-');
            sb4.append(LJFF(iIntValue5));
            return StringBuilderCache.release(sb4);
        }
        Triple<Integer, Integer, Integer> tripleLIZLLL = LIZLLL(dateInfo.getFirst().intValue(), dateInfo.getSecond().intValue(), dateInfo.getThird().intValue());
        int iIntValue6 = tripleLIZLLL.getFirst().intValue();
        int iIntValue7 = tripleLIZLLL.getSecond().intValue();
        int iIntValue8 = tripleLIZLLL.getThird().intValue();
        if (i2 == 1) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(iIntValue6);
            sb5.append(LJFF(iIntValue7));
            sb5.append(LJFF(iIntValue8));
            sb5.append('1');
            return StringBuilderCache.release(sb5);
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("PASTYEARWEEK_");
        sb6.append(iIntValue6);
        sb6.append('-');
        sb6.append(LJFF(iIntValue7));
        sb6.append('-');
        sb6.append(LJFF(iIntValue8));
        return StringBuilderCache.release(sb6);
    }
}
