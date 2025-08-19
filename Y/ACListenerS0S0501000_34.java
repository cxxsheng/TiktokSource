package Y;

import X.C0XNL;
import X.C1705680uNX;
import X.C1706500uOr;
import X.C1706560uOx;
import X.C1706570uOy;
import X.C1707480uQR;
import X.C1707490uQS;
import X.C1708210uRc;
import X.C1708980uSr;
import X.C1709400uTX;
import X.C1711350uWg;
import X.InterfaceC1709990uUU;
import android.content.Context;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.single.aitopic.TopicContentCellUI;
import com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatInterruptChatServiceLogic;
import com.ss.android.ugc.aweme.im.format.log.FormatLoggerServiceLogic;
import com.ss.android.ugc.aweme.im.format.viewholder.FormatAIMsgGuidanceView;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class ACListenerS0S0501000_34 implements View.OnClickListener {
    public final int $t;
    public int i5;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS0S0501000_34 aCListenerS0S0501000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS0S0501000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0501000_34.class.getName());
            LIZ$0(aCListenerS0S0501000_34, view);
        }
    }

    public static final void onClick$1(ACListenerS0S0501000_34 aCListenerS0S0501000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS0S0501000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0501000_34.class.getName());
            LIZ$1(aCListenerS0S0501000_34, view);
        }
    }

    public static final void onClick$2(ACListenerS0S0501000_34 aCListenerS0S0501000_34, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS0S0501000_34, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0501000_34.class.getName());
            LIZ$2(aCListenerS0S0501000_34, view);
        }
    }

    public static void LIZ$0(ACListenerS0S0501000_34 aCListenerS0S0501000_34, View view) {
        String conversationId;
        C1711350uWg c1711350uWg;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS0S0501000_34.l0)) {
            EventBusWrapper.post(new Object() { // from class: X.0uP5
            });
            Message message = (Message) aCListenerS0S0501000_34.l1;
            if (message != null) {
                message.addLocalExt("ext_format_topic_has_been_clicked", ProfileManager.VERSION);
            }
            Context context = ((TopicContentCellUI.TopicSingleViewHolder) aCListenerS0S0501000_34.l2).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Message message2 = (Message) aCListenerS0S0501000_34.l1;
            String str = "";
            if (message2 == null || (conversationId = message2.getConversationId()) == null) {
                conversationId = "";
            }
            FormatLoggerServiceLogic formatLoggerServiceLogic = ((TopicContentCellUI) aCListenerS0S0501000_34.l3).getFormatLoggerServiceLogic();
            FormatPlayServiceLogic formatPlayServiceLogic = ((TopicContentCellUI) aCListenerS0S0501000_34.l3).getFormatPlayServiceLogic();
            if (formatPlayServiceLogic != null) {
                c1711350uWg = formatPlayServiceLogic.e;
            } else {
                c1711350uWg = null;
            }
            C1708210uRc c1708210uRc = new C1708210uRc(context, conversationId, formatLoggerServiceLogic, c1711350uWg);
            String strLIZIZ = ((C1705680uNX) aCListenerS0S0501000_34.l4).LIZIZ();
            if (strLIZIZ != null) {
                str = strLIZIZ;
            }
            TextContent textContentObtain = TextContent.obtain(str);
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ext_format_topic_send_msg", ProfileManager.VERSION), TuplesKt.to("topic_id", String.valueOf(((C1705680uNX) aCListenerS0S0501000_34.l4).LIZ())), TuplesKt.to("topic_content", String.valueOf(((C1705680uNX) aCListenerS0S0501000_34.l4).LIZIZ())), TuplesKt.to("topic_index", String.valueOf(aCListenerS0S0501000_34.i5 + 1)));
            final TopicContentCellUI topicContentCellUI = (TopicContentCellUI) aCListenerS0S0501000_34.l3;
            C1708210uRc.LIZ(c1708210uRc, textContentObtain, mapMutableMapOf, new InterfaceC1709990uUU() { // from class: X.0uOF
                @Override // X.InterfaceC1709990uUU
                public final void LIZIZ(Conversation conversation, Message message3, IMError iMError) {
                }

                @Override // X.InterfaceC1754480veF
                public final /* synthetic */ void LIZJ(Conversation conversation, List list) {
                }

                @Override // X.InterfaceC1754480veF
                public final /* synthetic */ void LIZLLL(Conversation conversation, Message message3) {
                }

                @Override // X.InterfaceC1709990uUU
                public final /* synthetic */ void LJ(Conversation conversation, List list, Map map) {
                }

                @Override // X.InterfaceC1709990uUU
                public final void LIZ(Conversation conversation, Message message3) {
                    FormatInterruptChatServiceLogic formatInterruptChatServiceLogic = topicContentCellUI.getFormatInterruptChatServiceLogic();
                    if (formatInterruptChatServiceLogic != null) {
                        formatInterruptChatServiceLogic.LJIIZILJ();
                    }
                    EventBusWrapper.post(new C503580JiD(message3));
                }
            }, null, null, null, null, null, 248);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0501000_34.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.ch.sin.aitopic.TopicContentCellUI$TopicSingleViewHolder$onBind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_format_chatroom_single_aitopic_TopicContentCellUI$TopicSingleViewHolder$onBind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS0S0501000_34 aCListenerS0S0501000_34, View view) {
        String conversationId;
        C1711350uWg c1711350uWg;
        List<C1707490uQS> listLIZLLL;
        ArrayList arrayList;
        CharSequence text;
        Long lValueOf;
        String strLJIIIZ;
        CharSequence text2;
        String str;
        String strLJIIIZ2;
        C1711350uWg c1711350uWg2;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS0S0501000_34.l0)) {
            if (Intrinsics.areEqual(((C1707490uQS) aCListenerS0S0501000_34.l1).LIZLLL, "enter_comment_cluster")) {
                C1707490uQS c1707490uQS = (C1707490uQS) aCListenerS0S0501000_34.l1;
                FormatPlayServiceLogic formatPlayServiceLogic = (FormatPlayServiceLogic) ((FormatAIMsgGuidanceView) aCListenerS0S0501000_34.l2).j.getValue();
                if (formatPlayServiceLogic != null) {
                    c1711350uWg2 = formatPlayServiceLogic.e;
                } else {
                    c1711350uWg2 = null;
                }
                Context context = ((C1706560uOx) aCListenerS0S0501000_34.l3).itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C1707480uQR.LIZ(c1707490uQS, c1711350uWg2, context);
            } else {
                FormatAIMsgGuidanceView formatAIMsgGuidanceView = (FormatAIMsgGuidanceView) aCListenerS0S0501000_34.l2;
                Context context2 = formatAIMsgGuidanceView.a;
                SessionInfo sessionInfo = formatAIMsgGuidanceView.b;
                String str2 = "";
                if (sessionInfo == null || (conversationId = sessionInfo.getConversationId()) == null) {
                    conversationId = "";
                }
                FormatLoggerServiceLogic formatLoggerServiceLogic = (FormatLoggerServiceLogic) ((FormatAIMsgGuidanceView) aCListenerS0S0501000_34.l2).g.getValue();
                FormatPlayServiceLogic formatPlayServiceLogic2 = (FormatPlayServiceLogic) ((FormatAIMsgGuidanceView) aCListenerS0S0501000_34.l2).j.getValue();
                if (formatPlayServiceLogic2 != null) {
                    c1711350uWg = formatPlayServiceLogic2.e;
                } else {
                    c1711350uWg = null;
                }
                C1708210uRc c1708210uRc = new C1708210uRc(context2, conversationId, formatLoggerServiceLogic, c1711350uWg);
                FormatLoggerServiceLogic formatLoggerServiceLogic2 = (FormatLoggerServiceLogic) ((FormatAIMsgGuidanceView) aCListenerS0S0501000_34.l2).g.getValue();
                if (formatLoggerServiceLogic2 != null) {
                    String str3 = ((C1707490uQS) aCListenerS0S0501000_34.l1).LIZIZ;
                    Intrinsics.checkNotNullParameter(str3, "<set-?>");
                    formatLoggerServiceLogic2.i = str3;
                }
                FormatLoggerServiceLogic formatLoggerServiceLogic3 = (FormatLoggerServiceLogic) ((FormatAIMsgGuidanceView) aCListenerS0S0501000_34.l2).g.getValue();
                if (formatLoggerServiceLogic3 != null) {
                    Message message = (Message) aCListenerS0S0501000_34.l4;
                    if (message != null && (strLJIIIZ2 = C1709400uTX.LJIIIZ(message)) != null) {
                        str2 = strLJIIIZ2;
                    }
                    formatLoggerServiceLogic3.j = str2;
                }
                StringBuilder sb = new StringBuilder();
                Message message2 = (Message) aCListenerS0S0501000_34.l4;
                if (message2 != null) {
                    listLIZLLL = C1708980uSr.LIZLLL(message2);
                } else {
                    listLIZLLL = null;
                }
                if (listLIZLLL != null) {
                    try {
                        ArrayList arrayList2 = new ArrayList();
                        int i = 0;
                        for (Object obj : listLIZLLL) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            if (i != aCListenerS0S0501000_34.i5) {
                                arrayList2.add(obj);
                            }
                            i = i2;
                        }
                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((C1707490uQS) it.next()).LIZIZ);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.for.vie.FormatAIMsgGuidanceView$FormatGuidanceViewHolder$onBind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_format_viewholder_FormatAIMsgGuidanceView$FormatGuidanceViewHolder$onBind$$inlined$setDebounceClickListener$1__onClick$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                } else {
                    arrayList = null;
                }
                sb.append("[");
                if (arrayList != null) {
                    Iterator it2 = arrayList.iterator();
                    int i3 = 0;
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        sb.append("\"");
                        sb.append((String) next);
                        sb.append("\"");
                        if (i3 < arrayList.size() - 1) {
                            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                        i3 = i4;
                    }
                }
                sb.append("]");
                Result.m1866constructorimpl(sb);
                DuxTextView duxTextView = ((C1706560uOx) aCListenerS0S0501000_34.l3).b;
                if (duxTextView != null) {
                    text = duxTextView.getText();
                } else {
                    text = null;
                }
                TextContent textContentObtain = TextContent.obtain(String.valueOf(text));
                Pair[] pairArr = new Pair[7];
                pairArr[0] = TuplesKt.to("ai_guidance_send_msg", ProfileManager.VERSION);
                Message message3 = (Message) aCListenerS0S0501000_34.l4;
                if (message3 != null) {
                    lValueOf = Long.valueOf(message3.getMsgId());
                } else {
                    lValueOf = null;
                }
                pairArr[1] = TuplesKt.to("guide_message_id", String.valueOf(lValueOf));
                Message message4 = (Message) aCListenerS0S0501000_34.l4;
                if (message4 != null) {
                    strLJIIIZ = C1709400uTX.LJIIIZ(message4);
                } else {
                    strLJIIIZ = null;
                }
                pairArr[2] = TuplesKt.to("sug_show_req_id", String.valueOf(strLJIIIZ));
                DuxTextView duxTextView2 = ((C1706560uOx) aCListenerS0S0501000_34.l3).b;
                if (duxTextView2 != null) {
                    text2 = duxTextView2.getText();
                } else {
                    text2 = null;
                }
                pairArr[3] = TuplesKt.to("guide_question_content", String.valueOf(text2));
                pairArr[4] = TuplesKt.to("no_click_sug_ids", sb.toString());
                pairArr[5] = TuplesKt.to("guide_question_rank", String.valueOf(aCListenerS0S0501000_34.i5 + 1));
                String str4 = ((C1707490uQS) aCListenerS0S0501000_34.l1).LIZJ;
                if (str4 != null && str4.length() != 0) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                pairArr[6] = TuplesKt.to("is_sug_with_icon", str);
                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                final FormatAIMsgGuidanceView formatAIMsgGuidanceView2 = (FormatAIMsgGuidanceView) aCListenerS0S0501000_34.l2;
                C1708210uRc.LIZ(c1708210uRc, textContentObtain, mapMutableMapOf, new InterfaceC1709990uUU() { // from class: X.0uOG
                    @Override // X.InterfaceC1709990uUU
                    public final /* synthetic */ void LIZIZ(Conversation conversation, Message message5, IMError iMError) {
                    }

                    @Override // X.InterfaceC1754480veF
                    public final /* synthetic */ void LIZJ(Conversation conversation, List list) {
                    }

                    @Override // X.InterfaceC1754480veF
                    public final /* synthetic */ void LIZLLL(Conversation conversation, Message message5) {
                    }

                    @Override // X.InterfaceC1709990uUU
                    public final /* synthetic */ void LJ(Conversation conversation, List list, Map map) {
                    }

                    @Override // X.InterfaceC1709990uUU
                    public final void LIZ(Conversation conversation, Message message5) {
                        FormatInterruptChatServiceLogic formatInterruptChatServiceLogic = (FormatInterruptChatServiceLogic) formatAIMsgGuidanceView2.i.getValue();
                        if (formatInterruptChatServiceLogic != null) {
                            formatInterruptChatServiceLogic.LJIIZILJ();
                        }
                        EventBusWrapper.post(new C503580JiD(message5));
                    }
                }, null, null, null, null, null, 248);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS0S0501000_34.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.vie.FormatAIMsgGuidanceView$FormatGuidanceViewHolder$onBind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_format_viewholder_FormatAIMsgGuidanceView$FormatGuidanceViewHolder$onBind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS0S0501000_34 aCListenerS0S0501000_34, View view) {
        C1711350uWg c1711350uWg;
        List<C1707490uQS> listLIZLLL;
        ArrayList arrayList;
        CharSequence text;
        Long lValueOf;
        String strLJIIIZ;
        CharSequence text2;
        String str;
        String strLJIIIZ2;
        C1711350uWg c1711350uWg2;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS0S0501000_34.l0)) {
            if (Intrinsics.areEqual(((C1707490uQS) aCListenerS0S0501000_34.l1).LIZLLL, "enter_comment_cluster")) {
                C1707490uQS c1707490uQS = (C1707490uQS) aCListenerS0S0501000_34.l1;
                FormatPlayServiceLogic formatPlayServiceLogicLJIIIIZZ = ((C1706500uOr) aCListenerS0S0501000_34.l2).LJIIIIZZ();
                if (formatPlayServiceLogicLJIIIIZZ != null) {
                    c1711350uWg2 = formatPlayServiceLogicLJIIIIZZ.e;
                } else {
                    c1711350uWg2 = null;
                }
                Context context = ((C1706570uOy) aCListenerS0S0501000_34.l3).itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C1707480uQR.LIZ(c1707490uQS, c1711350uWg2, context);
            } else {
                Context context2 = (Context) ((C1706500uOr) aCListenerS0S0501000_34.l2).c.get(Context.class, null);
                String conversationId = ((SessionInfo) ((C1706500uOr) aCListenerS0S0501000_34.l2).f3695m.getValue()).getConversationId();
                FormatLoggerServiceLogic formatLoggerServiceLogicLJII = ((C1706500uOr) aCListenerS0S0501000_34.l2).LJII();
                FormatPlayServiceLogic formatPlayServiceLogicLJIIIIZZ2 = ((C1706500uOr) aCListenerS0S0501000_34.l2).LJIIIIZZ();
                if (formatPlayServiceLogicLJIIIIZZ2 != null) {
                    c1711350uWg = formatPlayServiceLogicLJIIIIZZ2.e;
                } else {
                    c1711350uWg = null;
                }
                C1708210uRc c1708210uRc = new C1708210uRc(context2, conversationId, formatLoggerServiceLogicLJII, c1711350uWg);
                FormatLoggerServiceLogic formatLoggerServiceLogicLJII2 = ((C1706500uOr) aCListenerS0S0501000_34.l2).LJII();
                if (formatLoggerServiceLogicLJII2 != null) {
                    String str2 = ((C1707490uQS) aCListenerS0S0501000_34.l1).LIZIZ;
                    Intrinsics.checkNotNullParameter(str2, "<set-?>");
                    formatLoggerServiceLogicLJII2.i = str2;
                }
                FormatLoggerServiceLogic formatLoggerServiceLogicLJII3 = ((C1706500uOr) aCListenerS0S0501000_34.l2).LJII();
                if (formatLoggerServiceLogicLJII3 != null) {
                    Message message = (Message) aCListenerS0S0501000_34.l4;
                    if (message == null || (strLJIIIZ2 = C1709400uTX.LJIIIZ(message)) == null) {
                        strLJIIIZ2 = "";
                    }
                    formatLoggerServiceLogicLJII3.j = strLJIIIZ2;
                }
                StringBuilder sb = new StringBuilder();
                Message message2 = (Message) aCListenerS0S0501000_34.l4;
                if (message2 != null) {
                    listLIZLLL = C1708980uSr.LIZLLL(message2);
                } else {
                    listLIZLLL = null;
                }
                if (listLIZLLL != null) {
                    try {
                        ArrayList arrayList2 = new ArrayList();
                        int i = 0;
                        for (Object obj : listLIZLLL) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            if (i != aCListenerS0S0501000_34.i5) {
                                arrayList2.add(obj);
                            }
                            i = i2;
                        }
                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((C1707490uQS) it.next()).LIZIZ);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.for.vie.FormatAiGuidanceComponent$FormatGuidanceViewHolder$onBind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_format_viewholder_FormatAiGuidanceComponent$FormatGuidanceViewHolder$onBind$$inlined$setDebounceClickListener$1__onClick$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                } else {
                    arrayList = null;
                }
                sb.append("[");
                if (arrayList != null) {
                    Iterator it2 = arrayList.iterator();
                    int i3 = 0;
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        sb.append("\"");
                        sb.append((String) next);
                        sb.append("\"");
                        if (i3 < arrayList.size() - 1) {
                            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                        i3 = i4;
                    }
                }
                sb.append("]");
                Result.m1866constructorimpl(sb);
                DuxTextView duxTextView = ((C1706570uOy) aCListenerS0S0501000_34.l3).b;
                if (duxTextView != null) {
                    text = duxTextView.getText();
                } else {
                    text = null;
                }
                TextContent textContentObtain = TextContent.obtain(String.valueOf(text));
                Pair[] pairArr = new Pair[7];
                pairArr[0] = TuplesKt.to("ai_guidance_send_msg", ProfileManager.VERSION);
                Message message3 = (Message) aCListenerS0S0501000_34.l4;
                if (message3 != null) {
                    lValueOf = Long.valueOf(message3.getMsgId());
                } else {
                    lValueOf = null;
                }
                pairArr[1] = TuplesKt.to("guide_message_id", String.valueOf(lValueOf));
                Message message4 = (Message) aCListenerS0S0501000_34.l4;
                if (message4 != null) {
                    strLJIIIZ = C1709400uTX.LJIIIZ(message4);
                } else {
                    strLJIIIZ = null;
                }
                pairArr[2] = TuplesKt.to("sug_show_req_id", String.valueOf(strLJIIIZ));
                DuxTextView duxTextView2 = ((C1706570uOy) aCListenerS0S0501000_34.l3).b;
                if (duxTextView2 != null) {
                    text2 = duxTextView2.getText();
                } else {
                    text2 = null;
                }
                pairArr[3] = TuplesKt.to("guide_question_content", String.valueOf(text2));
                pairArr[4] = TuplesKt.to("no_click_sug_ids", sb.toString());
                pairArr[5] = TuplesKt.to("guide_question_rank", String.valueOf(aCListenerS0S0501000_34.i5 + 1));
                String str3 = ((C1707490uQS) aCListenerS0S0501000_34.l1).LIZJ;
                if (str3 != null && str3.length() != 0) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                pairArr[6] = TuplesKt.to("is_sug_with_icon", str);
                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                final C1706500uOr c1706500uOr = (C1706500uOr) aCListenerS0S0501000_34.l2;
                C1708210uRc.LIZ(c1708210uRc, textContentObtain, mapMutableMapOf, new InterfaceC1709990uUU() { // from class: X.0uOH
                    @Override // X.InterfaceC1709990uUU
                    public final /* synthetic */ void LIZIZ(Conversation conversation, Message message5, IMError iMError) {
                    }

                    @Override // X.InterfaceC1754480veF
                    public final /* synthetic */ void LIZJ(Conversation conversation, List list) {
                    }

                    @Override // X.InterfaceC1754480veF
                    public final /* synthetic */ void LIZLLL(Conversation conversation, Message message5) {
                    }

                    @Override // X.InterfaceC1709990uUU
                    public final /* synthetic */ void LJ(Conversation conversation, List list, Map map) {
                    }

                    @Override // X.InterfaceC1709990uUU
                    public final void LIZ(Conversation conversation, Message message5) {
                        C1706500uOr c1706500uOr2 = c1706500uOr;
                        FormatInterruptChatServiceLogic formatInterruptChatServiceLogic = (FormatInterruptChatServiceLogic) c1706500uOr2.o.getValue(c1706500uOr2, C1706500uOr.w[5]);
                        if (formatInterruptChatServiceLogic != null) {
                            formatInterruptChatServiceLogic.LJIIZILJ();
                        }
                        EventBusWrapper.post(new C503580JiD(message5));
                    }
                }, null, null, null, null, null, 248);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS0S0501000_34.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.vie.FormatAiGuidanceComponent$FormatGuidanceViewHolder$onBind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_format_viewholder_FormatAiGuidanceComponent$FormatGuidanceViewHolder$onBind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS0S0501000_34(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
        this.l4 = obj5;
        this.i5 = i;
    }
}
