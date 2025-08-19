package X;

import android.app.Activity;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.utils.ClipboardHelper;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0fvi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1150270fvi extends EmptyLifecycleCallback {
    public volatile boolean a;

    public final void LJIJ() {
        LJIJI();
        if (LuckyCatConfigManager.getInstance().isEnableProfitRemindDialog() && LuckyCatConfigManager.getInstance().isLogin()) {
            C1643606Ox.LIZ.LIZ();
        }
        if (LuckyCatConfigManager.getInstance().isEnablePopUpDialog() && LuckyCatConfigManager.getInstance().isLogin()) {
            C1643706Oy.LIZ.LIZ();
        }
        C1159330gAK.LIZIZ("check_dialog");
    }

    public static void LJIJI() {
        boolean zOptBoolean;
        JSONArray invitationCodeRules;
        boolean zIsTeenMode = LuckyCatConfigManager.getInstance().isTeenMode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is teenMode : ");
        sb.append(zIsTeenMode);
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("is teenMode : ");
        sb2.append(zIsTeenMode);
        C1160410gC4.LIZJ("FissionManager", StringBuilderCache.release(sb2));
        if (zIsTeenMode) {
            return;
        }
        boolean zIsEnableFission = LuckyCatConfigManager.getInstance().isEnableFission();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("is enable fission : ");
        sb3.append(zIsEnableFission);
        StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("is enable fission : ");
        sb4.append(zIsEnableFission);
        C1160410gC4.LIZJ("FissionManager", StringBuilderCache.release(sb4));
        if (!zIsEnableFission) {
            return;
        }
        C1150120fvT c1150120fvT = C1140120ffL.LIZ;
        c1150120fvT.getClass();
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.man.InitSettingManager", "isEnableAutoCheckInvitationCode", "java/lang/Throwable", ProfileManager.VERSION);
            th.getMessage();
        }
        if (!TextUtils.isEmpty(c1150120fvT.LIZ)) {
            zOptBoolean = new JSONObject(c1150120fvT.LIZ).optBoolean("enable_inv", true);
        } else {
            zOptBoolean = false;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("is enable auto check invitation code : ");
        sb5.append(zOptBoolean);
        StringBuilderCache.release(sb5);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("is enable auto check invitation code : ");
        sb6.append(zOptBoolean);
        C1160410gC4.LIZJ("FissionManager", StringBuilderCache.release(sb6));
        if (!zOptBoolean) {
            return;
        }
        C1150140fvV c1150140fvV = C1146860fqD.LIZ;
        c1150140fvV.getClass();
        C1160410gC4.LIZJ("FissionManager", "checkFission");
        if (c1150140fvV.LJFF && !c1150140fvV.LIZ && TextUtils.isEmpty(c1150140fvV.LIZIZ)) {
            if (!LuckyCatConfigManager.getInstance().isEnableClipboardRead()) {
                C1160410gC4.LIZJ("FissionManager", "disable read clipboard");
                return;
            }
            if (LuckyCatConfigManager.getInstance().isEnableClipboardOutside() && !LuckyCatConfigManager.getInstance().isEnableClipboardOutsideReadInviteCode()) {
                C1160410gC4.LIZJ("FissionManager", "read clipboard outside");
                return;
            }
            C1160410gC4.LIZJ("FissionManager", "start check invite code");
            String clipBoardText = ClipboardHelper.getClipBoardText(LuckyCatConfigManager.getInstance().getAppContext(), "invite_code");
            if (TextUtils.isEmpty(clipBoardText)) {
                return;
            }
            if (LuckyCatConfigManager.getInstance().isEnableInviteCodeRules()) {
                if (TextUtils.isEmpty(clipBoardText) || (invitationCodeRules = LuckyCatConfigManager.getInstance().getInvitationCodeRules()) == null) {
                    return;
                }
                for (int i = 0; i < invitationCodeRules.length(); i++) {
                    try {
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.ug.sd.lu.im.fission.FissionManager", "matchInvitationCodeRule", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(invitationCodeRules.optString(i), 32).matcher(clipBoardText).find()) {
                    }
                }
                return;
            }
            String strLIZ = C1150140fvV.LIZ(clipBoardText);
            if (TextUtils.isEmpty(strLIZ)) {
                return;
            }
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("get invite code : ");
            sb7.append(strLIZ);
            StringBuilderCache.release(sb7);
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("get invite code : ");
            sb8.append(strLIZ);
            C1160410gC4.LIZJ("FissionManager", StringBuilderCache.release(sb8));
            if (c1150140fvV.LIZJ.equals(strLIZ)) {
                return;
            }
            if (LuckyCatConfigManager.getInstance().isEnableTTLiteInviteCodeRecognitionDialog()) {
                if (!c1150140fvV.LJ) {
                    return;
                }
                C1156380g5Z.LJIIL();
                c1150140fvV.LIZIZ = strLIZ;
                Activity topActivity = LifecycleSDK.getTopActivity();
                if (topActivity == null) {
                    return;
                }
                LuckyCatConfigManager.getInstance().getInviteCodeRecognitionDialog(topActivity);
                return;
            }
            C1156380g5Z.LJIIL();
            c1150140fvV.LIZIZ = strLIZ;
            C1150310fvm.LIZ().LJI("key_invite_code_cache", strLIZ);
            if (!LuckyCatConfigManager.getInstance().isLogin()) {
                return;
            }
            c1150140fvV.LIZIZ(new InterfaceC1150150fvW() { // from class: X.0fvl
                @Override // X.InterfaceC1150150fvW
                public final void onFailed() {
                }

                @Override // X.InterfaceC1150150fvW
                public final void onSuccess() {
                }
            }, true);
        }
    }

    public C1150270fvi(int i) {
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
    public final void onEnterForeground(Activity activity) {
        if (!C0WDG.LIZ.LIZIZ) {
            C1160410gC4.LIZJ("polaris", "sdk not init");
            return;
        }
        C1150120fvT c1150120fvT = C1140120ffL.LIZ;
        if (c1150120fvT.LIZIZ) {
            C1160410gC4.LIZJ("polaris", "check foreground");
            LJIJ();
        } else {
            InterfaceC1150130fvU interfaceC1150130fvU = new InterfaceC1150130fvU() { // from class: X.0fvj
                @Override // X.InterfaceC1150130fvU
                public final void onFailed() {
                    C1160410gC4.LIZJ("polaris", "check foreground from init callback");
                    this.LIZ.LJIJ();
                }

                @Override // X.InterfaceC1150130fvU
                public final void onSuccess() {
                    C1160410gC4.LIZJ("polaris", "check foreground from init callback");
                    this.LIZ.LJIJ();
                }
            };
            synchronized (c1150120fvT.LIZJ) {
                ((ArrayList) c1150120fvT.LIZJ).add(interfaceC1150130fvU);
            }
        }
    }
}
