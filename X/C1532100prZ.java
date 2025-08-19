package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.res.ForestConfigSeriveImpl;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

/* renamed from: X.0prZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1532100prZ {
    public static final C1532110pra LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        String strLIZ = ForestConfigSeriveImpl.LIZJ().LIZ();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        String str = "dy/poi/local";
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "dy/poi/local";
        }
        String str2 = (String) callScope.getCallResult().value;
        if (str2 != null) {
            str = str2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZ);
        sb.append(str);
        sb.append('/');
        sb.append("poi_localres_upload");
        sb.append('/');
        LIZ = new C1532110pra(StringBuilderCache.release(sb));
    }
}
