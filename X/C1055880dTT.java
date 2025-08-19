package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.keyboard.controller.quickcomment.NestedRecyclerView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dTT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1055880dTT implements InterfaceC1055940dTZ {
    public final NestedRecyclerView LIZ;
    public C1055870dTS LIZIZ;
    public final View LIZJ;

    public final void LIZIZ(C08RF l) {
        Intrinsics.checkNotNullParameter(l, "l");
        C1055870dTS c1055870dTS = this.LIZIZ;
        if (c1055870dTS != null) {
            c1055870dTS.e = l;
        }
    }

    public final void LIZJ(C1055950dTa l) {
        Intrinsics.checkNotNullParameter(l, "l");
        C1055870dTS c1055870dTS = this.LIZIZ;
        if (c1055870dTS != null) {
            c1055870dTS.getClass();
        }
    }

    public C1055880dTT(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0456, (ViewGroup) null);
        this.LIZJ = viewInflate;
        NestedRecyclerView nestedRecyclerView = viewInflate != null ? (NestedRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.wmy) : null;
        this.LIZ = nestedRecyclerView;
        if (nestedRecyclerView != null) {
            nestedRecyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        }
    }

    @Override // X.InterfaceC1055940dTZ
    public final View LIZ(Aweme aweme, boolean z, boolean z2) {
        this.LIZIZ = new C1055870dTS(aweme, z2);
        NestedRecyclerView nestedRecyclerView = this.LIZ;
        if (nestedRecyclerView != null) {
            nestedRecyclerView.setInterceptHorizontal(z);
        }
        NestedRecyclerView nestedRecyclerView2 = this.LIZ;
        if (nestedRecyclerView2 != null) {
            nestedRecyclerView2.setAdapter(this.LIZIZ);
        }
        return this.LIZJ;
    }
}
