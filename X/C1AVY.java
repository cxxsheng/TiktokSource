package X;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.clonex.CloneXServiceImpl;
import com.ss.android.ugc.aweme.profile.clonex.ICloneXService;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.File;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AVY, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AVY implements ICloneXService {
    public static final C1AVY b = new C1AVY();
    public final /* synthetic */ ICloneXService a;

    @Override // com.ss.android.ugc.aweme.profile.clonex.ICloneXService
    public final boolean LIZ() {
        return this.a.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.profile.clonex.ICloneXService
    public final void LIZIZ() {
        this.a.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.profile.clonex.ICloneXService
    public final boolean LIZJ(User user, C11B1 from) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(from, "from");
        return this.a.LIZJ(user, from);
    }

    @Override // com.ss.android.ugc.aweme.profile.clonex.ICloneXService
    public final InterfaceC19407610pb LIZLLL() {
        return this.a.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.profile.clonex.ICloneXService
    public final boolean LJ(User user, C11B3 from) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(from, "from");
        return this.a.LJ(user, from);
    }

    @Override // com.ss.android.ugc.aweme.profile.clonex.ICloneXService
    public final LiveData<C1AVR> LJFF() {
        return this.a.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.profile.clonex.ICloneXService
    public final boolean LJI() {
        return this.a.LJI();
    }

    @Override // com.ss.android.ugc.aweme.profile.clonex.ICloneXService
    public final IInterceptor LJII() {
        return this.a.LJII();
    }

    @Override // com.ss.android.ugc.aweme.profile.clonex.ICloneXService
    public final boolean LJIIIIZZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        return this.a.LJIIIIZZ(user);
    }

    @Override // com.ss.android.ugc.aweme.profile.clonex.ICloneXService
    public final C1AVR LJIIIZ() {
        return this.a.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.profile.clonex.ICloneXService
    public final UrlModel LJIIJ(User user, C11B1 from) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(from, "from");
        return this.a.LJIIJ(user, from);
    }

    @Override // com.ss.android.ugc.aweme.profile.clonex.ICloneXService
    public final File LJIIJJI(User user, C11B3 from) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(from, "from");
        return this.a.LJIIJJI(user, from);
    }

    @Override // com.ss.android.ugc.aweme.profile.clonex.ICloneXService
    public final boolean LJIIL(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        return this.a.LJIIL(user);
    }

    @Override // com.ss.android.ugc.aweme.profile.clonex.ICloneXService
    public final void LJIILIIL() {
        this.a.LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.profile.clonex.ICloneXService
    public final boolean LJIILJJIL() {
        return this.a.LJIILJJIL();
    }

    @Override // com.ss.android.ugc.aweme.profile.clonex.ICloneXService
    public final C1AVR LJIILL(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        return this.a.LJIILL(user);
    }

    @Override // com.ss.android.ugc.aweme.profile.clonex.ICloneXService
    public final void LJIILLIIL(C1AVS cloneXVirtualLocalModel, boolean z) {
        Intrinsics.checkNotNullParameter(cloneXVirtualLocalModel, "cloneXVirtualLocalModel");
        this.a.LJIILLIIL(cloneXVirtualLocalModel, z);
    }

    @Override // com.ss.android.ugc.aweme.profile.clonex.ICloneXService
    public final DialogFragment LJIIZILJ(User user, FragmentActivity context, Function0 closeEmotion) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(closeEmotion, "closeEmotion");
        return this.a.LJIIZILJ(user, context, closeEmotion);
    }

    public C1AVY() {
        ICloneXService iCloneXServiceLJIJJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICloneXService.class, false);
        if (serviceFromMap != null) {
            iCloneXServiceLJIJJ = (ICloneXService) serviceFromMap;
        } else {
            iCloneXServiceLJIJJ = CloneXServiceImpl.LJIJJ();
        }
        this.a = iCloneXServiceLJIJJ;
    }
}
