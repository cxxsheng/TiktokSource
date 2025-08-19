package X;

import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XHh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C850340XHh<T> implements Observer {
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C850510XHy c850510XHy = (C850510XHy) obj;
        String str = c850510XHy.LIZLLL;
        int iHashCode = str.hashCode();
        if (iHashCode != -905838985) {
            if (iHashCode != 113759) {
                if (iHashCode != 97692013 || !str.equals("frame")) {
                    return;
                } else {
                    throw null;
                }
            } else {
                if (!str.equals("seq")) {
                    return;
                }
                Intrinsics.checkNotNull(c850510XHy);
                throw null;
            }
        }
        if (!str.equals("series")) {
        } else {
            throw null;
        }
    }
}
