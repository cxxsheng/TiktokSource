package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesFlowDataSet;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoListViewHolder;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesViewModel;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uAr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1697820uAr extends AbstractC1697860uAv<SeriesFlowDataSet, SeriesViewModel, AbstractC1697850uAu> {
    public final InterfaceC1696870u9K<Aweme, SeriesFlowDataSet, SeriesViewModel> B;
    public final List<InterfaceC1362450lRw> C;
    public final Set<Aweme> D;

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return super.getItemCount();
    }

    @Override // X.AbstractC1697860uAv, X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        String seriesId;
        String enterMethod;
        SeriesStructV2 seriesStructV2;
        String aid;
        Integer numValueOf;
        String authorUid;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof AbstractC1697850uAu) {
            AbstractC1697830uAs abstractC1697830uAs = (AbstractC1697830uAs) holder;
            if (!this.D.contains(abstractC1697830uAs.c)) {
                this.D.add(abstractC1697830uAs.c);
                Aweme aweme = abstractC1697830uAs.c;
                if (aweme != null) {
                    seriesId = aweme.getSeriesId();
                } else {
                    seriesId = null;
                }
                C562730LvQ c562730LvQ = C1994307ko.b;
                FragmentActivity pocketActivity = this.B.getPocketActivity();
                c562730LvQ.getClass();
                String eventType = C562730LvQ.LIZ(pocketActivity).getEventType();
                String previousPage = C562730LvQ.LIZ(this.B.getPocketActivity()).getPreviousPage();
                String fromGroupId = C562730LvQ.LIZ(this.B.getPocketActivity()).getFromGroupId();
                PlayletVideoParam playletVideoParam = ((SeriesViewModel) this.B.getViewModel()).L0;
                String str = "";
                if (playletVideoParam == null || (enterMethod = playletVideoParam.getEnterMethod()) == null) {
                    enterMethod = "";
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
                C1044620dBJ.LIZ("feed_group_id", fromGroupId, eventMapBuilderNewBuilder);
                C1044620dBJ.LIZ("from_group_id", "", eventMapBuilderNewBuilder);
                if (aweme != null) {
                    seriesStructV2 = aweme.seriesInfo;
                } else {
                    seriesStructV2 = null;
                }
                C1695100u6T.LIZ(eventMapBuilderNewBuilder, seriesStructV2);
                eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
                eventMapBuilderNewBuilder.appendParam("playlet_id", seriesId);
                eventMapBuilderNewBuilder.appendParam("ce_content_id", seriesId);
                eventMapBuilderNewBuilder.appendParam("impr_type", C16EO.LJIIJ(aweme));
                if (aweme != null && (authorUid = aweme.getAuthorUid()) != null) {
                    str = authorUid;
                }
                eventMapBuilderNewBuilder.appendParam("author_id", str);
                eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
                eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
                eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme)));
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                eventMapBuilderNewBuilder.appendParam("group_id", aid);
                if (aweme != null) {
                    numValueOf = Integer.valueOf(aweme.getSeriesPaidStatus());
                } else {
                    numValueOf = null;
                }
                eventMapBuilderNewBuilder.appendParam("payment_status", numValueOf);
                C1694610u5g c1694610u5g = C1694610u5g.LIZIZ;
                eventMapBuilderNewBuilder.appendParam(c1694610u5g.LJIIJ(aweme, null));
                eventMapBuilderNewBuilder.appendParam(c1694610u5g.LJII(null));
                C03O8 c03o8 = new C03O8();
                c03o8.LIZ(new C1692870u2s(aweme, "showItemMob"));
                eventMapBuilderNewBuilder.appendParam(c03o8.LIZIZ());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("playlet_video_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.playlet.PlayletMonitorUtil", "com.ss.android.ugc.aweme.playlet.PlayletMonitorUtil", "showItemMob", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1697820uAr(InterfaceC1696870u9K<Aweme, SeriesFlowDataSet, SeriesViewModel> pocketContext, List<? extends InterfaceC1362450lRw> onItemClickListeners) {
        Intrinsics.checkNotNullParameter(pocketContext, "pocketContext");
        Intrinsics.checkNotNullParameter(onItemClickListeners, "onItemClickListeners");
        this.B = pocketContext;
        this.C = onItemClickListeners;
        this.D = new LinkedHashSet();
    }

    @Override // X.AbstractC1697860uAv
    public final void LLLLZLL(AbstractC1697830uAs abstractC1697830uAs, int i) {
        int i2;
        Aweme aweme;
        if (abstractC1697830uAs != null) {
            if (this.y == null) {
                i2 = 0;
            } else {
                i2 = 1;
            }
            int i3 = i - i2;
            List<T> list = this.mItems;
            if (list != 0 && i3 >= 0 && i3 < list.size()) {
                aweme = (Aweme) this.mItems.get(i3);
            } else {
                aweme = null;
            }
            abstractC1697830uAs.j2(aweme);
        }
    }

    @Override // X.AbstractC1697860uAv
    public final RecyclerView.ViewHolder LLLLZLLIL(int i, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2833, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new SeriesVideoListViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.C, this.B);
    }
}
