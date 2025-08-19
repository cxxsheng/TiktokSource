package X;

import X.C1AE7;
import androidx.lifecycle.LifecycleOwner;
import androidx.savedstate.SavedStateRegistryOwner;
import com.bytedance.ies.fluent2.builder.LogConfig;
import com.bytedance.ies.fluent2.net.FluentRepository;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AE7, reason: invalid class name */
/* loaded from: classes42.dex */
public abstract class C1AE7<Item, Response, RequestParam, Builder extends C1AE7<Item, Response, RequestParam, Builder>> {
    public final LifecycleOwner LIZ;
    public final FluentRepository<Item, Response, RequestParam> LIZIZ;
    public C1AE4<Item, Response, RequestParam> LIZJ;
    public String LIZLLL;
    public SavedStateRegistryOwner LJ;
    public String LJFF;
    public LogConfig<Item> LJI;
    public C1AE8<Item> LJII;

    public C1AE7(LifecycleOwner lifecycleOwner, FluentRepository<Item, Response, RequestParam> repository) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.LIZ = lifecycleOwner;
        this.LIZIZ = repository;
        this.LIZJ = (C1AE4<Item, Response, RequestParam>) C1AE4.LIZJ;
    }
}
