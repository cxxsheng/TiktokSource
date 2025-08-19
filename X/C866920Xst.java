package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xst, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C866920Xst {
    @JvmStatic
    public static C866900Xsr LIZ(View view, Fragment fragment, SearchRecomWordModel searchRecomWordModel, C0ZHL c0zhl, C1074360dxH c1074360dxH, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, a0 a0Var, String eventType) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        new QUIManager().setFragment(fragment);
        return new C866900Xsr(view, fragment, searchRecomWordModel, c0zhl, c1074360dxH, interfaceC872300Y3t, c0y11, a0Var, eventType);
    }
}
