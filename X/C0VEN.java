package X;

import android.content.Context;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.service.flavor.DouyinAccountFlavorService;
import com.ss.android.ugc.aweme.account.service.flavor.IAccountFlavorService;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VEN, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VEN implements IAccountFlavorService {
    public static final C0VEN LIZIZ = new C0VEN();
    public final /* synthetic */ IAccountFlavorService LIZ = DouyinAccountFlavorService.LJIILLIIL();

    @Override // com.ss.android.ugc.aweme.account.service.flavor.IAccountFlavorService
    public final boolean LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.account.service.flavor.IAccountFlavorService
    public final String LIZIZ(String projectKey) {
        Intrinsics.checkNotNullParameter(projectKey, "projectKey");
        return this.LIZ.LIZIZ(projectKey);
    }

    @Override // com.ss.android.ugc.aweme.account.service.flavor.IAccountFlavorService
    public final boolean LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.account.service.flavor.IAccountFlavorService
    public final String LIZLLL(String subAccountMsg) {
        Intrinsics.checkNotNullParameter(subAccountMsg, "subAccountMsg");
        return this.LIZ.LIZLLL(subAccountMsg);
    }

    @Override // com.ss.android.ugc.aweme.account.service.flavor.IAccountFlavorService
    public final List<C0VL1> LJ() {
        return this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.account.service.flavor.IAccountFlavorService
    public final void LJFF(DuxButton button, int i) {
        Intrinsics.checkNotNullParameter(button, "button");
        this.LIZ.LJFF(button, i);
    }

    @Override // com.ss.android.ugc.aweme.account.service.flavor.IAccountFlavorService
    public final boolean LJI() {
        return this.LIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.account.service.flavor.IAccountFlavorService
    public final DmtDialog.Builder LJII(Function1 handleDismissDialog, BaseAccountFlowFragment fragment, String errorMsg) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(handleDismissDialog, "handleDismissDialog");
        return this.LIZ.LJII(handleDismissDialog, fragment, errorMsg);
    }

    @Override // com.ss.android.ugc.aweme.account.service.flavor.IAccountFlavorService
    public final C0VDN LJIIIIZZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LJIIIIZZ(context);
    }

    @Override // com.ss.android.ugc.aweme.account.service.flavor.IAccountFlavorService
    public final C0VES LJIIIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LJIIIZ(context);
    }

    @Override // com.ss.android.ugc.aweme.account.service.flavor.IAccountFlavorService
    public final boolean LJIIJ() {
        return this.LIZ.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.account.service.flavor.IAccountFlavorService
    public final boolean LJIIJJI() {
        return this.LIZ.LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.account.service.flavor.IAccountFlavorService
    public final boolean LJIIL() {
        return this.LIZ.LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.account.service.flavor.IAccountFlavorService
    public final List<C0VCI> LJIILIIL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LJIILIIL(context);
    }

    @Override // com.ss.android.ugc.aweme.account.service.flavor.IAccountFlavorService
    public final void LJIILJJIL(Context context) {
        this.LIZ.LJIILJJIL(context);
    }

    @Override // com.ss.android.ugc.aweme.account.service.flavor.IAccountFlavorService
    public final void LJIILL(C0VEK params, Function0<Unit> fallbackBlock) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(fallbackBlock, "fallbackBlock");
        this.LIZ.LJIILL(params, fallbackBlock);
    }

    @Override // com.ss.android.ugc.aweme.account.service.flavor.IAccountFlavorService
    public final boolean isCurrentAppCallOnAdapted() {
        return this.LIZ.isCurrentAppCallOnAdapted();
    }
}
