package X;

import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.c2.photos.detail.AdFlowPhotosVHComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0dyE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1074950dyE implements C08QX {
    public final /* synthetic */ AdFlowPhotosVHComponent LIZ;

    public final ViewGroup LIZ() {
        return (ViewGroup) this.LIZ.LIZLLL().LIZ(R.id.yw);
    }

    public final ViewGroup LIZIZ() {
        return (ViewGroup) this.LIZ.LIZLLL().LIZ(R.id.yx);
    }

    public final ViewGroup LIZJ() {
        return (ViewGroup) this.LIZ.LIZLLL().LIZ(R.id.yy);
    }

    public final ViewGroup LIZLLL() {
        return (ViewGroup) this.LIZ.LIZLLL().LIZ(R.id.ta8);
    }

    public final int LJFF() {
        C1072310dty c1072310dtyLIZJ = this.LIZ.LIZJ();
        if (c1072310dtyLIZJ != null) {
            return c1072310dtyLIZJ.LIZIZ;
        }
        return 0;
    }

    @Override // X.C08QX
    public final Aweme getAweme() {
        C1072310dty c1072310dtyLIZJ = this.LIZ.LIZJ();
        if (c1072310dtyLIZJ != null) {
            return c1072310dtyLIZJ.LIZ;
        }
        return null;
    }

    @Override // X.C08QX
    public final int getImageIndex() {
        C1072310dty c1072310dtyLIZJ = this.LIZ.LIZJ();
        if (c1072310dtyLIZJ != null) {
            return c1072310dtyLIZJ.LIZLLL;
        }
        return 0;
    }

    public final View LJ() {
        return ((C1074970dyG) this.LIZ.LIZLLL()).LIZIZ.f7738m.LIZ();
    }

    public final View LJI() {
        return ((C1074970dyG) this.LIZ.LIZLLL()).LIZIZ.f7738m.LIZIZ();
    }

    public final View LJII() {
        return ((C1074970dyG) this.LIZ.LIZLLL()).LIZIZ.f7738m.LIZJ();
    }

    public C1074950dyE(AdFlowPhotosVHComponent adFlowPhotosVHComponent) {
        this.LIZ = adFlowPhotosVHComponent;
    }
}
