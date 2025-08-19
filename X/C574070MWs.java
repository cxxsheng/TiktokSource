package X;

import Y.ACListenerS26S0200000_13;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.utils.UnitExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.core.CircleOptions;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.hlg.CollectCardStatus;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CollectCardContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0MWs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C574070MWs extends BasicViewHolder<C0MUN> {
    public DuxTextView M4;
    public DuxTextView N4;
    public RemoteImageView O4;
    public View P4;
    public int Q4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean G3() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String p4() {
        CollectCardContent collectCardContent;
        Message message;
        String localExtValue;
        T t2 = this.v2;
        if (t2 == 0 || (message = t2.LIZ) == null || (localExtValue = message.getLocalExtValue("replace_schema")) == null) {
            T t3 = this.v2;
            if (t3 != 0 && (collectCardContent = (CollectCardContent) t3.LIZIZ) != null) {
                return collectCardContent.getSchema();
            }
            return null;
        }
        return localExtValue;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        View itemView = this.y;
        if (itemView == null) {
            itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        }
        this.M4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.title);
        this.N4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uvg);
        this.O4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ao2);
        this.P4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mask_view);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C574070MWs(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public final void onMessageUpdateEvent(C574100MWv event) {
        String string;
        Message message;
        Message message2;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        T t2 = this.v2;
        CollectCardContent collectCardContent = null;
        if (t2 != 0 && (message2 = t2.LIZ) != null) {
            string = Long.valueOf(message2.getMsgId()).toString();
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(str, string) && event.LIZIZ == 14200) {
            T t3 = this.v2;
            if (t3 != 0) {
                message = t3.LIZ;
            } else {
                message = null;
            }
            if (event.LIZJ > this.Q4) {
                if (message != null) {
                    Map<String, String> localExt = message.getLocalExt();
                    if (localExt != null) {
                        localExt.put("status", String.valueOf(event.LIZJ));
                    }
                    Map<String, String> localExt2 = message.getLocalExt();
                    if (localExt2 != null) {
                        localExt2.put("replace_schema", event.LIZLLL);
                    }
                }
                IMInternalProxy.get().getMessageService().LJIIJ(message);
                T t4 = this.v2;
                if (t4 != 0) {
                    collectCardContent = (CollectCardContent) t4.LIZIZ;
                }
                o4(message, collectCardContent);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MWx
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
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJJ() {
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, message, baseContent, z);
                Intrinsics.checkNotNull(context);
            }
        };
    }

    public final void o4(Message message, CollectCardContent collectCardContent) {
        int iLIZ;
        String subtitle;
        String localExtValue;
        if (collectCardContent != null) {
            if (message != null && (localExtValue = message.getLocalExtValue("status")) != null) {
                iLIZ = C0G0H.LIZ(localExtValue);
            } else {
                iLIZ = 0;
            }
            this.Q4 = iLIZ;
            if (iLIZ == CollectCardStatus.VALID.getValue()) {
                View view = this.P4;
                if (view != null) {
                    view.setVisibility(8);
                }
                subtitle = collectCardContent.getSubtitle();
            } else if (iLIZ == CollectCardStatus.DONE.getValue()) {
                View view2 = this.P4;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                if (message != null && message.isSelf()) {
                    subtitle = "已被领完";
                } else {
                    subtitle = "已领取";
                }
            } else if (iLIZ == CollectCardStatus.MISSED.getValue()) {
                View view3 = this.P4;
                if (view3 != null) {
                    view3.setVisibility(0);
                }
                subtitle = "已被领完";
            } else if (iLIZ == CollectCardStatus.INVALID.getValue()) {
                View view4 = this.P4;
                if (view4 != null) {
                    view4.setVisibility(0);
                }
                subtitle = "活动已过期";
            } else {
                subtitle = "";
            }
            DuxTextView duxTextView = this.M4;
            if (duxTextView != null) {
                duxTextView.setText(collectCardContent.getTitle());
            }
            DuxTextView duxTextView2 = this.N4;
            if (duxTextView2 != null) {
                duxTextView2.setText(subtitle);
            }
            C555440Ljf c555440Ljf = new C555440Ljf(this.O4);
            c555440Ljf.LIZ("cause_DeliverCardViewHolder");
            c555440Ljf.LIZ.setConfig(Bitmap.Config.ARGB_8888);
            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
            builderNewBuilder.cornersRadius(UnitExtKt.getDp2px(12.0f));
            c555440Ljf.LIZ.LJJ = builderNewBuilder.build();
            String backgroundUrl = collectCardContent.getBackgroundUrl();
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LIZLLL = backgroundUrl;
            ImFrescoHelper.loadFresco(frescoLoadParams);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx splitDataEx, int i, List payloads) {
        Message message;
        CollectCardContent collectCardContent;
        String conversationId;
        String str;
        String str2;
        Message message2;
        Message message3;
        Message message4;
        C0MUN item = (C0MUN) splitDataEx;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        T t2 = this.v2;
        String conversationId2 = null;
        if (t2 != 0) {
            message = t2.LIZ;
            collectCardContent = (CollectCardContent) t2.LIZIZ;
        } else {
            message = null;
            collectCardContent = null;
        }
        o4(message, collectCardContent);
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(new ACListenerS26S0200000_13(this, item, 101));
        }
        C1724700usD.LJIILIIL(Z2());
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        T t3 = this.v2;
        if (t3 != 0 && (message4 = t3.LIZ) != null) {
            conversationId = message4.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("params_for_activity", "ug_activity");
        if (conversationLJII != null && conversationLJII.isSingleChat()) {
            str = "private";
        } else {
            str = "group";
        }
        c1849320y7D.LJJIFFI("chat_type", str);
        c1849320y7D.LJJIFFI("card_type", "sf_donate_luckycard");
        T t4 = this.v2;
        if (t4 != 0 && (message3 = t4.LIZ) != null) {
            conversationId2 = message3.getConversationId();
        }
        c1849320y7D.LJJIFFI("conversation_id", conversationId2);
        c1849320y7D.LJIL(this.Q4, "card_status");
        c1849320y7D.LJJIFFI("schema", p4());
        T t5 = this.v2;
        if (t5 != 0 && (message2 = t5.LIZ) != null && message2.isSelf()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        c1849320y7D.LJJIFFI("is_self", str2);
        C1866710yZG.LJFF("chat_luckycard_show", c1849320y7D.builder());
    }
}
