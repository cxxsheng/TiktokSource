package X;

import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wqe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1800610wqe {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final BdpAppContext appContext, final String stage, final String str, final String str2, final String str3) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(stage, "stage");
        ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).executeCPU(new Runnable() { // from class: X.0IYx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BdpAppEvent.Builder builder = BdpAppEvent.builder("mp_request_open_auth", appContext.getAppInfo().getSchemeInfo(), null);
                builder.kv("callback_stage", stage);
                builder.kv("auth_stage", str);
                builder.kv("error_code", str2);
                builder.kv("error_msg", str3);
                builder.flush();
            }
        });
    }

    public static void LIZJ(final int i, final int i2, final BdpAppContext appContext, final List list, final List list2) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).executeCPU(new Runnable() { // from class: X.0x3l
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strJoinToString$default;
                String strJoinToString$default2;
                String strJoinToString$default3 = null;
                BdpAppEvent.Builder builder = BdpAppEvent.builder("aweme_auth_result", appContext.getAppInfo().getSchemeInfo(), null);
                builder.kv("params_for_special", "uc_login");
                builder.kv("enter_method", "inside");
                builder.kv("panel_type", "half");
                String appName = BdpAppInfoUtil.getInstance().getAppName();
                Intrinsics.checkNotNullExpressionValue(appName, "getInstance().appName");
                String lowerCase = appName.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                builder.kv("auth_source", lowerCase);
                builder.kv("client_key", appContext.getAppInfo().getAppId());
                builder.kv("client_app_type", "2");
                builder.kv("show_order", 1);
                List<String> list3 = list;
                if (list3 != null) {
                    strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list3, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                } else {
                    strJoinToString$default = null;
                }
                builder.kv("auth_info_all", strJoinToString$default);
                List<String> list4 = list;
                if (list4 != null) {
                    strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(list4, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                } else {
                    strJoinToString$default2 = null;
                }
                builder.kv("auth_info_show", strJoinToString$default2);
                List<String> list5 = list2;
                if (list5 != null) {
                    strJoinToString$default3 = CollectionsKt___CollectionsKt.joinToString$default(list5, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                }
                builder.kv("auth_info_select", strJoinToString$default3);
                builder.kv("error_code", Integer.valueOf(i2));
                builder.kv("status", Integer.valueOf(i));
                builder.kv("is_bdp_union_op_auth", "0");
                builder.flush();
            }
        });
    }
}
