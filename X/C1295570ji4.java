package X;

import com.bytedance.android.annie.depend.IHostNetworkDepend;
import com.bytedance.android.annie.depend.IRetrofit;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ji4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1295570ji4 implements IHostNetworkDepend {
    @Override // com.bytedance.android.annie.depend.IHostNetworkDepend
    public final Map<String, Object> getAPIParams() {
        return null;
    }

    @Override // com.bytedance.android.annie.depend.IHostNetworkDepend
    public final IRetrofit createRetrofit(String baseUrl, boolean z) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        return new C1295560ji3(C1525090pgG.LIZ(baseUrl));
    }
}
