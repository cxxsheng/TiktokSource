package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.XBridge;
import com.bytedance.sdk.xbridge.cn.auth.XBridgeAuthRecoveryManager;
import com.bytedance.sdk.xbridge.cn.auth.XBridgeRecoveryConfigProvider;
import com.bytedance.sdk.xbridge.cn.auth.bean.AuthSuccessCode;
import com.bytedance.sdk.xbridge.cn.protocol.auth.Authenticator;
import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.net.URLDecoder;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.0pZa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1520950pZa {
    public final CopyOnWriteArrayList<Authenticator> LIZ = new CopyOnWriteArrayList<>();

    /* JADX WARN: Multi-variable type inference failed */
    public final C1520960pZb LIZ(BaseBridgeCall<?> call, IDLXBridgeMethod method) {
        List<String> listEmptyList;
        String str;
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(method, "method");
        if (!XBridge.INSTANCE.getConfig().LIZ()) {
            XBridge.LIZ("XBridgeAuthManager.doAuth: skip by disable auth");
            return new C1520960pZb(true, false, "XBridge unable auth", null, AuthSuccessCode.DISABLE_AUTH, 42);
        }
        XBridgeAuthRecoveryManager xBridgeAuthRecoveryManager = XBridgeAuthRecoveryManager.INSTANCE;
        String url = call.LIZLLL();
        xBridgeAuthRecoveryManager.getClass();
        Intrinsics.checkNotNullParameter(url, "url");
        XBridgeRecoveryConfigProvider xBridgeRecoveryConfigProvider = XBridgeAuthRecoveryManager.LIZIZ;
        if (xBridgeRecoveryConfigProvider == null || !xBridgeRecoveryConfigProvider.isCloseAllAuth()) {
            XBridgeRecoveryConfigProvider xBridgeRecoveryConfigProvider2 = XBridgeAuthRecoveryManager.LIZIZ;
            if (xBridgeRecoveryConfigProvider2 == null || (listEmptyList = xBridgeRecoveryConfigProvider2.getCloseAuthUrls()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (!listEmptyList.isEmpty()) {
                try {
                    String strDecode = URLDecoder.decode(url, Charsets.UTF_8.name());
                    Result.m1866constructorimpl(strDecode);
                    str = strDecode;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.aut.xbr5", "verur", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    str = objCreateFailure;
                }
                if (Result.m1869exceptionOrNullimpl(str) == null) {
                    url = str;
                }
                String url2 = url;
                if (!(listEmptyList instanceof Collection) || !listEmptyList.isEmpty()) {
                    for (String str2 : listEmptyList) {
                        XBridgeAuthRecoveryManager xBridgeAuthRecoveryManager2 = XBridgeAuthRecoveryManager.INSTANCE;
                        Intrinsics.checkNotNullExpressionValue(url2, "url");
                        xBridgeAuthRecoveryManager2.getClass();
                        try {
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.sd.xb.cn.aut.xbr5", "ispat1mat", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th2));
                        }
                        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(str2).matcher(url2).find()) {
                        }
                    }
                }
            }
            Iterator<Authenticator> it = this.LIZ.iterator();
            C1520960pZb c1520960pZbDoAuth = null;
            while (it.hasNext()) {
                c1520960pZbDoAuth = it.next().doAuth(call, method);
                if (c1520960pZbDoAuth.LIZIZ) {
                    return c1520960pZbDoAuth;
                }
                if (!c1520960pZbDoAuth.LIZ) {
                    return c1520960pZbDoAuth;
                }
            }
            if (c1520960pZbDoAuth == null) {
                return new C1520960pZb(true, false, null, null, null, 62);
            }
            return c1520960pZbDoAuth;
        }
        XBridge.LIZ("XBridgeAuthManager.doAuth: skip by auth recovery");
        return new C1520960pZb(true, false, "recovery over auth", null, AuthSuccessCode.MATCH_RECOVERY_CONFIG, 42);
    }
}
