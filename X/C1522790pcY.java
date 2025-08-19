package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.openplatform_ofg_api.jsbridge.entity.InvokeStatus;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pcY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1522790pcY {
    public final C1522810pca LIZ;
    public final InterfaceC1522870pcg LIZIZ;

    public C1522790pcY(C1522810pca commonAuthenticator, InterfaceC1522870pcg interfaceC1522870pcg) {
        Intrinsics.checkNotNullParameter(commonAuthenticator, "commonAuthenticator");
        this.LIZ = commonAuthenticator;
        this.LIZIZ = interfaceC1522870pcg;
    }

    public final C1522830pcc LIZ(String url, String methodName, JSONObject params) {
        int i;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(params, "params");
        C1522830pcc c1522830pcc = new C1522830pcc(0);
        boolean zLIZIZ = this.LIZ.LIZIZ(url, methodName);
        c1522830pcc.LIZIZ = zLIZIZ;
        if (!zLIZIZ) {
            return c1522830pcc;
        }
        C1522860pcf c1522860pcfLIZ = this.LIZ.LIZ(url, methodName, params);
        InvokeStatus invokeStatus = c1522860pcfLIZ.LIZ;
        c1522830pcc.LJFF = invokeStatus;
        if (invokeStatus == null) {
            i = -1;
        } else {
            i = C703702i8.LIZ[invokeStatus.ordinal()];
        }
        String host = "";
        if (i != 1) {
            if (i != 2) {
                c1522830pcc.LIZ = true;
                c1522830pcc.LIZJ = true;
            } else {
                try {
                    host = Uri.parse(url).getHost();
                } catch (NullPointerException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ope5.j.jsb1.glo8", "doaut1", "java/lang/NullPointerException", ProfileManager.VERSION);
                }
                String str = String.format("JSB 未在抖音开放平台登记，请联系@开放平台-反馈OnCall 申请。JSB：%s，Host：%s，Code：%s（本 Toast 仅在内测环境弹出）", Arrays.copyOf(new Object[]{methodName, host, Integer.valueOf(c1522860pcfLIZ.LIZIZ)}, 3));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                C703402i5.LIZ("GlobalXBridgeAuthenticator", str);
                c1522830pcc.LIZ = true;
                c1522830pcc.LIZJ = true;
            }
        } else {
            c1522830pcc.LIZLLL = -100;
            c1522830pcc.LJ = "openplatform: no permission";
            try {
                host = Uri.parse(url).getHost();
            } catch (NullPointerException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ope5.j.jsb1.glo8", "doaut1", "java/lang/NullPointerException", ProfileManager.VERSION);
            }
            String str2 = String.format("JSB 调用被抖音开放平台拦截，如有疑问请联系@开放平台-反馈OnCall。JSB：%s，Host：%s，Code：%s（本 Toast 仅在内测环境弹出）", Arrays.copyOf(new Object[]{methodName, host, Integer.valueOf(c1522860pcfLIZ.LIZIZ)}, 3));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            C703402i5.LIZ("GlobalXBridgeAuthenticator", str2);
            c1522830pcc.LIZ = false;
            c1522830pcc.LIZJ = true;
        }
        InterfaceC1522870pcg interfaceC1522870pcg = this.LIZIZ;
        if (interfaceC1522870pcg != null) {
            interfaceC1522870pcg.LIZLLL(url, methodName, c1522830pcc);
        }
        return c1522830pcc;
    }
}
