package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.experiment.AccountSDKInterceptErrorCodeWhiteListSettings;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import kotlin.collections.ArraysKt___ArraysKt;

/* renamed from: X.0VOD, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VOD implements InterfaceC794120Uyl {
    public static final C0VOD LIZ = new C0VOD();

    @Override // X.InterfaceC794120Uyl
    public final boolean LIZ(int i) {
        boolean z;
        if (!C343301Eu.LIZIZ(i) && !ArraysKt___ArraysKt.contains((int[]) AccountSDKInterceptErrorCodeWhiteListSettings.LIZIZ.getValue(), i)) {
            z = false;
        } else {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shouldInterceptErrorCode errorCode is  ");
        sb.append(i);
        sb.append(",res is ");
        sb.append(z);
        AccountLog.LIZJ("ExperimentalFeatureEnabledDepend", StringBuilderCache.release(sb));
        return z;
    }
}
