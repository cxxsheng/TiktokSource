package X;

import android.app.Activity;
import androidx.fragment.app.Fragment;

/* renamed from: X.0cjL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1027280cjL extends C1971507h8 implements InterfaceC1027300cjN {
    public AbstractC1027280cjL(String str, int i) {
        super(str, i);
    }

    @Override // X.C1971507h8
    public final void LIZIZ(Activity activity, Fragment fragment) {
        if (activity == null) {
            C1046810dEq.LIZIZ("ATTACH ACTIVITY == NULL");
        }
        this.a = activity;
        this.b = fragment;
    }
}
