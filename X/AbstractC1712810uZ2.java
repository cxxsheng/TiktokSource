package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMSendMessageResponseMobRefactor;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SayHelloContent;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMEmojiMobOpt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uZ2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1712810uZ2 {
    public final View LIZ;
    public final Context LIZIZ;
    public Message LIZJ;
    public SayHelloContent LIZLLL;
    public View LJ;
    public DmtTextView LJFF;
    public View LJI;
    public Function1<? super Message, Unit> LJII;
    public SessionInfo LJIIIIZZ;

    public abstract void LIZJ(boolean z);

    public abstract List<Emoji> LJ();

    public abstract String LJFF();

    public abstract String LJIIIIZZ();

    public final Message LJI() {
        Message message = this.LIZJ;
        if (message != null) {
            return message;
        }
        Intrinsics.throwUninitializedPropertyAccessException("message");
        return null;
    }

    public final String LJII() {
        String strValueOf = String.valueOf(C1754620veT.LJ(LJI().getConversationId()));
        Intrinsics.checkNotNullExpressionValue(strValueOf, "valueOf(...)");
        return strValueOf;
    }

    public final void LIZIZ() {
        new C1854550yFe();
        C1854550yFe.LLILII(LJII(), LJI().getConversationId(), LJ(), true, new HashMap());
        C1736770vBg.LIZIZ(LJI());
        EventBusWrapper.post(new C503600JiF(LJI()));
        Function1<? super Message, Unit> function1 = this.LJII;
        if (function1 != null) {
            function1.invoke(LJI());
        }
    }

    public void LJIIIZ() {
        this.LJFF = (DmtTextView) LIZLLL(R.id.wt8);
        LIZLLL(R.id.wt5);
        this.LJ = LIZLLL(R.id.cjk);
        View viewLIZLLL = LIZLLL(R.id.evc);
        this.LJI = viewLIZLLL;
        View view = null;
        if (viewLIZLLL == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dividerTop");
            viewLIZLLL = null;
        }
        viewLIZLLL.setVisibility(0);
        View view2 = this.LJ;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeIv");
        } else {
            view = view2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 2447));
    }

    public final <T extends View> T LIZLLL(int i) {
        T t2 = (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, i);
        Intrinsics.checkNotNullExpressionValue(t2, "findViewById(...)");
        return t2;
    }

    public AbstractC1712810uZ2(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = itemView;
        Context context = itemView.getContext();
        Intrinsics.checkNotNull(context);
        this.LIZIZ = context;
        LJIIIZ();
    }

    public final void LJIIJ(int i) {
        if (i >= LJ().size()) {
            return;
        }
        final Emoji emoji = LJ().get(i);
        new C2348771Gq8(this.LIZIZ, new InterfaceC2348781Gq9() { // from class: X.0uZ1
            @Override // X.InterfaceC2348781Gq9
            public final void sendMsg() {
                String str;
                String jokerId;
                String str2;
                C1736770vBg.LIZIZ(this.LIZ.LJI());
                EventBusWrapper.post(new C503600JiF(this.LIZ.LJI()));
                C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
                c1743650vMmLIZIZ.LIZJ(this.LIZ.LJII());
                c1743650vMmLIZIZ.LJIIJ(EmojiContent.obtain(emoji));
                C1724660us9 c1724660us9 = new C1724660us9();
                AbstractC1712810uZ2 abstractC1712810uZ2 = this.LIZ;
                Emoji emoji2 = emoji;
                c1724660us9.LIZIZ = "friend_greeting";
                if (ABIMEmojiMobOpt.LIZ()) {
                    SessionInfo sessionInfo = abstractC1712810uZ2.LJIIIIZZ;
                    if (sessionInfo != null && sessionInfo.getFromHalfScreen()) {
                        str2 = "chat_half";
                    } else {
                        str2 = "chat";
                    }
                    c1724660us9.LIZ = str2;
                }
                Map<String, String> map = c1724660us9.LJIIJJI;
                if (ABIMSendMessageResponseMobRefactor.LIZ()) {
                    str = "greet";
                } else {
                    str = "click_greet_emoji";
                }
                map.put("emoji_from", str);
                Map<String, String> map2 = c1724660us9.LJIIJJI;
                Lazy lazy = EmojiBusinessMobHelper.LIZ;
                map2.put("emoji_type", EmojiBusinessMobHelper.LJJIII(Integer.valueOf(emoji2.getStickerType())));
                c1743650vMmLIZIZ.LJI(c1724660us9);
                c1743650vMmLIZIZ.LJII();
                String jokerId2 = emoji.getJokerId();
                if (jokerId2 != null && jokerId2.length() != 0) {
                    jokerId = emoji.getJokerId();
                } else {
                    jokerId = "";
                }
                new C1854550yFe();
                C1854550yFe.LLILLIZIL(this.LIZ.LJI().getConversationId(), this.LIZ.LJFF(), this.LIZ.LJIIIIZZ(), String.valueOf(emoji.getId()), jokerId);
            }
        }).sendMsg();
    }

    public void LIZ(Message msg, Message message, SayHelloContent content, int i) {
        String string;
        String str;
        Integer numValueOf;
        IMUser singleChatFromUser;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZJ = msg;
        this.LIZLLL = content;
        DmtTextView dmtTextView = null;
        if (msg.getLocalExt().get("is_logger") == null) {
            msg.addLocalExt("is_logger", "true");
            HashMap map = new HashMap();
            if (C20456814uR.LIZIZ(msg)) {
                str = "group";
            } else {
                str = "private";
            }
            map.put("chat_type", str);
            map.put("emoji_situation", "friend_greeting");
            SessionInfo sessionInfo = this.LJIIIIZZ;
            if (sessionInfo != null && (singleChatFromUser = sessionInfo.getSingleChatFromUser()) != null) {
                numValueOf = Integer.valueOf(singleChatFromUser.getFollowStatus());
            } else {
                numValueOf = null;
            }
            map.put("relation_tag", String.valueOf(numValueOf));
            new C1854550yFe();
            C1854550yFe.LLILII(LJII(), LJI().getConversationId(), LJ(), false, map);
            UpdateMessageParam.LJIIIIZZ.getClass();
            C1736770vBg.LJJIFFI(msg, UpdateMessageParam.LJIIJJI);
        }
        DmtTextView dmtTextView2 = this.LJFF;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sayHelloTv");
        } else {
            dmtTextView = dmtTextView2;
        }
        String helloText = content.getHelloText();
        if (helloText != null && helloText.length() != 0) {
            string = content.getHelloText();
        } else {
            string = this.LIZIZ.getString(R.string.__res_0x7f1148d0, content.getNickname());
        }
        dmtTextView.setText(string);
    }
}
