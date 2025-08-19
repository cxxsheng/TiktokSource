package X;

import Y.ACListenerS19S0200000_6;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.BaseMVIListItem;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.core.utils.NitaInflateUtil;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemListData;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemStatus;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftPanelNitaViewInfo;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17cV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21110017cV extends BaseMVIListItem<ItemListData, GiftAction> {
    public final View LJIIJJI;

    /* JADX WARN: Illegal instructions before constructor call */
    public C21110017cV(ViewGroup parent) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (C21201317rE.LIZJ().getXmlPreloadOpt()) {
            GiftPanelNitaViewInfo giftPanelNitaViewInfo = GiftPanelNitaViewInfo.TTLIVE_GIFT_BACKPACK_CHECK_RECORD_ITEM;
            int resId = giftPanelNitaViewInfo.getResId();
            String tag = giftPanelNitaViewInfo.getTag();
            Context context = parent.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = NitaInflateUtil.LIZ(tag, (Activity) context, resId, parent);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3c21, null, false);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ItemListData());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.bl1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS19S0200000_6(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 41));
        this.LJIIJJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LIZIZ(C21111217ch c21111217ch, MVIState mVIState) {
        ItemListData state = (ItemListData) mVIState;
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC21118517ds<ItemListData, ItemStatus> itemStatus = state.getItemStatus();
        if (c21111217ch.LIZJ.LIZ(itemStatus) != null) {
            c21111217ch.LIZIZ.LIZ.invoke(itemStatus);
        }
    }
}
