package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.uicomponent.toast.UIToastUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0n14, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1422670n14 extends AbstractC1410680mhj<C1422680n15, JSONObject> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) throws JSONException {
        boolean z;
        int i;
        C1422680n15 params = (C1422680n15) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZJ = params.LIZJ();
        if (strLIZJ != null && !StringsKt__StringsKt.isBlank(strLIZJ)) {
            if (params.LIZ() != null && (!StringsKt__StringsKt.isBlank(r0))) {
                z = true;
            } else {
                z = false;
            }
            String str = "";
            if (z) {
                String strLIZ = params.LIZ();
                Intrinsics.checkNotNull(strLIZ);
                try {
                    byte[] bArrDecode = Base64.decode(((String[]) new Regex(Constants.ACCEPT_TIME_SEPARATOR_SP).split(strLIZ, 0).toArray(new String[0]))[1], 0);
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArrDecode, 0, bArrDecode.length);
                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray != null) {
                        UIToastUtil uIToastUtil = UIToastUtil.LIZ;
                        Context context2 = context.getContext();
                        String strLIZJ2 = params.LIZJ();
                        if (strLIZJ2 != null) {
                            str = strLIZJ2;
                        }
                        BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray);
                        uIToastUtil.getClass();
                        UIToastUtil.LIZJ(context2, bitmapDrawable, str);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.new.ShowToastMethod", "strtbit", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else {
                if (params.LIZIZ() != null && (!StringsKt__StringsKt.isBlank(r0))) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    String strLIZIZ = params.LIZIZ();
                    if (Intrinsics.areEqual(strLIZIZ, "success")) {
                        i = 1;
                    } else if (Intrinsics.areEqual(strLIZIZ, "error")) {
                        i = 2;
                    } else {
                        i = -1;
                    }
                    linkedHashMap.put("status", Integer.valueOf(i));
                    String strLIZJ3 = params.LIZJ();
                    if (strLIZJ3 != null) {
                        str = strLIZJ3;
                    }
                    linkedHashMap.put("text", str);
                    ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).centerIconToast(context.getContext(), linkedHashMap);
                } else {
                    ToastUtil.centerToast(params.LIZJ());
                }
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", 1);
            jSONObject.put("msg", "SUCCESS");
            finishWithResult(jSONObject);
            return;
        }
        finishWithFailure();
    }
}
