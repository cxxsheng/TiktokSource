package X;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.ViewModel;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.friends.service.MateRelationBtn;
import com.ss.android.ugc.aweme.mate.IMateService;
import com.ss.android.ugc.aweme.mate.MateServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10iI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19362310iI implements IMateService {
    public static final C19362310iI LIZIZ = new C19362310iI();
    public final /* synthetic */ IMateService LIZ;

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final boolean LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final boolean LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final List<MateRelationBtn> LIZJ(User user) {
        return this.LIZ.LIZJ(user);
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final File LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final void LJ() {
        this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final boolean LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final InterfaceC19311610a7 LJI() {
        return this.LIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final boolean LJII() {
        return this.LIZ.LJII();
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final boolean LJIIIIZZ() {
        return this.LIZ.LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final void LJIIIZ(int i) {
        this.LIZ.LJIIIZ(i);
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final boolean LJIIJ() {
        return this.LIZ.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final int LJIIJJI() {
        return this.LIZ.LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final File LJIIL(String relationName) {
        Intrinsics.checkNotNullParameter(relationName, "relationName");
        return this.LIZ.LJIIL(relationName);
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final boolean LJIILIIL() {
        return this.LIZ.LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final boolean LJIILJJIL() {
        return this.LIZ.LJIILJJIL();
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final C104F LJIILL() {
        return this.LIZ.LJIILL();
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final void LJIILLIIL(Context context, C19357210hT mobParams, String toProfileEnterMethod, boolean z) {
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(toProfileEnterMethod, "toProfileEnterMethod");
        this.LIZ.LJIILLIIL(context, mobParams, toProfileEnterMethod, z);
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final BaseComponent<ViewModel> LJIIZILJ() {
        return this.LIZ.LJIIZILJ();
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final C11B7 LJIJ() {
        return this.LIZ.LJIJ();
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final void LJIJI(LottieAnimationView lottieAnimationView, AnimatorSet animatorSet) {
        this.LIZ.LJIJI(lottieAnimationView, animatorSet);
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final boolean LJIJJ(Aweme aweme, String str, String str2) {
        return this.LIZ.LJIJJ(aweme, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final boolean LJIJJLI(Activity activity) {
        return this.LIZ.LJIJJLI(activity);
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final boolean LJIL(Aweme aweme) {
        return this.LIZ.LJIL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final InterfaceC19379810l7 LJJ() {
        return this.LIZ.LJJ();
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final InterfaceC1291470jbS LJJI() {
        return this.LIZ.LJJI();
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final InterfaceC19357410hV LJJIFFI() {
        return this.LIZ.LJJIFFI();
    }

    @Override // com.ss.android.ugc.aweme.mate.IMateService
    public final boolean LJJII() {
        return this.LIZ.LJJII();
    }

    public C19362310iI() {
        IMateService iMateServiceLJJIIJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMateService.class, false);
        if (serviceFromMap != null) {
            iMateServiceLJJIIJ = (IMateService) serviceFromMap;
        } else {
            iMateServiceLJJIIJ = MateServiceImpl.LJJIIJ();
        }
        this.LIZ = iMateServiceLJJIIJ;
    }
}
