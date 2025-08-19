package X;

import com.bytedance.android.ec.host.api.alog.IECHostALogService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;

/* renamed from: X.03Gy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C858503Gy implements IECHostALogService {
    public static final C858503Gy LIZ = new C858503Gy();

    public final void LIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EC_SDK_");
        sb.append(str);
        CrashlyticsWrapper.log(4, StringBuilderCache.release(sb), str2);
    }

    @Override // com.bytedance.android.ec.host.api.alog.IECHostALogService
    public final void log(int i, String str, String str2) {
        CrashlyticsWrapper.log(i, str, str2);
    }
}
