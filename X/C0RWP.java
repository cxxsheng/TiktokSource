package X;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import com.ss.android.ugc.tools.view.widget.MarqueeTextView;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RWP, reason: invalid class name */
/* loaded from: classes9.dex */
public class C0RWP extends C0RWV {
    public final InterfaceC708930Rke f;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int adapterPosition;
        String name;
        ViewEventTracker.onViewClick(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Effect data = getData();
        if (data == null || -1 == (adapterPosition = getAdapterPosition())) {
            return;
        }
        Map<String, List<Integer>> subTitleIndexList = this.b.getSubTitleIndexList();
        EffectCategoryModel currentCategoryModel = this.b.getCurrentCategoryModel();
        Integer num = null;
        if (currentCategoryModel != null) {
            name = currentCategoryModel.getName();
        } else {
            name = null;
        }
        List<Integer> list = subTitleIndexList.get(name);
        int iIntValue = 0;
        if (list != null) {
            ListIterator<Integer> listIterator = list.listIterator(list.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    break;
                }
                Integer numPrevious = listIterator.previous();
                if (adapterPosition > numPrevious.intValue()) {
                    num = numPrevious;
                    break;
                }
            }
            Integer num2 = num;
            if (num2 != null) {
                iIntValue = num2.intValue();
            }
        }
        this.c.requestSelectSticker(l2(adapterPosition - iIntValue, data));
    }

    public C709000Rkl l2(int i, Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        return new C709000Rkl(effect, i, getCategoryPosition(), false, false, false, null, null, null, null, 1008);
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.BaseStickerViewHolder
    public final void bindDataActual(Effect effect, int i) {
        List<String> urlList;
        String str;
        Effect data = effect;
        Intrinsics.checkNotNullParameter(data, "data");
        this.a.setText(data.getName());
        TextView textView = this.a.getTextView();
        if (C701110RVi.LJII(this.b, data) && !C699860RQn.LJIIJJI(data)) {
            if (textView instanceof MarqueeTextView) {
                ((MarqueeTextView) textView).setMarqueeEnable(true);
            }
        } else if (textView instanceof MarqueeTextView) {
            ((MarqueeTextView) textView).setMarqueeEnable(false);
        }
        UrlModel iconUrl = data.getIconUrl();
        if (iconUrl != null && (urlList = iconUrl.getUrlList()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) != null) {
            C1369740ldh.LIZJ(this.a, str);
        }
        this.f.isTagUpdated(data, new IIsTagNeedUpdatedListener() { // from class: X.0RWQ
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener
            public final void onTagNeedNotUpdate() {
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener
            public final void onTagNeedUpdate() {
            }
        });
        this.itemView.setContentDescription(data.getName());
    }

    @Override // X.C0RWV, com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.BaseStickerViewHolder
    public final /* bridge */ /* synthetic */ void bindStateActual(Effect effect, CommonDataState commonDataState, Integer num) {
        bindStateActual(effect, commonDataState, num);
    }

    @Override // X.C0RWV
    /* renamed from: h2 */
    public final void bindStateActual(Effect data, CommonDataState state, Integer num) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(state, "state");
        k2(state, num);
        if (C701110RVi.LJII(this.b, data)) {
            i2(true);
        } else {
            i2(false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0RWP(View itemView, EffectResourceStickerView stickerImageView, InterfaceC700130RRo stickerDataManager, InterfaceC708930Rke tagHandler, InterfaceC1825220xUL<Effect> viewModel) {
        super(itemView, stickerImageView, stickerDataManager, viewModel);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(stickerImageView, "stickerImageView");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(tagHandler, "tagHandler");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f = tagHandler;
    }
}
