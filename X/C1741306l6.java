package X;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.06l6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1741306l6 {
    public static void LIZ(int i) {
        Context contextLJI = C1621630sBy.LJI();
        if (contextLJI != null) {
            LIZIZ(contextLJI.getString(i), 0);
        }
    }

    public static void LIZIZ(final String str, final int i) {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() != Looper.myLooper()) {
            Function0 function0 = new Function0() { // from class: X.06l7
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    C1741306l6.LIZIZ(str, i);
                    return Unit.INSTANCE;
                }
            };
            TransmitHandler transmitHandler = UtilityKotlinExtentionsKt.LIZ;
            UtilityKotlinExtentionsKt.LJI(function0);
            return;
        }
        Context contextLJI = C1621630sBy.LJI();
        if (contextLJI != null && !TextUtils.isEmpty(str) && !AnonymousClass0701.LJJ().LIZIZ(i, contextLJI, str)) {
            Toast toastMakeText = Toast.makeText(contextLJI, str, i);
            toastMakeText.setGravity(17, 0, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toastMakeText);
        }
    }
}
