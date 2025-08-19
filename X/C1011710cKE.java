package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.aweme.FreqControlRulesStruct;

/* renamed from: X.0cKE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1011710cKE {
    public final boolean LIZ;
    public final String LIZIZ;
    public final FreqControlRulesStruct LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DCardFreqControlTestResult(shouldFilter=");
        sb.append(this.LIZ);
        sb.append(", reason=");
        sb.append(this.LIZIZ);
        sb.append(", failedRule=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1011710cKE(String str) {
        this(false, str, null);
    }

    public C1011710cKE(boolean z, String str, FreqControlRulesStruct freqControlRulesStruct) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = freqControlRulesStruct;
    }
}
