package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.sdk.account.common.model.SendAuth$Request;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Vl4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C811110Vl4 {
    public final Bundle LIZ = new Bundle();
    public final ArrayList<String> LIZIZ = CollectionsKt__CollectionsKt.arrayListOf("user_info");
    public final ArrayList<String> LIZJ = new ArrayList<>();
    public final ArrayList<String> LIZLLL = new ArrayList<>();
    public final C811090Vl2 LJ = new C811090Vl2(null, 255);
    public final SendAuth$Request LJFF;
    public final JSONObject LJI;

    public C811110Vl4() {
        SendAuth$Request sendAuth$Request = new SendAuth$Request();
        this.LJFF = sendAuth$Request;
        this.LJI = new JSONObject();
        sendAuth$Request.wapRequestedOrientation = 1;
    }

    public final Bundle LIZIZ() {
        Bundle bundle = new Bundle();
        StringBuffer stringBuffer = new StringBuffer();
        this.LJFF.extras = this.LIZ;
        String strLIZ = LIZ(this.LIZIZ);
        if (!TextUtils.isEmpty(strLIZ)) {
            stringBuffer.append(strLIZ);
        }
        this.LJFF.scope = strLIZ;
        String strLIZ2 = LIZ(this.LIZJ);
        if (!TextUtils.isEmpty(strLIZ2)) {
            if (!TextUtils.isEmpty(stringBuffer)) {
                stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            stringBuffer.append(strLIZ2);
        }
        this.LJFF.optionalScope0 = strLIZ2;
        String strLIZ3 = LIZ(this.LIZLLL);
        if (!TextUtils.isEmpty(strLIZ3)) {
            if (!TextUtils.isEmpty(stringBuffer)) {
                stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            stringBuffer.append(strLIZ3);
        }
        if (!TextUtils.isEmpty(stringBuffer)) {
            this.LJI.put("auth_scope", stringBuffer.toString());
        }
        bundle.putString("log_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.LJI));
        SendAuth$Request sendAuth$Request = this.LJFF;
        sendAuth$Request.optionalScope1 = strLIZ3;
        sendAuth$Request.toBundle(bundle);
        return bundle;
    }

    public static String LIZ(List list) {
        if (!list.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            Iterator it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                String str = (String) it.next();
                if (i == list.size() - 1) {
                    sb.append(str);
                } else {
                    sb.append(str);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                i++;
            }
            String string = sb.toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "sb.toString()");
            return string;
        }
        return "";
    }
}
