package X;

import com.ss.android.ugc.aweme.commercialize.feed.component.AdLowPowerComponent;

/* renamed from: X.18il, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21403618il implements InterfaceC899403Wr {
    public final /* synthetic */ AdLowPowerComponent LIZ;

    public C21403618il(AdLowPowerComponent adLowPowerComponent) {
        this.LIZ = adLowPowerComponent;
    }

    @Override // X.InterfaceC899403Wr
    public final void LIZ(int i) {
        C1673830tYA<Integer> c1673830tYA;
        C20210513vo c20210513vo = (C20210513vo) this.LIZ.A.getValue();
        if (c20210513vo != null && (c1673830tYA = c20210513vo.a) != null) {
            c1673830tYA.postValue(Integer.valueOf(i));
        }
    }
}
