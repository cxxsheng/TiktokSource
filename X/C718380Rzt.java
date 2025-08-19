package X;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rzt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C718380Rzt {
    public static final String LIZ(Effect effect) {
        List<String> tags;
        Object next;
        if (effect != null && (tags = effect.getTags()) != null) {
            Iterator<T> it = tags.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    String str = (String) next;
                    if (str != null && str.length() > 0) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            String str2 = (String) next;
            if (str2 != null) {
                return str2;
            }
        }
        return "";
    }

    public static final boolean LIZIZ(Effect effect, String str) {
        List<String> tags;
        if (str == null || (tags = effect.getTags()) == null) {
            return false;
        }
        for (Object obj : tags) {
            if (Intrinsics.areEqual(obj, str)) {
                if (obj == null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }
}
