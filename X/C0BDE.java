package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.choosemusic.model.SearchSugEntity;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BDE, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BDE extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public C2258871DMs b;
    public final ArrayList<Object> a = new ArrayList<>();
    public final C0BDF c = new InterfaceC287460B8j() { // from class: X.0BDF
        @Override // X.InterfaceC287460B8j
        public final void dismissKeyBoard() {
            C2258871DMs c2258871DMs = this.LIZ.b;
            if (c2258871DMs != null) {
                c2258871DMs.dismissKeyBoard();
            }
        }

        @Override // X.InterfaceC287460B8j
        public final void f3(boolean z) {
        }

        @Override // X.InterfaceC287460B8j
        public final void LIZ(SearchSugEntity searchSug, C287520B8p viewHolder) {
            Intrinsics.checkNotNullParameter(searchSug, "searchSug");
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            C2258871DMs c2258871DMs = this.LIZ.b;
            if (c2258871DMs != null) {
                c2258871DMs.Ag(searchSug, viewHolder);
            }
        }

        @Override // X.InterfaceC287460B8j
        public final void LIZIZ(SearchSugEntity searchSug, C287520B8p viewHolder) {
            Intrinsics.checkNotNullParameter(searchSug, "searchSug");
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            C2258871DMs c2258871DMs = this.LIZ.b;
            if (c2258871DMs != null) {
                c2258871DMs.mA(searchSug, viewHolder);
            }
        }
    };

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return 1040;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        SearchSugEntity searchSugEntity;
        C287520B8p c287520B8p;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object obj = this.a.get(i);
        if ((obj instanceof SearchSugEntity) && (searchSugEntity = (SearchSugEntity) obj) != null && (holder instanceof C287520B8p) && (c287520B8p = (C287520B8p) holder) != null) {
            c287520B8p.h2(searchSugEntity);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e54, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C287520B8p(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.c);
    }
}
