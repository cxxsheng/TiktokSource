package X;

import android.content.ClipData;
import android.content.ClipboardManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.clipboard.ClipboardEntry;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W7F, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0W7F {
    @JvmStatic
    public static final ClipData LIZ(TokenCert tokenCert) {
        Object systemService = C442650HHg.LIZ().getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ClipboardManager clipboardManager = (ClipboardManager) systemService;
        if (LiveInfraSettingKeys.LIVE_BPEA_SWITCH.getValue().booleanValue()) {
            return ClipboardEntry.Companion.getPrimaryClip(clipboardManager, tokenCert);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_getPrimaryClip(clipboardManager);
    }

    @JvmStatic
    public static final void LIZIZ(ClipData clip, Cert cert) {
        Intrinsics.checkNotNullParameter(clip, "clip");
        Object systemService = C442650HHg.LIZ().getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ClipboardManager clipboardManager = (ClipboardManager) systemService;
        if (LiveInfraSettingKeys.LIVE_BPEA_SWITCH.getValue().booleanValue()) {
            ClipboardEntry.Companion.setPrimaryClip(clipboardManager, clip, cert);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_setPrimaryClip(clipboardManager, clip);
        }
    }

    @JvmStatic
    public static final void LIZJ(CharSequence text, TokenCert tokenCert) {
        Intrinsics.checkNotNullParameter(text, "text");
        Object systemService = C442650HHg.LIZ().getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ClipboardManager clipboardManager = (ClipboardManager) systemService;
        if (LiveInfraSettingKeys.LIVE_BPEA_SWITCH.getValue().booleanValue()) {
            ClipboardEntry.Companion.setText(clipboardManager, text, (Cert) tokenCert);
            return;
        }
        if (!HeliosOptimize.shouldSkip(101808, clipboardManager)) {
            Object[] objArr = {text};
            if (!HeliosOptimize.shouldSkip(101808, clipboardManager, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/CharSequence;)V");
                extraInfo.setHashTokenValue(-210743506);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(101808, "android/content/ClipboardManager", "setText", clipboardManager, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        clipboardManager.setText(text);
    }
}
