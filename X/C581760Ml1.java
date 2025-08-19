package X;

import Y.ACListenerS1S0400000_2;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.abtest.IMExperienceOpt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.system.ChatCallNotGetGuideNoticeComponent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.system.TextGuideNoticeComponent;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatListStillServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.IIMFlavorService;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper;
import com.ss.android.ugc.aweme.im.widget.MsgTimeLayout;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.views.InterceptTouchLinearLayout;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0Ml1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C581760Ml1 extends BasicViewHolder<C581360MkN> {
    public LinearLayout M4;
    public RemoteImageView N4;
    public RemoteImageView O4;
    public Conversation P4;
    public InterfaceC581770Ml2 Q4;
    public final TextView R4;
    public final InterceptTouchLinearLayout S4;
    public final ChatListStillServiceLogic T4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean G3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean K2() {
        InterfaceC581770Ml2 interfaceC581770Ml2 = this.Q4;
        if (interfaceC581770Ml2 != null) {
            Intrinsics.checkNotNull(interfaceC581770Ml2);
            if (!interfaceC581770Ml2.LJ()) {
                return false;
            }
        }
        C1754270vdu.LJFF().LJJIIJ();
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        this.M4 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.pfu);
        this.N4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.v_1_res_0x7f0a921f);
        this.O4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.v_c_res_0x7f0a91dc);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        SystemContent systemContent;
        SystemContent.Key[] template;
        SystemContent.Key key;
        Map<String, String> extra;
        Map<String, String> extra2;
        boolean z;
        String str;
        super.onAttachedToWindow();
        BaseContent baseContent = this.C1;
        String str2 = null;
        if ((baseContent instanceof SystemContent) && (systemContent = (SystemContent) baseContent) != null) {
            if (systemContent.getScene() != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (systemContent.getType() == 164) {
                    linkedHashMap.put("activity_name", "incentive_chat");
                }
                if (systemContent.getType() == 152) {
                    Map<String, String> mobExt = systemContent.getMobExt();
                    if (mobExt == null || (str = mobExt.get("notice_text")) == null) {
                        str = "";
                    }
                    linkedHashMap.put("notice_text", str);
                }
                if (systemContent.getType() == 264) {
                    IIMFlavorService iIMFlavorServiceLIZIZ = DefaultFlavorService.LIZIZ();
                    String strValueOf = String.valueOf(Z2().getSender());
                    PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                    boolean zAreEqual = Intrinsics.areEqual(strValueOf, platformAbility.getAccount().getCurUserId());
                    if (platformAbility.getApplication().getAppVersionCode() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    iIMFlavorServiceLIZIZ.LJII(linkedHashMap, zAreEqual, z);
                }
                C1854550yFe.LJJJJJ(systemContent.getScene(), Z2().getConversationId(), this.n4, linkedHashMap);
            } else {
                SystemContent.Key[] template2 = systemContent.getTemplate();
                if (template2 != null && template2.length != 0 && (template = systemContent.getTemplate()) != null && (key = template[0]) != null && (extra = key.getExtra()) != null) {
                    C1854550yFe.LJJJJJ(extra.get(Scene.SCENE_SERVICE), Z2().getConversationId(), this.n4, null);
                }
            }
            if (systemContent.getTemplate() != null) {
                SystemContent.Key[] template3 = systemContent.getTemplate();
                Intrinsics.checkNotNull(template3);
                if (template3.length != 0) {
                    SystemContent.Key[] template4 = systemContent.getTemplate();
                    Intrinsics.checkNotNull(template4);
                    SystemContent.Key key2 = template4[0];
                    if (key2 != null && (extra2 = key2.getExtra()) != null) {
                        str2 = extra2.get("is_enterprise_user_notice");
                    }
                    if (TextUtils.equals(ProfileManager.VERSION, str2)) {
                        C571090MLg.LJ(Z2(), "enterprise_show_company_message");
                    }
                }
            }
            if (C1854550yFe.LJJIL(Z2()) || C1854550yFe.LJJIZ(Z2()) || C1854550yFe.LJJIJLIJ(Z2())) {
                C1724700usD.LJIILIIL(Z2());
            }
            InterfaceC581770Ml2 interfaceC581770Ml2 = this.Q4;
            if (interfaceC581770Ml2 != null) {
                interfaceC581770Ml2.LJII(Z2(), this.n4, systemContent);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void L3(ChatRoomState chatRoomState) {
        boolean z;
        Intrinsics.checkNotNullParameter(chatRoomState, "chatRoomState");
        super.L3(chatRoomState);
        InterceptTouchLinearLayout interceptTouchLinearLayout = this.S4;
        if (interceptTouchLinearLayout != null) {
            if (chatRoomState != ChatRoomState.NORMAL) {
                z = true;
            } else {
                z = false;
            }
            interceptTouchLinearLayout.setIntercept(z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C581760Ml1(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rm0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.R4 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.S4 = (InterceptTouchLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.root_view);
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.T4 = (ChatListStillServiceLogic) RipsDslKt.getRipsService(context, ChatListStillServiceLogic.class, RipsScene.ChatRoom);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void l4(C1702080uHj c1702080uHj) {
        super.l4(c1702080uHj);
        if (IMExperienceOpt.LIZ(9)) {
            MsgTimeLayout msgTimeLayout = this.u;
            if (msgTimeLayout != null && msgTimeLayout.getVisibility() == 0) {
                MsgTimeLayout msgTimeLayout2 = this.u;
                if (msgTimeLayout2 != null) {
                    msgTimeLayout2.setTimeTvMarginBottom(12);
                    return;
                }
                return;
            }
            MsgTimeLayout msgTimeLayout3 = this.u;
            if (msgTimeLayout3 == null) {
                return;
            }
            msgTimeLayout3.setTimeTvMarginBottom(14);
            return;
        }
        MsgTimeLayout msgTimeLayout4 = this.u;
        if (msgTimeLayout4 == null) {
            return;
        }
        msgTimeLayout4.setTimeTvMarginBottom(16);
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onMessageQueried(C581730Mky event) {
        Object next;
        Intrinsics.checkNotNullParameter(event, "event");
        List<Message> list = event.LIZ;
        TextView textView = this.R4;
        Message messageZ2 = Z2();
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (!C1729600v07.LJJJJIZL((Message) next)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        MessageViewHelper.LJIIJJI(textView, "msg", messageZ2);
        MessageViewHelper.LJIIJJI(textView, "last_non_system_msg", (Message) next);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(Message message, BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        C1754270vdu.LJFF().LJJIIJ();
        return super.P3(message, baseContent);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final int c3(Message message, boolean z) {
        int iIntValue;
        Integer num;
        if (message != null) {
            return d3(7);
        }
        int iD3 = d3(8);
        ChatListStillServiceLogic chatListStillServiceLogic = this.T4;
        if (chatListStillServiceLogic != null && (num = chatListStillServiceLogic.d) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        return iD3 + iIntValue;
    }

    public final void o4(Message message, SystemContent systemContent) {
        String strLIZ;
        InterfaceC581770Ml2 interfaceC581770Ml2;
        if (systemContent == null || (strLIZ = systemContent.getStyle()) == null) {
            InterfaceC581770Ml2 interfaceC581770Ml22 = this.Q4;
            if (interfaceC581770Ml22 != null) {
                strLIZ = interfaceC581770Ml22.LIZ();
            } else {
                strLIZ = null;
            }
        }
        if (Intrinsics.areEqual(strLIZ, SystemContent.StyleType.FULL_ACTION) && (interfaceC581770Ml2 = this.Q4) != null) {
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            interfaceC581770Ml2.LJI(message, systemContent, context, this.n4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        Integer numValueOf;
        Integer numValueOf2;
        InterfaceC581770Ml2 interfaceC581770Ml2;
        InterfaceC581770Ml2 interfaceC581770Ml22;
        SystemContent.Key[] template;
        String str;
        String string;
        Long lValueOf;
        Integer numValueOf3;
        Member member;
        Member member2;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        Message message = item.LIZ;
        SystemContent systemContent = (SystemContent) item.LIZIZ;
        this.P4 = C1723450uqC.LIZ().LJII(message.getConversationId());
        MessageViewHelper.LIZ(this.itemView.getContext(), this.M4, this.R4, isWallpaperFinalSet());
        MessageViewHelper.LJIILL(this.itemView.getContext(), this.R4, isWallpaperFinalSet());
        RemoteImageView remoteImageView = this.O4;
        boolean zIsGroupChat = false;
        if (remoteImageView != null) {
            IMViewExtKt.LJFF(remoteImageView, 0);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("content type = ");
        Integer numValueOf4 = null;
        if (systemContent != null) {
            numValueOf = Integer.valueOf(systemContent.getType());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog.LIZ(StringBuilderCache.release(sb));
        C1754270vdu.LJFF().LJJIIJ();
        if (systemContent != null && (template = systemContent.getTemplate()) != null) {
            int length = template.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                Map<String, String> extra = template[i2].getExtra();
                if (extra != null) {
                    str = extra.get(Scene.SCENE_SERVICE);
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, "bad_user_clean")) {
                    String str2 = C1848800y6N.LIZ;
                    Conversation conversation = this.P4;
                    if (conversation != null && (member2 = conversation.getMember()) != null) {
                        string = Long.valueOf(member2.getUid()).toString();
                    } else {
                        string = null;
                    }
                    Conversation conversation2 = this.P4;
                    if (conversation2 != null) {
                        lValueOf = Long.valueOf(conversation2.getConversationShortId());
                    } else {
                        lValueOf = null;
                    }
                    Conversation conversation3 = this.P4;
                    if (conversation3 != null && (member = conversation3.getMember()) != null) {
                        numValueOf3 = Integer.valueOf(member.getRole());
                    } else {
                        numValueOf3 = null;
                    }
                    C1848800y6N.LJJLJ(numValueOf3, lValueOf, string);
                } else {
                    i2++;
                }
            }
        }
        InterfaceC581370MkO interfaceC581370MkOLJIIIZ = C20553215Nv.LIZIZ.LJIIIZ();
        if (systemContent != null) {
            numValueOf4 = Integer.valueOf(systemContent.getType());
        }
        InterfaceC581770Ml2 interfaceC581770Ml2LIZ = interfaceC581370MkOLJIIIZ.LIZ(numValueOf4);
        if (!(interfaceC581770Ml2LIZ instanceof InterfaceC581770Ml2) || interfaceC581770Ml2LIZ == null) {
            if (systemContent != null && (numValueOf2 = Integer.valueOf(systemContent.getType())) != null) {
                if (numValueOf2.intValue() == 152) {
                    interfaceC581770Ml2LIZ = new C581850MlA();
                } else if (numValueOf2.intValue() != 196 && numValueOf2.intValue() != 249) {
                    if (numValueOf2.intValue() == 206) {
                        interfaceC581770Ml2LIZ = new C581830Ml8();
                    } else if (numValueOf2.intValue() == 133) {
                        interfaceC581770Ml2LIZ = new ChatCallNotGetGuideNoticeComponent();
                    } else if (numValueOf2.intValue() == 100 && Intrinsics.areEqual(systemContent.getScene(), "text_notice")) {
                        interfaceC581770Ml2LIZ = new TextGuideNoticeComponent();
                    } else {
                        interfaceC581770Ml2LIZ = new C581800Ml5();
                    }
                } else {
                    interfaceC581770Ml2LIZ = new C581790Ml4();
                }
            } else {
                interfaceC581770Ml2LIZ = new C581800Ml5();
            }
        }
        this.Q4 = interfaceC581770Ml2LIZ;
        interfaceC581770Ml2LIZ.LIZIZ(message, systemContent);
        InterfaceC581770Ml2 interfaceC581770Ml23 = this.Q4;
        if (interfaceC581770Ml23 != null) {
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            interfaceC581770Ml23.LIZLLL(itemView);
        }
        RemoteImageView remoteImageView2 = this.N4;
        if (remoteImageView2 != null && (interfaceC581770Ml22 = this.Q4) != null) {
            interfaceC581770Ml22.LJFF(systemContent, remoteImageView2, isWallpaperFinalSet());
        }
        InterfaceC581770Ml2 interfaceC581770Ml24 = this.Q4;
        if (interfaceC581770Ml24 != null) {
            TextView textView = this.R4;
            SessionInfo sessionInfo = this.n4;
            if (sessionInfo != null) {
                zIsGroupChat = sessionInfo.isGroupChat();
            }
            interfaceC581770Ml24.LIZJ(message, systemContent, textView, zIsGroupChat);
        }
        RemoteImageView remoteImageView3 = this.O4;
        if (remoteImageView3 != null && (interfaceC581770Ml2 = this.Q4) != null) {
            interfaceC581770Ml2.LJIIIIZZ(systemContent, remoteImageView3, this.R4.getCurrentTextColor());
        }
        LinearLayout linearLayout = this.M4;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS1S0400000_2(linearLayout, message, systemContent, this, 23));
        }
        TextView textView2 = this.R4;
        if (ViewOnTouchListenerC1212470hY2.a == null) {
            ViewOnTouchListenerC1212470hY2.a = new ViewOnTouchListenerC1212470hY2();
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(textView2, ViewOnTouchListenerC1212470hY2.a);
        TextView textView3 = this.R4;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS1S0400000_2(textView3, message, systemContent, this, 24));
    }
}
