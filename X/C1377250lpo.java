package X;

import android.view.View;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;

/* renamed from: X.0lpo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1377250lpo implements InterfaceC817150Vuo {
    public final /* synthetic */ C1376670los a;

    @Override // X.InterfaceC817150Vuo
    public final void onEndBtnClick(View view) {
    }

    public C1377250lpo(C1376670los c1376670los) {
        this.a = c1376670los;
    }

    @Override // X.InterfaceC817150Vuo
    public final void onBackClick(View view) {
        if (NoDoubleClickUtils.isDoubleClick(view)) {
            return;
        }
        if (C1381410lwW.LJFF()) {
            C821840W5r.LIZ(new InterfaceC821830W5q() { // from class: X.0lpp
                @Override // X.InterfaceC821830W5q
                public final void LIZ() {
                    C1377270lpq c1377270lpq = (C1377270lpq) ViewModelProviders.of(this.LIZ.a.a).get(C1377270lpq.class);
                    c1377270lpq.a.setValue(Boolean.TRUE);
                }
            }, this.a.a);
            return;
        }
        C1377270lpq c1377270lpq = (C1377270lpq) ViewModelProviders.of(this.a.a).get(C1377270lpq.class);
        c1377270lpq.a.setValue(Boolean.TRUE);
    }
}
