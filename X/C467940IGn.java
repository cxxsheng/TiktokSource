package X;

import com.bytedance.iac.iacGen.api.IaC;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0IGn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C467940IGn {
    public static final String LIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://api.amemv.com/ucenter_web/app/aweme/mobile_rebind/?hide_nav_bar=1&append_common_params=1&aid=");
        IaC iaC = IaC.INSTANCE;
        C0VXD.LIZ(iaC).LIZ().getClass();
        sb.append(1128);
        LIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://aweme.snssdk.com/passport/recall/unusable_mobile_index/?aid=");
        C0VXD.LIZ(iaC).LIZ().getClass();
        sb2.append(1128);
        sb2.append("&hide_nav_bar=1&standard_appeal=1&append_common_params=1&enter_from=rebind_non_secondary_number");
        StringBuilderCache.release(sb2);
    }
}
