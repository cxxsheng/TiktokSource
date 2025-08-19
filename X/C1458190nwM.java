package X;

import android.content.Context;
import android.graphics.Typeface;
import android.text.Spannable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.IGiftGroupMessage;
import com.bytedance.android.live.base.model.message.IRoomMessage;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.setting.FloatWindowSetting;
import com.bytedance.android.live.core.gift.IGiftCoreService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.android.livesdk.message.model.GiftMessage;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nwM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1458190nwM extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final List<AbstractC1587520rIx<?>> a;
    public final LayoutInflater b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        IRoomMessage iRoomMessage;
        T t2 = this.a.get(i).LIZIZ;
        Intrinsics.checkNotNullExpressionValue(t2, "getMessage(...)");
        ILiteGiftProtocol realGift = null;
        if (t2 instanceof GiftMessage) {
            GiftMessage giftMessage = (GiftMessage) t2;
            if (giftMessage.getClientGiftSource() == 1 && giftMessage.getGift() != null) {
                realGift = giftMessage.getGift();
            } else {
                IGiftCoreService iGiftCoreService = (IGiftCoreService) ServiceManager.getService(IGiftCoreService.class);
                if (iGiftCoreService != null) {
                    realGift = iGiftCoreService.findLiteGiftById(giftMessage.getGiftId());
                }
            }
        } else if (t2 instanceof IGiftGroupMessage) {
            realGift = ((IGiftGroupMessage) t2).getRealGift();
        }
        if (realGift != null) {
            return 2;
        }
        T t3 = this.a.get(i).LIZIZ;
        if (!(t3 instanceof IRoomMessage) || (iRoomMessage = (IRoomMessage) t3) == null || !iRoomMessage.isGiftTypeMessage()) {
            return 1;
        }
        return 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1458190nwM(Context context, List<? extends AbstractC1587520rIx<?>> messageList) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(messageList, "messageList");
        this.a = messageList;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        this.b = layoutInflaterFrom;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 1) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.b, R.layout.__res_0x7f0d3c04, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new C1458200nwN(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.b, R.layout.__res_0x7f0d3c03, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        return new C1458210nwO(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C1458200nwN) {
            C1458200nwN c1458200nwN = (C1458200nwN) holder;
            AbstractC1587520rIx<?> message = this.a.get(i);
            c1458200nwN.getClass();
            Intrinsics.checkNotNullParameter(message, "message");
            Spannable spannableLJIILJJIL = message.LJIILJJIL();
            if (spannableLJIILJJIL != null) {
                c1458200nwN.a.setVisibility(0);
                c1458200nwN.a.setEllipsize(TextUtils.TruncateAt.END);
                c1458200nwN.a.setText(spannableLJIILJJIL);
            } else {
                c1458200nwN.a.setVisibility(8);
            }
            c1458200nwN.a.setTypeface(Typeface.DEFAULT_BOLD);
            FloatWindowSetting.LJIIIIZZ(c1458200nwN.a);
        }
        if (holder instanceof C1458210nwO) {
            ((C1458210nwO) holder).h2(this.a.get(i));
        }
    }
}
