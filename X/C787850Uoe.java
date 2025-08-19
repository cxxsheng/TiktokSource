package X;

import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.HashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "功能已下线，代码待删除")
/* renamed from: X.0Uoe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C787850Uoe {
    public final NearbyPageType LIZ;
    public final Map<String, Integer> LIZIZ;
    public final Map<String, Boolean> LIZJ;

    public C787850Uoe(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
        this.LIZIZ = new HashMap();
        this.LIZJ = new HashMap();
    }
}
