package X;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YGj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C875580YGj {
    public static final /* synthetic */ int LIZLLL = 0;
    public final View LIZ;
    public final C875640YGp LIZIZ;
    public final C0YH5 LIZJ;

    static {
        new C875570YGi();
    }

    public C875580YGj(View itemView, int i, C875640YGp bindParams) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(bindParams, "bindParams");
        this.LIZ = itemView;
        this.LIZIZ = bindParams;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uue);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C0YH5 c0yh5 = new C0YH5(i, bindParams);
        this.LIZJ = c0yh5;
        recyclerView.setLayoutManager(new LinearLayoutManager(itemView.getContext(), 0, false));
        recyclerView.setAdapter(c0yh5);
    }
}
