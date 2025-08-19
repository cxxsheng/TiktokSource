package X;

import com.bytedance.live.richcontent.ResourceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rW6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1595670rW6 {
    public final InterfaceC1595950rWY LIZ;

    public C1595670rW6(InterfaceC1595950rWY logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.LIZ = logger;
    }

    public final void LIZJ(C039O resource) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        this.LIZ.supportDebugInfo();
    }

    public final void LIZLLL(C039O resource) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        this.LIZ.supportDebugInfo();
    }

    public final void LJ(C1592990rRm rendItem, String rendType) {
        Intrinsics.checkNotNullParameter(rendItem, "rendItem");
        Intrinsics.checkNotNullParameter(rendType, "rendType");
        this.LIZ.supportDebugInfo();
    }

    public final void LJFF(ResourceInfo resource, boolean z) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        InterfaceC1595950rWY interfaceC1595950rWY = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUpdateResourceStateFailed, ");
        sb.append("resource is ");
        sb.append(resource.LIZ);
        sb.append(", ");
        sb.append("current state is ");
        sb.append(resource.LIZJ);
        sb.append(", ");
        sb.append("update state is ");
        sb.append(z);
        interfaceC1595950rWY.LIZIZ(StringBuilderCache.release(sb), null);
    }

    public final void LIZIZ(C039O resource, String str, Throwable th) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        InterfaceC1595950rWY interfaceC1595950rWY = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResourceLoadFailed, ");
        sb.append("currentThread is ");
        sb.append(ThreadMethodProxy.currentThread());
        sb.append(", ");
        sb.append("resource is ");
        sb.append(resource);
        sb.append(", ");
        sb.append("error msg is ");
        sb.append(str);
        interfaceC1595950rWY.LIZIZ(StringBuilderCache.release(sb), th);
    }

    public final void LIZ(C1592990rRm rendItem, InterfaceC1589480rM7 interfaceC1589480rM7, String str, Throwable th) {
        Intrinsics.checkNotNullParameter(rendItem, "rendItem");
        InterfaceC1595950rWY interfaceC1595950rWY = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onContentSpanRendFailed, ");
        sb.append("currentThread is ");
        sb.append(ThreadMethodProxy.currentThread());
        sb.append(", ");
        sb.append("text is ");
        sb.append((Object) rendItem.LIZJ);
        sb.append(", ");
        sb.append("content is ");
        sb.append(interfaceC1589480rM7);
        sb.append(", ");
        sb.append("error msg is ");
        sb.append(str);
        interfaceC1595950rWY.LIZIZ(StringBuilderCache.release(sb), th);
    }
}
