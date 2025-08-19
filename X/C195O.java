package X;

import android.content.Context;
import com.ss.android.ugc.aweme.commercialize.depend.AdCardDependManager;
import com.ss.android.ugc.aweme.commercialize.views.AdHalfWebPageContainer;

/* renamed from: X.195O, reason: invalid class name */
/* loaded from: classes40.dex */
public class C195O implements InterfaceC215219194k {
    public final AnonymousClass1955 LIZ = new AnonymousClass1955();

    public final C195O LIZ() {
        this.LIZ.LIZ = "10";
        return this;
    }

    @Override // X.InterfaceC215219194k
    public final C195O setContext(Context context) {
        this.LIZ.LIZJ = context;
        return this;
    }

    public final C195O LIZIZ(AdHalfWebPageContainer adHalfWebPageContainer) {
        boolean zLJJ;
        AdCardDependManager adCardDependManager = AdCardDependManager.LIZIZ;
        if (adCardDependManager.LIZ() != null) {
            zLJJ = adCardDependManager.LIZ().LJJ();
        } else {
            zLJJ = false;
        }
        adHalfWebPageContainer.setUseZOrder(zLJJ);
        this.LIZ.LJFF = adHalfWebPageContainer;
        return this;
    }
}
