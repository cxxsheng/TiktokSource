package X;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jzY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1306410jzY extends AbstractC1306360jzT {
    public final View d;
    public final RecyclerView e;
    public final C1306380jzV f;
    public final ArrayList<TeenAlbumInfo> g;

    @Override // X.AbstractC1306360jzT
    public final void LJJIL() {
    }

    @Override // X.AbstractC1306360jzT, X.InterfaceC1304240jw3
    public final void LJIILJJIL(boolean z) {
        super.LJIILJJIL(z);
        this.f.LJIILJJIL(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1306410jzY(View view, InterfaceC1306350jzS fragmentContext) {
        super(view, fragmentContext);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(fragmentContext, "fragmentContext");
        this.d = view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vju);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.e = recyclerView;
        C1306380jzV c1306380jzV = new C1306380jzV(fragmentContext);
        this.f = c1306380jzV;
        this.g = new ArrayList<>();
        recyclerView.setAdapter(c1306380jzV);
        recyclerView.setLayoutManager(new LinearLayoutManager(view.getContext(), 0, false));
    }
}
