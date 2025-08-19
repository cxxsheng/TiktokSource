package X;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.IPadCustomViewService;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DDw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2256571DDw implements IPadCustomViewService {
    public static final C2256571DDw LIZIZ = new C2256571DDw();
    public final /* synthetic */ IPadCustomViewService LIZ = PadCustomViewServiceImpl.LIZIZ();

    @Override // com.ss.android.ugc.aweme.pad_api.common.custom_view.IPadCustomViewService
    public final boolean LJI() {
        return this.LIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.custom_view.IPadCustomViewService
    public final int LJIIIIZZ(int i, boolean z) {
        return this.LIZ.LJIIIIZZ(i, z);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.custom_view.IPadCustomViewService
    public final int LJIIIZ(int i, boolean z) {
        return this.LIZ.LJIIIZ(i, z);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.custom_view.IPadCustomViewService
    public final BottomSheetDialog LJIIJ(InterfaceC2256481DDn interfaceC2256481DDn, Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LJIIJ(interfaceC2256481DDn, context, i);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.custom_view.IPadCustomViewService
    public final boolean LJIIJJI(InterfaceC2256481DDn interfaceC2256481DDn) {
        return this.LIZ.LJIIJJI(interfaceC2256481DDn);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.custom_view.IPadCustomViewService
    public final View LJIIL(View view, InterfaceC2256481DDn dialogAdapter, boolean z, Object catItem) {
        Intrinsics.checkNotNullParameter(dialogAdapter, "dialogAdapter");
        Intrinsics.checkNotNullParameter(catItem, "catItem");
        return this.LIZ.LJIIL(view, dialogAdapter, z, catItem);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.custom_view.IPadCustomViewService
    public final View LJIILIIL(int i, View view, ViewGroup.LayoutParams layoutParams, InterfaceC2256481DDn dialogAdapter, Object castItem) {
        Intrinsics.checkNotNullParameter(dialogAdapter, "dialogAdapter");
        Intrinsics.checkNotNullParameter(castItem, "castItem");
        return this.LIZ.LJIILIIL(i, view, layoutParams, dialogAdapter, castItem);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.custom_view.IPadCustomViewService
    public final Dialog LJIILJJIL(InterfaceC2256481DDn padAdaptFragmentAdapter, Object castItem) {
        Intrinsics.checkNotNullParameter(padAdaptFragmentAdapter, "padAdaptFragmentAdapter");
        Intrinsics.checkNotNullParameter(castItem, "castItem");
        return this.LIZ.LJIILJJIL(padAdaptFragmentAdapter, castItem);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.custom_view.IPadCustomViewService
    public final boolean LJIILL(InterfaceC2256481DDn interfaceC2256481DDn) {
        return this.LIZ.LJIILL(interfaceC2256481DDn);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.custom_view.IPadCustomViewService
    public final int LJIILLIIL(boolean z) {
        return this.LIZ.LJIILLIIL(z);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.custom_view.IPadCustomViewService
    public final Dialog LJIIZILJ(InterfaceC2256481DDn interfaceC2256481DDn, Context context, int i, Function0<? extends Dialog> originCreator) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(originCreator, "originCreator");
        return this.LIZ.LJIIZILJ(interfaceC2256481DDn, context, i, originCreator);
    }
}
