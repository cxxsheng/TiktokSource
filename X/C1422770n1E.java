package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;
import com.bytedance.android.uicomponent.toast.UIToastUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;

/* renamed from: X.0n1E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1422770n1E extends BaseStatelessMethod<C1422780n1F, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final Object invoke(C1422780n1F c1422780n1F, CallContext callContext) {
        C1422780n1F c1422780n1F2 = c1422780n1F;
        if (TextUtils.isEmpty(c1422780n1F2.LIZJ)) {
            c1422780n1F2.LIZJ = "prompt";
        }
        if (c1422780n1F2.LJFF.booleanValue()) {
            if (c1422780n1F2.LIZIZ == 1) {
                DuxToast.showText(callContext.getContext(), c1422780n1F2.LIZ, 17, 0, 0, -1, 0);
            } else {
                DuxToast.showText(callContext.getContext(), c1422780n1F2.LIZ, 48, 0, 0, -1, 0);
                return null;
            }
        } else {
            if (TextUtils.equals("icon", c1422780n1F2.LIZJ)) {
                HashMap map = new HashMap();
                map.put("status", c1422780n1F2.LIZLLL);
                map.put("text", c1422780n1F2.LIZ);
                ((IMiddlewareHostApp) ServiceManager.getService(IMiddlewareHostApp.class)).centerIconToast(callContext.getContext(), map);
                return null;
            }
            if (TextUtils.equals("prompt", c1422780n1F2.LIZJ)) {
                if (c1422780n1F2.LIZIZ == 1) {
                    ToastUtil.centerToast(c1422780n1F2.LIZ);
                    return null;
                }
                C1478810oTc.LIZIZ(callContext.getContext(), c1422780n1F2.LIZ);
                return null;
            }
            if (TextUtils.equals("image", c1422780n1F2.LIZJ)) {
                try {
                    byte[] bArrDecode = Base64.decode(c1422780n1F2.LJ.split(Constants.ACCEPT_TIME_SEPARATOR_SP)[1], 0);
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArrDecode, 0, bArrDecode.length);
                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray != null) {
                        UIToastUtil uIToastUtil = UIToastUtil.LIZ;
                        Context context = callContext.getContext();
                        String str = c1422780n1F2.LIZ;
                        BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray);
                        uIToastUtil.getClass();
                        UIToastUtil.LIZJ(context, bitmapDrawable, str);
                        return null;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.new.toa2", "strtbit", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return null;
                }
            }
        }
        return null;
    }
}
