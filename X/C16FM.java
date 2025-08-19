package X;

import com.ss.android.ugc.aweme.poi.ugc.model.UgcSceneType;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.16FM, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16FM {
    public static UgcSceneType LIZ(Integer num) {
        UgcSceneType[] ugcSceneTypeArrValues = UgcSceneType.values();
        ArrayList arrayList = new ArrayList();
        for (UgcSceneType ugcSceneType : ugcSceneTypeArrValues) {
            int value = ugcSceneType.getValue();
            if (num != null && value == num.intValue()) {
                arrayList.add(ugcSceneType);
            }
        }
        return (UgcSceneType) CollectionsKt___CollectionsKt.getOrNull(arrayList, 0);
    }
}
