package X;

import com.bytedance.android.livesdk.interactivity.service.richcontent.config.LiveRichContentConfig;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rW8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1595690rW8 {
    public final Map<Class<? extends C039O>, InterfaceC1595940rWX<? extends C039O>> LIZ;
    public final C1595670rW6 LIZIZ;

    public final <T extends C039O> InterfaceC1595940rWX<T> LIZ(T t2) {
        InterfaceC1595940rWX<T> interfaceC1595940rWX = (InterfaceC1595940rWX) this.LIZ.get(t2.getClass());
        if (interfaceC1595940rWX != null) {
            return interfaceC1595940rWX;
        }
        C1595670rW6 c1595670rW6 = this.LIZIZ;
        c1595670rW6.getClass();
        InterfaceC1595950rWY interfaceC1595950rWY = c1595670rW6.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFindResourceLoaderFailed, resource is ");
        sb.append(t2);
        interfaceC1595950rWY.LIZIZ(StringBuilderCache.release(sb), null);
        return null;
    }

    public C1595690rW8(LiveRichContentConfig config, C1595670rW6 monitor) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        this.LIZIZ = monitor;
        this.LIZ = MapsKt__MapsKt.toMap(config.LIZLLL);
    }
}
