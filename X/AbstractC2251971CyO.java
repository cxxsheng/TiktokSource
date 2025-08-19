package X;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.xrsdk.api.ab.IXrtcAbService;
import com.bytedance.android.xrsdk.api.sdk.IXrRingToneService;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.service.INotificationManager;
import com.ss.android.ugc.aweme.im.service.experiment.ImPushOrVibrateExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.ImSettingMessageAndCallOpt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.setting.ab.IMOfflinePushShowDetailAb;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.AFLambdaS449S0000000_36;
import kotlin.jvm.internal.ALambdaS321S0300000_48;
import kotlin.jvm.internal.ALambdaS623S0200000_48;
import kotlin.jvm.internal.ALambdaS984S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CyO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public abstract class AbstractC2251971CyO {
    public final InterfaceC2252021CyT LIZ;
    public final LinkedHashMap<String, C2251991CyQ> LIZIZ;

    public abstract void LIZ(String str, boolean z);

    public static boolean LIZJ() {
        if (!((Boolean) ImSettingMessageAndCallOpt.LIZ.getValue()).booleanValue()) {
            return false;
        }
        return C776902tw.LIZ;
    }

    public AbstractC2251971CyO(C2252001CyR host) {
        Intrinsics.checkNotNullParameter(host, "host");
        this.LIZ = host;
        this.LIZIZ = new LinkedHashMap<>();
    }

    public final C2251991CyQ LJ(String str) {
        C2251991CyQ c2251991CyQ = this.LIZIZ.get(str);
        if (c2251991CyQ != null) {
            return c2251991CyQ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tag:");
        sb.append(str);
        sb.append(" is not found in imCallPushItemMap");
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    public final void LIZIZ(Context context) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        IMLog.i("call onInit");
        LinkedHashMap<String, C2251991CyQ> linkedHashMap = this.LIZIZ;
        String string = context.getString(R.string.__res_0x7f117d15);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        linkedHashMap.put("im_push", new C2251991CyQ(string, null, null, new ALambdaS984S0100000_48(this, 17), 14));
        IMOfflinePushShowDetailAb iMOfflinePushShowDetailAb = IMOfflinePushShowDetailAb.a;
        if (iMOfflinePushShowDetailAb.LIZ()) {
            LinkedHashMap<String, C2251991CyQ> linkedHashMap2 = this.LIZIZ;
            String string2 = context.getString(R.string.__res_0x7f117d14);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            if (iMOfflinePushShowDetailAb.LIZ() && IMOfflinePushShowDetailAb.c == 0) {
                i = 1;
            } else {
                i = 0;
            }
            linkedHashMap2.put("im_msg_detail", new C2251991CyQ(string2, null, Integer.valueOf(i), new ALambdaS984S0100000_48(this, 18), 6));
        }
        if (((Number) ImPushOrVibrateExperiment.LIZ.getValue()).intValue() == 1) {
            LinkedHashMap<String, C2251991CyQ> linkedHashMap3 = this.LIZIZ;
            String string3 = context.getString(R.string.__res_0x7f117d17);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            linkedHashMap3.put("im_push_vibrate_mode", new C2251991CyQ(string3, null, 0, new ALambdaS984S0100000_48(this, 19), 6));
        }
        if (!PlatformAbility.LIZIZ.getAccount().LJI()) {
            LinkedHashMap<String, C2251991CyQ> linkedHashMap4 = this.LIZIZ;
            String string4 = context.getString(R.string.__res_0x7f117d18);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            linkedHashMap4.put("im_voip_push", new C2251991CyQ(string4, null, 0, new ALambdaS623S0200000_48(this, context, 0), 6));
        }
        Hive.INSTANCE.getClass();
        IXrtcAbService iXrtcAbService = (IXrtcAbService) Hive.LIZIZ(IXrtcAbService.class);
        if (iXrtcAbService != null && iXrtcAbService.LIZ()) {
            LinkedHashMap<String, C2251991CyQ> linkedHashMap5 = this.LIZIZ;
            String string5 = context.getString(R.string.__res_0x7f117d19);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            linkedHashMap5.put("im_voip_ring_tone", new C2251991CyQ(string5, null, 0, AFLambdaS449S0000000_36.get$arr$(5), 2));
        }
    }

    public final void LIZLLL(Context context, PushSettings settings) {
        int iLLJL;
        boolean z;
        boolean z2;
        boolean z3;
        long jLongValue;
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(settings, "settings");
        IMLog.i("call onProcessPushSettings");
        INotificationManager iNotificationManagerLIZ = NotificationManager.LIZ();
        if (settings.q() > 1) {
            iLLJL = 0;
        } else {
            iLLJL = settings.LLJL();
        }
        iNotificationManagerLIZ.LJJIJIIJI(Integer.valueOf(iLLJL));
        if (settings.q() <= 1 && settings.LLJLILLLLZIIL() == 1) {
            z = true;
        } else {
            z = false;
        }
        iNotificationManagerLIZ.LJIILJJIL(z);
        if (settings.q() <= 1 && settings.LLJLIL() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        iNotificationManagerLIZ.LJJIJLIJ(z2);
        if (settings.LLJZ() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        iNotificationManagerLIZ.LJJIIZI(z3);
        iNotificationManagerLIZ.LJJI(settings.LLJLLL());
        C855730Xaq c855730Xaq = C855730Xaq.LIZJ;
        c855730Xaq.LIZLLL(settings.LLJL(), "im_msg_notification");
        c855730Xaq.LIZLLL(settings.LLJZIJLIL(), "voice_call_notification");
        c855730Xaq.LIZLLL(settings.LLJZ(), "im_push_vibrate_mode");
        LJ("im_push").LJ.setValue(Integer.valueOf(settings.LLJL()));
        C2251991CyQ c2251991CyQ = this.LIZIZ.get("im_voip_push");
        if (c2251991CyQ != null) {
            c2251991CyQ.LJ.setValue(Integer.valueOf(settings.LLJZIJLIL()));
        }
        C2251991CyQ c2251991CyQ2 = this.LIZIZ.get("im_push_vibrate_mode");
        if (c2251991CyQ2 != null) {
            c2251991CyQ2.LJ.setValue(Integer.valueOf(settings.LLJZ()));
        }
        C2251991CyQ c2251991CyQ3 = this.LIZIZ.get("im_voip_ring_tone");
        if (c2251991CyQ3 != null) {
            String strLLL = settings.LLL();
            Intrinsics.checkNotNullExpressionValue(strLLL, "getImVoipRingToneId(...)");
            Long lSafeToLong = IMExtKt.safeToLong(strLLL);
            if (lSafeToLong != null) {
                jLongValue = lSafeToLong.longValue();
            } else {
                jLongValue = 0;
            }
            Hive.INSTANCE.getClass();
            IXrRingToneService iXrRingToneService = (IXrRingToneService) Hive.LIZIZ(IXrRingToneService.class);
            if (iXrRingToneService != null) {
                iXrRingToneService.LIZIZ(jLongValue);
            }
            MutableLiveData<Integer> mutableLiveData = c2251991CyQ3.LJ;
            if (jLongValue > 0) {
                i = 1;
            } else {
                i = 0;
            }
            mutableLiveData.setValue(i);
        }
        int iLLJLLL = settings.LLJLLL();
        ALambdaS321S0300000_48 aLambdaS321S0300000_48 = new ALambdaS321S0300000_48(context, settings, this, 7);
        if (!TextUtils.isEmpty("im_urge_reply_push")) {
            if (iLLJLLL != 0 && iLLJLLL != 1) {
                this.LIZIZ.remove("im_urge_reply_push");
                return;
            }
            C2251991CyQ c2251991CyQ4 = this.LIZIZ.get("im_urge_reply_push");
            if (c2251991CyQ4 != null) {
                c2251991CyQ4.LJ.setValue(Integer.valueOf(iLLJLLL));
            } else {
                this.LIZIZ.put("im_urge_reply_push", aLambdaS321S0300000_48.invoke());
            }
        }
    }
}
