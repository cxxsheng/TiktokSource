package X;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.util.Base64;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0n18, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1422710n18 extends BaseStatelessMethod<C1422720n19, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final Object invoke(C1422720n19 c1422720n19, CallContext callContext) {
        C1422720n19 c1422720n192 = c1422720n19;
        if (TextUtils.isEmpty(c1422720n192.LIZJ)) {
            c1422720n192.LIZJ = "prompt";
        }
        if (c1422720n192.LJFF.booleanValue()) {
            Toast toastMakeText = Toast.makeText(callContext.getContext(), c1422720n192.LIZ, 0);
            if (c1422720n192.LIZIZ == 1) {
                toastMakeText.setGravity(17, 0, 0);
            } else {
                toastMakeText.setGravity(48, 0, 0);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toastMakeText);
        } else {
            if (TextUtils.equals("icon", c1422720n192.LIZJ)) {
                C454580HlN.LIZIZ(callContext.getContext(), c1422720n192.LIZ);
                return null;
            }
            if (TextUtils.equals("prompt", c1422720n192.LIZJ)) {
                if (c1422720n192.LIZIZ == 1) {
                    C1422730n1A.LIZ(c1422720n192.LIZ);
                    return null;
                }
                C454580HlN.LIZIZ(callContext.getContext(), c1422720n192.LIZ);
                return null;
            }
            if (TextUtils.equals("image", c1422720n192.LIZJ)) {
                try {
                    byte[] bArrDecode = Base64.decode(c1422720n192.LJ.split(Constants.ACCEPT_TIME_SEPARATOR_SP)[1], 0);
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArrDecode, 0, bArrDecode.length);
                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray != null) {
                        C454580HlN.LIZ(callContext.getContext(), new BitmapDrawable(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray), c1422720n192.LIZ);
                        return null;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ann.br.met.toa2", "strtbit", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return null;
                }
            }
        }
        return null;
    }
}
