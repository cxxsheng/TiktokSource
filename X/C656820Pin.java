package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.regex.Matcher;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Pin, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C656820Pin extends AbstractC656840Pip {
    @Override // X.AbstractC656840Pip
    public final C656850Piq LIZ(InputStream inputStream) throws IOException {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, AbstractC656840Pip.LIZ));
        TreeMap treeMap = new TreeMap();
        ArrayList arrayList = new ArrayList();
        for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
            arrayList.add(line);
            LIZJ(line, treeMap);
        }
        inputStream.close();
        TreeMap treeMap2 = new TreeMap();
        Iterator it = treeMap.keySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            C652880PcR c652880PcR = (C652880PcR) treeMap.get(it.next());
            if (c652880PcR != null) {
                if (i < arrayList.size()) {
                    c652880PcR.LJ = (String) arrayList.get(i);
                }
                treeMap2.put(Integer.valueOf(i), c652880PcR);
                i++;
            }
        }
        return new C656850Piq(treeMap2);
    }

    public static int LIZIZ(String str) {
        List listEmptyList;
        Integer intOrNull;
        int iIntValue;
        List<String> listSplit = new Regex("@").split(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(str, Constants.COLON_SEPARATOR, ".", false, 4, (Object) null), ".", "@", false, 4, (Object) null), 0);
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
        if (strArr.length != 2 && strArr.length != 3) {
            return 0;
        }
        Integer intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(strArr[0]);
        Integer intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(strArr[1]);
        if (strArr.length == 3) {
            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull((String) ArraysKt___ArraysKt.last(strArr));
        } else {
            intOrNull = 0;
        }
        if (intOrNull2 != null && intOrNull3 != null && intOrNull != null) {
            int iIntValue2 = ((intOrNull2.intValue() * 60) + intOrNull3.intValue()) * 1000;
            if (((String) ArraysKt___ArraysKt.last(strArr)).length() == 2) {
                iIntValue = intOrNull.intValue() * 10;
            } else {
                iIntValue = intOrNull.intValue();
            }
            return iIntValue2 + iIntValue;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("time string [");
        sb.append(str);
        sb.append("] is illegal.");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static void LIZJ(String lineInfo, SortedMap lyricsLineInfosTemp) {
        int i;
        boolean z;
        int i2;
        boolean z2;
        Intrinsics.checkNotNullParameter(lyricsLineInfosTemp, "lyricsLineInfosTemp");
        Intrinsics.checkNotNullParameter(lineInfo, "lineInfo");
        try {
            Matcher matcher = AbstractC656840Pip.LIZLLL.matcher(lineInfo);
            if (matcher.find()) {
                Matcher matcher2 = AbstractC656840Pip.LJ.matcher(matcher.group());
                while (matcher2.find()) {
                    C652880PcR c652880PcR = new C652880PcR();
                    String strGroup = matcher2.group();
                    Intrinsics.checkNotNullExpressionValue(strGroup, "group(...)");
                    int length = strGroup.length() - 1;
                    int i3 = 0;
                    boolean z3 = false;
                    while (i3 <= length) {
                        if (!z3) {
                            i2 = i3;
                        } else {
                            i2 = length;
                        }
                        if (Intrinsics.compare((int) strGroup.charAt(i2), 32) > 0) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (!z3) {
                            if (!z2) {
                                z3 = true;
                            } else {
                                i3++;
                            }
                        } else if (!z2) {
                            break;
                        } else {
                            length--;
                        }
                    }
                    String string = strGroup.subSequence(i3, length + 1).toString();
                    String strSubstring = string.substring(StringsKt__StringsKt.indexOf$default((CharSequence) string, '[', 0, false, 6, (Object) null) + 1, StringsKt__StringsKt.lastIndexOf$default((CharSequence) string, ']', 0, false, 6, (Object) null));
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    int iLIZIZ = LIZIZ(strSubstring);
                    c652880PcR.LIZIZ = iLIZIZ;
                    String strSubstring2 = lineInfo.substring(matcher.end(), lineInfo.length());
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    int length2 = strSubstring2.length() - 1;
                    int i4 = 0;
                    boolean z4 = false;
                    while (i4 <= length2) {
                        if (!z4) {
                            i = i4;
                        } else {
                            i = length2;
                        }
                        if (Intrinsics.compare((int) strSubstring2.charAt(i), 32) > 0) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (!z4) {
                            if (!z) {
                                z4 = true;
                            } else {
                                i4++;
                            }
                        } else if (z) {
                            length2--;
                        }
                    }
                    c652880PcR.LIZLLL = strSubstring2.subSequence(i4, length2 + 1).toString();
                    ((TreeMap) lyricsLineInfosTemp).put(Integer.valueOf(iLIZIZ), c652880PcR);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com3.lyr.uti.rea1.lrc2", "par5lin1inf1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("paserLineInfo make a exception ");
            sb.append(e.getMessage());
            ALogger.d("LrcLyricsFileReader", StringBuilderCache.release(sb));
        }
    }
}
