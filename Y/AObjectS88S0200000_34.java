package Y;

import X.AbstractC1747980vTl;
import X.C0MRZ;
import X.C1109470eru;
import X.C1708070uRO;
import X.C1708630uSI;
import X.C1710510uVK;
import X.C1712990uZK;
import X.C1713430ua2;
import X.C1717950uhK;
import X.C1718260uhp;
import X.C1740300vHN;
import X.C1740420vHZ;
import X.C1742970vLg;
import X.C1743650vMm;
import X.C1743660vMn;
import X.C1747880vTb;
import X.C1747900vTd;
import X.C1747920vTf;
import X.C1748100vTx;
import X.C1748690vUu;
import X.C1754270vdu;
import X.C1858710yMM;
import X.C1AYN;
import X.C779150Uac;
import X.C779160Uad;
import X.InterfaceC1741420vJB;
import X.InterfaceC1742980vLh;
import X.ViewTreeObserverOnGlobalLayoutListenerC1725820uu1;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelVM;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.utils.ChatLocalMessageSender;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.InputChannelItemView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.ailike.AIMsgGuidanceView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.respcard.AIGuidanceComponent;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatBusinessServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.consult.chat.IMConsultSessionInfo;
import com.ss.android.ugc.aweme.im.format.model.FormatChatMode;
import com.ss.android.ugc.aweme.im.format.rips.title.follow.FollowStatusState;
import com.ss.android.ugc.aweme.im.format.rips.title.follow.FormatTitleFollowUI;
import com.ss.android.ugc.aweme.im.format.rips.title.modeswitch.FormatTitleModeSwitchUI;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseRedPacketContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.root.thread.ThreadTitleLogical;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.InfoOtherResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.pet.util.track.PetElfReportManager;
import com.ss.android.ugc.aweme.im.streak.pet.widget.FloatingViewState;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableSharedFlow;
import org.json.JSONException;

