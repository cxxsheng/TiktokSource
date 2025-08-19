package Y;

import X.C0OP7;
import X.C625110OXa;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;
import com.bytedance.bpea.cert.token.TokenCert;
import com.ss.android.ugc.aweme.adaptation.singlecreation.SCHandleActivityMethods;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.business.BusinessQRShareDialog;
import com.ss.android.ugc.aweme.share.utils.ShareAppJumpUtils;
import com.ss.android.ugc.aweme.share.utils.ShareManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes38.dex */
public class ACListenerS77S1100000_42 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS77S1100000_42(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }

    public static final void onClick$2(ACListenerS77S1100000_42 aCListenerS77S1100000_42, DialogInterface dialogInterface, int i) {
        ShareAppJumpUtils.LIZ(ShareManager.inst().getShareItem(aCListenerS77S1100000_42.s0), ((BusinessQRShareDialog) aCListenerS77S1100000_42.l1).context, TokenCert.Companion.with("bpea-ug_appjump_out_app_share_image_token"), false);
    }

    public static final void onClick$0(ACListenerS77S1100000_42 aCListenerS77S1100000_42, DialogInterface dialogInterface, int i) {
        if (aCListenerS77S1100000_42.s0 != null && (!StringsKt__StringsKt.isBlank(r0))) {
            Context context = (Context) aCListenerS77S1100000_42.l1;
            String str = aCListenerS77S1100000_42.s0;
            TransmitHandler transmitHandler = C0OP7.LIZ;
            C625110OXa.LIZIZ(context, str);
        }
        new ECEventV3() { // from class: X.15XW
        }.LJII();
        dialogInterface.dismiss();
    }

    public static final void onClick$1(ACListenerS77S1100000_42 aCListenerS77S1100000_42, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        SCHandleActivityMethods sCHandleActivityMethods = (SCHandleActivityMethods) aCListenerS77S1100000_42.l1;
        Activity activity = sCHandleActivityMethods.LJ;
        Intrinsics.checkNotNull(activity);
        String str = aCListenerS77S1100000_42.s0;
        sCHandleActivityMethods.getClass();
        ClipboardManager clipboardManager = (ClipboardManager) ContextCompat.getSystemService(activity, ClipboardManager.class);
        if (clipboardManager != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_setPrimaryClip(clipboardManager, ClipData.newPlainText("copied_text", str));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(activity, "已复制到剪贴板", 0));
    }
}
