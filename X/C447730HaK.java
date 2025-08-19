package X;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.model.PushCommonConfiguration;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.push.settings.LocalFrequencySettings;
import com.bytedance.push.third.PushChannelHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HaK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C447730HaK {
    public final InterfaceC447370HZk LIZ;
    public volatile boolean LIZIZ;
    public volatile AtomicBoolean LIZJ = new AtomicBoolean(false);

    public C447730HaK(InterfaceC447370HZk interfaceC447370HZk) {
        this.LIZ = interfaceC447370HZk;
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x034c A[Catch: all -> 0x0385, TryCatch #1 {, blocks: (B:4:0x0006, B:8:0x0031, B:12:0x00f6, B:13:0x0116, B:15:0x0143, B:17:0x014b, B:19:0x0153, B:21:0x015b, B:23:0x0161, B:35:0x017c, B:37:0x01a6, B:39:0x01ac, B:41:0x01b2, B:43:0x01bc, B:44:0x01d0, B:46:0x01da, B:81:0x033c, B:83:0x034c, B:84:0x0353, B:32:0x0176, B:25:0x0167), top: B:93:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0380  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LIZJ(boolean r24) {
        /*
            Method dump skipped, instructions count: 904
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C447730HaK.LIZJ(boolean):void");
    }

    public final void LIZLLL(Context context, String str, boolean z) {
        C0HIB c0hib = (C0HIB) C0HKM.LIZ(C0HIB.class);
        if (c0hib != null) {
            c0hib.LJIJ();
        }
        boolean zLJII = PushChannelHelper.LJIIJJI(context).LJII(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryRegisterServerPush ");
        sb.append(str);
        sb.append(" hasSupport = ");
        sb.append(zLJII);
        C0HZA.LJI("Start", StringBuilderCache.release(sb));
        boolean z2 = false;
        if (z && !zLJII) {
            C0HZB.LIZIZ().getClass();
            str = C0HZB.LIZJ().LLLLJ();
            if (!PushChannelHelper.LJIIJJI(context).LJII(str)) {
                C0HZ3.LJIIZILJ().LJFF(str, false);
                if (c0hib != null) {
                    c0hib.LJJIFFI();
                    return;
                }
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("tryRegisterAllSelectedPush: the senders = ");
        sb2.append(str);
        C0HZA.LJI("Start", StringBuilderCache.release(sb2));
        if (z && zLJII) {
            z2 = true;
        }
        C0HZ5.LJI(str, z2);
        if (c0hib != null) {
            c0hib.LJJIFFI();
        }
        C0HZ3.LJIIZILJ().LJFF(str, ((C0HZ2) this.LIZ).LIZIZ(context));
    }

    public final void LIZ(Context context, int i, int i2, String str, String str2) {
        C0HZ3.LJIIZILJ().LJIJI(i, i2, str, str2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request UPDATE_SENDER_URL failed: ");
        sb.append(str2);
        C0HZA.LJ("Start", StringBuilderCache.release(sb));
        PushCommonConfiguration pushCommonConfiguration = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration();
        if (i == 301) {
            if (pushCommonConfiguration.mIsDebugMode && pushCommonConfiguration.mIPushCommonConfiguration.enableExceptionInDebugModeWhenFatalError()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("error when request /cloudpush/update_sender/ , please check whether to configure TLB, url is ");
                sb2.append(C441060HBd.LIZ("/cloudpush/update_sender/"));
                throw new RuntimeException(StringBuilderCache.release(sb2));
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("error when request /cloudpush/update_sender/ , please check whether to configure TLB, url is ");
            sb3.append(C441060HBd.LIZ("/cloudpush/update_sender/"));
            C0HZA.LJ("UpdateSenderTask", StringBuilderCache.release(sb3));
        }
        if (this.LIZJ.compareAndSet(false, true)) {
            C0HZB.LIZIZ().getClass();
            LIZLLL(context, C0HZB.LIZJ().LLLLJ(), false);
        }
    }

    public final void LIZIZ(String str, Application application, String str2, String str3, String str4, String str5, String str6, String str7) {
        if (TextUtils.isEmpty(str)) {
            LIZ(application, 304, -1, null, str);
            return;
        }
        JSONObject jSONObject = new JSONObject(str);
        if (!TextUtils.equals("success", jSONObject.optString("message"))) {
            LIZ(application, 302, -1, null, str);
            return;
        }
        C0HZ3 c0hz3 = C0HZ3.LJIJJLI;
        jSONObject.optJSONObject("frontier_setting");
        c0hz3.getClass();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("channels");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                try {
                    JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                    String strOptString = jSONObject2.optString("id");
                    String strOptString2 = jSONObject2.optString("name");
                    if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                        arrayList.add(new C449400Hd1(jSONObject2));
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.pus.ta.UpdateSenderTask", "parseChannels", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            C0HZ3.LJIJJLI.LJIIIZ().getClass();
            if (!CollectionUtils.isEmpty(arrayList)) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C449400Hd1 c449400Hd1 = (C449400Hd1) it.next();
                    if (c449400Hd1 != null) {
                        try {
                            if (c449400Hd1.LIZIZ) {
                                C447860HaX.LIZ.LIZLLL(application, c449400Hd1);
                            } else if (!TextUtils.equals(c449400Hd1.LIZJ, "push")) {
                                C447860HaX.LIZ.LIZIZ(application, c449400Hd1);
                            }
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.pus.no.NotificationServiceImpl", "createChannels", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                    }
                }
            }
        }
        String strOptString3 = jSONObject.optString("allow_push_list");
        if (TextUtils.isEmpty(strOptString3)) {
            LIZ(application, 303, -1, null, str);
            return;
        }
        LocalFrequencySettings localFrequencySettings = (LocalFrequencySettings) C0HTK.LIZ(application, LocalFrequencySettings.class);
        localFrequencySettings.LLII(ToolUtils.LJFF());
        localFrequencySettings.LLJLLL(str3);
        localFrequencySettings.LJZ(str4);
        localFrequencySettings.LJLZ(str5);
        localFrequencySettings.LJJZ(str6);
        localFrequencySettings.LJJJJ(str2);
        localFrequencySettings.LJJJJI(str7);
        try {
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.b.pus.ta.UpdateSenderTask", "pares1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
        }
        if (new JSONArray(strOptString3).length() <= 0) {
            LIZ(application, 303, -1, null, str);
        } else {
            C0HZ3.LJIIZILJ().LJII();
        }
        this.LIZJ.set(true);
        LIZLLL(C0HAY.LIZ, strOptString3, true);
    }
}
