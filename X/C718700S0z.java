package X;

import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.tools.CukaieManifest;

/* renamed from: X.0S0z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public class C718700S0z<T> implements Observer<T> {
    public static final boolean a = CukaieManifest.LIZJ();

    @Override // androidx.lifecycle.Observer
    public void onChanged(T t2) {
        String string;
        if (a) {
            if (t2 != null) {
                t2.toString();
            }
        } else {
            if (t2 == null) {
                string = "null";
            } else {
                string = t2.toString();
            }
            CukaieManifest.LJFF().d(string);
        }
    }
}
