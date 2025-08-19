package X;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.uikit.recyclerview.LoadMoreRecyclerViewAdapter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.InfoStickerListView;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lu3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1379880lu3 extends LoadMoreRecyclerViewAdapter {
    public final List<C1380200luZ> a;
    public final InterfaceC1380260luf b;
    public final List<C1380200luZ> c;
    public final /* synthetic */ InfoStickerListView d;

    @Override // com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return ((ArrayList) this.c).size();
    }

    @Override // com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        InfoStickerEffect infoStickerEffect = ((C1380200luZ) ((ArrayList) this.c).get(i)).LIZ;
        Intrinsics.checkNotNullParameter(infoStickerEffect, "<this>");
        if (C739490Ssq.LIZIZ(C1379790ltu.LIZ(infoStickerEffect))) {
            return 1;
        }
        return 0;
    }

    public final String LLLLIL(int i) {
        C1380200luZ c1380200luZ;
        if (i >= 0 && i < this.a.size() && (c1380200luZ = this.a.get(i)) != null) {
            InfoStickerEffect infoStickerEffect = c1380200luZ.LIZ;
            Intrinsics.checkNotNullParameter(infoStickerEffect, "<this>");
            return C739500Ssr.LIZJ(C1379790ltu.LIZ(infoStickerEffect));
        }
        return LiveAudienceAvatarConfig.DEFAULT;
    }

    @Override // com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof AbstractC1380220lub) {
            ((AbstractC1380220lub) viewHolder).h2((C1380200luZ) ((ArrayList) this.c).get(i), i);
            this.b.LIZ(viewHolder, i);
        }
    }

    @Override // com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 1) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e04, parent, false);
            InfoStickerListView infoStickerListView = this.d;
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new InfoStickerListView.FunctionalInfoStickerViewHolder(infoStickerListView, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1ddb, parent, false);
        InfoStickerListView infoStickerListView2 = this.d;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return new InfoStickerListView.DefaultInfoStickerViewHolder(infoStickerListView2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
    }

    public C1379880lu3(InfoStickerListView infoStickerListView, List list, Resources resources, C1379940lu9 eventListener) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        this.d = infoStickerListView;
        this.a = list;
        this.b = eventListener;
        UIUtils.dip2Px(CukaieManifest.LIZ(), 1.0f);
        UIUtils.dip2Px(CukaieManifest.LIZ(), 3.0f);
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        arrayList.addAll(list);
    }
}
