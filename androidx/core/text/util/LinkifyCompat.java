package androidx.core.text.util;

import X.C1G0I;
import X.C1G0J;
import X.C1G0K;
import Y.AComparatorS99S0000000_50;
import android.os.Build;
import android.text.Spannable;
import android.text.style.URLSpan;
import android.text.util.Linkify;
import android.webkit.WebView;
import androidx.core.util.PatternsCompat;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes47.dex */
public final class LinkifyCompat {
    public static final AComparatorS99S0000000_50 LIZ = new AComparatorS99S0000000_50(8);

    public static String LIZ(String str) throws NumberFormatException {
        int length;
        MatchResult matchResult;
        if (Build.VERSION.SDK_INT >= 28) {
            return WebView.findAddress(str);
        }
        Matcher matcher = C1G0I.LIZJ.matcher(str);
        int i = 0;
        int iEnd = 0;
        while (matcher.find(iEnd)) {
            if (C1G0I.LIZ(matcher.group(i))) {
                int iStart = matcher.start();
                int iEnd2 = matcher.end();
                Matcher matcher2 = C1G0I.LIZIZ.matcher(str);
                String strGroup = "";
                boolean z = false;
                int i2 = 1;
                int i3 = 1;
                boolean z2 = true;
                int i4 = -1;
                int iEnd3 = -1;
                while (iEnd2 < str.length()) {
                    if (!matcher2.find(iEnd2)) {
                        length = str.length();
                    } else if (matcher2.end() - matcher2.start() > 25) {
                        length = matcher2.end();
                    } else {
                        while (iEnd2 < matcher2.start()) {
                            int i5 = iEnd2 + 1;
                            if ("\n\u000b\f\r\u0085\u2028\u2029".indexOf(str.charAt(iEnd2)) != -1) {
                                i2++;
                            }
                            iEnd2 = i5;
                        }
                        if (i2 <= 5 && (i3 = i3 + 1) <= 14) {
                            if (iEnd2 <= 0 || ":,\"'\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029".indexOf(str.charAt(iEnd2 - 1)) != -1) {
                                Matcher matcherRegion = C1G0I.LIZJ.matcher(str).region(iEnd2, str.length());
                                if (matcherRegion.lookingAt() && C1G0I.LIZ(matcherRegion.toMatchResult().group(0))) {
                                    if (z2 && i2 > 1) {
                                        iEnd3 = -iEnd2;
                                        i = 0;
                                        break;
                                    }
                                    if (i4 == -1) {
                                        i4 = iEnd2;
                                    }
                                    i = 0;
                                    strGroup = matcher2.group(i);
                                    iEnd2 = matcher2.end();
                                }
                            }
                            if (!C1G0I.LJ.matcher(matcher2.group(0)).matches()) {
                                if (i3 == 5) {
                                    if (!z) {
                                        iEnd2 = matcher2.end();
                                    }
                                } else if (z && i3 > 4) {
                                }
                                if (iEnd2 <= 0 || ",*•\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029".indexOf(str.charAt(iEnd2 - 1)) != -1) {
                                    Matcher matcherRegion2 = C1G0I.LIZLLL.matcher(str).region(iEnd2, str.length());
                                    if (matcherRegion2.lookingAt() && (matchResult = matcherRegion2.toMatchResult()) != null) {
                                        if (strGroup.equals("et") && matchResult.group(0).equals("al")) {
                                            iEnd2 = matchResult.end();
                                        } else {
                                            Matcher matcher3 = C1G0I.LIZIZ.matcher(str);
                                            if (matcher3.find(matchResult.end())) {
                                                String strGroup2 = matcher3.group(0);
                                                int iGroupCount = matchResult.groupCount();
                                                while (true) {
                                                    if (iGroupCount <= 0) {
                                                        break;
                                                    }
                                                    int i6 = iGroupCount - 1;
                                                    if (matchResult.group(iGroupCount) != null) {
                                                        iGroupCount = i6;
                                                        break;
                                                    }
                                                    iGroupCount = i6;
                                                }
                                                if (C1G0I.LJI.matcher(strGroup2).matches()) {
                                                    C1G0K c1g0k = C1G0I.LIZ[iGroupCount];
                                                    c1g0k.getClass();
                                                    int i7 = Integer.parseInt(strGroup2.substring(0, 2));
                                                    if ((c1g0k.LIZ <= i7 && i7 <= c1g0k.LIZIZ) || i7 == c1g0k.LIZJ || i7 == c1g0k.LIZLLL) {
                                                        iEnd3 = matcher3.end();
                                                        i = 0;
                                                        break;
                                                    }
                                                }
                                            } else {
                                                iEnd3 = matchResult.end();
                                            }
                                        }
                                    }
                                }
                            } else {
                                z = true;
                            }
                            i = 0;
                            z2 = false;
                            strGroup = matcher2.group(i);
                            iEnd2 = matcher2.end();
                        }
                        i = 0;
                        break;
                    }
                    iEnd3 = -length;
                    i = 0;
                }
                if (iEnd3 <= 0) {
                    if (i4 <= 0) {
                        i4 = iEnd2;
                    }
                    iEnd3 = -i4;
                    if (iEnd3 <= 0) {
                        iEnd = -iEnd3;
                    } else {
                        return str.substring(iStart, iEnd3);
                    }
                } else {
                    return str.substring(iStart, iEnd3);
                }
            } else {
                iEnd = matcher.end();
            }
        }
        return null;
    }

