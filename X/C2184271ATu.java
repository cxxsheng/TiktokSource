package X;

import java.util.List;

/* renamed from: X.1ATu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2184271ATu {
    public static final void LIZ(int i, Object obj, List list) {
        if (list == null) {
            return;
        }
        if (list.size() > i) {
            list.add(i, obj);
        } else {
            list.add(obj);
        }
    }
}
