package X;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.BaseMVIListItem;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.core.utils.NitaInflateUtil;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemListData;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.TryLoadMoreAction;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftPanelNitaViewInfo;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17cW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21110117cW extends BaseMVIListItem<ItemListData, GiftAction> {
    public final int LJIIJJI;
    public final Function0<Long> LJIIL;
    public final LiveDoubleColorBallAnimationView LJIILIIL;

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIIIZZ() {
        this.LJIILIIL.stopAnimate();
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJI() {
        this.LJIILIIL.startAnimate();
        LJIILJJIL(new TryLoadMoreAction(this.LJIIJJI, this.LJIIL.invoke().longValue()));
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LIZIZ(C21111217ch c21111217ch, MVIState state) {
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C21110117cW(int i, ViewGroup parent, Function0 getSelectedTopicId) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(getSelectedTopicId, "getSelectedTopicId");
        if (C21201317rE.LIZJ().getXmlPreloadOpt()) {
            GiftPanelNitaViewInfo giftPanelNitaViewInfo = GiftPanelNitaViewInfo.TTLIVE_BASE_LOAD_MORE_VIEW_HOLDER_ITEM;
            int resId = giftPanelNitaViewInfo.getResId();
            String tag = giftPanelNitaViewInfo.getTag();
            Context context = parent.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = NitaInflateUtil.LIZ(tag, (Activity) context, resId, parent);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d382a, parent, false);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ItemListData());
        this.LJIIJJI = i;
        this.LJIIL = getSelectedTopicId;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.loading_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJIILIIL = (LiveDoubleColorBallAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
