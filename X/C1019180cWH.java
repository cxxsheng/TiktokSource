package X;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cWH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1019180cWH extends C1019210cWK {
    public final String h;
    public final Lazy i;
    public final Lazy j;

    @Override // X.C1019210cWK
    public final C1019230cWM LLLLJI(ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3fcd, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1019230cWM(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0cWI
            public final /* synthetic */ C1019180cWH c;

            @Override // X.C1019230cWM
            public final void h2(boolean z) {
                if (z) {
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xls)).setTextColor(((Number) this.c.i.getValue()).intValue());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xls).setAlpha(1.0f);
                    this.itemView.setBackground((Drawable) this.c.j.getValue());
                } else {
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xls)).setTextColor(((Number) this.c.i.getValue()).intValue());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xls).setAlpha(0.75f);
                    this.itemView.setBackground(null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                this.c = this;
            }
        };
    }

    @Override // X.C1019210cWK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return LLLLJI(viewGroup);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1019180cWH(RecyclerView recyclerView, String str, List data) {
        super(recyclerView, data);
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(data, "data");
        this.h = str;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 10));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 11));
    }
}
