package X;

import O.O;
import Y.ACListenerS50S0100000_13;
import Y.ACallableS0S2100000_1;
import Y.AContinuationS26S2100000_1;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommandShareContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0MIF, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MIF extends BasicViewHolder<C0MK4> {
    public TextView M4;
    public RemoteImageView N4;
    public TextView O4;
    public String P4;
    public InterfaceC559030LpS Q4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final int S2() {
        return 4;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean v3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        this.N4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tc8);
        this.M4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vz6);
        this.O4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.fw7);
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 289));
        }
        this.V1.LJIIL(this.x);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MIF(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.P4 = "";
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZIZ(MessageCellStyleHelper.LIZ(this.u2).LJIIJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.InterfaceC579400MhD
    public final InterfaceC1709710uU2 provideHandler(Message message, BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        return super.provideHandler(message, baseContent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        UrlModel coverUrl;
        DmtTextView dmtTextView;
        String str;
        String strLIZ;
        String strLIZ2;
        List<C1746200vQt> listLJIIJJI;
        C1746200vQt c1746200vQt;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        CommandShareContent commandShareContent = (CommandShareContent) item.LIZIZ;
        C577040MdP c577040MdP = (C577040MdP) this.v2;
        String authorName = null;
        if (c577040MdP != null && (listLJIIJJI = c577040MdP.LJIIJJI()) != null && (c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI)) != null) {
            ImFrescoHelper.LJIIIZ(c1746200vQt, this.N4, null, null, null, false);
        } else {
            C555440Ljf c555440Ljf = new C555440Ljf(this.N4);
            if (commandShareContent != null) {
                coverUrl = commandShareContent.getCoverUrl();
            } else {
                coverUrl = null;
            }
            c555440Ljf.LIZ.setUrlModel(coverUrl);
            c555440Ljf.LIZ("cause_CommandShareViewHolder");
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        }
        TextView textView = this.O4;
        if (textView != null) {
            if (commandShareContent != null) {
                authorName = commandShareContent.getAuthorName();
            }
            textView.setText(O.C("@", authorName));
        }
        Message msg = item.LIZ;
        Intrinsics.checkNotNullParameter(msg, "msg");
        final IMUser iMUserLJIJJLI = ConversationExtKt.LJIJJLI(C1723450uqC.LIZ().LJII(msg.getConversationId()), "CommandShareViewHolder-bindFromUser");
        if (iMUserLJIJJLI != null) {
            String uid = iMUserLJIJJLI.getUid();
            if (uid == null) {
                uid = "";
            }
            this.P4 = uid;
        }
        final TextView textView2 = this.M4;
        if (textView2 != null) {
            TimonTransmit.android_view_View_post(textView2, new Runnable() { // from class: X.0LnN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String displayName;
                    int i2;
                    IMUser iMUser = iMUserLJIJJLI;
                    if (iMUser == null) {
                        displayName = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113d30);
                        Intrinsics.checkNotNull(displayName);
                    } else {
                        displayName = iMUser.getDisplayName();
                        if (displayName == null) {
                            displayName = "";
                        }
                    }
                    C0MIF c0mif = this;
                    TextView textView3 = textView2;
                    Context contextLIZJ = C1740710vI2.LIZJ();
                    if (this.g2) {
                        i2 = R.string.__res_0x7f113d5b;
                    } else {
                        i2 = R.string.__res_0x7f113d59;
                    }
                    String string = contextLIZJ.getString(i2);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    c0mif.getClass();
                    ImTask.callInBackground("CommandShareViewHolder_hideMiddleString", new ACallableS0S2100000_1(textView3, displayName, string, 1)).continueWith(new AContinuationS26S2100000_1(textView3, displayName, string, 1), Task.UI_THREAD_EXECUTOR);
                }
            });
        }
        if (commandShareContent != null) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("group_id", commandShareContent.getItemId());
            if (commandShareContent.isSendMsg()) {
                str = "receive";
            } else {
                str = "send";
            }
            c1849320y7D.LJJIFFI("user_type", str);
            if (commandShareContent.isSendMsg()) {
                strLIZ = this.P4;
            } else {
                strLIZ = C0FQE.LIZ();
                strLIZ.toString();
            }
            c1849320y7D.LJJIFFI("from_user_id", strLIZ);
            if (commandShareContent.isSendMsg()) {
                strLIZ2 = C0FQE.LIZ();
                strLIZ2.toString();
            } else {
                strLIZ2 = this.P4;
            }
            c1849320y7D.LJJIFFI("to_user_id", strLIZ2);
            this.Q4 = c1849320y7D;
            C1866710yZG.LJFF("token_video_card_show", c1849320y7D.builder());
        }
        if (item.LIZ.getMsgStatus() == 3 && (dmtTextView = this.s) != null && dmtTextView.getVisibility() == 8) {
            DmtTextView dmtTextView2 = this.s;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(R.string.__res_0x7f113d31);
            }
            DmtTextView dmtTextView3 = this.s;
            if (dmtTextView3 != null) {
                dmtTextView3.setVisibility(0);
            }
        }
    }
}
