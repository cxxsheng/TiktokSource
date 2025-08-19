package X;

import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUtils;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TransferContent;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ttm.player.MediaPlayer;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0MRb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C572600MRb extends BasicViewHolder<C572630MRe> {
    public View M4;
    public RemoteImageView N4;
    public DmtTextView O4;
    public DmtTextView P4;
    public View Q4;
    public DuxTextView R4;
    public DmtTextView S4;
    public final InterfaceC1702290uI4 T4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean H3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean v3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        View view = this.y;
        if (view != null) {
            Intrinsics.checkNotNull(view);
            o4(view);
        } else {
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            o4(itemView);
        }
        this.V1.LJIIL(this.x);
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 101));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C572600MRb(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.T4 = (InterfaceC1702290uI4) InjectionViewModelKt.LIZJ(this, "message_handle_compatible");
    }

    @Subscribe
    public final void onTransferMsgUpdate(C504670Jjy event) {
        TransferContent transferContent;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.LIZ, Z2().getUuid())) {
            BaseContent baseContent = this.C1;
            if ((baseContent instanceof TransferContent) && (transferContent = (TransferContent) baseContent) != null) {
                q4(Z2(), transferContent);
            }
        }
    }

    public final void o4(View view) {
        this.M4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fam);
        this.N4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon_iv);
        this.O4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.alk);
        this.P4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kod);
        this.Q4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3r3_res_0x7f0ac135);
        this.R4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gci);
        this.S4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0qr_res_0x7f0aae07);
    }

    public final void p4(Integer num) {
        if (num != null && num.intValue() == 0) {
            for (TextView textView : CollectionsKt__CollectionsKt.listOf((Object[]) new AppCompatTextView[]{this.O4, this.S4, this.R4, this.P4})) {
                if (textView != null) {
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.ConstTextInverse));
                }
            }
            RemoteImageView remoteImageView = this.N4;
            if (remoteImageView != null) {
                remoteImageView.setColorFilter(Color.argb(255, 255, 231, 205), PorterDuff.Mode.SRC_ATOP);
                return;
            }
            return;
        }
        for (TextView textView2 : CollectionsKt__CollectionsKt.listOf((Object[]) new AppCompatTextView[]{this.O4, this.S4, this.R4, this.P4})) {
            if (textView2 != null) {
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView2.getContext(), R.color.__res_0x7f060ea0));
            }
        }
        if (C1865790yXm.LJIILJJIL()) {
            RemoteImageView remoteImageView2 = this.N4;
            if (remoteImageView2 != null) {
                remoteImageView2.setColorFilter(Color.argb(255, 162, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO, 132), PorterDuff.Mode.SRC_ATOP);
                return;
            }
            return;
        }
        RemoteImageView remoteImageView3 = this.N4;
        if (remoteImageView3 == null) {
            return;
        }
        remoteImageView3.setColorFilter(Color.argb(153, 255, 231, 205), PorterDuff.Mode.SRC_ATOP);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MRf
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, message, baseContent, z);
                Intrinsics.checkNotNull(context);
            }
        };
    }

    public final void q4(Message message, TransferContent transferContent) {
        Map<String, String> localExt = message.getLocalExt();
        Map<String, String> ext = message.getExt();
        int transferType = transferContent.getTransferType();
        String str = ext.get("a:trans_status");
        String str2 = localExt.get("a:trans_status");
        if (str == null || TextUtils.equals(str, "0")) {
            str = str2;
        }
        DmtTextView dmtTextView = this.O4;
        if (dmtTextView != null) {
            RedPacketUtils redPacketUtils = RedPacketUtils.LIZ;
            Long lValueOf = Long.valueOf(transferContent.getAmount());
            redPacketUtils.getClass();
            dmtTextView.setText(RedPacketUtils.LIZJ(lValueOf));
        }
        if (transferType == 1) {
            RemoteImageView remoteImageView = this.N4;
            if (remoteImageView != null) {
                remoteImageView.setActualImageResource(R.drawable.im_ic_transfer_received);
            }
            DmtTextView dmtTextView2 = this.P4;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(this.itemView.getContext().getString(R.string.__res_0x7f114c30));
            }
            p4(null);
            View view = this.M4;
            if (view != null) {
                view.setBackgroundResource(R.drawable.im_bg_transfer_msg_mask);
            }
            View view2 = this.Q4;
            if (view2 != null) {
                view2.setVisibility(0);
                return;
            }
            return;
        }
        if (TextUtils.equals(str, ProfileManager.VERSION)) {
            RemoteImageView remoteImageView2 = this.N4;
            if (remoteImageView2 != null) {
                remoteImageView2.setActualImageResource(R.drawable.im_ic_transfer_received);
            }
            DmtTextView dmtTextView3 = this.P4;
            if (dmtTextView3 != null) {
                dmtTextView3.setText(this.itemView.getContext().getString(R.string.__res_0x7f114c2d));
            }
            p4(null);
            View view3 = this.M4;
            if (view3 != null) {
                view3.setBackgroundResource(R.drawable.im_bg_transfer_msg_mask);
            }
            View view4 = this.Q4;
            if (view4 == null) {
                return;
            }
            view4.setVisibility(0);
            return;
        }
        if (transferType == 2) {
            RemoteImageView remoteImageView3 = this.N4;
            if (remoteImageView3 != null) {
                remoteImageView3.setActualImageResource(R.drawable.im_ic_transfer_return);
            }
            DmtTextView dmtTextView4 = this.P4;
            if (dmtTextView4 != null) {
                dmtTextView4.setText(this.itemView.getContext().getString(R.string.__res_0x7f114c31));
            }
            p4(null);
            View view5 = this.M4;
            if (view5 != null) {
                view5.setBackgroundResource(R.drawable.im_bg_transfer_msg_mask);
            }
            View view6 = this.Q4;
            if (view6 == null) {
                return;
            }
            view6.setVisibility(0);
            return;
        }
        if (TextUtils.equals(str, "2")) {
            RemoteImageView remoteImageView4 = this.N4;
            if (remoteImageView4 != null) {
                remoteImageView4.setActualImageResource(R.drawable.im_ic_transfer_return);
            }
            DmtTextView dmtTextView5 = this.P4;
            if (dmtTextView5 != null) {
                dmtTextView5.setText(this.itemView.getContext().getString(R.string.__res_0x7f114c2e));
            }
            p4(null);
            View view7 = this.M4;
            if (view7 != null) {
                view7.setBackgroundResource(R.drawable.im_bg_transfer_msg_mask);
            }
            View view8 = this.Q4;
            if (view8 == null) {
                return;
            }
            view8.setVisibility(0);
            return;
        }
        if (!TextUtils.equals(str, "3") && !TextUtils.equals(str2, "3")) {
            if (transferType != 0) {
                return;
            }
            RemoteImageView remoteImageView5 = this.N4;
            if (remoteImageView5 != null) {
                remoteImageView5.setActualImageResource(R.drawable.im_ic_transfer_wait_receive);
            }
            DmtTextView dmtTextView6 = this.P4;
            if (dmtTextView6 != null) {
                dmtTextView6.setText(transferContent.getHint());
            }
            p4(0);
            View view9 = this.M4;
            if (view9 != null) {
                view9.setBackgroundResource(R.drawable.im_bg_transfer_msg);
            }
            View view10 = this.Q4;
            if (view10 == null) {
                return;
            }
            view10.setVisibility(8);
            return;
        }
        RemoteImageView remoteImageView6 = this.N4;
        if (remoteImageView6 != null) {
            remoteImageView6.setActualImageResource(R.drawable.im_ic_transfer_over_due_new);
        }
        DmtTextView dmtTextView7 = this.P4;
        if (dmtTextView7 != null) {
            dmtTextView7.setText(this.itemView.getContext().getString(R.string.__res_0x7f114c2f));
        }
        p4(null);
        View view11 = this.M4;
        if (view11 != null) {
            view11.setBackgroundResource(R.drawable.im_bg_transfer_msg_mask);
        }
        View view12 = this.Q4;
        if (view12 == null) {
            return;
        }
        view12.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        TransferContent transferContent = (TransferContent) item.LIZIZ;
        if (transferContent != null) {
            q4(item.LIZ, transferContent);
        }
    }
}
