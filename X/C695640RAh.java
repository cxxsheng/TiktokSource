package X;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0RAh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C695640RAh {
    public static final List<Effect> LIZ(List<? extends Effect> list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!C699860RQn.LJJ((Effect) obj)) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return null;
    }
}
