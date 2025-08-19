package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder;
import com.bytedance.android.shopping.store.moments.dto.card.ShortVideoDTO;
import com.bytedance.android.shopping.store.moments.module.ECStoreShortVideoViewModuleNew;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NLW, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NLW extends BaseViewHolder {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f1829t = 0;
    public final QUIManager p;
    public final View q;
    public final C596510NLa r;
    public final ViewGroup s;

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onHide() {
        IHybridListViewHolder iHybridListViewHolder = this.r.LIZ;
        if (iHybridListViewHolder != null) {
            iHybridListViewHolder.onHide();
        }
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onRelease() {
        IHybridListViewHolder iHybridListViewHolder = this.r.LIZ;
        if (iHybridListViewHolder != null) {
            iHybridListViewHolder.onRelease();
        }
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onShow() {
        IHybridListViewHolder iHybridListViewHolder = this.r.LIZ;
        if (iHybridListViewHolder != null) {
            iHybridListViewHolder.onShow();
        }
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onUnbind() {
        super.onUnbind();
        IHybridListViewHolder iHybridListViewHolder = this.r.LIZ;
        if (iHybridListViewHolder != null) {
            iHybridListViewHolder.onUnbind();
        }
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onVideoComplete() {
        super.onVideoComplete();
        IHybridListViewHolder iHybridListViewHolder = this.r.LIZ;
        if (iHybridListViewHolder != null) {
            iHybridListViewHolder.onVideoComplete();
        }
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void stopVideo() {
        super.stopVideo();
        IHybridListViewHolder iHybridListViewHolder = this.r.LIZ;
        if (iHybridListViewHolder != null) {
            iHybridListViewHolder.stopVideo();
        }
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final boolean needScrollEvent() {
        Boolean boolValueOf;
        IHybridListViewHolder iHybridListViewHolder = this.r.LIZ;
        if (iHybridListViewHolder != null) {
            boolValueOf = Boolean.valueOf(iHybridListViewHolder.needScrollEvent());
        } else {
            boolValueOf = null;
        }
        return C337620D5h.LJIIIIZZ(boolValueOf);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void LLLILZLLLI(Long l) {
        this.a = IHybridListViewHolder.ECCardPlayState.PLAYING;
        IHybridListViewHolder iHybridListViewHolder = this.r.LIZ;
        if (iHybridListViewHolder != null) {
            iHybridListViewHolder.LLLILZLLLI(null);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onListScrollStateChange(int i, double d) {
        IHybridListViewHolder iHybridListViewHolder = this.r.LIZ;
        if (iHybridListViewHolder != null) {
            iHybridListViewHolder.onListScrollStateChange(i, d);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onListScroll(int i, int i2, double d) {
        IHybridListViewHolder iHybridListViewHolder = this.r.LIZ;
        if (iHybridListViewHolder != null) {
            iHybridListViewHolder.onListScroll(i, i2, d);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onBind(Object obj, String itemId, ECHybridListVO.ECHybridListItemConfig eCHybridListItemConfig) {
        ShortVideoDTO shortVideoDTO;
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        if ((obj instanceof ShortVideoDTO) && (shortVideoDTO = (ShortVideoDTO) obj) != null) {
            this.p.bind(ECStoreShortVideoViewModuleNew.class, shortVideoDTO);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NLW(QUIManager uiManager, View itemView, C596510NLa shortVideoProxy, ViewGroup parent) {
        super(itemView);
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(shortVideoProxy, "shortVideoProxy");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.p = uiManager;
        this.q = itemView;
        this.r = shortVideoProxy;
        this.s = parent;
    }
}
