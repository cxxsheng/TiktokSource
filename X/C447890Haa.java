package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ThreadPlus;
import com.bytedance.common.push.interfaze.IAccountService;
import com.bytedance.push.PushBody;
import com.bytedance.push.notification.PushMsgHandler;
import com.bytedance.push.settings.LocalFrequencySettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Haa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C447890Haa {
    public final InterfaceC448910HcE LIZ;

    public C447890Haa(InterfaceC448910HcE interfaceC448910HcE) {
        this.LIZ = interfaceC448910HcE;
    }

    public static List LIZIZ(Context context) {
        long millis = TimeUnit.DAYS.toMillis(1L);
        ArrayList arrayList = new ArrayList();
        List<C447880HaZ> listLLIIII = ((LocalFrequencySettings) C0HTK.LIZ(context, LocalFrequencySettings.class)).LLIIII();
        long jLJFF = ToolUtils.LJFF();
        if (listLLIIII != null) {
            for (C447880HaZ c447880HaZ : listLLIIII) {
                if (c447880HaZ != null && c447880HaZ.LIZJ + millis > jLJFF) {
                    arrayList.add(c447880HaZ);
                }
            }
        }
        return arrayList;
    }

    public void onRevokeEvent(final PushBody pushBody, final PushBody pushBody2, final int i, final int i2) {
        ThreadPlus.submitRunnable(new Runnable() { // from class: X.0Haf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                long j;
                Object obj;
                String str;
                Object obj2;
                C0HBU c0hbu = (C0HBU) C0HKM.LIZ(C0HBU.class);
                IAccountService iAccountService = (IAccountService) C0HKM.LIZ(IAccountService.class);
                if (c0hbu != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        PushBody pushBody3 = pushBody;
                        if (pushBody3 != null) {
                            j = pushBody3.b;
                        } else {
                            PushBody pushBody4 = pushBody2;
                            if (pushBody4 != null) {
                                j = pushBody4.u;
                            } else {
                                j = 0;
                            }
                        }
                        jSONObject.put("from_rule_id", j);
                        jSONObject.put("to_rule_id", "");
                        jSONObject.put("from_push_channel", i);
                        jSONObject.put("to_push_channel", i2);
                        jSONObject.put("withdraw_type", 1);
                        PushBody pushBody5 = pushBody;
                        if (pushBody5 != null) {
                            obj = pushBody5.d;
                        } else {
                            obj = 0;
                        }
                        jSONObject.put("from_group_id", obj);
                        jSONObject.put("user_id", iAccountService.getSecUid());
                        PushBody pushBody6 = pushBody;
                        String str2 = "0";
                        if (pushBody6 == null) {
                            str = "0";
                        } else {
                            str = pushBody6.f;
                        }
                        if (!PushMsgHandler.LJI(str)) {
                            obj2 = "0";
                        } else {
                            obj2 = ProfileManager.VERSION;
                        }
                        jSONObject.put("is_self", obj2);
                        if (!TextUtils.isEmpty(iAccountService.getSecUid())) {
                            str2 = ProfileManager.VERSION;
                        }
                        jSONObject.put("is_login", str2);
                        C0HZ3.LJIJJLI.LIZJ().getClass();
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.pus.no.MsgRevoker$2", "ru", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    c0hbu.onEventV3("push_withdraw", jSONObject);
                }
            }
        });
    }

    public static void LIZ(Context context, PushBody pushBody, List list, int i) {
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            C447880HaZ c447880HaZ = (C447880HaZ) it.next();
            if (c447880HaZ != null && c447880HaZ.LIZIZ == pushBody.u) {
                return;
            }
        }
        C447880HaZ c447880HaZ2 = new C447880HaZ();
        c447880HaZ2.LIZ = pushBody.b;
        c447880HaZ2.LIZIZ = pushBody.u;
        c447880HaZ2.LIZLLL = i;
        c447880HaZ2.LIZJ = ToolUtils.LJFF();
        ((ArrayList) list).add(c447880HaZ2);
        ((LocalFrequencySettings) C0HTK.LIZ(context, LocalFrequencySettings.class)).LLLJ(list);
    }
}
