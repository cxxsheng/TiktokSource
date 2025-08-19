package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.aicreation.bean.AICreationArtStyleKeywordType;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GR9, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GR9 {
    public static Keva LIZ;

    public static List LIZ() {
        String[] stringArray;
        Keva keva = LIZ;
        if (keva != null && (stringArray = keva.getStringArray("custom_keywords", new String[0])) != null) {
            ArrayList arrayList = new ArrayList(stringArray.length);
            for (String str : stringArray) {
                AICreationArtStyleKeywordType aICreationArtStyleKeywordType = AICreationArtStyleKeywordType.CUSTOMIZED;
                Intrinsics.checkNotNull(str);
                arrayList.add(new C421110GWk(aICreationArtStyleKeywordType, str));
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
