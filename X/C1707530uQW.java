package X;

import Y.ACListenerS33S0300000_34;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatClickMsgLoggerLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.widget.RichTextSpanInterceptNoTextView;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* renamed from: X.0uQW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1707530uQW extends C1707640uQh {
    public TextView j5;
    public AvatarImageView k5;
    public IMMsgTextView l5;
    public C1707560uQZ m5;
    public final FormatPlayServiceLogic n5;
    public final FormatClickMsgLoggerLogic o5;
    public boolean p5;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.AITextStreamViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final C571770MNw O3() {
        return new C571770MNw(R.id.e3j, false, false, 6);
    }

    @Override // X.C1707640uQh, com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.AITextStreamViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        this.j5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ob2);
        this.k5 = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.a7__res_0x7f0a0bf4);
        this.l5 = (IMMsgTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.content_layout);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1707530uQW(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        RipsScene ripsScene = RipsScene.ChatRoom;
        this.n5 = (FormatPlayServiceLogic) RipsDslKt.getRipsService(context, FormatPlayServiceLogic.class, ripsScene);
        Context context2 = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.o5 = (FormatClickMsgLoggerLogic) RipsDslKt.getRipsService(context2, FormatClickMsgLoggerLogic.class, ripsScene);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.AITextStreamViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder
    public final void q4(C573750MVm item) {
        RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView;
        Intrinsics.checkNotNullParameter(item, "item");
        super.q4(item);
        IMMsgTextView iMMsgTextView = this.l5;
        if (iMMsgTextView != null && (richTextSpanInterceptNoTextView = iMMsgTextView.getRichTextSpanInterceptNoTextView()) != null) {
            richTextSpanInterceptNoTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.TextSecondary));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v24, types: [T, java.lang.Object, java.lang.String] */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder
    /* renamed from: o4 */
    public final void r2(C573750MVm item, int i, List<Object> payloads) {
        String aiExt;
        String str;
        String value;
        String value2;
        String conversationId;
        Long value3;
        Long value4;
        String strLJIIIZ;
        C1711350uWg c1711350uWg;
        InterfaceC1702306eo<Long> interfaceC1702306eoJl1;
        C1711350uWg c1711350uWg2;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtIl1;
        C1711350uWg c1711350uWg3;
        InterfaceC1702306eo<String> interfaceC1702306eoAl1;
        String value5;
        C1711350uWg c1711350uWg4;
        InterfaceC1702306eo<String> interfaceC1702306eoGl1;
        C1711350uWg c1711350uWg5;
        InterfaceC1702306eo<String> interfaceC1702306eoFl1;
        C964690b6O c964690b6OLIZ;
        List<String> listLIZ;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        BaseContent baseContent = (BaseContent) item.LIZIZ;
        String str2 = "";
        if (baseContent == null || (aiExt = baseContent.getAiExt()) == null) {
            aiExt = "";
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        try {
            this.m5 = (C1707560uQZ) GsonUtil.fromJson(JSONObjectProtectorUtils.getString(new JSONObject(aiExt), "ai_creator_uid_info"), C1707560uQZ.class);
            ?? string = JSONObjectProtectorUtils.getString(new JSONObject(aiExt), "user_query_text");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            objectRef.element = string;
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.for.vie.for56", "bicom", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        C1707560uQZ c1707560uQZ = this.m5;
        if (c1707560uQZ == null) {
            return;
        }
        TextView textView = this.j5;
        if (textView != null) {
            String strLIZLLL = c1707560uQZ.LIZLLL();
            if (strLIZLLL == null) {
                strLIZLLL = "";
            }
            textView.setText(strLIZLLL);
        }
        AvatarImageView avatarImageView = this.k5;
        C1707560uQZ c1707560uQZ2 = this.m5;
        if (c1707560uQZ2 == null || (c964690b6OLIZ = c1707560uQZ2.LIZ()) == null || (listLIZ = c964690b6OLIZ.LIZ()) == null || (str = listLIZ.get(0)) == null) {
            str = "";
        }
        ImFrescoHelper.LIZIZ(avatarImageView, str, "FormatAvatarUI");
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(new ACListenerS33S0300000_34(this, objectRef, item, 9));
        }
        if (!this.p5) {
            FormatPlayServiceLogic formatPlayServiceLogic = this.n5;
            Message messageZ2 = Z2();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (formatPlayServiceLogic == null || (c1711350uWg5 = formatPlayServiceLogic.e) == null || (interfaceC1702306eoFl1 = c1711350uWg5.fl1()) == null || (value = interfaceC1702306eoFl1.getValue()) == null) {
                value = "";
            }
            linkedHashMap.put("enter_from", value);
            if (formatPlayServiceLogic == null || (c1711350uWg4 = formatPlayServiceLogic.e) == null || (interfaceC1702306eoGl1 = c1711350uWg4.gl1()) == null || (value2 = interfaceC1702306eoGl1.getValue()) == null) {
                value2 = "";
            }
            linkedHashMap.put("enter_method", value2);
            if (messageZ2 == null || (conversationId = messageZ2.getConversationId()) == null) {
                conversationId = "";
            }
            linkedHashMap.put("conversation_id", conversationId);
            if (formatPlayServiceLogic != null && (c1711350uWg3 = formatPlayServiceLogic.e) != null && (interfaceC1702306eoAl1 = c1711350uWg3.al1()) != null && (value5 = interfaceC1702306eoAl1.getValue()) != null) {
                str2 = value5;
            }
            linkedHashMap.put("format_digital_human_id", str2);
            Long lValueOf = null;
            if (formatPlayServiceLogic != null && (c1711350uWg2 = formatPlayServiceLogic.e) != null && (interfaceC1162204ZtIl1 = c1711350uWg2.il1()) != null) {
                value3 = interfaceC1162204ZtIl1.getValue();
            } else {
                value3 = null;
            }
            linkedHashMap.put("format_id", String.valueOf(value3));
            if (formatPlayServiceLogic != null && (c1711350uWg = formatPlayServiceLogic.e) != null && (interfaceC1702306eoJl1 = c1711350uWg.jl1()) != null) {
                value4 = interfaceC1702306eoJl1.getValue();
            } else {
                value4 = null;
            }
            linkedHashMap.put("format_owner_id", String.valueOf(value4));
            if (messageZ2 != null) {
                strLJIIIZ = C1709400uTX.LJIIIZ(messageZ2);
            } else {
                strLJIIIZ = null;
            }
            linkedHashMap.put("format_card_req_id", String.valueOf(strLJIIIZ));
            if (messageZ2 != null) {
                lValueOf = Long.valueOf(messageZ2.getMsgId());
            }
            linkedHashMap.put("format_card_message_id", String.valueOf(lValueOf));
            C1866710yZG.LJFF("format_entrance_show", linkedHashMap);
            this.p5 = true;
        }
    }
}
