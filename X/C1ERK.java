package X;

import com.facebook.keyframes.model.KFAnimation;
import java.util.List;

/* renamed from: X.1ERK, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1ERK {
    public static KFAnimation LIZ(List<KFAnimation> list, KFAnimation.PropertyType propertyType) {
        if (list == null) {
            return null;
        }
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            if (list.get(i).LIZ == propertyType) {
                if (i != -1) {
                    return list.remove(i);
                }
            } else {
                i++;
            }
        }
        return null;
    }
}
