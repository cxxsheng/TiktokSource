package X;

import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.userservice.BasicUserService;

/* renamed from: X.10f1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19342010f1<T> implements Observer {
    public static final C19342010f1<T> a = new C19342010f1<>();

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C19342210f3<String> c19342210f3;
        C10W7 c10w7 = (C10W7) obj;
        if (c10w7 != null) {
            C556160Lkp.LIZ.LJJJJJ();
            C19342310f4 c19342310f4LIZ = BasicUserService.LIZ.LIZ(c10w7.LIZ);
            if (c19342310f4LIZ != null && (c19342210f3 = c19342310f4LIZ.LJII) != null) {
                c19342210f3.LIZ(c10w7.LIZJ);
            }
        }
    }
}
