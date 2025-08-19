package X;

import androidx.core.view.MotionEventCompat;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.utils.AVLog;

/* renamed from: X.0Oxy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C640750Oxy implements InterfaceC640760Oxz {
    public final /* synthetic */ C640670Oxq LIZ;

    public final void LIZIZ() {
        C640670Oxq c640670Oxq = this.LIZ;
        LiveCore liveCore = c640670Oxq.LJIILJJIL;
        if (liveCore != null) {
            liveCore.onInteractEvent(1, 0, new Object[0]);
            C641020OyP c641020OyP = c640670Oxq.LIZLLL;
            if (c641020OyP.LJL && c640670Oxq.LIZIZ.LIZJ == Config.MixStreamType.SERVER_MIX && c641020OyP.LJIIJJI == Config.Character.ANCHOR) {
                c640670Oxq.LJIILJJIL.setShouldAutoReconnect(false);
                c640670Oxq.LJIILJJIL.setEnableServerMix(true);
                AVLog.ioe("ServerMixOpt", "interactStart setShouldAutoReconnect false");
            }
        }
    }

    public C640750Oxy(C640670Oxq c640670Oxq) {
        this.LIZ = c640670Oxq;
    }

    public final void LIZ(Client client, String str, int i, Object... objArr) {
        int i2;
        String str2 = client.LLI().LJIIIZ().LJFF;
        Config.MixStreamType mixStreamType = client.getConfig().LJJIJIIJI;
        C640670Oxq c640670Oxq = this.LIZ;
        c640670Oxq.getClass();
        int i3 = 3;
        if (i != 12) {
            switch (i) {
                case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                    str.toString();
                    if (str.equals(str2) && c640670Oxq.LJIILJJIL != null) {
                        c640670Oxq.LJIILJJIL.onInteractEvent(10, 0, Integer.valueOf(((Integer) objArr[0]).intValue()), Float.valueOf(((Float) objArr[1]).floatValue()), Integer.valueOf(((Integer) objArr[2]).intValue()), Integer.valueOf(((Integer) objArr[3]).intValue()), Float.valueOf(((Float) objArr[4]).floatValue()), Integer.valueOf(((Integer) objArr[5]).intValue()));
                        break;
                    }
                    break;
                case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                    str.toString();
                    if (str.equals(str2) && c640670Oxq.LJIILJJIL != null) {
                        int iIntValue = ((Integer) objArr[0]).intValue();
                        int iIntValue2 = ((Integer) objArr[1]).intValue();
                        int iIntValue3 = ((Integer) objArr[2]).intValue();
                        int iIntValue4 = ((Integer) objArr[3]).intValue();
                        int iIntValue5 = ((Integer) objArr[4]).intValue();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("INTERACT_EVENT_STREAM_INFO_IN_MEETING width:");
                        sb.append(iIntValue);
                        sb.append(", height:");
                        sb.append(iIntValue2);
                        sb.append(", fps:");
                        sb.append(iIntValue3);
                        sb.append(", max_send_kbps:");
                        sb.append(iIntValue4);
                        sb.append(", min_send_kbps:");
                        sb.append(iIntValue5);
                        AVLog.iow("ServerMixOpt", StringBuilderCache.release(sb));
                        c640670Oxq.LJIILJJIL.onInteractEvent(11, 0, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue3), Integer.valueOf(iIntValue4), Integer.valueOf(iIntValue5));
                        break;
                    }
                    break;
                case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                    str.toString();
                    if (str.equals(str2) && c640670Oxq.LJIILJJIL != null) {
                        String str3 = (String) objArr[0];
                        String str4 = (String) objArr[1];
                        int iIntValue6 = ((Integer) objArr[2]).intValue();
                        int iIntValue7 = ((Integer) objArr[3]).intValue();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("INTERACT_EVENT_VIDEO_PUBLISH_STATE_CHANGED roomId:");
                        sb2.append(str3);
                        sb2.append(", uid:");
                        sb2.append(str4);
                        sb2.append(", state:");
                        sb2.append(iIntValue6);
                        sb2.append(", reason:");
                        sb2.append(iIntValue7);
                        AVLog.iow("ServerMixOpt", StringBuilderCache.release(sb2));
                        c640670Oxq.LJIILJJIL.onInteractEvent(12, 0, str3, str4, Integer.valueOf(iIntValue6), Integer.valueOf(iIntValue7));
                        break;
                    }
                    break;
                case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                    str.toString();
                    if (str.equals(str2) && c640670Oxq.LJIILJJIL != null) {
                        String str5 = (String) objArr[0];
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("INTERACT_EVENT_BUSINESS_ID_CHANGED businessId:");
                        sb3.append(str5);
                        AVLog.iow("ServerMixOpt", StringBuilderCache.release(sb3));
                        c640670Oxq.LJIILJJIL.onInteractEvent(13, 0, str5);
                        break;
                    }
                    break;
            }
            return;
        }
        if (!objArr[0].toString().equals(str2)) {
            return;
        }
        int iIntValue8 = ((Integer) objArr[1]).intValue();
        if (iIntValue8 != 1 && iIntValue8 != 2) {
            if (iIntValue8 != 3) {
                if (iIntValue8 != 4) {
                    i2 = 0;
                } else {
                    i2 = 3;
                }
            } else {
                i2 = 2;
            }
        } else {
            i2 = 1;
        }
        LiveCore liveCore = c640670Oxq.LJIILJJIL;
        if (liveCore == null) {
            return;
        }
        if (mixStreamType == Config.MixStreamType.CLIENT_MIX || mixStreamType == Config.MixStreamType.RTC_CLIENT_MIX) {
            i3 = 2;
        }
        liveCore.onInteractEvent(7, 0, Integer.valueOf(i3), Integer.valueOf(i2));
    }
}
