package X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.search.mob.TrendingShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsShowMobEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0grl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1186260grl extends AbstractC1186270grm<Word> {
    public static final List<Word> g;
    public static final List<Word> h;

    static {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new Word());
        List<Word> listUnmodifiableList = Collections.unmodifiableList(arrayList);
        Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "unmodifiableList(...)");
        g = listUnmodifiableList;
        ArrayList arrayList2 = new ArrayList(8);
        int i = 0;
        do {
            arrayList2.add(new Word());
            i++;
        } while (i < 8);
        List<Word> listUnmodifiableList2 = Collections.unmodifiableList(arrayList2);
        Intrinsics.checkNotNullExpressionValue(listUnmodifiableList2, "unmodifiableList(...)");
        h = listUnmodifiableList2;
    }

    @Override // X.AbstractC1186270grm
    public final void h2() {
        TrendingShowMobEvent trendingShowMobEvent = new TrendingShowMobEvent();
        trendingShowMobEvent.LLIIL("recom_search");
        trendingShowMobEvent.LLIIJI(Integer.valueOf(this.f.size()));
        trendingShowMobEvent.LJLJLJ();
        trendingShowMobEvent.post();
        super.h2();
    }

    @Override // X.AbstractC1186270grm
    public final void i2(int i, Object obj) {
        Word item = (Word) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        if (!item.isShowed()) {
            item.setShowed(true);
            TrendingWordsShowMobEvent trendingWordsShowMobEvent = new TrendingWordsShowMobEvent();
            trendingWordsShowMobEvent.LLIIJLIL(Integer.valueOf(i));
            trendingWordsShowMobEvent.LLIIL("recom_search");
            trendingWordsShowMobEvent.LLIIIZ(item.getWord());
            trendingWordsShowMobEvent.LJJIJIL(item.getId());
            trendingWordsShowMobEvent.LJLJLJ();
            trendingWordsShowMobEvent.post();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1186260grl(View itemView, InterfaceC1163780gHV interfaceC1163780gHV) throws Resources.NotFoundException {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a.setText(R.string.__res_0x7f11381b);
        this.a.getPaint().setFakeBoldText(true);
        this.a.setTextSize(1, 14.0f);
        TextView textView = this.a;
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getContext().getResources(), R.color.__res_0x7f060096));
        Drawable drawable = this.a.getContext().getResources().getDrawable(R.drawable.__res_0x7f0855a4);
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        this.a.setCompoundDrawablePadding(UnitUtils.dp2px(7.5d));
        this.a.setCompoundDrawables(drawable, null, null, null);
        ViewUtils.LJIILIIL(this.e, 8);
        ViewUtils.LJIILIIL(this.d, 8);
        this.c.setMaxLine(-1);
    }
}
