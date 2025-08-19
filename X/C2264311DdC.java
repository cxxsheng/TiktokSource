package X;

import android.graphics.Bitmap;
import android.graphics.Rect;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.router.interceptor.IInterceptor;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.aweme.familiar.api.SocialFamiliarSettingData;
import com.ss.android.ugc.aweme.familiar.service.FamiliarServiceImpl;
import com.ss.android.ugc.aweme.familiar.service.IFamiliarService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DdC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2264311DdC implements IFamiliarService {
    public static final C2264311DdC LIZIZ = new C2264311DdC();
    public final /* synthetic */ IFamiliarService LIZ = FamiliarServiceImpl.LJIJ();

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarService
    public final void LIZ(SocialFamiliarSettingData socialFamiliarSettingData) {
        this.LIZ.LIZ(socialFamiliarSettingData);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarService
    public final List<BaseComponent<ViewModel>> LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarService
    public final List<BaseComponent<ViewModel>> LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarService
    public final void LIZLLL(GsonBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZ.LIZLLL(builder);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarService
    public final List<BaseComponent<ViewModel>> LJ() {
        return this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarService
    public final List<IInterceptor> LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarService
    public final boolean LJI(Aweme aweme, String eventType) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return this.LIZ.LJI(aweme, eventType);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarService
    public final InterfaceC19375910kU LJII(C19362110iG c19362110iG) {
        return this.LIZ.LJII(c19362110iG);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarService
    public final void LJIIIIZZ() {
        this.LIZ.LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarService
    public final int[] LJIIIZ(Bitmap bitmap, boolean z) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return this.LIZ.LJIIIZ(bitmap, z);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarService
    public final C0W5Y LJIIJ() {
        return this.LIZ.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarService
    public final InterfaceC1678410tfY LJIIJJI() {
        return this.LIZ.LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarService
    public final void LJIIL() {
        this.LIZ.LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarService
    public final InterfaceC1256900ihh LJIILIIL() {
        return this.LIZ.LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarService
    public final int LJIILJJIL(Bitmap bitmap, Rect rect, boolean z) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return this.LIZ.LJIILJJIL(bitmap, rect, z);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarService
    public final InterfaceC19335410dx LJIILL() {
        return this.LIZ.LJIILL();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarService
    public final AnonymousClass1190 LJIILLIIL() {
        return this.LIZ.LJIILLIIL();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarService
    public final BottomSheetDialog LJIIZILJ(C540060Kzx builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        return this.LIZ.LJIIZILJ(builder);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarService
    public final Object getPushSettingCallback() {
        return this.LIZ.getPushSettingCallback();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarService
    public final void preloadView(FragmentActivity fragmentActivity) {
        this.LIZ.preloadView(fragmentActivity);
    }
}
