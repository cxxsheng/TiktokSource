package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.gold.newgold.SearchRefactorGoldHelper;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ych, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C882360Ych {
    public final Context LIZ;
    public final Fragment LIZIZ;
    public final FragmentActivity LIZJ;
    public final SearchResultParam LIZLLL;
    public final String LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public C1166570gM0 LJII;

    public final View LIZ() {
        Object value = this.LJI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final void LIZIZ(boolean z) {
        SearchResultParam searchResultParam;
        if (z) {
            LIZ().setVisibility(8);
        } else {
            LIZ().setVisibility(0);
        }
        C1894850zIe c1894850zIe = SearchRefactorGoldHelper.LIZ;
        boolean z2 = !z;
        C1166570gM0 c1166570gM0 = this.LJII;
        C0Z14 c0z14LIZ = C0YSH.LIZ(this.LIZIZ);
        if (c0z14LIZ != null) {
            searchResultParam = c0z14LIZ.a;
        } else {
            searchResultParam = null;
        }
        SearchRefactorGoldHelper.LJII(z2, c1166570gM0, searchResultParam);
    }

    public C882360Ych(Context context, Fragment fragment, FragmentActivity fragmentActivity, SearchResultParam searchResultParam, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.LIZ = context;
        this.LIZIZ = fragment;
        this.LIZJ = fragmentActivity;
        this.LIZLLL = searchResultParam;
        this.LJ = str;
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(315));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 649));
    }
}
