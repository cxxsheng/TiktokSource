package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.Spannable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.IRoomMessage;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ui.NoMoreSpaceTextView;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.android.livesdk.interactivity.api.IPublicScreenService;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.android.livesdk.message.model.RoomMessageExtra;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0rLQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1589050rLQ extends RecyclerView.Adapter<C1589140rLZ> {
    public final List<AbstractC1587520rIx<?>> a;
    public final LayoutInflater b;
    public final InterfaceC1588860rL7<AbstractC1587520rIx<?>> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.b, R.layout.__res_0x7f0d3caa, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1589140rLZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        IRoomMessage iRoomMessage;
        InterfaceC2424709Vi roomMessageExtra;
        C2553109sk c2553109sk;
        Long lLJ;
        long jLongValue;
        ILiteGiftProtocol iLiteGiftProtocolFindLiteGiftById;
        C1589140rLZ holder = (C1589140rLZ) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        AbstractC1587520rIx<?> message = this.a.get(i);
        InterfaceC1588860rL7<AbstractC1587520rIx<?>> interfaceC1588860rL7 = this.c;
        holder.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        IPublicScreenService iPublicScreenService = (IPublicScreenService) ServiceManager.getService(IPublicScreenService.class);
        if (interfaceC1588860rL7 != null && iPublicScreenService != null) {
            IBaseLiveMessage iBaseLiveMessage = message.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(iBaseLiveMessage, "getMessage(...)");
            iPublicScreenService.renderLiveMessageWithPublicScreenProcessor(iBaseLiveMessage, holder.a, interfaceC1588860rL7);
            return;
        }
        final Spannable spannableLJIILJJIL = message.LJIILJJIL();
        if (spannableLJIILJJIL != null && StringsKt__StringsKt.trim(spannableLJIILJJIL).length() > 0) {
            holder.a.setVisibility(0);
            holder.a.setEllipsize(TextUtils.TruncateAt.END);
            final NoMoreSpaceTextView textView = holder.a;
            T t2 = message.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(t2, "getMessage(...)");
            Intrinsics.checkNotNullParameter(textView, "textView");
            textView.setText(spannableLJIILJJIL);
            if (t2 instanceof IGiftMessage) {
                jLongValue = ((IGiftMessage) t2).getGiftId();
            } else if (t2 instanceof C1577600r2x) {
                jLongValue = ((C1577600r2x) t2).b;
            } else if (!C1577560r2t.LIZ(t2) || !(t2 instanceof IRoomMessage) || (iRoomMessage = (IRoomMessage) t2) == null || (roomMessageExtra = iRoomMessage.getRoomMessageExtra()) == null || (c2553109sk = ((RoomMessageExtra) roomMessageExtra).b) == null || (lLJ = c2553109sk.LJ()) == null) {
                return;
            } else {
                jLongValue = lLJ.longValue();
            }
            if (jLongValue <= 0 || (iLiteGiftProtocolFindLiteGiftById = ((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).findLiteGiftById(jLongValue)) == null) {
                return;
            }
            ((InterfaceC1604770rkm) ServiceManager.LJIIJ(InterfaceC1604770rkm.class)).LJJLIIIJL(iLiteGiftProtocolFindLiteGiftById.getImage(), new InterfaceC915670ZpK() { // from class: X.0XW0
                @Override // X.InterfaceC915670ZpK
                public final void LIZ(Bitmap bitmap) {
                    Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                    C854150XVy.LIZ(spannableLJIILJJIL, bitmap.copy(Bitmap.Config.ARGB_8888, true));
                    textView.setText(spannableLJIILJJIL);
                }
            });
            return;
        }
        holder.a.setVisibility(8);
    }

    public C1589050rLQ(Context context, List<AbstractC1587520rIx<?>> messages, boolean z) {
        InterfaceC1588860rL7<AbstractC1587520rIx<?>> interfaceC1588860rL7CreatePublicScreenProcessor;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(messages, "messages");
        this.a = messages;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        this.b = layoutInflaterFrom;
        if (z) {
            IPublicScreenService iPublicScreenService = (IPublicScreenService) ServiceManager.getService(IPublicScreenService.class);
            if (iPublicScreenService != null) {
                interfaceC1588860rL7CreatePublicScreenProcessor = iPublicScreenService.createPublicScreenProcessor();
            } else {
                interfaceC1588860rL7CreatePublicScreenProcessor = null;
            }
            this.c = interfaceC1588860rL7CreatePublicScreenProcessor;
        }
    }
}
