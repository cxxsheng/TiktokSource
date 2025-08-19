package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DMq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2258851DMq extends AbstractC2258921DMx<Object> {
    public final InterfaceC2258831DMo k;

    public C2258851DMq(InterfaceC2258831DMo interfaceC2258831DMo) {
        this.k = interfaceC2258831DMo;
    }

    @Override // X.C1D2B
    public final int getBasicItemViewType(int i) {
        if (this.i.get(i) instanceof C1DMK) {
            return 256;
        }
        return 0;
    }

    @Override // X.C1D2B
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C0B85 c0b85;
        Object obj = this.i.get(i);
        if (getBasicItemViewType(i) == 256 && (obj instanceof C1DMK)) {
            Intrinsics.checkNotNull(viewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.music.uipack.adapter.viewholder.SearchSugWordViewHolder");
            C0B84 c0b84 = (C0B84) viewHolder;
            C1DMK sugWord = (C1DMK) obj;
            c0b84.getClass();
            Intrinsics.checkNotNullParameter(sugWord, "sugWord");
            c0b84.c = sugWord;
            c0b84.b.setText(sugWord.LIZIZ());
            if (!sugWord.LIZLLL && (c0b85 = c0b84.a) != null) {
                c0b85.LIZ(sugWord, c0b84);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1DMp] */
    @Override // X.C1D2B
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        if (i == 256) {
            Intrinsics.checkNotNull(viewGroup);
            Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1e55, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new C0B84(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new C0B85() { // from class: X.1DMp
                @Override // X.C0B85
                public final void LIZ(C1DMK sugWord, C0B84 viewHolder) {
                    Intrinsics.checkNotNullParameter(sugWord, "sugWord");
                    Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                    InterfaceC2258831DMo interfaceC2258831DMo = this.LIZ.k;
                    if (interfaceC2258831DMo != null) {
                        interfaceC2258831DMo.LIZ(sugWord);
                    }
                }

                @Override // X.C0B85
                public final void LIZIZ(C1DMK sugWord, C0B84 viewHolder) {
                    Intrinsics.checkNotNullParameter(sugWord, "sugWord");
                    Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                    InterfaceC2258831DMo interfaceC2258831DMo = this.LIZ.k;
                    if (interfaceC2258831DMo != null) {
                        interfaceC2258831DMo.LIZIZ(sugWord);
                    }
                }
            });
        }
        Intrinsics.checkNotNull(null);
        return null;
    }
}
