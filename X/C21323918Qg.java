package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.socialnotice.bean.InteractiveTitleParamStruct;
import java.util.Iterator;
import java.util.List;
import kotlin.Triple;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.18Qg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21323918Qg {
    public static final /* synthetic */ int LIZ = 0;

    public static Triple LIZ(String str, List list, boolean z, int i, int i2) {
        List listReversed;
        String name;
        String strRelease;
        String strValueOf;
        if ((i2 & 4) != 0) {
            z = false;
        }
        if ((i2 & 8) != 0) {
            i = 8;
        }
        String string = null;
        if (list != null) {
            listReversed = CollectionsKt___CollectionsKt.reversed(list);
        } else {
            listReversed = null;
        }
        String str2 = "";
        if (listReversed != null) {
            Iterator it = listReversed.iterator();
            if (it.hasNext()) {
                InteractiveTitleParamStruct interactiveTitleParamStruct = (InteractiveTitleParamStruct) it.next();
                if (z) {
                    name = interactiveTitleParamStruct.getSecName();
                } else {
                    name = interactiveTitleParamStruct.getName();
                }
                if (interactiveTitleParamStruct.getNeedTruncation() && name != null && name.length() >= i) {
                    int i3 = 0;
                    int i4 = 0;
                    int i5 = 0;
                    while (true) {
                        if (i3 >= name.length()) {
                            break;
                        }
                        char cCharAt = name.charAt(i3);
                        int i6 = i4 + 1;
                        if (i5 >= i * 2) {
                            StringBuilder sb = StringBuilderCache.get();
                            String strSubstring = name.substring(0, i4);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            sb.append(strSubstring);
                            sb.append((char) 8230);
                            name = StringBuilderCache.release(sb);
                            break;
                        }
                        if (IMProxy.get().getContactService().LJIIJ(cCharAt)) {
                            i5 += 2;
                        } else {
                            i5++;
                        }
                        i3++;
                        i4 = i6;
                    }
                }
                if (C14H2.LIZIZ(name)) {
                    strRelease = "";
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(name);
                    sb2.append(' ');
                    strRelease = StringBuilderCache.release(sb2);
                }
                if (C14H2.LIZIZ(name)) {
                    strValueOf = "";
                } else {
                    strValueOf = String.valueOf(name);
                }
                if (interactiveTitleParamStruct.getIndex() == 0) {
                    if (str != null) {
                        string = StringsKt__StringsKt.replaceRange((CharSequence) str, interactiveTitleParamStruct.getIndex(), interactiveTitleParamStruct.getIndex(), (CharSequence) strRelease).toString();
                    }
                    if (str == null) {
                        str = "";
                    }
                    if (string != null) {
                        str2 = string;
                    }
                    return new Triple(strValueOf, str, str2);
                }
                if (name == null) {
                    name = "";
                }
                if (str != null) {
                    string = StringsKt__StringsKt.replaceRange((CharSequence) str, interactiveTitleParamStruct.getIndex(), interactiveTitleParamStruct.getIndex(), (CharSequence) name).toString();
                }
                if (str == null) {
                    str = "";
                }
                if (string != null) {
                    str2 = string;
                }
                return new Triple(name, str, str2);
            }
        }
        if (str == null) {
            str = "";
        }
        return new Triple("", "", str);
    }
}
