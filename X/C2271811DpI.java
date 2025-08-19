package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.visionsearch.model.data.PageModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DpI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2271811DpI {
    public static C2271741DpB LIZ(PageModel pageModel, InterfaceC2271931DpU contentFragment) {
        Intrinsics.checkNotNullParameter(pageModel, "pageModel");
        Intrinsics.checkNotNullParameter(contentFragment, "contentFragment");
        C2271741DpB c2271741DpB = new C2271741DpB();
        Bundle bundle = new Bundle();
        bundle.putSerializable("type_page_model", pageModel);
        c2271741DpB.setArguments(bundle);
        c2271741DpB.p = contentFragment;
        if (C2271821DpJ.LJIIIIZZ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("routerApi");
        }
        InterfaceC2271691Dp6 interfaceC2271691Dp6 = C2271821DpJ.LJIIIIZZ;
        if (interfaceC2271691Dp6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("routerApi");
            interfaceC2271691Dp6 = null;
        }
        interfaceC2271691Dp6.LIZ();
        return c2271741DpB;
    }
}
