package X;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.helper.ECHostUIService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0N46, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N46 {
    public static final ConcurrentHashMap<String, C0N47> LIZ = new ConcurrentHashMap<>();
    public static final Set<String> LIZIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"douyin_number_abc_medium.otf", "douyin_number_abc_bold.otf", "douyin_number_abc_condensed_medium.otf", "douyin_number_abc_extra_bold.otf", "douyin_number_abc_extra_condensed_medium.otf", "DouyinSansBold.otf"});
    public static final Set<String> LIZJ = SetsKt__SetsJVMKt.setOf("DouyinSansBold.otf");

    public static String LIZ(String colorStr) {
        Intrinsics.checkNotNullParameter(colorStr, "colorStr");
        if (colorStr.length() == 9 && StringsKt__StringsJVMKt.startsWith$default(colorStr, "#", false, 2, null)) {
            String strSubstring = colorStr.substring(7, 9);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strSubstring2 = colorStr.substring(1, 7);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append('#');
            sb.append(strSubstring);
            sb.append(strSubstring2);
            return StringBuilderCache.release(sb);
        }
        return colorStr;
    }

    public static String LIZIZ(long j) {
        if (j <= 0) {
            return "";
        }
        try {
            if (j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                return String.valueOf(j);
            }
            if (j < 100000) {
                String str = String.format("%.1f万", Arrays.copyOf(new Object[]{Double.valueOf(((int) ((j / 10000.0f) * 10)) / 10.0d)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return StringsKt__StringsKt.removeSuffix(str, (CharSequence) ".0万");
            }
            if (j <= 900000) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append((int) (j / 10000));
                sb.append((char) 19975);
                return StringBuilderCache.release(sb);
            }
            return "90万+";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.deepfeed.utl.mal3", "formatNumber", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return "";
        }
    }

    public static Integer LJ(String str) {
        if (str == null) {
            return null;
        }
        try {
            if (StringsKt__StringsJVMKt.startsWith$default(str, "#", false, 2, null)) {
                return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(LIZ(str)));
            }
            if (StringsKt__StringsJVMKt.startsWith$default(str, "rgba", false, 2, null)) {
                return Integer.valueOf(LIZJ(str));
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.deepfeed.utl.mal3", "pacol", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    public static int LIZJ(String str) throws NumberFormatException {
        List listEmptyList;
        int i;
        boolean z;
        int i2;
        boolean z2;
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        String strSubstring = str.substring(5, str.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        List<String> listSplit = new Regex(Constants.ACCEPT_TIME_SEPARATOR_SP).split(strSubstring, 0);
        if (!listSplit.isEmpty()) {
            ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
            while (listIterator.hasPrevious()) {
                if (listIterator.previous().length() != 0) {
                    listEmptyList = CollectionsKt___CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                    break;
                }
            }
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        String[] strArr = (String[]) listEmptyList.toArray(new String[0]);
        try {
            String str2 = strArr[0];
            int length = str2.length() - 1;
            int i5 = 0;
            boolean z5 = false;
            while (i5 <= length) {
                if (!z5) {
                    i4 = i5;
                } else {
                    i4 = length;
                }
                if (Intrinsics.compare((int) str2.charAt(i4), 32) <= 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (!z5) {
                    if (!z4) {
                        z5 = true;
                    } else {
                        i5++;
                    }
                } else {
                    if (!z4) {
                        break;
                    }
                    length--;
                }
            }
            int i6 = Integer.parseInt(str2.subSequence(i5, length + 1).toString());
            String str3 = strArr[1];
            int length2 = str3.length() - 1;
            int i7 = 0;
            boolean z6 = false;
            while (i7 <= length2) {
                if (!z6) {
                    i3 = i7;
                } else {
                    i3 = length2;
                }
                if (Intrinsics.compare((int) str3.charAt(i3), 32) <= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z6) {
                    if (!z3) {
                        z6 = true;
                    } else {
                        i7++;
                    }
                } else {
                    if (!z3) {
                        break;
                    }
                    length2--;
                }
            }
            int i8 = Integer.parseInt(str3.subSequence(i7, length2 + 1).toString());
            String str4 = strArr[2];
            int length3 = str4.length() - 1;
            int i9 = 0;
            boolean z7 = false;
            while (i9 <= length3) {
                if (!z7) {
                    i2 = i9;
                } else {
                    i2 = length3;
                }
                if (Intrinsics.compare((int) str4.charAt(i2), 32) <= 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z7) {
                    if (!z2) {
                        z7 = true;
                    } else {
                        i9++;
                    }
                } else {
                    if (!z2) {
                        break;
                    }
                    length3--;
                }
            }
            int i10 = Integer.parseInt(str4.subSequence(i9, length3 + 1).toString());
            String str5 = strArr[3];
            int length4 = str5.length() - 1;
            int i11 = 0;
            boolean z8 = false;
            while (i11 <= length4) {
                if (!z8) {
                    i = i11;
                } else {
                    i = length4;
                }
                if (Intrinsics.compare((int) str5.charAt(i), 32) <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z8) {
                    if (!z) {
                        z8 = true;
                    } else {
                        i11++;
                    }
                } else {
                    if (!z) {
                        break;
                    }
                    length4--;
                }
            }
            float f = Float.parseFloat(str5.subSequence(i11, length4 + 1).toString());
            if (i6 >= 0 && i6 < 256 && i8 >= 0 && i8 < 256 && i10 >= 0 && i10 < 256 && 0.0f <= f && f <= 1.0f) {
                return Color.argb((int) (f * 255), i6, i8, i10);
            }
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.deepfeed.utl.mal3", "gcolrg", "java/lang/NumberFormatException", ProfileManager.VERSION);
        }
        return 0;
    }

    public static Typeface LIZLLL(String font, Integer num, Context context) {
        String str;
        Typeface duxFont;
        Intrinsics.checkNotNullParameter(font, "font");
        Intrinsics.checkNotNullParameter(context, "context");
        if (Intrinsics.areEqual(font, "DouyinNumberABC-Medium")) {
            str = "douyin_number_abc_medium.otf";
        } else if (Intrinsics.areEqual(font, "DouyinNumberABC-Bold")) {
            str = "douyin_number_abc_bold.otf";
        } else {
            str = font;
        }
        Typeface typefaceCreateFromAsset = null;
        if (!LIZIZ.contains(str)) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fonts/");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        C0N47 c0n47 = LIZ.get(strRelease);
        if (c0n47 != null) {
            duxFont = c0n47.LIZ;
        } else {
            duxFont = null;
        }
        if (duxFont == null) {
            if (LIZJ.contains(font)) {
                duxFont = ECHostUIService.INSTANCE.getDuxFont(context, font);
            } else {
                try {
                    typefaceCreateFromAsset = Typeface.createFromAsset(context.getAssets(), strRelease);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.deepfeed.utl.mal3", "lofon", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                }
                duxFont = typefaceCreateFromAsset;
            }
        }
        if (duxFont != null) {
            LIZ.put(strRelease, new C0N47(duxFont));
            if (num != null && Build.VERSION.SDK_INT >= 28 && duxFont.getWeight() != num.intValue()) {
                return Typeface.create(duxFont, num.intValue(), duxFont.isItalic());
            }
        }
        return duxFont;
    }
}
