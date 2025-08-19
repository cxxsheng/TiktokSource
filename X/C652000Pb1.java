package X;

import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ktv.common.model.api.GuessWord;
import com.bytedance.android.live.ktv.common.ordersong.theme.KtvOrderSongThemeManager;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pb1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C652000Pb1 extends RecyclerView.Adapter<C651990Pb0> {
    public final boolean a;
    public final Function1<String, Unit> b;
    public final List<SpannableString> c;
    public final List<GuessWord> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C652000Pb1(boolean z, Function1<? super String, Unit> clickAction) {
        Intrinsics.checkNotNullParameter(clickAction, "clickAction");
        this.a = z;
        this.b = clickAction;
        this.c = new ArrayList();
        this.d = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        int i2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Function1<String, Unit> function1 = this.b;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (this.a) {
            i2 = R.layout.__res_0x7f0d3d75;
        } else {
            i2 = R.layout.__res_0x7f0d3d74;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i2, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C651990Pb0(function1, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C651990Pb0 holder = (C651990Pb0) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        SpannableString content = (SpannableString) ((ArrayList) this.c).get(i);
        GuessWord guessWord = (GuessWord) ((ArrayList) this.d).get(i);
        holder.getClass();
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(guessWord, "guessWord");
        holder.b = content;
        holder.c = guessWord;
        holder.d.setText(content);
        int i2 = KtvOrderSongThemeManager.LIZ;
        KtvOrderSongThemeManager.LIZLLL(KtvOrderSongThemeManager.LJFF, holder.d);
        int adapterPosition = holder.getAdapterPosition();
        InterfaceC651360PZz interfaceC651360PZz = C651350PZy.LIZ;
        if (interfaceC651360PZz != null) {
            interfaceC651360PZz.LJI(adapterPosition, guessWord);
        }
    }
}
