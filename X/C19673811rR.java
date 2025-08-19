package X;

import androidx.fragment.app.Fragment;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.11rR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19673811rR extends Fragment implements SceneInterface {
    public final List<C19674111rU> c = new ArrayList();
    public final List<C19674411rX<?>> d = new ArrayList();

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/ies/sve_core/EffectReportFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "EffectReportFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        uV(C19674711ra.LIZ);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        uV(C19674811rb.LIZ);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        uV(C19674911rc.LIZ);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        uV(C19675011rd.LIZ);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        uV(C19674611rZ.LIZ);
        super.onDestroy();
        ((ArrayList) this.c).clear();
        Iterator<C19674411rX<?>> it = this.d.iterator();
        while (it.hasNext()) {
            C19673711rQ.LIZLLL(this).al1(it.next());
        }
    }

    public final void uV(InterfaceC19675511ri interfaceC19675511ri) {
        for (C19674111rU c19674111rU : this.c) {
            if (interfaceC19675511ri instanceof C19674911rc) {
                c19674111rU.LIZ.getClass();
            } else if (interfaceC19675511ri instanceof C19674811rb) {
                c19674111rU.LIZ.getClass();
            } else if (interfaceC19675511ri instanceof C19674711ra) {
                c19674111rU.LIZ.getClass();
            } else if (interfaceC19675511ri instanceof C19675011rd) {
                c19674111rU.LIZ.getClass();
            } else if (interfaceC19675511ri instanceof C19674611rZ) {
                c19674111rU.LIZ.getClass();
            } else {
                c19674111rU.LIZ.LIZ(c19674111rU.LIZIZ.invoke(interfaceC19675511ri));
            }
        }
    }
}