/* loaded from: classes29.dex */
public class AObjectS88S0200000_34 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
        }
    }

    public static final void onChanged$10(AObjectS88S0200000_34 aObjectS88S0200000_34, Object obj) {
        Message message = (Message) obj;
        ThreadTitleLogical threadTitleLogical = (ThreadTitleLogical) aObjectS88S0200000_34.l0;
        Conversation conversation = (Conversation) aObjectS88S0200000_34.l1;
        Intrinsics.checkNotNull(message);
        threadTitleLogical.configByMessage(conversation, message);
    }

    public static final void onChanged$0(AObjectS88S0200000_34 aObjectS88S0200000_34, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("iconObserver更新，url =");
        sb.append((String) obj);
        IMLog.i("CloneXPageVM", StringBuilderCache.release(sb));
        InterfaceC1741420vJB interfaceC1741420vJB = ((C1740300vHN) aObjectS88S0200000_34.l0).LJIIL;
        if (interfaceC1741420vJB != null) {
            MutableSharedFlow<C1740420vHZ> mutableSharedFlow = ((EmoticonPanelVM) aObjectS88S0200000_34.l1).LJIIIZ;
            Intrinsics.checkNotNull(interfaceC1741420vJB);
            mutableSharedFlow.tryEmit(new C1740420vHZ(interfaceC1741420vJB, "clonexRefresh"));
        }
    }

    public static final void onChanged$3(AObjectS88S0200000_34 aObjectS88S0200000_34, Object obj) {
        Conversation conversation;
        MutableLiveData<C1710510uVK> mutableLiveData;
        C1710510uVK c1710510uVK = (C1710510uVK) obj;
        ConversationInfoServiceLogic conversationInfoServiceLogic = ((ChatListUI) aObjectS88S0200000_34.l0).getConversationInfoServiceLogic();
        if (conversationInfoServiceLogic != null && (mutableLiveData = conversationInfoServiceLogic.h) != null) {
            mutableLiveData.removeObserver(aObjectS88S0200000_34);
        }
        MutableLiveData<InfoOtherResponse> mutableLiveData2 = null;
        LifecycleOwner lifecycleOwner = (LifecycleOwner) ((ChatListUI) aObjectS88S0200000_34.l0).getInjectionAware().get(LifecycleOwner.class, null);
        ViewTreeObserverOnGlobalLayoutListenerC1725820uu1 viewTreeObserverOnGlobalLayoutListenerC1725820uu1 = (ViewTreeObserverOnGlobalLayoutListenerC1725820uu1) aObjectS88S0200000_34.l1;
        if (c1710510uVK != null) {
            conversation = c1710510uVK.LIZ;
        } else {
            conversation = null;
        }
        ChatBusinessServiceLogic businessServiceLogic = viewTreeObserverOnGlobalLayoutListenerC1725820uu1.a.getBusinessServiceLogic();
        if (businessServiceLogic != null) {
            mutableLiveData2 = businessServiceLogic.c;
        }
        ChatLocalMessageSender.LIZLLL(mutableLiveData2, conversation, lifecycleOwner);
    }

    public static final void onChanged$1(AObjectS88S0200000_34 aObjectS88S0200000_34, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            if (num.intValue() == 1) {
                ((InterfaceC1742980vLh) aObjectS88S0200000_34.l0).onLoading();
            } else if (num.intValue() == 3) {
                ((InterfaceC1742980vLh) aObjectS88S0200000_34.l0).LIZ((List) ((C1742970vLg) aObjectS88S0200000_34.l1).LIZ.getValue(), ((C1742970vLg) aObjectS88S0200000_34.l1).LIZJ);
            } else {
                if (num.intValue() != 2) {
                    return;
                }
                ((InterfaceC1742980vLh) aObjectS88S0200000_34.l0).onError(((C1742970vLg) aObjectS88S0200000_34.l1).LIZLLL);
            }
        }
    }

    public static final void onChanged$2(AObjectS88S0200000_34 aObjectS88S0200000_34, Object obj) {
        String message;
        BaseRedPacketContent baseRedPacketContent;
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openRedPacket failed: ");
        Integer numValueOf = null;
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        C0MRZ.LIZIZ("RedPacketOpenUtils", StringBuilderCache.release(sb));
        DmtToast.makeNeutralToast((FragmentActivity) aObjectS88S0200000_34.l0, R.string.__res_0x7f1147ba).show();
        BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL((Message) aObjectS88S0200000_34.l1, true);
        if (baseContentLJLIL instanceof BaseRedPacketContent) {
            baseRedPacketContent = (BaseRedPacketContent) baseContentLJLIL;
        } else {
            baseRedPacketContent = null;
        }
        Message message2 = (Message) aObjectS88S0200000_34.l1;
        if (baseRedPacketContent != null) {
            numValueOf = Integer.valueOf(baseRedPacketContent.getRedPacketType());
        }
        C1AYN.LJIIL(message2, numValueOf, "openRedPacket failed");
    }

    public static final void onChanged$4(AObjectS88S0200000_34 aObjectS88S0200000_34, Object obj) {
        IMConsultSessionInfo iMConsultSessionInfo;
        InputChannelItemView inputChannelItemView;
        C1712990uZK c1712990uZK = (C1712990uZK) obj;
        InputPanelParams inputPanelParams = (InputPanelParams) aObjectS88S0200000_34.l0;
        SessionInfo sessionInfo = inputPanelParams.LIZ;
        if ((sessionInfo instanceof IMConsultSessionInfo) && (iMConsultSessionInfo = (IMConsultSessionInfo) sessionInfo) != null) {
            C1717950uhK c1717950uhK = (C1717950uhK) aObjectS88S0200000_34.l1;
            if (C1858710yMM.LIZIZ == ((int) iMConsultSessionInfo.getConsultRole()) && C1748690vUu.LIZIZ(c1712990uZK.LIZ())) {
                View view = c1717950uhK.l;
                if (view != null && (inputChannelItemView = (InputChannelItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lw3)) != null) {
                    inputChannelItemView.setVisibility(0);
                }
                C1718260uhp c1718260uhp = new C1718260uhp(inputPanelParams);
                c1718260uhp.LJII = true;
                c1718260uhp.LJI = true;
                c1717950uhK.LJIJ(c1718260uhp, R.id.lw3);
                C1713430ua2.LIZIZ("freq_reply", iMConsultSessionInfo);
            }
        }
    }

    public static final void onChanged$7(AObjectS88S0200000_34 aObjectS88S0200000_34, Object obj) {
        Map<String, String> ext;
        ((AIGuidanceComponent.GuidanceViewHolder) aObjectS88S0200000_34.l0).h2();
        String str = null;
        C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
        c1743650vMmLIZIZ.LIZ.LIZIZ = ((AIGuidanceComponent) aObjectS88S0200000_34.l1).LJII().getConversationId();
        c1743650vMmLIZIZ.LJIIJ(TextContent.obtain(((AIGuidanceComponent.GuidanceViewHolder) aObjectS88S0200000_34.l0).a.getText().toString()));
        c1743650vMmLIZIZ.LIZ.LJII = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ai_guidance_send_msg", ProfileManager.VERSION));
        Message message = ((AIGuidanceComponent.GuidanceViewHolder) aObjectS88S0200000_34.l0).b;
        if (message != null && (ext = message.getExt()) != null) {
            str = ext.get("a:mood_scene");
        }
        if (C1748690vUu.LIZ(str)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (str == null) {
                str = "";
            }
            linkedHashMap.put("a:mood_msg", str);
            c1743650vMmLIZIZ.LIZ.LJFF = linkedHashMap;
        }
        c1743650vMmLIZIZ.LJII();
    }

    public static final void onChanged$8(AObjectS88S0200000_34 aObjectS88S0200000_34, Object obj) {
        int i;
        FollowStatusState followStatusState;
        ChatRoomState chatRoomState = (ChatRoomState) obj;
        if (chatRoomState == null) {
            i = -1;
        } else {
            i = C779150Uac.LIZ[chatRoomState.ordinal()];
        }
        if (i == 1) {
            ((View) aObjectS88S0200000_34.l0).setVisibility(8);
            return;
        }
        C1708630uSI state = ((FormatTitleFollowUI) aObjectS88S0200000_34.l1).getLogic().getState();
        if (state != null) {
            followStatusState = state.a;
        } else {
            followStatusState = null;
        }
        if (followStatusState == FollowStatusState.UNFOLLOWED) {
            ((View) aObjectS88S0200000_34.l0).setVisibility(0);
        } else {
            ((View) aObjectS88S0200000_34.l0).setVisibility(8);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [com.ss.android.ugc.aweme.rips.BasicRipsLogic] */
    public static final void onChanged$9(AObjectS88S0200000_34 aObjectS88S0200000_34, Object obj) {
        int i;
        FormatChatMode formatChatMode;
        ChatRoomState chatRoomState = (ChatRoomState) obj;
        if (chatRoomState == null) {
            i = -1;
        } else {
            i = C779160Uad.LIZ[chatRoomState.ordinal()];
        }
        if (i == 1) {
            ((View) aObjectS88S0200000_34.l0).setVisibility(8);
            return;
        }
        C1708070uRO c1708070uRO = (C1708070uRO) ((FormatTitleModeSwitchUI) aObjectS88S0200000_34.l1).getLogic().getState();
        if (c1708070uRO != null) {
            formatChatMode = c1708070uRO.a;
        } else {
            formatChatMode = null;
        }
        if (formatChatMode == FormatChatMode.INVALID) {
            ((View) aObjectS88S0200000_34.l0).setVisibility(8);
        } else {
            ((View) aObjectS88S0200000_34.l0).setVisibility(0);
        }
    }

    public static final void onChanged$6(AObjectS88S0200000_34 aObjectS88S0200000_34, Object obj) {
        String conversationId;
        String string;
        Map<String, String> ext;
        CharSequence text;
        ((AIMsgGuidanceView.GuidanceViewHolder) aObjectS88S0200000_34.l0).h2();
        String str = null;
        C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
        SessionInfo sessionInfo = ((AIMsgGuidanceView) aObjectS88S0200000_34.l1).b;
        String str2 = "";
        if (sessionInfo == null || (conversationId = sessionInfo.getConversationId()) == null) {
            conversationId = "";
        }
        c1743650vMmLIZIZ.LIZ.LIZIZ = conversationId;
        DuxTextView duxTextView = ((AIMsgGuidanceView.GuidanceViewHolder) aObjectS88S0200000_34.l0).a;
        if (duxTextView == null || (text = duxTextView.getText()) == null || (string = text.toString()) == null) {
            string = "";
        }
        c1743650vMmLIZIZ.LJIIJ(TextContent.obtain(string));
        c1743650vMmLIZIZ.LIZ.LJII = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ai_guidance_send_msg", ProfileManager.VERSION));
        Message message = ((AIMsgGuidanceView.GuidanceViewHolder) aObjectS88S0200000_34.l0).c;
        if (message != null && (ext = message.getExt()) != null) {
            str = ext.get("a:mood_scene");
        }
        if (C1748690vUu.LIZ(str)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (str != null) {
                str2 = str;
            }
            linkedHashMap.put("a:mood_msg", str2);
            c1743650vMmLIZIZ.LIZ.LJFF = linkedHashMap;
        }
        c1743650vMmLIZIZ.LJII();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$5(Y.AObjectS88S0200000_34 r5, java.lang.Object r6) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS88S0200000_34.onChanged$5(Y.AObjectS88S0200000_34, java.lang.Object):void");
    }

    public static final void onChanged$11(AObjectS88S0200000_34 aObjectS88S0200000_34, Object obj) throws JSONException {
        String strName;
        boolean z;
        Context context;
        Integer num;
        ViewGroup.LayoutParams layoutParams;
        int iLJ;
        int iLJFF;
        String conversationId;
        FloatingViewState floatingViewState = (FloatingViewState) obj;
        IMModuleTag iMModuleTag = IMModuleTag.STREAK_PET;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[lifeCycleOwner: ");
        sb.append(((LifecycleOwner) aObjectS88S0200000_34.l0).getClass().getSimpleName());
        sb.append("]观察到挂件ui状态更新: ");
        sb.append(floatingViewState.LIZ.name());
        sb.append(", last = ");
        FloatingViewState.State state = floatingViewState.LIZLLL;
        if (state != null) {
            strName = state.name();
        } else {
            strName = null;
        }
        sb.append(strName);
        sb.append(", msg = ");
        sb.append(floatingViewState.LIZJ);
        sb.append(", dataContext is null = ");
        if (floatingViewState.LIZIZ == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        int i = C1747920vTf.LIZ[floatingViewState.LIZ.ordinal()];
        String str = "";
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4 || i == 5) {
                        C1747880vTb c1747880vTb = (C1747880vTb) aObjectS88S0200000_34.l1;
                        String strName2 = floatingViewState.LIZJ;
                        if (strName2 == null) {
                            strName2 = floatingViewState.LIZ.name();
                        }
                        c1747880vTb.LIZ(strName2);
                    }
                } else {
                    Conversation conversationLIZIZ = ((C1747880vTb) aObjectS88S0200000_34.l1).LIZIZ();
                    if (conversationLIZIZ != null && (conversationId = conversationLIZIZ.getConversationId()) != null) {
                        str = conversationId;
                    }
                    PetElfReportManager.LJIIIIZZ(1, "widget", str, "animReady");
                    AbstractC1747980vTl abstractC1747980vTl = ((C1747880vTb) aObjectS88S0200000_34.l1).LIZIZ;
                    if (abstractC1747980vTl != null) {
                        IMLog2.LIZ(iMModuleTag, "zyh ttt floatingView?.visibility", null);
                        View view = abstractC1747980vTl.LJ;
                        if (view != null) {
                            view.setVisibility(0);
                        }
                        View view2 = abstractC1747980vTl.LJ;
                        if (view2 != null) {
                            layoutParams = view2.getLayoutParams();
                            if (layoutParams != null) {
                                layoutParams.width = DuxUnitExtensionKt.dp2px(abstractC1747980vTl.LJJIFFI);
                                layoutParams.height = DuxUnitExtensionKt.dp2px(abstractC1747980vTl.LJJII);
                            }
                        } else {
                            layoutParams = null;
                        }
                        View view3 = abstractC1747980vTl.LJ;
                        if (view3 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams);
                        }
                        WindowManager.LayoutParams layoutParams2 = abstractC1747980vTl.LJFF;
                        if (abstractC1747980vTl.LJ() == 0) {
                            iLJ = (abstractC1747980vTl.LIZLLL() - ((int) UIUtils.dip2Px(abstractC1747980vTl.LIZ, abstractC1747980vTl.LJJIFFI))) + ((int) UIUtils.dip2Px(abstractC1747980vTl.LIZ, abstractC1747980vTl.LJJ));
                        } else {
                            iLJ = abstractC1747980vTl.LJ();
                        }
                        layoutParams2.x = iLJ;
                        WindowManager.LayoutParams layoutParams3 = abstractC1747980vTl.LJFF;
                        if (abstractC1747980vTl.LJFF() == 0) {
                            iLJFF = abstractC1747980vTl.LIZJ() / 2;
                        } else {
                            iLJFF = abstractC1747980vTl.LJFF();
                        }
                        layoutParams3.y = iLJFF;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("zyh ttt 火花宠物挂件 获取初始化位置 ");
                        sb2.append(abstractC1747980vTl.LJFF.x);
                        sb2.append(' ');
                        sb2.append(abstractC1747980vTl.LJFF.y);
                        sb2.append(' ');
                        sb2.append(abstractC1747980vTl.LJ());
                        sb2.append(' ');
                        sb2.append(abstractC1747980vTl.LJFF());
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                        WindowManager.LayoutParams layoutParams4 = abstractC1747980vTl.LJFF;
                        abstractC1747980vTl.LJJI = layoutParams4.y;
                        abstractC1747980vTl.LJIJ(abstractC1747980vTl.LJ, layoutParams4);
                        abstractC1747980vTl.LJIILL(false, false, false);
                    }
                }
            } else {
                C1747900vTd c1747900vTd = ((C1747880vTb) aObjectS88S0200000_34.l1).LJFF;
                c1747900vTd.getClass();
                c1747900vTd.LIZLLL = System.currentTimeMillis();
            }
        } else {
            C1747900vTd c1747900vTd2 = ((C1747880vTb) aObjectS88S0200000_34.l1).LJFF;
            c1747900vTd2.getClass();
            c1747900vTd2.LIZIZ = System.currentTimeMillis();
            final C1747880vTb c1747880vTb2 = (C1747880vTb) aObjectS88S0200000_34.l1;
            final Conversation conversationLIZIZ2 = c1747880vTb2.LIZIZ();
            if (conversationLIZIZ2 == null) {
                c1747880vTb2.LJFF(FloatingViewState.State.INITIALIZED_FAILED, null, null);
            } else if (!C1109470eru.LIZ(ActivityStack.getTopActivity())) {
                IMLog2.LJIIJ(iMModuleTag, "zyh ttt 火花宠物挂件 当前非会话页上层", null);
                c1747880vTb2.LJFF(FloatingViewState.State.INITIALIZED_FAILED, null, null);
            } else {
                IMLog2.LJIIJ(iMModuleTag, C1748100vTx.LIZ("火花挂件-满足条件开始初始化", "pet_widegt", String.valueOf(conversationLIZIZ2.getConversationShortId()), null, "PetElfFloatingViewManager.kt", "ComponentCreate", "判断精灵挂件在当前会话页是否需要加载", 18), null);
                String conversationId2 = conversationLIZIZ2.getConversationId();
                if (conversationId2 != null) {
                    str = conversationId2;
                }
                PetElfReportManager.LIZLLL(str);
                c1747880vTb2.LIZ("初始化");
                AbstractC1747980vTl abstractC1747980vTlLIZ = c1747880vTb2.LIZ.LIZ();
                c1747880vTb2.LIZIZ = abstractC1747980vTlLIZ;
                if (abstractC1747980vTlLIZ != null) {
                    abstractC1747980vTlLIZ.LJI = c1747880vTb2.LJI;
                    abstractC1747980vTlLIZ.LJIIIIZZ(conversationLIZIZ2);
                }
                AbstractC1747980vTl abstractC1747980vTl2 = c1747880vTb2.LIZIZ;
                if (abstractC1747980vTl2 != null && abstractC1747980vTl2.LIZ()) {
                    AbstractC1747980vTl abstractC1747980vTl3 = c1747880vTb2.LIZIZ;
                    if (abstractC1747980vTl3 != null) {
                        context = abstractC1747980vTl3.LIZ;
                    } else {
                        context = null;
                    }
                    BreakPointConfig breakPointConfig = new BreakPointConfig(context);
                    breakPointConfig.setOrientation(3);
                    DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
                    OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.0vTj
                        @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
                        public final void onChange(BreakPointUpdate breakPointUpdate) {
                            Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
                            AbstractC1747980vTl abstractC1747980vTl4 = c1747880vTb2.LIZIZ;
                            if (abstractC1747980vTl4 != null) {
                                abstractC1747980vTl4.LJIILL(false, false, true);
                            }
                        }
                    };
                    duxWindowAdaptManager.getClass();
                    c1747880vTb2.LIZJ = DuxWindowAdaptManager.LIZ(breakPointConfig, onBreakPointChangeListener);
                }
                C1747900vTd c1747900vTd3 = c1747880vTb2.LJFF;
                c1747900vTd3.getClass();
                c1747900vTd3.LIZJ = System.currentTimeMillis();
                c1747880vTb2.LJFF(FloatingViewState.State.INITIALIZED, null, "初始化完成");
                c1747880vTb2.LJ.postDelayed(new Runnable() { // from class: X.0vTc
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        c1747880vTb2.LJFF.LIZ(4, ConversationExtKt.LJJLIIIJJIZ(conversationLIZIZ2), c1747880vTb2.LIZLLL.getValue());
                        C1748600vUl.LJFF(C1748600vUl.LIZ, "PetElfLogic 过十秒了", null, 6);
                    }
                }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
            }
        }
        C1747900vTd c1747900vTd4 = ((C1747880vTb) aObjectS88S0200000_34.l1).LJFF;
        Intrinsics.checkNotNull(floatingViewState);
        String chatType = ConversationExtKt.LJJLIIIJJIZ(((C1747880vTb) aObjectS88S0200000_34.l1).LIZIZ());
        c1747900vTd4.getClass();
        Intrinsics.checkNotNullParameter(chatType, "chatType");
        String str2 = floatingViewState.LIZJ;
        if (str2 != null) {
            int iHashCode = str2.hashCode();
            if (iHashCode != -1608582566) {
                if (iHashCode != -355337822) {
                    if (iHashCode == 254832117 && str2.equals("anim_ready")) {
                        num = 0;
                    } else {
                        return;
                    }
                } else if (!str2.equals("no_follow_each_other")) {
                    return;
                } else {
                    num = 1;
                }
            } else if (!str2.equals("not_show_widget")) {
                return;
            } else {
                num = 2;
            }
            if (num != null) {
                c1747900vTd4.LIZ(Integer.valueOf(num.intValue()), chatType, floatingViewState);
            }
        }
    }

    public AObjectS88S0200000_34(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
