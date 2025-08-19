package X;

import android.os.Build;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferReceiveParams;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferSendParams;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AXP, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AXP {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(EventMapBuilder eventMapBuilder, TransferSendParams transferSendParams) {
        long jLJ = C1754620veT.LJ(transferSendParams.getConversationId());
        eventMapBuilder.appendParam("conversation_id", transferSendParams.getConversationId());
        if (jLJ > 0) {
            eventMapBuilder.appendParam("to_user_id", jLJ);
        }
    }

    public static void LIZIZ(String str, EventMapBuilder eventMapBuilder) {
        long jLJ = C1754620veT.LJ(str);
        eventMapBuilder.appendParam("conversation_id", str);
        if (jLJ > 0) {
            eventMapBuilder.appendParam("to_user_id", jLJ);
        }
    }

    public static void LJ(String conversationId, boolean z) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        EventMapBuilder eventMapBuilderLIZJ = LIZJ("babus", true);
        if (z) {
            str = "群转账";
        } else {
            str = "群收款";
        }
        eventMapBuilderLIZJ.appendParam("button_name", str);
        if (z) {
            str2 = "1200007749";
        } else {
            str2 = "1200001284";
        }
        eventMapBuilderLIZJ.appendParam("merchant_id", str2);
        LIZIZ(conversationId, eventMapBuilderLIZJ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("chat_money_pop_click", eventMapBuilderLIZJ.builder(), "com.ss.android.ugc.aweme.fund.transfer.utils.TransferLogger", "com.ss.android.ugc.aweme.fund.transfer.utils.TransferLogger", "logSplitBillPopClick", "(Ljava/lang/String;Z)V", "0");
    }

    public static void LJFF(String str, TransferSendParams transferSendParams) {
        EventMapBuilder eventMapBuilderLIZJ = LIZJ(transferSendParams.getTeaSource(), transferSendParams.isGroupChat());
        LIZ(eventMapBuilderLIZJ, transferSendParams);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderLIZJ.builder(), "com.ss.android.ugc.aweme.fund.transfer.utils.TransferLogger", "com.ss.android.ugc.aweme.fund.transfer.utils.TransferLogger", "logTransfer", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/fund/transfer/model/TransferSendParams;)V", "0");
    }

    public static void LJIIIIZZ(int i, TransferReceiveParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        EventMapBuilder eventMapBuilderLIZJ = LIZJ(params.getTeaSource(), params.isGroupChat());
        LIZIZ(params.getConversationId(), eventMapBuilderLIZJ);
        eventMapBuilderLIZJ.appendParam("is_owner", params.getUserType(params.isGroupChat()));
        eventMapBuilderLIZJ.appendParam("status", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("wallet_im_transfer_accounts_detail_show", eventMapBuilderLIZJ.builder(), "com.ss.android.ugc.aweme.fund.transfer.utils.TransferLogger", "com.ss.android.ugc.aweme.fund.transfer.utils.TransferLogger", "logTransferReceivePageShow", "(ILcom/ss/android/ugc/aweme/fund/transfer/model/TransferReceiveParams;)V", "0");
    }

    public static void LJIIJ(String buttonName, TransferReceiveParams params) {
        Intrinsics.checkNotNullParameter(buttonName, "buttonName");
        Intrinsics.checkNotNullParameter(params, "params");
        EventMapBuilder eventMapBuilderLIZJ = LIZJ(params.getTeaSource(), params.isGroupChat());
        LIZIZ(params.getConversationId(), eventMapBuilderLIZJ);
        eventMapBuilderLIZJ.appendParam("button_name", buttonName);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("wallet_im_transfer_accounts_detail_refund_pop_click", eventMapBuilderLIZJ.builder(), "com.ss.android.ugc.aweme.fund.transfer.utils.TransferLogger", "com.ss.android.ugc.aweme.fund.transfer.utils.TransferLogger", "logTransferRefundPopClick", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/fund/transfer/model/TransferReceiveParams;)V", "0");
    }

    public static void LJIIL(String buttonName, TransferSendParams params) {
        Intrinsics.checkNotNullParameter(buttonName, "buttonName");
        Intrinsics.checkNotNullParameter(params, "params");
        EventMapBuilder eventMapBuilderLIZJ = LIZJ(params.getTeaSource(), params.isGroupChat());
        LIZ(eventMapBuilderLIZJ, params);
        eventMapBuilderLIZJ.appendParam("button_name", buttonName);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("wallet_im_transfer_accounts_page_click", eventMapBuilderLIZJ.builder(), "com.ss.android.ugc.aweme.fund.transfer.utils.TransferLogger", "com.ss.android.ugc.aweme.fund.transfer.utils.TransferLogger", "logTransferSendClick", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/fund/transfer/model/TransferSendParams;)V", "0");
    }

    public static void LJIILJJIL(String str, TransferSendParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        EventMapBuilder eventMapBuilderLIZJ = LIZJ(params.getTeaSource(), params.isGroupChat());
        LIZ(eventMapBuilderLIZJ, params);
        if (str == null) {
            str = "";
        }
        eventMapBuilderLIZJ.appendParam("msg", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("wallet_im_transfer_accounts_page_pop_show", eventMapBuilderLIZJ.builder(), "com.ss.android.ugc.aweme.fund.transfer.utils.TransferLogger", "com.ss.android.ugc.aweme.fund.transfer.utils.TransferLogger", "logTransferSendPopShow", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/fund/transfer/model/TransferSendParams;)V", "0");
    }

    public static EventMapBuilder LIZJ(String str, boolean z) {
        String str2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("merchant_id", "1200007749");
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        eventMapBuilderNewBuilder.appendParam("aid", String.valueOf(appContextManager.getAppId()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Android");
        sb.append(Build.VERSION.RELEASE);
        eventMapBuilderNewBuilder.appendParam("os_name", StringBuilderCache.release(sb));
        eventMapBuilderNewBuilder.appendParam("app_platform", "native");
        eventMapBuilderNewBuilder.appendParam("params_for_special", "tppp");
        eventMapBuilderNewBuilder.appendParam("tea_source", str);
        if (z) {
            str2 = "group";
        } else {
            str2 = "private";
        }
        eventMapBuilderNewBuilder.appendParam("chat_type", str2);
        eventMapBuilderNewBuilder.appendParam(Constants.EXTRA_KEY_APP_VERSION, appContextManager.getBussinessVersionCode());
        eventMapBuilderNewBuilder.appendParam("redpacket_product_type", "转账");
        return eventMapBuilderNewBuilder;
    }

    public static void LJIIJJI(String status, String action, TransferSendParams params) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(params, "params");
        EventMapBuilder eventMapBuilderLIZJ = LIZJ(params.getTeaSource(), params.isGroupChat());
        LIZ(eventMapBuilderLIZJ, params);
        eventMapBuilderLIZJ.appendParam("status", status);
        eventMapBuilderLIZJ.appendParam("action", action);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("wallet_im_transfer_accounts_result", eventMapBuilderLIZJ.builder(), "com.ss.android.ugc.aweme.fund.transfer.utils.TransferLogger", "com.ss.android.ugc.aweme.fund.transfer.utils.TransferLogger", "logTransferResult", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/fund/transfer/model/TransferSendParams;)V", "0");
    }

    public static void LJIILIIL(String str, String str2, TransferSendParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        EventMapBuilder eventMapBuilderLIZJ = LIZJ(params.getTeaSource(), params.isGroupChat());
        LIZ(eventMapBuilderLIZJ, params);
        if (str == null) {
            str = "";
        }
        eventMapBuilderLIZJ.appendParam("msg", str);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderLIZJ.appendParam("button_name", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("wallet_im_transfer_accounts_page_pop_click", eventMapBuilderLIZJ.builder(), "com.ss.android.ugc.aweme.fund.transfer.utils.TransferLogger", "com.ss.android.ugc.aweme.fund.transfer.utils.TransferLogger", "logTransferSendPopClick", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/fund/transfer/model/TransferSendParams;)V", "0");
    }

    public static void LJI(String event, TransferReceiveParams logData, Map map) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(logData, "logData");
        EventMapBuilder eventMapBuilderLIZJ = LIZJ(logData.getTeaSource(), logData.isGroupChat());
        LIZIZ(logData.getConversationId(), eventMapBuilderLIZJ);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                eventMapBuilderLIZJ.appendParam((String) entry.getKey(), entry.getValue());
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(event, eventMapBuilderLIZJ.builder(), "com.ss.android.ugc.aweme.fund.transfer.utils.TransferLogger", "com.ss.android.ugc.aweme.fund.transfer.utils.TransferLogger", "logTransferReceiveEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/fund/transfer/model/TransferReceiveParams;Ljava/util/Map;)V", "0");
    }

    public static void LJII(int i, String buttonName, TransferReceiveParams params) {
        Intrinsics.checkNotNullParameter(buttonName, "buttonName");
        Intrinsics.checkNotNullParameter(params, "params");
        EventMapBuilder eventMapBuilderLIZJ = LIZJ(params.getTeaSource(), params.isGroupChat());
        LIZIZ(params.getConversationId(), eventMapBuilderLIZJ);
        eventMapBuilderLIZJ.appendParam("is_owner", params.getUserType(params.isGroupChat()));
        eventMapBuilderLIZJ.appendParam("button_name", buttonName);
        eventMapBuilderLIZJ.appendParam("status", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("wallet_im_transfer_accounts_detail_click", eventMapBuilderLIZJ.builder(), "com.ss.android.ugc.aweme.fund.transfer.utils.TransferLogger", "com.ss.android.ugc.aweme.fund.transfer.utils.TransferLogger", "logTransferReceivePageClick", "(ILjava/lang/String;Lcom/ss/android/ugc/aweme/fund/transfer/model/TransferReceiveParams;)V", "0");
    }

    public static void LIZLLL(String conversationId, String teaSource, String errorMsg, boolean z) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(teaSource, "teaSource");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        EventMapBuilder eventMapBuilderLIZJ = LIZJ(teaSource, z);
        LIZIZ(conversationId, eventMapBuilderLIZJ);
        eventMapBuilderLIZJ.appendParam("text", errorMsg);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("wallet_rd_transfer_send_error", eventMapBuilderLIZJ.builder(), "com.ss.android.ugc.aweme.fund.transfer.utils.TransferLogger", "com.ss.android.ugc.aweme.fund.transfer.utils.TransferLogger", "logSendTransferError", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "0");
    }

    public static void LJIIIZ(int i, String str, TransferReceiveParams params, int i2) {
        String str2;
        Intrinsics.checkNotNullParameter(params, "params");
        EventMapBuilder eventMapBuilderLIZJ = LIZJ(params.getTeaSource(), params.isGroupChat());
        LIZIZ(params.getConversationId(), eventMapBuilderLIZJ);
        eventMapBuilderLIZJ.appendParam("result", i);
        if (str == null) {
            str = "";
        }
        eventMapBuilderLIZJ.appendParam("bizcode", str);
        if (i2 == 1) {
            str2 = "receive";
        } else {
            str2 = "refund";
        }
        eventMapBuilderLIZJ.appendParam("action", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("wallet_im_transfer_accounts_detail_success", eventMapBuilderLIZJ.builder(), "com.ss.android.ugc.aweme.fund.transfer.utils.TransferLogger", "com.ss.android.ugc.aweme.fund.transfer.utils.TransferLogger", "logTransferReceiveSuccess", "(ILjava/lang/String;Lcom/ss/android/ugc/aweme/fund/transfer/model/TransferReceiveParams;I)V", "0");
    }
}
