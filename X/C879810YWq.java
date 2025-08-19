package X;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.CommodityText;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.TextConfig;
import com.ss.android.ugc.aweme.discover.model.commodity.select.CardTitle;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent;
import com.ss.android.ugc.aweme.search.mob.PhotoSearchMoreResultButtonShowEvent;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YWq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C879810YWq extends C0YJO {
    public static final /* synthetic */ int D = 0;
    public final ConstraintLayout A;
    public final TextView B;
    public final SmartImageView C;
    public final ConstraintLayout w;
    public final TextView x;
    public final ConstraintLayout y;
    public final TextView z;

    @Override // X.C0YJO, X.InterfaceC877010YLw
    public final void LJJIL() {
        String textType;
        CommodityText textInfo;
        SearchAggregateCommodity searchAggregateCommodity = this.p;
        if (searchAggregateCommodity != null && (textInfo = searchAggregateCommodity.getTextInfo()) != null) {
            textType = textInfo.getTextType();
        } else {
            textType = null;
        }
        if (Intrinsics.areEqual(textType, "load_more_button")) {
            PhotoSearchMoreResultButtonShowEvent photoSearchMoreResultButtonShowEvent = new PhotoSearchMoreResultButtonShowEvent(LJJJIL());
            x2(photoSearchMoreResultButtonShowEvent);
            photoSearchMoreResultButtonShowEvent.post();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        LJJIL();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C879810YWq(View itemView) {
        super(itemView, null, 254);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.w = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.f83);
        this.x = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hoz);
        this.y = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pwa);
        this.z = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pwc);
        this.A = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xls);
        this.B = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.iod);
        this.C = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ioc);
    }

    @Override // X.C0YJO
    public final void x2(BaseSearchResultMobEvent<?> event) {
        String textType;
        Object obj;
        String searchEntrance;
        Object obj2;
        String imprId;
        String searchKeyword;
        Object obj3;
        String searchChannel;
        String textContent;
        CardTitle cardTitle;
        TextConfig textConfig;
        Map<String, Object> logInfo;
        LogPbBean logPbBean;
        Map<String, Object> logInfo2;
        Map<String, Object> logInfo3;
        CommodityText textInfo;
        Intrinsics.checkNotNullParameter(event, "event");
        SearchAggregateCommodity searchAggregateCommodity = this.p;
        String searchCoord = null;
        if (searchAggregateCommodity != null && (textInfo = searchAggregateCommodity.getTextInfo()) != null) {
            textType = textInfo.getTextType();
        } else {
            textType = null;
        }
        if (Intrinsics.areEqual(textType, "load_more_button")) {
            super.x2(event);
            SearchAggregateCommodity searchAggregateCommodity2 = this.p;
            if (searchAggregateCommodity2 != null && (logInfo3 = searchAggregateCommodity2.getLogInfo()) != null) {
                obj = logInfo3.get("enter_from");
            } else {
                obj = null;
            }
            event.LJJIJIIJI(String.valueOf(obj));
            SearchAggregateCommodity searchAggregateCommodity3 = this.p;
            if (searchAggregateCommodity3 != null) {
                searchEntrance = searchAggregateCommodity3.getSearchEntrance();
            } else {
                searchEntrance = null;
            }
            event.LJJI("search_entrance", searchEntrance);
            SearchAggregateCommodity searchAggregateCommodity4 = this.p;
            if (searchAggregateCommodity4 != null && (logInfo2 = searchAggregateCommodity4.getLogInfo()) != null) {
                obj2 = logInfo2.get("log_pb");
            } else {
                obj2 = null;
            }
            event.LJJLIIIJL(String.valueOf(obj2));
            SearchAggregateCommodity searchAggregateCommodity5 = this.p;
            if (searchAggregateCommodity5 != null && (logPbBean = searchAggregateCommodity5.getLogPbBean()) != null) {
                imprId = logPbBean.getImprId();
            } else {
                imprId = null;
            }
            event.LJJLIIIJ(imprId);
            SearchAggregateCommodity searchAggregateCommodity6 = this.p;
            if (searchAggregateCommodity6 != null) {
                searchKeyword = searchAggregateCommodity6.getSearchKeyword();
            } else {
                searchKeyword = null;
            }
            event.LJJZ(searchKeyword);
            SearchAggregateCommodity searchAggregateCommodity7 = this.p;
            if (searchAggregateCommodity7 != null && (logInfo = searchAggregateCommodity7.getLogInfo()) != null) {
                obj3 = logInfo.get("search_id");
            } else {
                obj3 = null;
            }
            event.LJJLL(String.valueOf(obj3));
            event.LJJI("search_scene", "photo_search");
            SearchAggregateCommodity searchAggregateCommodity8 = this.p;
            if (searchAggregateCommodity8 != null) {
                searchChannel = searchAggregateCommodity8.getSearchChannel();
            } else {
                searchChannel = null;
            }
            event.LJJI("search_channel", searchChannel);
            SearchAggregateCommodity searchAggregateCommodity9 = this.p;
            if (searchAggregateCommodity9 != null && (cardTitle = searchAggregateCommodity9.getCardTitle()) != null && (textConfig = cardTitle.getTextConfig()) != null) {
                textContent = textConfig.getTextContent();
            } else {
                textContent = null;
            }
            event.LJJI("section_title", textContent);
            SearchAggregateCommodity searchAggregateCommodity10 = this.p;
            if (searchAggregateCommodity10 != null) {
                searchCoord = searchAggregateCommodity10.getSearchCoord();
            }
            event.LJJI("search_coord", searchCoord);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0137 A[PHI: r3
      0x0137: PHI (r3v2 java.lang.Float) = (r3v1 java.lang.Float), (r3v4 java.lang.Float), (r3v4 java.lang.Float) binds: [B:76:0x0133, B:40:0x00ab, B:42:0x00b1] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C0YJO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s2(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r13, int r14) {
        /*
            Method dump skipped, instructions count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C879810YWq.s2(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity, int):void");
    }
}
