package Y;

import X.C0LWJ;
import X.C1351240l9r;
import X.C1866710yZG;
import X.InterfaceC2246511Cpa;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.router.SmartRouter;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.outshare.OutShareBackFlowCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.sdk.share.model.LocalVideoSharePackage;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class AObjectS304S0100000_13 implements Function1 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    public AObjectS304S0100000_13(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$0(AObjectS304S0100000_13 aObjectS304S0100000_13, Object obj) {
        C1351240l9r c1351240l9r = (C1351240l9r) aObjectS304S0100000_13.l0;
        int i = C1351240l9r.S;
        c1351240l9r.getClass();
        ((C0LWJ) obj).LIZ = c1351240l9r;
        return null;
    }

    public static final Object invoke$3(AObjectS304S0100000_13 aObjectS304S0100000_13, Object obj) {
        SmartRouter.buildRoute((Activity) aObjectS304S0100000_13.l0, (String) obj).open();
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS304S0100000_13 aObjectS304S0100000_13, Object obj) {
        LifecycleOwner lifecycleOwner;
        ComponentCallbacks2 componentCallbacks2 = (Activity) aObjectS304S0100000_13.l0;
        C0LWJ c0lwj = (C0LWJ) obj;
        if (componentCallbacks2 instanceof LifecycleOwner) {
            lifecycleOwner = (LifecycleOwner) componentCallbacks2;
        } else {
            ComponentCallbacks2 validTopActivity = ActivityStack.getValidTopActivity();
            if (validTopActivity instanceof LifecycleOwner) {
                lifecycleOwner = (LifecycleOwner) validTopActivity;
            } else {
                lifecycleOwner = null;
            }
        }
        c0lwj.LIZ = lifecycleOwner;
        return null;
    }

    public static final Object invoke$5(AObjectS304S0100000_13 aObjectS304S0100000_13, Object obj) {
        LifecycleOwner lifecycleOwner;
        ComponentCallbacks2 componentCallbacks2 = (Activity) aObjectS304S0100000_13.l0;
        C0LWJ c0lwj = (C0LWJ) obj;
        if (componentCallbacks2 instanceof LifecycleOwner) {
            lifecycleOwner = (LifecycleOwner) componentCallbacks2;
        } else {
            ComponentCallbacks2 validTopActivity = ActivityStack.getValidTopActivity();
            if (validTopActivity instanceof LifecycleOwner) {
                lifecycleOwner = (LifecycleOwner) validTopActivity;
            } else {
                lifecycleOwner = null;
            }
        }
        c0lwj.LIZ = lifecycleOwner;
        return null;
    }

    public static final Object invoke$2(AObjectS304S0100000_13 aObjectS304S0100000_13, Object obj) {
        String str = (String) obj;
        if (!TextUtils.isEmpty(str)) {
            IMLog.i("live as StoryVideoContent");
            ((BaseContent[]) aObjectS304S0100000_13.l0)[0] = StoryVideoContent.fromSharePackage(LocalVideoSharePackage.a.LIZ(str));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object invoke$1(AObjectS304S0100000_13 aObjectS304S0100000_13, Object obj) {
        String activityType;
        String singleChatFromUserId;
        String conversationId;
        String str;
        String schema;
        String strLIZ;
        String strLIZ2;
        String reflowChannel;
        String string;
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "view");
        String localExtValue = ((OutShareBackFlowCellLogic) aObjectS304S0100000_13.l0).getSplitData().LIZ.getLocalExtValue("l:mango_has_join_flag");
        if (localExtValue == null || !Boolean.parseBoolean(localExtValue)) {
            InterfaceC2246511Cpa experimentService = IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getExperimentService();
            SystemContent content = ((OutShareBackFlowCellLogic) aObjectS304S0100000_13.l0).getContent();
            String strLIZ3 = null;
            if (content != null) {
                activityType = content.getActivityType();
            } else {
                activityType = null;
            }
            Map<String, String> mapLIZLLL = experimentService.LIZLLL(activityType);
            Pair[] pairArr = new Pair[5];
            pairArr[0] = TuplesKt.to("chat_type", "private");
            SessionInfo sessionInfo = ((OutShareBackFlowCellLogic) aObjectS304S0100000_13.l0).getSessionInfo();
            if (sessionInfo != null) {
                singleChatFromUserId = sessionInfo.getSingleChatFromUserId();
            } else {
                singleChatFromUserId = null;
            }
            pairArr[1] = TuplesKt.to("to_user_id", singleChatFromUserId);
            SessionInfo sessionInfo2 = ((OutShareBackFlowCellLogic) aObjectS304S0100000_13.l0).getSessionInfo();
            if (sessionInfo2 != null) {
                conversationId = sessionInfo2.getConversationId();
            } else {
                conversationId = null;
            }
            pairArr[2] = TuplesKt.to("conversation_id", conversationId);
            if (mapLIZLLL != null) {
                str = mapLIZLLL.get("activity_name");
            } else {
                str = null;
            }
            pairArr[3] = TuplesKt.to("chat_game_type", str);
            pairArr[4] = TuplesKt.to("notice_type", "reflux_chat_notice");
            C1866710yZG.LJFF("chat_group_notice_click", MapsKt__MapsKt.mapOf(pairArr));
            SystemContent systemContent = (SystemContent) ((OutShareBackFlowCellLogic) aObjectS304S0100000_13.l0).getSplitData().LIZIZ;
            if (systemContent != null && (schema = systemContent.getSchema()) != null && (strLIZ = IMExtKt.LIZ(schema, "reflow_msg_id", ((OutShareBackFlowCellLogic) aObjectS304S0100000_13.l0).getSplitData().LIZ.getUuid())) != null && (strLIZ2 = IMExtKt.LIZ(strLIZ, "reflow_cid", ((OutShareBackFlowCellLogic) aObjectS304S0100000_13.l0).getSessionInfo().getConversationId())) != null) {
                SystemContent content2 = ((OutShareBackFlowCellLogic) aObjectS304S0100000_13.l0).getContent();
                if (content2 != null) {
                    reflowChannel = content2.getReflowChannel();
                } else {
                    reflowChannel = null;
                }
                String strLIZ4 = IMExtKt.LIZ(strLIZ2, "mango_reflow_channel", reflowChannel);
                if (strLIZ4 != null) {
                    Conversation conversation = ((OutShareBackFlowCellLogic) aObjectS304S0100000_13.l0).getConversation();
                    if (conversation != null) {
                        string = Long.valueOf(conversation.getConversationShortId()).toString();
                    } else {
                        string = null;
                    }
                    String strLIZ5 = IMExtKt.LIZ(strLIZ4, "reflow_short_cid", string);
                    if (strLIZ5 != null) {
                        Conversation conversation2 = ((OutShareBackFlowCellLogic) aObjectS304S0100000_13.l0).getConversation();
                        if (conversation2 != null) {
                            strLIZ3 = Integer.valueOf(conversation2.getConversationType()).toString();
                        }
                        strLIZ3 = IMExtKt.LIZ(strLIZ5, "reflow_conversation_type", strLIZ3);
                    }
                }
            }
            SmartRouter.buildRoute(view.getContext(), strLIZ3).open();
        }
        return Unit.INSTANCE;
    }
}
