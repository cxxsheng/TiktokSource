package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0IEW, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IEW {
    public final ArrayList<C467310IEc> LIZ = new ArrayList<>();
    public final Pattern LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\[\\d{1,2}:\\d{1,2}([\\.:]\\d{1,3})?\\]");

    public static void LIZ(String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        try {
            Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\[(offset):[^\\]]+\\]").matcher(line);
            while (matcher.find()) {
                String strGroup = matcher.group();
                Intrinsics.checkNotNull(strGroup);
                String strSubstring = strGroup.substring(1, 7);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                Intrinsics.areEqual(strSubstring, "offset");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.mu.lr.lrc1", "girlyridtag1", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "creation_jdk_17_marcher");
        }
    }

    public static long LIZJ(String line) throws NumberFormatException {
        long j;
        Intrinsics.checkNotNullParameter(line, "line");
        String string = StringsKt__StringsKt.trim((CharSequence) line).toString();
        String strSubstring = string.substring(1, string.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strSubstring, new String[]{Constants.COLON_SEPARATOR, "."}, false, 0, 6, (Object) null);
        if (listSplit$default.size() < 2) {
            return -1L;
        }
        if (listSplit$default.size() == 2) {
            try {
                int i = Integer.parseInt((String) listSplit$default.get(0));
                int i2 = Integer.parseInt((String) listSplit$default.get(1));
                if (i >= 0 && i2 >= 0 && i2 < 60) {
                    return ((i * 60) + i2) * 1000;
                }
                throw new NumberFormatException();
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.mu.lr.lrc1", "girtioflin1", "java/lang/NumberFormatException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return -1L;
            }
        }
        if (listSplit$default.size() == 3) {
            try {
                int i3 = Integer.parseInt((String) listSplit$default.get(0));
                int i4 = Integer.parseInt((String) listSplit$default.get(1));
                int i5 = Integer.parseInt((String) listSplit$default.get(2));
                if (i3 >= 0 && i4 >= 0 && i4 < 60 && i5 >= 0 && i5 <= 999) {
                    int i6 = (i3 * 60) + i4;
                    if (i5 > 99) {
                        j = i6 * 1000;
                    } else {
                        j = i6 * 1000;
                        i5 *= 10;
                    }
                    return j + i5;
                }
                throw new NumberFormatException();
            } catch (NumberFormatException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.mu.lr.lrc1", "girtioflin1", "java/lang/NumberFormatException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        return -1L;
    }

    public final void LIZIZ(String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        try {
            Matcher matcher = this.LIZIZ.matcher(line);
            ArrayList arrayList = new ArrayList();
            int iEnd = 0;
            while (matcher.find()) {
                String strGroup = matcher.group();
                Intrinsics.checkNotNullExpressionValue(strGroup, "group(...)");
                arrayList.add(Long.valueOf(LIZJ(strGroup)));
                iEnd = matcher.end();
                ((Number) CollectionsKt___CollectionsKt.last((List) arrayList)).longValue();
            }
            String strSubstring = line.substring(iEnd, line.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String string = StringsKt__StringsKt.trim((CharSequence) strSubstring).toString();
            if (StringsKt__StringsJVMKt.startsWith$default(string, "[", false, 2, null) && StringsKt__StringsJVMKt.endsWith$default(string, "]", false, 2, null)) {
                string = "";
            } else if (string == null) {
                return;
            }
            if (string.length() != 0) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    long jLongValue = ((Number) it.next()).longValue();
                    if (jLongValue != -1) {
                        this.LIZ.add(new C467310IEc(jLongValue / 1000.0f, string));
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.mu.lr.lrc1", "girlyrtitag1", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "creation_jdk_17_marcher");
        }
    }

    public final String LIZLLL(String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        StringBuffer stringBuffer = new StringBuffer();
        try {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) line, new String[]{"]"}, false, 0, 6, (Object) null);
            int size = listSplit$default.size();
            for (int i = 0; i < size; i++) {
                String strRelease = (String) listSplit$default.get(i);
                if (i == listSplit$default.size() - 1) {
                    if (StringsKt__StringsJVMKt.endsWith$default(strRelease, "]", false, 2, null)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strRelease);
                        sb.append(']');
                        strRelease = StringBuilderCache.release(sb);
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(']');
                    strRelease = StringBuilderCache.release(sb2);
                }
                if (StringsKt__StringsJVMKt.startsWith$default(strRelease, "[", false, 2, null) && StringsKt__StringsJVMKt.endsWith$default(strRelease, "]", false, 2, null)) {
                    if (this.LIZIZ.matcher(strRelease).find()) {
                        stringBuffer.append(strRelease);
                    } else {
                        return "";
                    }
                } else {
                    stringBuffer.append(strRelease);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.mu.lr.lrc1", "remircom1", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "creation_jdk_17_marcher");
        }
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
