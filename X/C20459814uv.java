package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.im.core.model.TraceStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.im.business.assistenthelper.model.ws.CMD;
import com.ss.android.ugc.aweme.im.business.assistenthelper.model.ws.ManipulateAssistantMsgRequest;
import com.ss.android.ugc.aweme.im.business.assistenthelper.model.ws.PushAssistantMsgResponse;
import com.ss.android.ugc.aweme.im.business.assistenthelper.model.ws.QuickReplyRecommendGetRequest;
import com.ss.android.ugc.aweme.im.business.assistenthelper.model.ws.QuickReplyRecommendGetResponse;
import com.ss.android.ugc.aweme.im.business.assistenthelper.model.ws.Request;
import com.ss.android.ugc.aweme.im.business.assistenthelper.model.ws.ResponseBody;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.RecommendQuickReply;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.SuggestMsg;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14uv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20459814uv implements InterfaceC20352914dg {
    public static final C20459814uv a = new C20459814uv();
    public static boolean b;
    public static int c;

    @Override // X.InterfaceC20352914dg
    public void onLogConnectEvent(String str) {
        C1856470yIk.onLogConnectEvent(this, str);
    }

    @Override // X.InterfaceC20352914dg
    public final void LJIIJJI(C1354600lFH stateInfo) {
        Intrinsics.checkNotNullParameter(stateInfo, "stateInfo");
    }

    @JvmStatic
    public static final void LIZ(long j, String inputText) {
        Intrinsics.checkNotNullParameter(inputText, "inputText");
        if (j <= 0) {
            return;
        }
        QuickReplyRecommendGetRequest.Builder builder = new QuickReplyRecommendGetRequest.Builder();
        builder.input(inputText);
        builder.user_id(Long.valueOf(j));
        builder.commerce_id(Long.valueOf(C568800MCl.LIZLLL()));
        LIZJ(null, builder.build(), 1);
    }

    @Override // X.InterfaceC20352914dg
    public final void LJ(WsChannelMsg channelMsg, TraceStruct traceStruct) {
        ResponseBody responseBodyDecode;
        List<SuggestMsg> listEmptyList;
        Long l;
        List<RecommendQuickReply> listEmptyList2;
        Long l2;
        List<SuggestMsg> listEmptyList3;
        String string;
        Intrinsics.checkNotNullParameter(channelMsg, "channelMsg");
        Intrinsics.checkNotNullParameter(traceStruct, "traceStruct");
        if (channelMsg.getService() == 33554629 && channelMsg.getMethod() == 1) {
            if (!C568800MCl.LJ()) {
                IMLog.LIZJ("Not logged in");
                return;
            }
            String string2 = null;
            try {
                responseBodyDecode = ResponseBody.ADAPTER.decode(channelMsg.getPayload());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.assistenthelper.fra.ims24", "orec3ms", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
                responseBodyDecode = null;
            }
            IMLog.i("AAAABBBB body=" + responseBodyDecode);
            if (responseBodyDecode == null) {
                return;
            }
            PushAssistantMsgResponse pushAssistantMsgResponse = responseBodyDecode.push_assistant_msg_response;
            if (pushAssistantMsgResponse != null) {
                listEmptyList = pushAssistantMsgResponse.contents;
                l = pushAssistantMsgResponse.recommend_id;
            } else {
                listEmptyList = null;
                l = null;
            }
            QuickReplyRecommendGetResponse quickReplyRecommendGetResponse = responseBodyDecode.quick_reply_recommend_get_response;
            if (quickReplyRecommendGetResponse != null) {
                listEmptyList2 = quickReplyRecommendGetResponse.reply_list;
            } else {
                listEmptyList2 = null;
            }
            if (pushAssistantMsgResponse == null || (l2 = pushAssistantMsgResponse.user_id) == null) {
                if (quickReplyRecommendGetResponse != null) {
                    l2 = quickReplyRecommendGetResponse.user_id;
                } else {
                    l2 = null;
                }
            }
            if (listEmptyList == null) {
                listEmptyList3 = CollectionsKt__CollectionsKt.emptyList();
            } else {
                listEmptyList3 = listEmptyList;
            }
            if (l2 != null) {
                string = l2.toString();
            } else {
                string = null;
            }
            EventBusWrapper.post(new C1713250uZk(listEmptyList3, l, string, true));
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (l2 != null) {
                string2 = l2.toString();
            }
            if (listEmptyList2 == null) {
                listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
            }
            EventBusWrapper.post(new C1713300uZp(l, string2, listEmptyList, listEmptyList2));
        }
    }

    public static void LIZJ(ManipulateAssistantMsgRequest manipulateAssistantMsgRequest, QuickReplyRecommendGetRequest quickReplyRecommendGetRequest, int i) {
        CMD cmd;
        if ((i & 1) != 0) {
            manipulateAssistantMsgRequest = null;
        }
        if ((i & 2) != 0) {
            quickReplyRecommendGetRequest = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AAAABBBB sendMsg manipulateAssistantMsgRequest=");
        sb.append(manipulateAssistantMsgRequest);
        sb.append("  quickReplyRecommendGetRequest=");
        sb.append(quickReplyRecommendGetRequest);
        IMLog.i(StringBuilderCache.release(sb));
        if (b) {
            if (manipulateAssistantMsgRequest != null) {
                cmd = CMD.ManipulateAssistantMsg;
            } else if (quickReplyRecommendGetRequest != null) {
                cmd = CMD.QuickReplyRecommendGet;
            } else {
                C559630LqQ.LJI(new IllegalArgumentException("Empty message"), false, false, 14);
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("manipulateAssistantMsgRequest=");
            sb2.append(manipulateAssistantMsgRequest);
            IMLog.i(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("quickReplyRecommendGetRequest=");
            sb3.append(quickReplyRecommendGetRequest);
            IMLog.i(StringBuilderCache.release(sb3));
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            InterfaceC20440714rq frontier = platformAbility.getFrontier();
            platformAbility.getFrontier().getLastConnectedUrl();
            ProtoAdapter<Request> protoAdapter = Request.ADAPTER;
            Request.Builder builder = new Request.Builder();
            builder.cmd(cmd);
            builder.manipulate_assistant_msg_request(manipulateAssistantMsgRequest);
            builder.quick_reply_recommend_get_request(quickReplyRecommendGetRequest);
            frontier.sendMsgAsync(new C1DF5(33554629, 0L, 1, protoAdapter.encode(builder.build()), "pb", null, null));
        }
    }

    @JvmStatic
    public static final void LIZIZ(SuggestMsg suggestMsg, String action, long j, Long l) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(suggestMsg, "suggestMsg");
        Intrinsics.checkNotNullParameter(action, "action");
        ManipulateAssistantMsgRequest.Builder builder = new ManipulateAssistantMsgRequest.Builder();
        builder.msg(suggestMsg);
        builder.message_type(action);
        builder.user_id(Long.valueOf(j));
        builder.commerce_id(Long.valueOf(C568800MCl.LIZLLL()));
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        builder.recommend_id(Long.valueOf(jLongValue));
        LIZJ(builder.build(), null, 2);
    }
}
