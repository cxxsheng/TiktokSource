package X;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import com.byted.mgl.merge.service.api.privacy.IMglPrivacyService;
import com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;

/* renamed from: X.0wdr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1792680wdr {
    public static void LIZ(String str, Context context) {
        ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
        ClipData clipDataNewPlainText = ClipData.newPlainText(str, str);
        if (clipboardManager != null) {
            try {
                ((IMglPrivacyService) BdpManager.getInst().getService(IMglPrivacyService.class)).getClipboardDelegate().setPrimaryClip(clipboardManager, clipDataNewPlainText, PrivacyTokenUtil.INSTANCE.getClipboardToken("cl.debug"));
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.uti.cli19", "se", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                AppBrandLogger.eWithThrowable("ClipboardManagerUtil", "setPrimaryClip failed", e);
            }
        }
    }
}
