package X;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.WiredHeadsetConnectState;
import com.bytedance.android.livesdk.chatroom.model.WirelessHeadsetState;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PKn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C647340PKn {
    public static boolean LIZ;

    public static int LIZ(Context context, String str) {
        if (HeliosOptimize.shouldSkip(102608, context)) {
            return context.checkSelfPermission(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(102608, context, objArr)) {
            return context.checkSelfPermission(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(-1922741666));
        extraInfo.setHashTokenValue(-1922741666);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102608, "android/content/Context", "checkSelfPermission", context, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : context.checkSelfPermission(str);
    }

    public static final boolean LIZIZ() {
        if (!LIZLLL()) {
            return false;
        }
        return C289870BHq.LIZ("tt_live_sdk").getBoolean(LIZJ(), false);
    }

    public static final String LIZJ() {
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("live_echo_enabled_");
        sb.append(currentUserIdStr);
        return StringBuilderCache.release(sb);
    }

    public static final void LJIIIIZZ() {
        if (LIZ && LIZIZ()) {
            ToastUtil.centerToast(R.string.__res_0x7f11b163);
            MiddlewareLiveLogger.inst().sendLogAsync("livesdk_earphone_monitor_bluetooth_toast_show", MapsKt__MapsKt.emptyMap(), IRoom.class, C274780Aj3.class);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002e A[PHI: r4
      0x002e: PHI (r4v1 boolean) = (r4v0 boolean), (r4v3 boolean), (r4v3 boolean), (r4v3 boolean) binds: [B:32:0x005b, B:11:0x001e, B:13:0x0026, B:15:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZLLL() {
        /*
            X.0rPs r2 = X.C313670CBe.LJ()
            if (r2 != 0) goto Ld
            java.lang.String r1 = "HeadsetUtil"
            java.lang.String r0 = "check switch before room context"
            com.bytedance.android.live.core.log.ALogger.w(r1, r0)
        Ld:
            r5 = 0
            if (r2 == 0) goto L5a
            java.lang.Boolean r0 = r2.isAnchor()
            if (r0 == 0) goto L5a
            boolean r4 = r0.booleanValue()
        L1a:
            X.04Zt r0 = r2.getRoom()
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
            if (r0 == 0) goto L2e
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r1 = r0.getStreamType()
            if (r1 != 0) goto L30
        L2e:
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r1 = com.bytedance.android.livesdkapi.depend.model.live.LiveMode.VIDEO
        L30:
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r0 = com.bytedance.android.livesdkapi.depend.model.live.LiveMode.VIDEO
            if (r1 == r0) goto L58
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r0 = com.bytedance.android.livesdkapi.depend.model.live.LiveMode.AUDIO
            if (r1 == r0) goto L58
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r0 = com.bytedance.android.livesdkapi.depend.model.live.LiveMode.MEDIA
            if (r1 == r0) goto L58
            r3 = 0
        L3d:
            kotlin.properties.ReadOnlyProperty r2 = X.C668970Q5s.LJJIJIIJIL
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.C668970Q5s.LIZ
            r0 = 33
            r1 = r1[r0]
            r0 = 0
            java.lang.Object r0 = r2.getValue(r0, r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L57
            if (r3 == 0) goto L57
            if (r4 == 0) goto L57
            r5 = 1
        L57:
            return r5
        L58:
            r3 = 1
            goto L3d
        L5a:
            r4 = 0
            if (r2 == 0) goto L2e
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C647340PKn.LIZLLL():boolean");
    }

    public static final boolean LJFF() {
        if (Build.VERSION.SDK_INT >= 31 && LIZ(C1621630sBy.LJI(), "android.permission.BLUETOOTH_CONNECT") != 0) {
            ALogger.i("headset debug", "no bt connect permission");
            return false;
        }
        if (LIZ(C1621630sBy.LJI(), "android.permission.BLUETOOTH") != 0) {
            ALogger.i("headset debug", "no permission");
            return false;
        }
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter != null && defaultAdapter.isEnabled()) {
            int iCom_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState(defaultAdapter, 2);
            int iCom_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState(defaultAdapter, 1);
            int iCom_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState(defaultAdapter, 3);
            if (iCom_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState == 2 || iCom_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState2 == 2 || iCom_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState3 == 2) {
                ALogger.i("headset debug", "blue tooth open");
                return true;
            }
        }
        ALogger.i("headset debug", "close");
        return false;
    }

    public static final void LJI() {
        AudioManager audioManager;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtUa;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBb;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtNb;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtNb2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBb2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtUa2;
        Context contextLJI = C1621630sBy.LJI();
        Object systemService = null;
        if (contextLJI != null) {
            systemService = contextLJI.getSystemService("audio");
        }
        if ((systemService instanceof AudioManager) && (audioManager = (AudioManager) systemService) != null) {
            if (LJ(audioManager)) {
                InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
                if (interfaceC1591810rPsLJ != null && (interfaceC1162204ZtUa2 = interfaceC1591810rPsLJ.Ua()) != null && (!interfaceC1162204ZtUa2.getValue().booleanValue())) {
                    interfaceC1162204ZtUa2.setValue(Boolean.TRUE);
                }
                RxBus.LIZJ().LIZ(new WiredHeadsetConnectState(true));
            } else {
                InterfaceC1591810rPs interfaceC1591810rPsLJ2 = C313670CBe.LJ();
                if (interfaceC1591810rPsLJ2 != null && (interfaceC1162204ZtUa = interfaceC1591810rPsLJ2.Ua()) != null && interfaceC1162204ZtUa.getValue().booleanValue()) {
                    interfaceC1162204ZtUa.setValue(Boolean.FALSE);
                }
                RxBus.LIZJ().LIZ(new WiredHeadsetConnectState(false));
            }
            if (LJFF()) {
                InterfaceC1591810rPs interfaceC1591810rPsLJ3 = C313670CBe.LJ();
                if (interfaceC1591810rPsLJ3 != null && (interfaceC1162204ZtBb2 = interfaceC1591810rPsLJ3.bb()) != null && (!interfaceC1162204ZtBb2.getValue().booleanValue())) {
                    interfaceC1162204ZtBb2.setValue(Boolean.TRUE);
                }
                RxBus.LIZJ().LIZ(new WirelessHeadsetState(true));
            } else {
                InterfaceC1591810rPs interfaceC1591810rPsLJ4 = C313670CBe.LJ();
                if (interfaceC1591810rPsLJ4 != null && (interfaceC1162204ZtBb = interfaceC1591810rPsLJ4.bb()) != null && interfaceC1162204ZtBb.getValue().booleanValue()) {
                    interfaceC1162204ZtBb.setValue(Boolean.FALSE);
                }
                RxBus.LIZJ().LIZ(new WirelessHeadsetState(false));
            }
            if (LJ(audioManager)) {
                InterfaceC1591810rPs interfaceC1591810rPsLJ5 = C313670CBe.LJ();
                if (interfaceC1591810rPsLJ5 != null && (interfaceC1162204ZtNb2 = interfaceC1591810rPsLJ5.nb()) != null && (!interfaceC1162204ZtNb2.getValue().booleanValue())) {
                    interfaceC1162204ZtNb2.setValue(Boolean.TRUE);
                }
                if (LIZLLL()) {
                    LJII(LIZIZ());
                    return;
                }
                return;
            }
            if (LIZLLL()) {
                LJII(false);
            }
            if (LJFF()) {
                if (LIZ) {
                    return;
                }
                LIZ = true;
                LJIIIIZZ();
                return;
            }
            LIZ = false;
            InterfaceC1591810rPs interfaceC1591810rPsLJ6 = C313670CBe.LJ();
            if (interfaceC1591810rPsLJ6 == null || (interfaceC1162204ZtNb = interfaceC1591810rPsLJ6.nb()) == null || !interfaceC1162204ZtNb.getValue().booleanValue()) {
                return;
            }
            interfaceC1162204ZtNb.setValue(Boolean.FALSE);
        }
    }

    public static final boolean LJ(AudioManager audioManager) {
        Intrinsics.checkNotNullParameter(audioManager, "audioManager");
        boolean zIsWiredHeadsetOn = audioManager.isWiredHeadsetOn();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("wired open: ");
        sb.append(zIsWiredHeadsetOn);
        ALogger.i("headset debug", StringBuilderCache.release(sb));
        return zIsWiredHeadsetOn;
    }

    public static final void LJII(boolean z) {
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
        InterfaceC639450Ovs value;
        AudioManager audioManager;
        ALogger.i("HeadsetUtil", "try set ongoing echo state to " + z);
        Context contextLJI = C1621630sBy.LJI();
        Object systemService = null;
        if (contextLJI != null) {
            systemService = contextLJI.getSystemService("audio");
        }
        if (!(systemService instanceof AudioManager) || (audioManager = (AudioManager) systemService) == null || !LJ(audioManager)) {
            ALogger.i("HeadsetUtil", "set echo state, no wired headset");
            z = false;
        }
        try {
            InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
            if (interfaceC1591810rPsLJ != null && (liveStream = interfaceC1591810rPsLJ.getLiveStream()) != null && (value = liveStream.getValue()) != null) {
                value.getAudioFilterMgr().setEchoMode(z);
            } else {
                ALogger.w("HeadsetUtil", "liveStream is null");
            }
        } catch (RuntimeException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ut.hea25", "trseongsouechsta1", "java/lang/RuntimeException", ProfileManager.VERSION);
            ALogger.e("HeadsetUtil", e.getClass().getCanonicalName());
        }
    }
}
