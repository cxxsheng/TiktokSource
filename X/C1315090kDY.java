package X;

import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.teen.host.service.net.interceptor.TeenApiMonitorInterceptor;
import com.ss.android.ugc.aweme.teen.host.service.net.interceptor.TeenCommonParameterInterceptor;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0kDY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1315090kDY {
    public static final List<Interceptor> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Interceptor[]{new TeenCommonParameterInterceptor(), new TeenApiMonitorInterceptor()});
}
