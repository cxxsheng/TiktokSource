package X;

import Y.ACListenerS43S0100000_6;
import android.animation.ObjectAnimator;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.InputEditPanel;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.BasicFastReplyAdapter;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMobParams;
import com.ss.android.ugc.aweme.socialnotice.innerpush.SocialNotificationContent;
import com.ss.android.ugc.aweme.views.RoundShadowLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1Coz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2246141Coz extends BasicFastReplyAdapter {
    public final C1848030y58 LJIIIIZZ;
    public final InterfaceC2246151Cp0 LJIIIZ;
    public C2246161Cp1 LJIIJ;
    public boolean LJIIJJI;
    public RoundShadowLayout LJIIL;
    public InputEditPanel LJIILIIL;
    public Function0<Unit> LJIILJJIL;
    public boolean LJIILL;
    public String LJIILLIIL;

    @Override // X.InterfaceC1848130y5I
    public final String LJII() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.BasicFastReplyAdapter, X.InterfaceC1848130y5I
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1bdc;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.BasicFastReplyAdapter, X.InterfaceC1848130y5I
    public final void LJIJJ() {
        C2246161Cp1 c2246161Cp1 = this.LJIIJ;
        if (c2246161Cp1 != null) {
            c2246161Cp1.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.BasicFastReplyAdapter, X.InterfaceC1848130y5I
    public final boolean canReply() {
        return this.LJIIIZ.canReply();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.BasicFastReplyAdapter, X.InterfaceC1848130y5I
    public final void LIZIZ() {
        C2246161Cp1 c2246161Cp1 = this.LJIIJ;
        if (c2246161Cp1 != null && c2246161Cp1.LIZIZ == null) {
            ViewGroup viewGroup = c2246161Cp1.LIZ;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, "translationY", -UIUtils.dip2Px(viewGroup.getContext(), 20.0f), 0.0f);
            c2246161Cp1.LIZIZ = objectAnimatorOfFloat;
            if (objectAnimatorOfFloat != null) {
                objectAnimatorOfFloat.setDuration(100L);
            }
            ObjectAnimator objectAnimator = c2246161Cp1.LIZIZ;
            if (objectAnimator != null) {
                objectAnimator.start();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.BasicFastReplyAdapter, X.InterfaceC1848130y5I
    public final void LJFF(InputEditPanel inputEditPanel) {
        this.LJIILIIL = inputEditPanel;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.BasicFastReplyAdapter, X.InterfaceC1848130y5I
    public final void LJIIIIZZ(Function0<Unit> function0) {
        this.LJIILJJIL = function0;
    }

    @Override // X.InterfaceC1848130y5I
    public final void LJI(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        LJIIIZ(this.LJIILIIL, this.LJIILJJIL);
    }

    @Override // X.InterfaceC1848130y5I
    public final Task<Boolean> LJIJI(String messageText) {
        Intrinsics.checkNotNullParameter(messageText, "messageText");
        this.LJIILL = true;
        this.LJIILLIIL = messageText;
        return LJIIJ(messageText, null);
    }

    @Override // X.InterfaceC1848130y5I
    public final void LIZ(View rootView) {
        String conversationId;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        LJIJJLI(rootView);
        RoundShadowLayout roundShadowLayout = this.LJIIL;
        if (roundShadowLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(roundShadowLayout, new ACListenerS43S0100000_6(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
        }
        InterfaceC2246151Cp0 interfaceC2246151Cp0 = this.LJIIIZ;
        if (interfaceC2246151Cp0.isImMsgPush() && (conversationId = interfaceC2246151Cp0.getConversationId()) != null) {
            C20433614qh.LJ().markConversationRead(C1754620veT.LIZ(conversationId).LIZIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.BasicFastReplyAdapter
    public final void LJIJJLI(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.LJIJJLI(view);
        this.LIZIZ = view;
        RoundShadowLayout roundShadowLayout = (RoundShadowLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u9r);
        this.LJIIL = roundShadowLayout;
        if (roundShadowLayout != null) {
            this.LJIIJ = new C2246161Cp1(roundShadowLayout, this.LJIIIZ);
        }
    }

    public final void LJIL(C2246131Coy c2246131Coy) {
        if (TextUtils.isEmpty(c2246131Coy.LIZIZ) || TextUtils.isEmpty(this.LJIIIZ.getAId())) {
            return;
        }
        C1754270vdu.LIZ().getProxy().publishComment(c2246131Coy);
    }

    public final void LJJ(String str) {
        C2246131Coy c2246131Coy = new C2246131Coy(null);
        c2246131Coy.LIZ = this.LJIIIZ.getAId();
        c2246131Coy.LIZIZ = str;
        c2246131Coy.LJII = this.LJIIIZ.getMCommentId();
        c2246131Coy.LJI = this.LJIIIZ.getCommentLevel();
        c2246131Coy.LJIIIIZZ = this.LJIIIZ.getParentCommentId();
        LJIL(c2246131Coy);
        Integer commentLevel = this.LJIIIZ.getCommentLevel();
        if (commentLevel != null && commentLevel.intValue() == 2) {
            C2245971Coi.LJ(this.LJIIIZ.getUid(), this.LJIIIZ.getSecUid(), c2246131Coy, "post_reply_comment", true);
        }
        C2245971Coi.LJ(this.LJIIIZ.getUid(), this.LJIIIZ.getSecUid(), c2246131Coy, "post_comment", false);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.BasicFastReplyAdapter, X.InterfaceC1848130y5I
    public final void LIZLLL(InputEditPanel inputEditPanel, Function0<Unit> function0) {
        View view = this.LIZIZ;
        if (view != null) {
            TimonTransmit.android_view_View_postDelayed(view, new RunnableC2246171Cp2(function0, this), 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2246141Coz(C1848030y58 replyParams, InterfaceC2246151Cp0 notificationContent) {
        super(replyParams);
        Intrinsics.checkNotNullParameter(replyParams, "replyParams");
        Intrinsics.checkNotNullParameter(notificationContent, "notificationContent");
        this.LJIIIIZZ = replyParams;
        this.LJIIIZ = notificationContent;
        this.LJIILLIIL = "";
    }

    @Override // X.InterfaceC1848130y5I
    public final void LJIIIZ(InputEditPanel inputEditPanel, Function0<Unit> function0) {
        if (inputEditPanel != null) {
            if (inputEditPanel.isShowEmojiPanel()) {
                C2246161Cp1 c2246161Cp1 = this.LJIIJ;
                if (c2246161Cp1 != null) {
                    c2246161Cp1.LIZ();
                }
                View view = this.LIZIZ;
                if (view != null) {
                    TimonTransmit.android_view_View_postDelayed(view, new RunnableC2246171Cp2(function0, this), 10);
                    return;
                }
                return;
            }
            inputEditPanel.openKeyboard(false, 0);
            return;
        }
        View view2 = this.LIZIZ;
        if (view2 == null) {
            return;
        }
        TimonTransmit.android_view_View_postDelayed(view2, new RunnableC2246171Cp2(function0, this), 10);
    }

    @Override // X.InterfaceC1848130y5I
    public final Task<Boolean> LJIIJ(String messageText, Map<String, String> map) {
        String str;
        Intrinsics.checkNotNullParameter(messageText, "messageText");
        String str2 = null;
        if (this.LJIIIZ.isImMsgPush()) {
            String conversationId = this.LJIIIZ.getConversationId();
            if (messageText.length() > Constants.LIZIZ) {
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                UIUtils.displayToast(appContextManager.getApplicationContext(), appContextManager.getApplicationContext().getResources().getString(R.string.__res_0x7f11442a));
            } else {
                TextContent textContentObtain = TextContent.obtain(messageText);
                Intrinsics.checkNotNullExpressionValue(textContentObtain, "obtain(...)");
                C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
                c1743650vMmLIZIZ.LIZ.LIZIZ = conversationId;
                c1743650vMmLIZIZ.LJIIJ(textContentObtain);
                c1743650vMmLIZIZ.LJFF(new InterfaceC1709990uUU() { // from class: X.0y5G
                    @Override // X.InterfaceC1709990uUU
                    public final void LIZ(Conversation conversation, Message msg) {
                        Intrinsics.checkNotNullParameter(conversation, "conversation");
                        Intrinsics.checkNotNullParameter(msg, "msg");
                    }

                    @Override // X.InterfaceC1754480veF
                    public final /* synthetic */ void LIZJ(Conversation conversation, List list) {
                    }

                    @Override // X.InterfaceC1754480veF
                    public final /* synthetic */ void LIZLLL(Conversation conversation, Message message) {
                    }

                    @Override // X.InterfaceC1709990uUU
                    public final /* synthetic */ void LJ(Conversation conversation, List list, Map map2) {
                    }

                    @Override // X.InterfaceC1709990uUU
                    public final void LIZIZ(Conversation conversation, Message msg, IMError error) {
                        Intrinsics.checkNotNullParameter(conversation, "conversation");
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        Intrinsics.checkNotNullParameter(error, "error");
                        View view = this.LIZ.LIZIZ;
                        if (view != null) {
                            UIUtils.displayToast(AppContextManager.INSTANCE.getApplicationContext(), view.getContext().getString(R.string.__res_0x7f114d44));
                        }
                    }
                });
            }
        } else if (this.LJIIIZ.isCommentPush()) {
            LJJ(messageText);
        } else if (this.LJIIIZ.isMentionPush()) {
            if (this.LJIIIZ.isCommentWithMentionPush()) {
                LJJ(messageText);
            } else {
                C2246131Coy c2246131Coy = new C2246131Coy(null);
                c2246131Coy.LIZ = this.LJIIIZ.getAId();
                c2246131Coy.LIZIZ = messageText;
                c2246131Coy.LJI = this.LJIIIZ.getCommentLevel();
                c2246131Coy.LJIIIIZZ = this.LJIIIZ.getParentCommentId();
                LJIL(c2246131Coy);
                C2245971Coi.LJ(this.LJIIIZ.getUid(), this.LJIIIZ.getSecUid(), c2246131Coy, "post_comment", false);
            }
        }
        InterfaceC2246151Cp0 interfaceC2246151Cp0 = this.LJIIIZ;
        if (interfaceC2246151Cp0 instanceof SocialNotificationContent) {
            IInnerPushService iInnerPushService = C2245181CnR.LIZ;
            SocialNotificationContent notificationContent = (SocialNotificationContent) interfaceC2246151Cp0;
            Map<String, String> map2 = this.LJIIIIZZ.LJFF;
            if (map2 != null) {
                str2 = map2.get("enter_method");
            }
            boolean z = this.LJIILL;
            String str3 = this.LJIILLIIL;
            Intrinsics.checkNotNullParameter(notificationContent, "notificationContent");
            InnerPushMobParams innerPushMobParamsLIZJ = C2245181CnR.LIZJ(notificationContent, null, "", str2, z, str3);
            String str4 = innerPushMobParamsLIZJ.getExtra().get("chat_type");
            if (str4 != null && str4.length() != 0) {
                C2245181CnR.LIZ.logInnerPush("inner_push_fast_reply", innerPushMobParamsLIZJ, notificationContent.getMessage());
            }
        } else if (interfaceC2246151Cp0 instanceof NotificationContent) {
            NotificationContent notificationContent2 = (NotificationContent) interfaceC2246151Cp0;
            Map<String, String> map3 = this.LJIIIIZZ.LJFF;
            if (map3 != null) {
                str = map3.get("enter_method");
            } else {
                str = null;
            }
            boolean z2 = this.LJIILL;
            String str5 = this.LJIILLIIL;
            Intrinsics.checkNotNullParameter(notificationContent2, "notificationContent");
            C2245991Cok c2245991CokLIZIZ = C2245971Coi.LIZIZ(notificationContent2, null, str);
            if (z2) {
                c2245991CokLIZIZ.LJII = z2;
                c2245991CokLIZIZ.LJIIIIZZ = str5;
            }
            if (!TextUtils.isEmpty(c2245991CokLIZIZ.LIZ)) {
                C2245981Coj.LIZIZ("inner_push_fast_reply", c2245991CokLIZIZ, true);
            }
        }
        final View view = this.LIZIZ;
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0BE1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    UIUtils.displayToast(AppContextManager.INSTANCE.getApplicationContext(), view.getContext().getString(R.string.__res_0x7f114964));
                    C2246141Coz c2246141Coz = this;
                    c2246141Coz.LJIIIZ(c2246141Coz.LJIILIIL, c2246141Coz.LJIILJJIL);
                }
            });
        }
        Task<Boolean> taskForResult = Task.forResult(Boolean.TRUE);
        Intrinsics.checkNotNullExpressionValue(taskForResult, "forResult(...)");
        return taskForResult;
    }
}
