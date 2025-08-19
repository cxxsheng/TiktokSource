package X;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YAt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C874120YAt {
    public final Map<String, IModule> LIZ = new LinkedHashMap();

    public final List<IModule> LIZIZ() {
        return CollectionsKt___CollectionsKt.toList(((LinkedHashMap) this.LIZ).values());
    }

    public final IModule LIZ(String moduleType) {
        Intrinsics.checkNotNullParameter(moduleType, "moduleType");
        return (IModule) ((LinkedHashMap) this.LIZ).get(moduleType);
    }
}
