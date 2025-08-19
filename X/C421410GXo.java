package X;

import android.text.SpannableStringBuilder;
import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.keywords.span.AIFusionKeywordSpan;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS123S0110000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GXo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C421410GXo {
    public static final boolean LIZIZ(char c) {
        return c == ',' || c == 65292;
    }

    public static final String LIZJ(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return CollectionsKt___CollectionsKt.joinToString$default(list, "，", null, null, 0, null, null, 62, null);
    }

    public static final List<Pair<String, C419680GQx>> LJ(CharSequence prompt) {
        Pair pairLIZ;
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        ArrayList arrayList = new ArrayList();
        int length = prompt.length();
        boolean z = false;
        for (int i = 0; i < length; i++) {
            if (LIZIZ(prompt.charAt(i))) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            Pair pairLIZ2 = LIZ(i2, iIntValue, prompt);
            if (pairLIZ2 != null) {
                arrayList2.add(pairLIZ2);
            }
            i2 = iIntValue + 1;
        }
        Integer num = (Integer) CollectionsKt___CollectionsKt.lastOrNull((List) arrayList);
        int length2 = prompt.length() - 1;
        if ((num == null || num.intValue() != length2) && (pairLIZ = LIZ(i2, prompt.length(), prompt)) != null) {
            arrayList2.add(pairLIZ);
        }
        if (!arrayList2.isEmpty()) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                if (((Pair) it2.next()).getSecond() == null) {
                    break;
                }
            }
            z = true;
        } else {
            z = true;
        }
        if (z) {
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                Pair pair = (Pair) it3.next();
                Object first = pair.getFirst();
                Object second = pair.getSecond();
                Intrinsics.checkNotNull(second);
                arrayList3.add(TuplesKt.to(first, ((AIFusionKeywordSpan) second).a));
            }
            return arrayList3;
        }
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            arrayList4.add(TuplesKt.to(((Pair) it4.next()).getFirst(), null));
        }
        return arrayList4;
    }

    public static final void LIZLLL(Function0 msg, boolean z) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C2248641Ct1.LIZIZ(new ALambdaS123S0110000_9(z, (boolean) msg, (Function0<String>) 0));
    }

    public static final Pair LIZ(int i, int i2, CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder;
        Object[] spans;
        Object objFirstOrNull = null;
        if (i == i2) {
            return null;
        }
        String string = charSequence.subSequence(i, i2).toString();
        if (string.length() == 0) {
            return null;
        }
        if ((charSequence instanceof SpannableStringBuilder) && (spannableStringBuilder = (SpannableStringBuilder) charSequence) != null && (spans = spannableStringBuilder.getSpans(i, i2, AIFusionKeywordSpan.class)) != null) {
            objFirstOrNull = ArraysKt___ArraysKt.firstOrNull(spans);
        }
        return TuplesKt.to(string, objFirstOrNull);
    }
}
