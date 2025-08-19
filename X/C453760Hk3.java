package X;

import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.telephony.PhoneStateListener;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayerPhoneStateReceiver;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostAction;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import java.lang.ref.WeakReference;

/* renamed from: X.0Hk3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C453760Hk3 extends PhoneStateListener implements InterfaceC453780Hk5, ILivePlatformPlayerPhoneStateReceiver {
    public static final TokenCert LIZLLL = TokenCert.with("bpea-live_enter_page_check_telephony");
    public final Context LIZ;
    public Object LIZIZ;
    public final WeakReference<ILivePlatformPlayerPhoneStateReceiver.OnPhoneStateListener> LIZJ;

    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayerPhoneStateReceiver
    public final void unListen() {
        if (Build.VERSION.SDK_INT > 30 && this.LIZIZ != null) {
            ((IMiddlewareHostAction) ServiceManager.getService(IMiddlewareHostAction.class)).removeAudioModeChangedListener((AudioManager) this.LIZ.getSystemService("audio"), this.LIZIZ);
        } else {
            C453620Hjp.LIZJ(this, 0, LIZLLL);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0086  */
    @Override // com.bytedance.android.live.platformplayer.api.ILivePlatformPlayerPhoneStateReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void listen() {
        /*
            r13 = this;
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 30
            if (r1 <= r0) goto L1f
            android.content.Context r1 = r13.LIZ
            java.lang.String r0 = "audio"
            java.lang.Object r1 = r1.getSystemService(r0)
            android.media.AudioManager r1 = (android.media.AudioManager) r1
            java.lang.Class<com.bytedance.android.livehostapi.platform.IMiddlewareHostAction> r0 = com.bytedance.android.livehostapi.platform.IMiddlewareHostAction.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livehostapi.platform.IMiddlewareHostAction r0 = (com.bytedance.android.livehostapi.platform.IMiddlewareHostAction) r0
            java.lang.Object r0 = r0.addAudioModeChangedListener(r1, r13)
            r13.LIZIZ = r0
            return
        L1f:
            com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_PLAYER_READ_PHONE_STATE_LIMIT r0 = new com.bytedance.android.live.core.setting.SettingKey<java.lang.Boolean>() { // from class: com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_PLAYER_READ_PHONE_STATE_LIMIT
                static {
                    /*
                        com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_PLAYER_READ_PHONE_STATE_LIMIT r0 = new com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_PLAYER_READ_PHONE_STATE_LIMIT
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_PLAYER_READ_PHONE_STATE_LIMIT) com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_PLAYER_READ_PHONE_STATE_LIMIT.INSTANCE com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_PLAYER_READ_PHONE_STATE_LIMIT
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_PLAYER_READ_PHONE_STATE_LIMIT.<clinit>():void");
                }

                {
                    /*
                        r3 = this;
                        java.lang.String r2 = "livesdk_live_player合规权限限制开关"
                        java.lang.Boolean r1 = java.lang.Boolean.TRUE
                        java.lang.String r0 = "live_player_read_phone_state_limit"
                        r3.<init>(r0, r2, r1, r1)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_PLAYER_READ_PHONE_STATE_LIMIT.<init>():void");
                }
            }
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2 = 1
            if (r0 == 0) goto L8b
            android.content.Context r9 = r13.LIZ
            r1 = 102608(0x190d0, float:1.43784E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r9)
            r4 = 0
            java.lang.String r3 = "android.permission.READ_PHONE_STATE"
            if (r0 != 0) goto L86
            java.lang.Object[] r10 = new java.lang.Object[r2]
            r10[r4] = r3
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r9, r10)
            if (r0 != 0) goto L86
            com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r5.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;)I"
            r12.<init>(r4, r0)
            r2 = 1225274530(0x490834a2, float:557898.1)
            java.lang.String r1 = java.lang.String.valueOf(r2)
            java.lang.String r0 = "auto_cert_"
            java.lang.String r0 = r0.concat(r1)
            r12.proxyCallerToken = r0
            r12.setHashTokenValue(r2)
            r12.psm = r4
            r6 = 102608(0x190d0, float:1.43784E-40)
            java.lang.String r7 = "android/content/Context"
            java.lang.String r8 = "checkSelfPermission"
            java.lang.String r11 = "int"
            com.bytedance.helios.statichook.api.Result r1 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L86
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
        L83:
            if (r0 == 0) goto L8b
            return
        L86:
            int r0 = r9.checkSelfPermission(r3)
            goto L83
        L8b:
            com.bytedance.bpea.cert.token.TokenCert r1 = X.C453760Hk3.LIZLLL
            r0 = 32
            X.C453620Hjp.LIZJ(r13, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C453760Hk3.listen():void");
    }

    public C453760Hk3(ILivePlatformPlayerPhoneStateReceiver.OnPhoneStateListener onPhoneStateListener, Context context) {
        this.LIZ = context;
        this.LIZJ = new WeakReference<>(onPhoneStateListener);
    }

    @Override // android.telephony.PhoneStateListener
    public final void onCallStateChanged(int i, String str) {
        boolean zShouldSkip = HeliosOptimize.shouldSkip(104600, this);
        Object[] objArr = {Integer.valueOf(i), str};
        if (!(HeliosOptimize.shouldSkip(104600, this, objArr) | zShouldSkip)) {
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(ILjava/lang/String;)V");
            extraInfo.setHashTokenValue(-54521282);
            extraInfo.psm = 0;
            if (heliosApiHook.preInvoke(104600, "com/bytedance/android/live/platformplayer/utils/LivePhoneStateReceiver", "onCallStateChanged", this, objArr, "void", extraInfo).isIntercept()) {
                return;
            }
        }
        super.onCallStateChanged(i, str);
        WeakReference<ILivePlatformPlayerPhoneStateReceiver.OnPhoneStateListener> weakReference = this.LIZJ;
        if (weakReference != null && weakReference.get() != null) {
            this.LIZJ.get().onPhoneStateChangeListener(i);
        }
    }
}
