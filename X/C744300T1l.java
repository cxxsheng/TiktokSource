package X;

import Y.AComparatorS70S0000000_17;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.editSticker.text.bean.AVCreateAnchorInfo;
import com.ss.android.ugc.aweme.editSticker.text.bean.InteractTextStructWrap;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerString;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextUnderlineIndexRange;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextWrap;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0T1l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C744300T1l {
    public static int LIZ;

    public static final List<TextStickerTextWrap> LJ(String str) {
        return CollectionsKt__CollectionsKt.arrayListOf(LIZJ(str, false));
    }

    public static final boolean LJIILJJIL(List<TextStickerTextWrap> list) {
        if (list == null) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((TextStickerTextWrap) next).isValid()) {
                if (next != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final String LJIIIIZZ(List<TextStickerTextWrap> list) {
        if (list == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder("");
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            sb.append(((TextStickerTextWrap) it.next()).getText());
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final boolean LJIIJJI(List<TextStickerTextWrap> list) {
        if (list == null) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (!((TextStickerTextWrap) next).getStrPair().getSecond().isEmpty()) {
                if (next != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LJIIL(List<TextStickerTextWrap> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (StringsKt__StringsKt.trim((CharSequence) ((TextStickerTextWrap) next).getStrPair().getFirst()).toString().length() > 0) {
                if (next != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final List<String> LJIILL(TextStickerTextWrap textStickerTextWrap) {
        Intrinsics.checkNotNullParameter(textStickerTextWrap, "<this>");
        Set<TextStickerString> setKeySet = textStickerTextWrap.getStrMap().keySet();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setKeySet, 10));
        Iterator<T> it = setKeySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((TextStickerString) it.next()).getStr());
        }
        return CollectionsKt___CollectionsKt.toList(arrayList);
    }

    public static final String LJIIZILJ(List<String> list) {
        StringBuffer stringBuffer = new StringBuffer();
        if (list == null) {
            return "";
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            stringBuffer.append((String) it.next());
        }
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final List<TextStickerTextWrap> LJIJ(List<String> list) {
        ArrayList arrayList = new ArrayList();
        if (list == null) {
            return arrayList;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(LIZJ((String) it.next(), false));
        }
        return arrayList;
    }

    public static final List<TextStickerTextWrap> LJFF(List<String> list) {
        TextStickerTextWrap textStickerTextWrap;
        if (list != null && !list.isEmpty()) {
            TextStickerTextWrap[] textStickerTextWrapArr = new TextStickerTextWrap[1];
            if (list != null && !list.isEmpty()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                StringBuilder sb = new StringBuilder();
                for (String str : list) {
                    sb.append(str);
                    linkedHashMap.put(new TextStickerString(str), new ArrayList());
                }
                Pair pair = new Pair(sb.toString(), new ArrayList());
                textStickerTextWrap = new TextStickerTextWrap(linkedHashMap, pair, ((String) pair.getFirst()).length(), false, false);
            } else {
                HashMap map = new HashMap();
                Pair pair2 = new Pair("", new ArrayList());
                textStickerTextWrap = new TextStickerTextWrap(map, pair2, ((String) pair2.getFirst()).length(), false, false);
            }
            textStickerTextWrapArr[0] = textStickerTextWrap;
            return CollectionsKt__CollectionsKt.arrayListOf(textStickerTextWrapArr);
        }
        HashMap map2 = new HashMap();
        Pair pair3 = new Pair("", new ArrayList());
        return CollectionsKt__CollectionsKt.arrayListOf(new TextStickerTextWrap(map2, pair3, ((String) pair3.getFirst()).length(), false, false));
    }

    public static final String LJI(List<TextStickerTextWrap> list) {
        boolean z;
        int i = 0;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((TextStickerTextWrap) obj).isValid()) {
                arrayList.add(obj);
            }
        }
        if (!(!arrayList.isEmpty())) {
            return "";
        }
        StringBuilder sb = new StringBuilder("");
        if (arrayList.size() > 1) {
            int size = arrayList.size() - 2;
            if (size >= 0) {
                while (true) {
                    sb.append(((TextStickerTextWrap) arrayList.get(i)).getStrPair().getFirst());
                    sb.append("\n");
                    if (i == size) {
                        break;
                    }
                    i++;
                }
            }
            sb.append(((TextStickerTextWrap) arrayList.get(arrayList.size() - 1)).getStrPair().getFirst());
        } else {
            sb.append(((TextStickerTextWrap) arrayList.get(0)).getStrPair().getFirst());
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final List<InteractTextStructWrap> LJII(List<TextStickerTextWrap> list) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((TextStickerTextWrap) obj).isValid()) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                if (arrayList.size() == 1) {
                    return ((TextStickerTextWrap) arrayList.get(0)).getStrPair().getSecond();
                }
                int size = arrayList.size();
                for (int i = 1; i < size; i++) {
                    for (InteractTextStructWrap interactTextStructWrap : ((TextStickerTextWrap) arrayList.get(i)).getStrPair().getSecond()) {
                        interactTextStructWrap.getRange().getStart();
                        interactTextStructWrap.getRange().getEnd();
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    CollectionsKt__MutableCollectionsKt.addAll(arrayList2, ((TextStickerTextWrap) it.next()).getStrPair().getSecond());
                }
                return arrayList2;
            }
            return new ArrayList();
        }
        return new ArrayList();
    }

    public static final List<String> LJIILLIIL(List<TextStickerTextWrap> list) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            if (list.size() == 1) {
                Iterator<T> it = list.get(0).getStrMap().keySet().iterator();
                while (it.hasNext()) {
                    arrayList.add(((TextStickerString) it.next()).getStr());
                }
            } else {
                Iterator<T> it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next = it2.next();
                    TextStickerTextWrap textStickerTextWrap = (TextStickerTextWrap) next;
                    if (!textStickerTextWrap.isReplaceString() && StringsKt__StringsKt.trim((CharSequence) textStickerTextWrap.getText()).toString().length() > 0) {
                        if (next != null) {
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj : list) {
                                TextStickerTextWrap textStickerTextWrap2 = (TextStickerTextWrap) obj;
                                if (!textStickerTextWrap2.isReplaceString() && StringsKt__StringsKt.trim((CharSequence) textStickerTextWrap2.getText()).toString().length() > 0) {
                                    arrayList2.add(obj);
                                }
                            }
                            Iterator it3 = arrayList2.iterator();
                            while (it3.hasNext()) {
                                Iterator<T> it4 = ((TextStickerTextWrap) it3.next()).getStrMap().keySet().iterator();
                                while (it4.hasNext()) {
                                    arrayList.add(((TextStickerString) it4.next()).getStr());
                                }
                            }
                            arrayList.toArray(new String[0]);
                        }
                    }
                }
                Iterator<T> it5 = list.get(0).getStrMap().keySet().iterator();
                while (it5.hasNext()) {
                    arrayList.add(((TextStickerString) it5.next()).getStr());
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static final boolean LJIILIIL(int i, List list) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((InteractTextStructWrap) next).isValid(i)) {
                if (next != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final TextStickerTextWrap LIZJ(String str, boolean z) {
        if (str != null && str.length() != 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new TextStickerString(str), new ArrayList());
            Pair pair = new Pair(str, new ArrayList());
            return new TextStickerTextWrap(linkedHashMap, pair, ((String) pair.getFirst()).length(), false, z);
        }
        HashMap map = new HashMap();
        Pair pair2 = new Pair("", new ArrayList());
        return new TextStickerTextWrap(map, pair2, ((String) pair2.getFirst()).length(), false, false);
    }

    public static final TextStickerTextWrap LIZLLL(List list, AppCompatEditText appCompatEditText) {
        if (appCompatEditText == null) {
            HashMap map = new HashMap();
            Pair pair = new Pair("", new ArrayList());
            return new TextStickerTextWrap(map, pair, ((String) pair.getFirst()).length(), false, false);
        }
        String string = appCompatEditText.getText().toString();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int lineCount = appCompatEditText.getLineCount();
        int i = 0;
        int i2 = 0;
        while (i < lineCount) {
            int lineEnd = appCompatEditText.getLayout().getLineEnd(i);
            String strSubstring = string.substring(i2, lineEnd);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            TextStickerString textStickerString = new TextStickerString(strSubstring);
            ArrayList arrayList = new ArrayList();
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    InteractTextStructWrap interactTextStructWrap = (InteractTextStructWrap) it.next();
                    if (interactTextStructWrap.getRange().getStart() < lineEnd && interactTextStructWrap.getRange().getEnd() > i2) {
                        if (i2 >= interactTextStructWrap.getRange().getStart() && lineEnd <= interactTextStructWrap.getRange().getEnd()) {
                            TextStickerTextUnderlineIndexRange textStickerTextUnderlineIndexRange = new TextStickerTextUnderlineIndexRange(i2 - i2, lineEnd - i2);
                            AVCreateAnchorInfo struct = interactTextStructWrap.getStruct();
                            arrayList.add(new InteractTextStructWrap(textStickerTextUnderlineIndexRange, struct.copy(struct.type, struct.keyword, struct.url, struct.language, struct.content)));
                        } else if (i2 >= interactTextStructWrap.getRange().getStart() && lineEnd > interactTextStructWrap.getRange().getEnd()) {
                            TextStickerTextUnderlineIndexRange textStickerTextUnderlineIndexRange2 = new TextStickerTextUnderlineIndexRange(i2 - i2, interactTextStructWrap.getRange().getEnd() - i2);
                            AVCreateAnchorInfo struct2 = interactTextStructWrap.getStruct();
                            arrayList.add(new InteractTextStructWrap(textStickerTextUnderlineIndexRange2, struct2.copy(struct2.type, struct2.keyword, struct2.url, struct2.language, struct2.content)));
                        } else if (i2 < interactTextStructWrap.getRange().getStart() && lineEnd <= interactTextStructWrap.getRange().getEnd()) {
                            TextStickerTextUnderlineIndexRange textStickerTextUnderlineIndexRange3 = new TextStickerTextUnderlineIndexRange(interactTextStructWrap.getRange().getStart() - i2, lineEnd - i2);
                            AVCreateAnchorInfo struct3 = interactTextStructWrap.getStruct();
                            arrayList.add(new InteractTextStructWrap(textStickerTextUnderlineIndexRange3, struct3.copy(struct3.type, struct3.keyword, struct3.url, struct3.language, struct3.content)));
                        } else if (i2 < interactTextStructWrap.getRange().getStart() && lineEnd > interactTextStructWrap.getRange().getEnd()) {
                            TextStickerTextUnderlineIndexRange textStickerTextUnderlineIndexRange4 = new TextStickerTextUnderlineIndexRange(interactTextStructWrap.getRange().getStart() - i2, interactTextStructWrap.getRange().getEnd() - i2);
                            AVCreateAnchorInfo struct4 = interactTextStructWrap.getStruct();
                            arrayList.add(new InteractTextStructWrap(textStickerTextUnderlineIndexRange4, struct4.copy(struct4.type, struct4.keyword, struct4.url, struct4.language, struct4.content)));
                        }
                    }
                }
            }
            if (arrayList.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS70S0000000_17(2));
            }
            linkedHashMap.put(textStickerString, arrayList);
            appCompatEditText.getLayout().getLineBounds(i, new Rect());
            i++;
            i2 = lineEnd;
        }
        ArrayList arrayList2 = new ArrayList();
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                InteractTextStructWrap interactTextStructWrap2 = (InteractTextStructWrap) it2.next();
                arrayList2.add(interactTextStructWrap2.copy(interactTextStructWrap2.range, interactTextStructWrap2.struct));
            }
        }
        return new TextStickerTextWrap(linkedHashMap, new Pair(string, arrayList2), appCompatEditText.getSelectionStart(), appCompatEditText.hasFocus(), false);
    }

    public static final int LIZIZ(int i, int i2, RectF[] lines) {
        Intrinsics.checkNotNullParameter(lines, "lines");
        while (i < i2 && lines[i].width() == 0.0f) {
            i++;
        }
        if (i == i2) {
            return -1;
        }
        return i;
    }

    public static final void LJIJI(int i, int i2, List list) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                InteractTextStructWrap interactTextStructWrap = (InteractTextStructWrap) it.next();
                if (interactTextStructWrap.getRange().getStart() >= i && i2 != 0) {
                    TextStickerTextUnderlineIndexRange range = interactTextStructWrap.getRange();
                    range.setStart(range.getStart() + i2);
                    TextStickerTextUnderlineIndexRange range2 = interactTextStructWrap.getRange();
                    range2.setEnd(range2.getEnd() + i2);
                }
            }
        }
    }

    public static final void LIZ(Path path, RectF[] contours, boolean z) {
        Intrinsics.checkNotNullParameter(path, "<this>");
        Intrinsics.checkNotNullParameter(contours, "contours");
        int length = contours.length;
        int iLIZIZ = LIZIZ(0, length, contours);
        if (iLIZIZ == -1) {
            return;
        }
        RectF rectF = contours[iLIZIZ];
        path.moveTo(rectF.left, rectF.top);
        int iLIZIZ2 = iLIZIZ;
        while (iLIZIZ < length) {
            RectF rectF2 = contours[iLIZIZ];
            path.lineTo(rectF2.right, rectF2.top);
            RectF rectF3 = contours[iLIZIZ];
            path.lineTo(rectF3.right, rectF3.bottom);
            int i = length - 1;
            if (iLIZIZ != i) {
                int i2 = iLIZIZ + 1;
                if (contours[i2].width() != 0.0f) {
                    if (z) {
                        path.lineTo(contours[iLIZIZ].right, contours[i2].top);
                    }
                    iLIZIZ = i2;
                }
            }
            if (iLIZIZ2 <= iLIZIZ) {
                int i3 = iLIZIZ;
                while (true) {
                    RectF rectF4 = contours[i3];
                    path.lineTo(rectF4.left, rectF4.bottom);
                    RectF rectF5 = contours[i3];
                    path.lineTo(rectF5.left, rectF5.top);
                    if (z && i3 > iLIZIZ2) {
                        int i4 = i3 - 1;
                        path.lineTo(contours[i4].right, contours[i3].top);
                        RectF rectF6 = contours[i4];
                        path.lineTo(rectF6.right, rectF6.bottom);
                    }
                    if (i3 == iLIZIZ2) {
                        break;
                    } else {
                        i3--;
                    }
                }
            }
            RectF rectF7 = contours[iLIZIZ2];
            path.lineTo(rectF7.right, rectF7.top);
            if (iLIZIZ != i && (iLIZIZ2 = LIZIZ(iLIZIZ + 1, length, contours)) != -1) {
                RectF rectF8 = contours[iLIZIZ2];
                path.moveTo(rectF8.left, rectF8.top);
                iLIZIZ = iLIZIZ2;
            } else {
                return;
            }
        }
    }

    public static final int LJIIJ(Paint paint, String str, int i, int i2) {
        Intrinsics.checkNotNullParameter(paint, "<this>");
        if (str == null || str.length() == 0 || i < 0 || i2 > str.length() || i >= i2) {
            return 0;
        }
        String strSubstring = str.substring(i, i2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strTrimEnd = StringsKt__StringsKt.trimEnd(strSubstring, '\n');
        int length = strTrimEnd.length();
        paint.getTextWidths(strTrimEnd, new float[length]);
        int iCeil = 0;
        for (int i3 = 0; i3 < length; i3++) {
            iCeil += (int) Math.ceil(r4[i3]);
        }
        return iCeil;
    }

    public static TextStickerTextWrap LJIIIZ(FragmentActivity context, String content, TextStickerData textData, float f, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(textData, "textData");
        TextStickerEditText textStickerEditText = new TextStickerEditText(context, null);
        textStickerEditText.setPadding((int) (i3 * f), (int) (0 * f), (int) (i4 * f), (int) (0 * f));
        textStickerEditText.LIZJ(textData.getColor(), textData.getBgFillMode());
        textStickerEditText.setFontType(textData.getFontType());
        textStickerEditText.setAligin(textData.getAlign());
        textStickerEditText.setTextSize(textData.getFontSize() * f);
        textStickerEditText.setText(content);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textStickerEditText, new ViewGroup.LayoutParams(-1, -2));
        textStickerEditText.measure(View.MeasureSpec.makeMeasureSpec(MathKt__MathJVMKt.roundToInt(i * f), 1073741824), View.MeasureSpec.makeMeasureSpec(MathKt__MathJVMKt.roundToInt(i2 * f), Integer.MIN_VALUE));
        textStickerEditText.layout(0, 0, textStickerEditText.getMeasuredWidth(), textStickerEditText.getMeasuredHeight());
        return LIZLLL(null, textStickerEditText);
    }
}
