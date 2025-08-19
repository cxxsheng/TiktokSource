package X;

import X.C1359170lMe;
import X.C1359520lND;
import android.view.ViewGroup;
import com.ss.android.ugc.gamora.editor.sticker.panel.EditStickerPanelScene;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS37S0010000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lNF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1359540lNF {
    public static final C1359590lNK LIZ(ViewGroup root, EditStickerPanelScene lifecycleOwner, InterfaceC1354280lEl viewModel, final String searchEditTextHint, final String noStickerHint, boolean z, final Function1 onSearchClickListener) {
        final boolean z2 = false;
        final boolean z3 = true;
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(searchEditTextHint, "searchEditTextHint");
        Intrinsics.checkNotNullParameter(noStickerHint, "noStickerHint");
        Intrinsics.checkNotNullParameter(onSearchClickListener, "onSearchClickListener");
        return new C1359590lNK(root, lifecycleOwner, viewModel, new Function1<C1359520lND, Unit>() { // from class: com.ss.android.ugc.gamora.editor.EditStickerPanelSceneExtKt$createStickerNewView$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C1359520lND c1359520lND) {
                C1359520lND it = c1359520lND;
                Intrinsics.checkNotNullParameter(it, "it");
                it.LIZ = z2;
                it.LIZIZ = z3;
                it.LJII = z3;
                it.LJI = z3;
                it.LJIILJJIL = searchEditTextHint;
                String str = noStickerHint;
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                it.LJIILL = str;
                Function1<String, Unit> function1 = onSearchClickListener;
                Intrinsics.checkNotNullParameter(function1, "<set-?>");
                it.LJIIIIZZ = function1;
                it.LJIILLIIL = false;
                it.LJIIIZ = z2;
                it.LJIIJ = new C1359170lMe(0, new ALambdaS37S0010000_29(z2, 27), 7);
                return Unit.INSTANCE;
            }
        });
    }
}
