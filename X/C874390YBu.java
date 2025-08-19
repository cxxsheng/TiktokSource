package X;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YBu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C874390YBu extends AbstractC1328450kZ6 {
    public final Function2<View, Aweme, Unit> B;
    public String C;

    /* JADX WARN: Multi-variable type inference failed */
    public C874390YBu(Function2<? super View, ? super Aweme, Unit> function2) {
        this.B = function2;
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return super.onCreateFooterViewHolder(parent);
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d36a6, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C874380YBt(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.B);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, com.ss.android.ugc.aweme.feed.model.Aweme] */
    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
        long diggCount;
        int i2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (!(holder instanceof C874380YBt)) {
            return;
        }
        List<T> mItems = this.mItems;
        Intrinsics.checkNotNullExpressionValue(mItems, "mItems");
        ?? r4 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(mItems, i);
        C874380YBt c874380YBt = (C874380YBt) holder;
        if (r4 == 0) {
            c874380YBt.getClass();
        } else {
            c874380YBt.a = r4;
            AwemeStatistics statistics = r4.getStatistics();
            if (statistics != null) {
                diggCount = statistics.getDiggCount();
            } else {
                diggCount = 0;
            }
            String strLIZ = C874400YBv.LIZ(diggCount);
            if (C1308570k32.LIZIZ(r4)) {
                strLIZ = "0";
            }
            c874380YBt.f.setText(strLIZ);
            c874380YBt.K0();
            ImageView imageView = c874380YBt.h;
            int i3 = 0;
            if (r4.teenHotSpot != null) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            imageView.setVisibility(i2);
            ImageView imageView2 = c874380YBt.i;
            if (r4.getAwemeType() != 68) {
                i3 = 8;
            }
            imageView2.setVisibility(i3);
            c874380YBt.b.setForeground(c874380YBt.itemView.getContext().getDrawable(R.drawable.__res_0x7f085e46));
        }
        c874380YBt.d = true;
        UiExtKt.LJJIFFI(c874380YBt.g, TextUtils.equals(this.C, ((Aweme) c874380YBt.a).getAid()));
    }
}
