package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VmN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C811920VmN {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZLLL(Aweme aweme) {
        String desc;
        TextExtraStruct textExtraStructLIZJ;
        String desc2;
        CharSequence charSequenceSubSequence = null;
        if (aweme != null) {
            desc = aweme.getDesc();
        } else {
            desc = null;
        }
        if (TextUtils.isEmpty(desc) || (textExtraStructLIZJ = LIZJ(aweme)) == null) {
            return "";
        }
        if (aweme != null && (desc2 = aweme.getDesc()) != null) {
            charSequenceSubSequence = desc2.subSequence(textExtraStructLIZJ.getStart(), textExtraStructLIZJ.getEnd());
        }
        return String.valueOf(charSequenceSubSequence);
    }

    public static String LIZ(Aweme aweme) {
        String desc;
        int end;
        String desc2;
        String string;
        String desc3;
        if (aweme != null) {
            desc = aweme.getDesc();
        } else {
            desc = null;
        }
        if (TextUtils.isEmpty(desc)) {
            return "";
        }
        TextExtraStruct textExtraStructLIZJ = LIZJ(aweme);
        if (textExtraStructLIZJ == null) {
            if (aweme == null || (desc3 = aweme.getDesc()) == null) {
                return "";
            }
            return desc3;
        }
        TextExtraStruct textExtraStructLIZIZ = LIZIZ(aweme);
        if (textExtraStructLIZIZ != null) {
            end = textExtraStructLIZIZ.getEnd();
        } else {
            end = textExtraStructLIZJ.getEnd();
        }
        if (aweme == null || (desc2 = aweme.getDesc()) == null || (string = desc2.subSequence(end, desc2.length()).toString()) == null) {
            return "";
        }
        return string;
    }

    public static TextExtraStruct LIZIZ(Aweme aweme) {
        String desc;
        List<TextExtraStruct> textExtra;
        Object next;
        if (aweme != null) {
            desc = aweme.getDesc();
        } else {
            desc = null;
        }
        if (!TextUtils.isEmpty(desc) && aweme != null && (textExtra = aweme.getTextExtra()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : textExtra) {
                if (obj != null) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((TextExtraStruct) next).getType() == 8) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            TextExtraStruct textExtraStruct = (TextExtraStruct) next;
            if (textExtraStruct != null && textExtraStruct.getStart() < textExtraStruct.getEnd()) {
                int end = textExtraStruct.getEnd();
                String desc2 = aweme.getDesc();
                if (desc2 == null) {
                    desc2 = "";
                }
                if (end <= desc2.length() && textExtraStruct.getStart() >= 0) {
                    return textExtraStruct;
                }
            }
        }
        return null;
    }

    public static TextExtraStruct LIZJ(Aweme aweme) {
        String desc;
        List<TextExtraStruct> textExtra;
        Object next;
        if (aweme != null) {
            desc = aweme.getDesc();
        } else {
            desc = null;
        }
        if (TextUtils.isEmpty(desc) || aweme == null || (textExtra = aweme.getTextExtra()) == null || textExtra.isEmpty()) {
            return null;
        }
        Iterator<T> it = textExtra.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                TextExtraStruct textExtraStruct = (TextExtraStruct) next;
                if (textExtraStruct != null && 7 == textExtraStruct.getType()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        TextExtraStruct textExtraStruct2 = (TextExtraStruct) next;
        if (textExtraStruct2 != null && textExtraStruct2.getStart() < textExtraStruct2.getEnd()) {
            int end = textExtraStruct2.getEnd();
            String desc2 = aweme.getDesc();
            if (desc2 == null) {
                desc2 = "";
            }
            if (end <= desc2.length() && textExtraStruct2.getStart() >= 0) {
                return textExtraStruct2;
            }
        }
        return null;
    }

    public static String LJ(Aweme aweme) {
        String desc;
        TextExtraStruct textExtraStructLIZIZ;
        String strLIZLLL = LIZLLL(aweme);
        String strSubstring = "";
        if (aweme != null && (desc = aweme.getDesc()) != null && (textExtraStructLIZIZ = LIZIZ(aweme)) != null && desc.length() > textExtraStructLIZIZ.getStart()) {
            strSubstring = desc.substring(textExtraStructLIZIZ.getStart(), textExtraStructLIZIZ.getEnd());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZLLL);
        if (strSubstring.length() > 0) {
            strSubstring = " ";
        }
        sb.append(strSubstring);
        return StringBuilderCache.release(sb);
    }
}
