package X;

import Y.ACListenerS539S0100000_10;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import androidx.appcompat.app.AlertDialog;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.11bu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19577511bu {
    public static boolean LIZ(Context context, String str) {
        if (context == null) {
            return false;
        }
        if (!str.startsWith("alipays:") && !str.startsWith("alipay")) {
            return false;
        }
        try {
            AppJumpEntry.startActivity(context, new Intent("android.intent.action.VIEW", Uri.parse(str)), TokenCert.with("bpea-ad_alipay_appjump"));
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.new3.ali16", "shoovurloa", "java/lang/Exception", ProfileManager.VERSION);
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setMessage("未检测到支付宝客户端，请安装后重试");
            builder.setPositiveButton("立即安装", new ACListenerS539S0100000_10(context, 3));
            builder.setNegativeButton("取消", (DialogInterface.OnClickListener) null);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShowX(builder);
            return true;
        }
    }
}
