package X;

import android.content.Context;
import android.graphics.Typeface;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.setting.FloatWindowSetting;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nwL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1458180nwL extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final List<C1457520nvH> a;
    public final LayoutInflater b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003e A[ORIG_RETURN, RETURN] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getItemViewType(int r6) {
        /*
            r5 = this;
            java.util.List<X.0nvH> r0 = r5.a
            java.lang.Object r4 = r0.get(r6)
            X.0nvH r4 = (X.C1457520nvH) r4
            X.0rIx<?> r0 = r4.LIZJ
            r3 = 1
            if (r0 == 0) goto L5e
            T extends com.bytedance.android.live.base.model.message.IBaseLiveMessage r1 = r0.LIZIZ
            java.lang.String r0 = "getMessage(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = r1 instanceof com.bytedance.android.livesdk.message.model.GiftMessage
            if (r0 == 0) goto L53
            com.bytedance.android.livesdk.message.model.GiftMessage r1 = (com.bytedance.android.livesdk.message.model.GiftMessage) r1
            int r0 = r1.getClientGiftSource()
            if (r0 != r3) goto L40
            com.bytedance.android.livesdk.gift.model.Gift r0 = r1.getGift()
            if (r0 == 0) goto L40
            com.bytedance.android.livesdk.gift.model.Gift r0 = r1.getGift()
        L2a:
            if (r0 != 0) goto L3e
        L2c:
            X.0rIx<?> r0 = r4.LIZJ
            T extends com.bytedance.android.live.base.model.message.IBaseLiveMessage r1 = r0.LIZIZ
            boolean r0 = r1 instanceof com.bytedance.android.live.base.model.message.IRoomMessage
            if (r0 == 0) goto L5e
            com.bytedance.android.live.base.model.message.IRoomMessage r1 = (com.bytedance.android.live.base.model.message.IRoomMessage) r1
            if (r1 == 0) goto L5e
            boolean r0 = r1.isGiftTypeMessage()
            if (r0 != r3) goto L5e
        L3e:
            r0 = 2
            return r0
        L40:
            java.lang.Class<com.bytedance.android.live.core.gift.IGiftCoreService> r0 = com.bytedance.android.live.core.gift.IGiftCoreService.class
            com.bytedance.android.live.base.IService r2 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.core.gift.IGiftCoreService r2 = (com.bytedance.android.live.core.gift.IGiftCoreService) r2
            if (r2 == 0) goto L2c
            long r0 = r1.getGiftId()
            com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol r0 = r2.findLiteGiftById(r0)
            goto L2a
        L53:
            boolean r0 = r1 instanceof com.bytedance.android.live.base.model.message.IGiftGroupMessage
            if (r0 == 0) goto L2c
            com.bytedance.android.live.base.model.message.IGiftGroupMessage r1 = (com.bytedance.android.live.base.model.message.IGiftGroupMessage) r1
            com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol r0 = r1.getRealGift()
            goto L2a
        L5e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1458180nwL.getItemViewType(int):int");
    }

    public C1458180nwL(Context context, List<C1457520nvH> messageList) {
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
        AbstractC1587520rIx<?> abstractC1587520rIx;
        Spannable spannable;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C1458200nwN) {
            C1458200nwN c1458200nwN = (C1458200nwN) holder;
            C1457520nvH message = this.a.get(i);
            c1458200nwN.getClass();
            Intrinsics.checkNotNullParameter(message, "message");
            if (message.LIZ != null) {
                ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(C1621630sBy.LJ(R.color.__res_0x7f061f67));
                SpannableString spannableString = new SpannableString(message.LIZ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, foregroundColorSpan, 0, message.LIZ.length(), 33);
                spannable = spannableString;
            } else {
                Spannable spannable2 = message.LIZIZ;
                spannable = spannable2;
                if (spannable2 == null) {
                    AbstractC1587520rIx<?> abstractC1587520rIx2 = message.LIZJ;
                    if (abstractC1587520rIx2 != null) {
                        Spannable spannableLJIILJJIL = abstractC1587520rIx2.LJIILJJIL();
                        spannable = spannableLJIILJJIL;
                        if (spannableLJIILJJIL != null) {
                        }
                        c1458200nwN.a.setTypeface(Typeface.DEFAULT_BOLD);
                        FloatWindowSetting.LJIIIIZZ(c1458200nwN.a);
                    }
                    c1458200nwN.a.setVisibility(8);
                    c1458200nwN.a.setTypeface(Typeface.DEFAULT_BOLD);
                    FloatWindowSetting.LJIIIIZZ(c1458200nwN.a);
                }
            }
            c1458200nwN.a.setVisibility(0);
            c1458200nwN.a.setEllipsize(TextUtils.TruncateAt.END);
            c1458200nwN.a.setText(spannable);
            c1458200nwN.a.setTypeface(Typeface.DEFAULT_BOLD);
            FloatWindowSetting.LJIIIIZZ(c1458200nwN.a);
        }
        if ((holder instanceof C1458210nwO) && (abstractC1587520rIx = this.a.get(i).LIZJ) != null) {
            ((C1458210nwO) holder).h2(abstractC1587520rIx);
        }
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (i == 0) {
            marginLayoutParams.topMargin = C1621630sBy.LIZJ(2.0f);
            marginLayoutParams.bottomMargin = C1621630sBy.LIZJ(0.0f);
        } else if (i == this.a.size() - 1) {
            marginLayoutParams.topMargin = C1621630sBy.LIZJ(0.0f);
            marginLayoutParams.bottomMargin = C1621630sBy.LIZJ(6.0f);
        } else {
            marginLayoutParams.topMargin = C1621630sBy.LIZJ(0.0f);
            marginLayoutParams.bottomMargin = C1621630sBy.LIZJ(0.0f);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(holder.itemView, marginLayoutParams);
    }
}
