package X;

import android.app.Activity;
import com.bytedance.bpea.cert.token.TokenCert;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.share.utils.ShareAppJumpUtils;
import com.ss.android.ugc.aweme.share.utils.ShareManager;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15no, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20670515no {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.i("share_token_v2", msg);
    }

    public static boolean LIZ(Activity activity, String str, boolean z) {
        if (str == null || str.length() == 0 || activity == null) {
            return false;
        }
        InterfaceC1147480frD shareItem = ShareManager.inst().getShareItem(str);
        ShareAppJumpUtils.LIZ(shareItem, activity, TokenCert.Companion.with("bpea-ug_appjump_out_app_share_image_token"), z);
        if (shareItem != null && ToolUtils.isInstalledApp(activity, shareItem.getPackageName())) {
            return true;
        }
        return false;
    }
}
