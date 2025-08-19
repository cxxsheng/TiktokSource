package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.service.flavor.DouyinAccountFlavorService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0VER, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VER {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.String] */
    public static String LIZ() {
        T tRelease;
        CallScope callScope = new CallScope();
        int i = 1;
        if (DouyinAccountFlavorService.LJIILLIIL().isCurrentAppCallOnAdapted()) {
            callScope.getCallResult().value = C0VEN.LIZIZ.LIZIZ("privacy-policy");
            callScope.setHasMatched(true);
        }
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (StringsKt__StringsJVMKt.equals("privacy-policy", "terms-of-use", true)) {
                tRelease = "https://www.douyin.com/falcon/douyin_falcon/user_agreement/";
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("https://www.douyin.com/falcon/douyin_falcon/privacy_agreement/?disable_guest_mode_entry=");
                if (ComplianceServiceProvider.businessService().enableGuestModeEntry() && !ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                    i = 0;
                }
                sb.append(i);
                tRelease = StringBuilderCache.release(sb);
            }
            callResult.value = tRelease;
        }
        return (String) callScope.getCallResult().value;
    }
}
