package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.ss.android.ugc.aweme.account.business.subaccount.CreateSubAccountDialog;
import com.ss.android.ugc.aweme.account.business.subaccount.CreateSubAccountHelper;
import com.ss.android.ugc.aweme.account.business.subaccount.DialogType;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.model.SubAccountCallbackType;
import com.ss.android.ugc.aweme.account.monitor.AccountTimeConsumingMonitor;
import com.ss.android.ugc.aweme.views.DmtLoadingDialog;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0VKA, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VKA extends AbsApiCall<CommonRequestResponse> {
    public final /* synthetic */ DmtLoadingDialog c;
    public final /* synthetic */ C795760V3j d;
    public final /* synthetic */ C0VKB e;
    public final /* synthetic */ Activity f;

    @Override // com.bytedance.sdk.account.api.call.AbsApiCall
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final void onResponse(CommonRequestResponse commonRequestResponse) {
        JSONObject jSONObject;
        C0X1W.LIZ(this.c);
        this.d.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create subaccount pre check data = ");
        if (commonRequestResponse != null) {
            jSONObject = commonRequestResponse.data;
        } else {
            jSONObject = null;
        }
        sb.append(jSONObject);
        AccountLog.LIZJ("CreateSubAccountHelper", StringBuilderCache.release(sb));
        if (commonRequestResponse != null && commonRequestResponse.success && commonRequestResponse.data.optBoolean("show_entrance")) {
            int iOptInt = commonRequestResponse.data.optInt("cant_register_reason", -1);
            String strOptString = commonRequestResponse.data.optString(MiPushMessage.KEY_DESC, "");
            if (iOptInt == -1) {
                Function2<SubAccountCallbackType, Map<String, ? extends Object>, Unit> function2 = this.e.LJFF;
                if (function2 != null) {
                    function2.invoke(SubAccountCallbackType.DIALOG_DISABLE, null);
                }
                this.d.LIZIZ();
                return;
            }
            CreateSubAccountHelper createSubAccountHelper = CreateSubAccountHelper.LIZ;
            Activity activity = this.f;
            C0VKB c0vkb = this.e;
            c0vkb.LIZ = iOptInt;
            Intrinsics.checkNotNull(strOptString);
            Intrinsics.checkNotNullParameter(strOptString, "<set-?>");
            c0vkb.LIZIZ = strOptString;
            createSubAccountHelper.getClass();
            DialogType.Companion.getClass();
            DialogType dialogTypeLIZ = C0VKH.LIZ(0);
            C0VKC c0vkc = new C0VKC(activity);
            c0vkc.LIZIZ = c0vkb.LJFF;
            c0vkc.LIZJ = new C0VKD(Integer.valueOf(c0vkb.LIZ), c0vkb.LIZIZ, c0vkb.LIZJ, Integer.valueOf(dialogTypeLIZ.getValue()), c0vkb.LIZLLL, c0vkb.LJ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new CreateSubAccountDialog(c0vkc.LIZ, c0vkc.LIZIZ, c0vkc.LIZJ));
            Lazy<AccountTimeConsumingMonitor> lazy = AccountTimeConsumingMonitor.LJI;
            C793460Uxh.LIZ().LJFF.LIZLLL("create_sub_account_dialog_show");
            return;
        }
        Function2<SubAccountCallbackType, Map<String, ? extends Object>, Unit> function22 = this.e.LJFF;
        if (function22 != null) {
            function22.invoke(SubAccountCallbackType.DIALOG_DISABLE, null);
        }
        this.d.LIZIZ();
    }

    public C0VKA(DmtLoadingDialog dmtLoadingDialog, C795760V3j c795760V3j, C0VKB c0vkb, Activity activity) {
        this.c = dmtLoadingDialog;
        this.d = c795760V3j;
        this.e = c0vkb;
        this.f = activity;
    }
}
