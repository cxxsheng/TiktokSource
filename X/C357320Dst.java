package X;

import com.bytedance.android.shopping.collect.container.CollectYataQueryFrom;
import com.bytedance.android.shopping.collect.container.CollectYataSkeletonLoadingStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dst, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C357320Dst {
    public final CollectYataQueryFrom LIZ;
    public final CollectYataSkeletonLoadingStatus LIZIZ;
    public final int LIZJ;

    public C357320Dst(CollectYataQueryFrom queryFrom, CollectYataSkeletonLoadingStatus collectYataSkeletonLoadingStatus, int i) {
        Intrinsics.checkNotNullParameter(queryFrom, "queryFrom");
        Intrinsics.checkNotNullParameter(collectYataSkeletonLoadingStatus, "collectYataSkeletonLoadingStatus");
        this.LIZ = queryFrom;
        this.LIZIZ = collectYataSkeletonLoadingStatus;
        this.LIZJ = i;
    }
}
