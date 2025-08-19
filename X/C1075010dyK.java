package X;

import com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dyK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1075010dyK<PageData> {
    public final PageData LIZ;
    public final ChainLifecycleOwner LIZIZ;

    public C1075010dyK(PageData pagedata, ChainLifecycleOwner parentOwner) {
        Intrinsics.checkNotNullParameter(parentOwner, "parentOwner");
        this.LIZ = pagedata;
        this.LIZIZ = parentOwner;
    }
}
