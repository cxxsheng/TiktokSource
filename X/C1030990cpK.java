package X;

import android.content.Context;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.enterprise.bridge.bullet.LeavePhoneNumberApi;
import com.ss.android.ugc.aweme.enterprise.bridge.bullet.LeavePhoneNumberResponse;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.service.IExternalMessageService;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0cpK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1030990cpK {
    public static void LIZIZ(final String toUid, Map apiFieldMap, String sendJson, final String phoneMask, final InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(toUid, "toUid");
        Intrinsics.checkNotNullParameter(apiFieldMap, "apiFieldMap");
        Intrinsics.checkNotNullParameter(sendJson, "sendJson");
        Intrinsics.checkNotNullParameter(phoneMask, "phoneMask");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        LeavePhoneNumberApi.RealApi realApi = LeavePhoneNumberApi.LIZ;
        apiFieldMap.put("api", "get_phone_leads");
        apiFieldMap.put("value", sendJson);
        LeavePhoneNumberApi.LIZ.leavePhoneNumber(apiFieldMap).continueWith((Continuation<LeavePhoneNumberResponse, TContinuationResult>) new Continuation<LeavePhoneNumberResponse, Object>() { // from class: X.0doS
            @Override // bolts.Continuation
            public final Object then(Task<LeavePhoneNumberResponse> task) throws JSONException {
                String statusMsg;
                String statusMsg2;
                IExternalMessageService messageService;
                if (task != null && !task.isCancelled() && !task.isFaulted()) {
                    LeavePhoneNumberResponse result = task.getResult();
                    if (result != null && result.getStatusCode() == 0) {
                        String toUid2 = toUid;
                        String phoneMask2 = phoneMask;
                        InterfaceC537170KvI iReturn2 = iReturn;
                        Intrinsics.checkNotNullParameter(toUid2, "toUid");
                        Intrinsics.checkNotNullParameter(phoneMask2, "phoneMask");
                        Intrinsics.checkNotNullParameter(iReturn2, "iReturn");
                        IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
                        if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (messageService = iIMServiceCreateIIMServicebyMonsterPlugin.getMessageService()) != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(AppContextManager.INSTANCE.getApplicationContext().getResources().getString(R.string.__res_0x7f112bcc));
                            sb.append((char) 65306);
                            sb.append(phoneMask2);
                            messageService.LJIIZILJ(toUid2, StringBuilderCache.release(sb));
                        }
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("code", 1);
                        iReturn2.onSuccess(jSONObject);
                        return null;
                    }
                    LeavePhoneNumberResponse result2 = task.getResult();
                    if (result2 != null && (statusMsg = result2.getStatusMsg()) != null && StringUtilsKt.isNonNullOrEmpty(statusMsg)) {
                        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                        LeavePhoneNumberResponse result3 = task.getResult();
                        if (result3 != null) {
                            statusMsg2 = result3.getStatusMsg();
                        } else {
                            statusMsg2 = null;
                        }
                        DmtToast.makeNegativeToast(applicationContext, statusMsg2).show();
                        return null;
                    }
                    DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f112bc0).show();
                    return null;
                }
                DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f112bc0).show();
                return null;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    public static String LIZ(String str, String str2, String str3, String str4, String str5, int i) throws JSONException {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        if ((i & 16) != 0) {
            str5 = null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", str);
        jSONObject.put("phone", str2);
        jSONObject.put("phone_mask", str3);
        jSONObject.put("phone_token", str4);
        jSONObject.put("device_id", DeviceRegisterManager.getDeviceId());
        jSONObject.put("device_platform", "android");
        jSONObject.put("from", str5);
        jSONObject.put("app_type", 3);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("cmd", "cs_contact_card");
        jSONObject2.put("sub_cmd", "cs_contact_phone_card");
        jSONObject2.put(MiPushMessage.KEY_CONTENT, jSONObject);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }
}
