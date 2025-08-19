package X;

import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection.QuestionnaireType;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tNQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1667170tNQ {
    public static final HashMap<QuestionnaireType, HashSet<QuestionnaireType>> LIZ;
    public static final HashSet<QuestionnaireType> LIZIZ;
    public static final HashSet<String> LIZJ;

    static {
        HashMap<QuestionnaireType, HashSet<QuestionnaireType>> map = new HashMap<>();
        LIZ = map;
        LIZIZ = new HashSet<>();
        LIZJ = new HashSet<>();
        QuestionnaireType questionnaireType = QuestionnaireType.TYPE_21;
        QuestionnaireType questionnaireType2 = QuestionnaireType.TYPE_LEFT;
        QuestionnaireType questionnaireType3 = QuestionnaireType.TYPE_31;
        QuestionnaireType questionnaireType4 = QuestionnaireType.TYPE_36;
        map.put(questionnaireType, SetsKt__SetsKt.hashSetOf(questionnaireType2, questionnaireType3, questionnaireType4));
        map.put(questionnaireType3, SetsKt__SetsKt.hashSetOf(questionnaireType2, questionnaireType, questionnaireType4));
        map.put(questionnaireType4, SetsKt__SetsKt.hashSetOf(questionnaireType2, questionnaireType, questionnaireType3));
    }

    public static boolean LIZ(QuestionnaireType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        HashSet<QuestionnaireType> hashSet = LIZIZ;
        if (hashSet.contains(type)) {
            return false;
        }
        Iterator<QuestionnaireType> it = hashSet.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            QuestionnaireType next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            HashSet<QuestionnaireType> hashSet2 = LIZ.get(next);
            if (hashSet2 != null && hashSet2.contains(type)) {
                return false;
            }
        }
        return true;
    }
}
