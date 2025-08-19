package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jzd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1306460jzd extends AbstractC1306360jzT implements InterfaceC1304990jxG {
    public final View d;
    public final TextView e;
    public final RecyclerView f;
    public C1306450jzc g;

    @Override // X.AbstractC1306360jzT
    public final void LJJIL() {
    }

    @Override // X.AbstractC1306360jzT, X.InterfaceC1304240jw3
    public final void LJIILJJIL(boolean z) {
        super.LJIILJJIL(z);
        C1306450jzc c1306450jzc = this.g;
        if (c1306450jzc != null) {
            c1306450jzc.LJIILJJIL(z);
        }
    }

    @Override // X.InterfaceC1304990jxG
    public final void p(TeenAlbumInfo album) {
        C1306430jza c1306430jza;
        Intrinsics.checkNotNullParameter(album, "album");
        C1306450jzc c1306450jzc = this.g;
        if (c1306450jzc != null) {
            c1306450jzc.v = album;
            Iterator<AbstractC1306360jzT> it = c1306450jzc.D.iterator();
            while (it.hasNext()) {
                AbstractC1306360jzT next = it.next();
                if ((next instanceof C1306430jza) && (c1306430jza = (C1306430jza) next) != null) {
                    c1306430jza.d = album;
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1306460jzd(View view, InterfaceC1306350jzS fragmentContext) {
        super(view, fragmentContext);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(fragmentContext, "fragmentContext");
        this.d = view;
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yf6);
        this.f = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yf5);
    }
}