    public static boolean addLinks(Spannable spannable, int i) throws NumberFormatException, UnsupportedEncodingException {
        int i2;
        int i3;
        int i4;
        int i5;
        int iIndexOf;
        if (Build.VERSION.SDK_INT >= 28) {
            return Linkify.addLinks(spannable, i);
        }
        if (i == 0) {
            return false;
        }
        Object[] objArr = (URLSpan[]) spannable.getSpans(0, spannable.length(), URLSpan.class);
        for (int length = objArr.length - 1; length >= 0; length--) {
            spannable.removeSpan(objArr[length]);
        }
        if ((i & 4) != 0) {
            Linkify.addLinks(spannable, 4);
        }
        ArrayList arrayList = new ArrayList();
        if ((i & 1) != 0) {
            LIZIZ(arrayList, spannable, PatternsCompat.LIZ, new String[]{"http://", "https://", "rtsp://"}, Linkify.sUrlMatchFilter);
        }
        if ((i & 2) != 0) {
            LIZIZ(arrayList, spannable, PatternsCompat.LIZIZ, new String[]{"mailto:"}, null);
        }
        if ((i & 8) != 0) {
            String string = spannable.toString();
            int i6 = 0;
            while (true) {
                try {
                    String strLIZ = LIZ(string);
                    if (strLIZ == null || (iIndexOf = string.indexOf(strLIZ)) < 0) {
                        break;
                    }
                    C1G0J c1g0j = new C1G0J();
                    int length2 = strLIZ.length() + iIndexOf;
                    c1g0j.LIZJ = iIndexOf + i6;
                    i6 += length2;
                    c1g0j.LIZLLL = i6;
                    string = string.substring(length2);
                    try {
                        String strEncode = URLEncoder.encode(strLIZ, "UTF-8");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("geo:0,0?q=");
                        sb.append(strEncode);
                        c1g0j.LIZIZ = StringBuilderCache.release(sb);
                        arrayList.add(c1g0j);
                    } catch (UnsupportedEncodingException unused) {
                    }
                } catch (UnsupportedOperationException unused2) {
                }
            }
        }
        for (URLSpan uRLSpan : (URLSpan[]) spannable.getSpans(0, spannable.length(), URLSpan.class)) {
            C1G0J c1g0j2 = new C1G0J();
            c1g0j2.LIZ = uRLSpan;
            c1g0j2.LIZJ = spannable.getSpanStart(uRLSpan);
            c1g0j2.LIZLLL = spannable.getSpanEnd(uRLSpan);
            arrayList.add(c1g0j2);
        }
        Collections.sort(arrayList, LIZ);
        int size = arrayList.size();
        int i7 = 0;
        while (true) {
            int i8 = size - 1;
            if (i7 >= i8) {
                break;
            }
            C1G0J c1g0j3 = (C1G0J) arrayList.get(i7);
            int i9 = i7 + 1;
            C1G0J c1g0j4 = (C1G0J) arrayList.get(i9);
            int i10 = c1g0j3.LIZJ;
            int i11 = c1g0j4.LIZJ;
            if (i10 <= i11 && (i2 = c1g0j3.LIZLLL) > i11) {
                int i12 = c1g0j4.LIZLLL;
                if (i12 > i2 && (i4 = i2 - i10) <= (i5 = i12 - i11)) {
                    if (i4 < i5) {
                        i3 = i7;
                    }
                } else {
                    i3 = i9;
                }
                if (i3 != -1) {
                    Object obj = ((C1G0J) arrayList.get(i3)).LIZ;
                    if (obj != null) {
                        spannable.removeSpan(obj);
                    }
                    arrayList.remove(i3);
                    size = i8;
                }
            }
            i7 = i9;
        }
        if (arrayList.size() == 0) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C1G0J c1g0j5 = (C1G0J) it.next();
            if (c1g0j5.LIZ == null) {
                spannable.setSpan(new URLSpan(c1g0j5.LIZIZ), c1g0j5.LIZJ, c1g0j5.LIZLLL, 33);
            }
        }
        return true;
    }

    public static void LIZIZ(ArrayList arrayList, Spannable spannable, Pattern pattern, String[] strArr, Linkify.MatchFilter matchFilter) {
        Matcher matcher = pattern.matcher(spannable);
        while (matcher.find()) {
            int iStart = matcher.start();
            int iEnd = matcher.end();
            String strGroup = matcher.group(0);
            if (matchFilter == null || matchFilter.acceptMatch(spannable, iStart, iEnd)) {
                if (strGroup != null) {
                    C1G0J c1g0j = new C1G0J();
                    int length = strArr.length;
                    int i = 0;
                    while (true) {
                        if (i < length) {
                            String str = strArr[i];
                            if (strGroup.regionMatches(true, 0, str, 0, str.length())) {
                                strGroup = strGroup;
                                if (!strGroup.regionMatches(false, 0, str, 0, str.length())) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(str);
                                    sb.append(strGroup.substring(str.length()));
                                    strGroup = StringBuilderCache.release(sb);
                                }
                            } else {
                                i++;
                            }
                        } else if (strArr.length > 0) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(strArr[0]);
                            sb2.append(strGroup);
                            strGroup = StringBuilderCache.release(sb2);
                        }
                    }
                    c1g0j.LIZIZ = strGroup;
                    c1g0j.LIZJ = iStart;
                    c1g0j.LIZLLL = iEnd;
                    arrayList.add(c1g0j);
                }
            }
        }
    }
}
