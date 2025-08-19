package X;

import X.C355810DqS;
import X.InterfaceC354840Dot;
import com.bytedance.android.shopping.abscontainer.arch.core.lifecycle.LifecycleEnum;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Drp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C356660Drp<STATE extends InterfaceC354840Dot, PROPS extends C355810DqS> {
    public final Map<LifecycleEnum, C356850Ds8> LIZ;
    public final List<AbstractC356710Dru<STATE, PROPS>> LIZIZ;

    public /* synthetic */ C356660Drp() {
        this(MapsKt__MapsKt.emptyMap(), CollectionsKt__CollectionsKt.emptyList());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C356660Drp(Map<LifecycleEnum, C356850Ds8> priorityConfig, List<? extends AbstractC356710Dru<STATE, PROPS>> modules) {
        Intrinsics.checkNotNullParameter(priorityConfig, "priorityConfig");
        Intrinsics.checkNotNullParameter(modules, "modules");
        this.LIZ = priorityConfig;
        this.LIZIZ = modules;
    }
}
